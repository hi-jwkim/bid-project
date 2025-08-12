package dexcore.member.vo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCompanyVO extends UserVO{

	private Integer cno				= null;	// 협력업체 고유번호
	private String userKey			= null;	// 사용자 키
	private String companyKor		= null;	// 회사명(국문) 
	private String companyEng 		= null; // 회사명(영문)
	private String ceo				= null; // 대표자명
	private String cssn				= null;	// 법인번호 및 개인사업자번호
	private String companyType		= null; // 업체 종류
	private String companyForegin	= null; // 국내외 구분
	private String paymentBank		= null; // 결제 은행
	private String paymentNumber	= null; // 결제 계좌번호
	private String paymentDepositor	= null; // 결제 예금자
	private String linkId			= null; // 사업자등록증사본, 통장사본 linkId
	private String tel				= null; // 대표 번호
	private String email			= null; // 대표 이메일
	private String post				= null; // 우편번호
	private String address			= null; // 주소
	private String addressMod		= null; // 나머지 주소
	private String bizState			= null; // 업체 상태
	private String vendorId			= null; // erp 관리 키값
	private Integer refUno			= null; // 추천인 번호
	private String refName			= null; // 추천인 이름
	private String refEmail			= null; // 추천인 이메일
	
	private String[] arrUserKey	= null;
	
}