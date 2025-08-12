package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class UserApprovalRefVO {

    private Integer idx = null;
    private String refReason = null;
    private String userKey = null;
    private String regUser = null;
    private Timestamp regdate = null;

}
