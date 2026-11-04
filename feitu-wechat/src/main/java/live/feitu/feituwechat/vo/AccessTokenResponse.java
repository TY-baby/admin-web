package live.feitu.feituwechat.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AccessTokenResponse {
    private int errcode;
    private String errmsg;
    private String access_token;
    private int expires_in;
}
