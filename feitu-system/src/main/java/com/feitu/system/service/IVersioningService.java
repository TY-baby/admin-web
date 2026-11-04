package com.feitu.system.service;

import com.feitu.system.domain.Versioning;

public interface IVersioningService {


    Versioning getVersioning();

    int insertVersioning(Versioning versioning);
}
