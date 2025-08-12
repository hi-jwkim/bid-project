package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;
import oracle.sql.TIMESTAMP;

import java.sql.Timestamp;
import java.util.List;

@Getter
@Setter
public class UserApprovalDenyVO {

    private Integer idx = null;
    private String denyReason = null;
    private String userKey = null;
    private String regUser = null;
    private Timestamp regdate = null;

}
