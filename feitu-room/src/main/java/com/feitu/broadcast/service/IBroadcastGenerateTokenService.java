package com.feitu.broadcast.service;
/**
 * ZEGO  token生成
 *
 * @author LJ
 * @date 2023-10-14
 */
public interface IBroadcastGenerateTokenService {
    String getBaseToken();
    String getAuthorityToken(String roomId);
}
