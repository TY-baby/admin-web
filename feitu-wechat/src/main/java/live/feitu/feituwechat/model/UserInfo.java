package live.feitu.feituwechat.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {
    private Long userId;
    private String phoneNumber;
    private String nickName;
    private String avatar;
    private boolean is12First;
}
