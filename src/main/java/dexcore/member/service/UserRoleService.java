package dexcore.member.service;

import java.util.List;

import dexcore.member.vo.UserRoleVO;

public interface UserRoleService {

	List<UserRoleVO> userRoleLst(UserRoleVO _vo1);

	int userRoleSave(UserRoleVO _vo1);

}
