import json
import os
import sqlite3
import threading
import time
import uuid

from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
from typing import Optional, Any

DB_PATH = os.environ.get('DB_PATH', os.path.join(os.path.dirname(__file__), '..', 'diy.db'))

app = FastAPI(title='DIY 在线设计服务')
app.add_middleware(
    CORSMiddleware,
    allow_origins=['*'],
    allow_methods=['*'],
    allow_headers=['*']
)

_lock = threading.Lock()


def conn ():
    c = sqlite3.connect(DB_PATH, check_same_thread=False)
    c.row_factory = sqlite3.Row
    return c


def init_db ():
    os.makedirs(os.path.dirname(os.path.abspath(DB_PATH)), exist_ok=True)
    with _lock, conn() as c:
        c.execute('''CREATE TABLE IF NOT EXISTS works (
            id TEXT PRIMARY KEY,
            name TEXT NOT NULL,
            thumb TEXT,
            data TEXT NOT NULL,
            updated_at TEXT NOT NULL
        )''')
        c.execute('''CREATE TABLE IF NOT EXISTS orders (
            id TEXT PRIMARY KEY,
            work_id TEXT,
            name TEXT,
            thumb TEXT,
            page_count INTEGER,
            data TEXT NOT NULL,
            created_at TEXT NOT NULL
        )''')


init_db()


def ok (data=None):
    return {'code': 0, 'message': 'ok', 'data': data}


def now ():
    return time.strftime('%Y-%m-%d %H:%M:%S')


class WorkIn(BaseModel):
    id: Optional[str] = None
    name: str = '我的摆台作品'
    thumb: str = ''
    data: Any


class SubmitIn(BaseModel):
    workId: Optional[str] = None
    name: str = '我的摆台作品'
    thumb: str = ''
    pageCount: int = 1
    data: Any


@app.get('/api/health')
def health ():
    return ok({'status': 'ok'})


@app.get('/api/works')
def list_works ():
    with _lock, conn() as c:
        rows = c.execute(
            'SELECT id, name, thumb, updated_at FROM works ORDER BY updated_at DESC'
        ).fetchall()
    return ok([dict(r) for r in rows])


@app.get('/api/works/{wid}')
def get_work (wid: str):
    with _lock, conn() as c:
        r = c.execute('SELECT * FROM works WHERE id=?', (wid,)).fetchone()
    if not r:
        return {'code': 404, 'message': '作品不存在', 'data': None}
    d = dict(r)
    d['data'] = json.loads(d['data'])
    return ok(d)


@app.post('/api/works')
def save_work (w: WorkIn):
    wid = w.id or uuid.uuid4().hex[:12]
    payload = json.dumps(w.data, ensure_ascii=False)
    with _lock, conn() as c:
        c.execute(
            'INSERT INTO works (id, name, thumb, data, updated_at) VALUES (?,?,?,?,?) '
            'ON CONFLICT(id) DO UPDATE SET name=excluded.name, thumb=excluded.thumb, '
            'data=excluded.data, updated_at=excluded.updated_at',
            (wid, w.name, w.thumb, payload, now())
        )
    return ok({'id': wid})


@app.delete('/api/works/{wid}')
def delete_work (wid: str):
    with _lock, conn() as c:
        c.execute('DELETE FROM works WHERE id=?', (wid,))
    return ok()


@app.post('/api/submit')
def submit (s: SubmitIn):
    oid = uuid.uuid4().hex[:12]
    with _lock, conn() as c:
        c.execute(
            'INSERT INTO orders (id, work_id, name, thumb, page_count, data, created_at) '
            'VALUES (?,?,?,?,?,?,?)',
            (oid, s.workId, s.name, s.thumb, s.pageCount,
             json.dumps(s.data, ensure_ascii=False), now())
        )
    return ok({'orderId': oid})
