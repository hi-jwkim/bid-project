package dexcore.project.web;

import java.io.File;
import java.util.HashMap;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.google.gson.Gson;
import dexcore.common.util.ValidatorUtil;
import dexcore.member.service.UserAuthService;
import dexcore.member.vo.UserAuthVO;
import dexcore.member.vo.UserVO;
import dexcore.project.vo.ProjectSearchVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RegExUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import dexcore.project.service.ProjectBidService;
import dexcore.project.service.ProjectContractService;
import dexcore.project.vo.ProjectBidVO;
import dexcore.project.vo.ProjectContractSearchVO;
import dexcore.project.vo.ProjectContractVO;
import org.springmodules.validation.bean.conf.loader.annotation.handler.RegExp;

import javax.swing.text.html.Option;
import javax.validation.Valid;

@RestController
@Slf4j
public class ProjectApiController {

	@Autowired
	private ProjectBidService projectBidService;

	@Autowired
	private ProjectContractService projectContractService;

	@Autowired
	private UserAuthService userAuthService;

    /**
     * 변경 계약
     * @param _projectContractVO
     * @param bindingResult
     * @return
     */
    @PostMapping("/project/contract/change/api/ins.do")
    public ResponseEntity<HashMap<String, String>> projectContractChangeApiIns(@RequestBody ProjectContractVO _projectContractVO, BindingResult bindingResult) {
		int result = 0;
		HashMap<String, String> rtn = new HashMap<String, String> ();

		if(
			StringUtils.isEmpty(_projectContractVO.getCnoManager()) ||
			StringUtils.isEmpty(_projectContractVO.getContractDay()) ||
			StringUtils.isEmpty(_projectContractVO.getContractFinalDay()) ||
			StringUtils.isEmpty(_projectContractVO.getContractFiles()) ||
			StringUtils.isEmpty(String.valueOf(_projectContractVO.getDownPayment())) ||
			StringUtils.isEmpty(_projectContractVO.getMonetaryUnit()) ||
			StringUtils.isEmpty(_projectContractVO.getProjectNo()) ||
			StringUtils.isEmpty(String.valueOf(_projectContractVO.getContractNo())) ||
			StringUtils.isEmpty(_projectContractVO.getRevenueStamp()) ||
			StringUtils.isEmpty(_projectContractVO.getTitle()) ||
			StringUtils.isEmpty(String.valueOf(_projectContractVO.getReguser()))
		){
			rtn.put("ResultType",	"Error");
			rtn.put("ValueType",	"String");
			if(StringUtils.isEmpty(_projectContractVO.getCnoManager())) {
				rtn.put("Value",	"cnoManager 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getContractDay())) {
				rtn.put("Value",	"contractDay 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getContractFinalDay())) {
				rtn.put("Value",	"contractFinalDay 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getContractFiles())) {
				rtn.put("Value",	"contractFiles 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getDownPayment()))) {
				rtn.put("Value",	"downPayment 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getMonetaryUnit())) {
				rtn.put("Value",	"monetaryUnit 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getProjectNo()))) {
				rtn.put("Value",	"projectNo 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getContractNo()))) {
				rtn.put("Value",	"contractNo 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getRevenueStamp())) {
				rtn.put("Value",	"revenueStamp 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getTitle())) {
				rtn.put("Value",	"title 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getReguser()))) {
				rtn.put("Value",	"reguser 필수 값입니다.");
			}
		}else {

			File file = new File(_projectContractVO.getContractFiles());
			
			if(file.exists()) {

				ProjectContractSearchVO projectContractSearchVO = new ProjectContractSearchVO();
				projectContractSearchVO.setProjectNo(_projectContractVO.getProjectNo());
				projectContractSearchVO.setContractNo(_projectContractVO.getContractNo());
				
				ProjectContractSearchVO projectContractSel = projectContractService.projectContractFinalSel(projectContractSearchVO);

				if(projectContractSel!=null) {
					if(projectContractSel.getContractState().equals("F")) {
						result = projectContractService.projectContractChangeApiIns(_projectContractVO, projectContractSel);
					}else {
						rtn.put("ResultType",	"Error");
						rtn.put("ValueType",	"String");
						rtn.put("Value",		"전자계약 완료 상태가 아닙니다.");
					}
				}else {
					rtn.put("ResultType",	"Error");
					rtn.put("ValueType",	"String");
					rtn.put("Value",		"전자계약 정보가 존재하지 않습니다.");
				}
			}else {
				/*
				 * 파일이 존재하지 않을 경우, 오류 처리
				 */
				rtn.put("ResultType",	"Error");
				rtn.put("ValueType",	"String");
				rtn.put("Value",		"contractFiles에 지정한 파일이 존재하지 않습니다.");
			}
		}
		
		if(result > 0) {
			rtn.put("ResultType",	"Success");
			rtn.put("ValueType",	"String");

			if(_projectContractVO.getDownPayment() * 1.1 <= 10000000 && _projectContractVO.getRevenueStamp().equals("Y")) {
				// revenueStamp값이 Y이고 기재금액(계약금 + VAT)이 1000만원 이하일경우 자동으로 revenueStamp값을 N으로 세팅 후 진행
				_projectContractVO.setRevenueStamp("N");
				rtn.put("Value", "CONTRACT_NO: " + _projectContractVO.getContractNo() + ", 계약금액 + VAT가 10,000,000원 이하일 경우 전자수입인지가 불가능하여 revenueStamp값을 N으로 세팅합니다");
			} else {
				rtn.put("Value",		String.valueOf(_projectContractVO.getContractNo()));
			}
		}else {
			rtn.put("ResultType",	"Error");
			rtn.put("ValueType",	"String");
			//rtn.put("Value",		"등록 도중 오류가 발생했습니다.");
		}

		return ResponseEntity.ok(rtn);
	}

	/**
	 * 전자계약 생성 API
	 * @param _projectContractVO
	 * @param bindingResult
	 * @return
	 */
    @PostMapping("/project/contract/api/ins.do")
    public ResponseEntity<HashMap<String, String>> projectContractApiIns(@RequestBody ProjectContractVO _projectContractVO, BindingResult bindingResult) {

		int result = 0;
		HashMap<String, String> rtn = new HashMap<String, String> ();

		if(
			StringUtils.isEmpty(_projectContractVO.getProjectNo()) ||
			StringUtils.isEmpty(_projectContractVO.getTitle()) ||
			StringUtils.isEmpty(String.valueOf(_projectContractVO.getCno())) ||
			StringUtils.isEmpty(_projectContractVO.getCnoManager()) ||
			StringUtils.isEmpty(String.valueOf(_projectContractVO.getDownPayment())) ||
			StringUtils.isEmpty(_projectContractVO.getContractDay()) ||
			StringUtils.isEmpty(_projectContractVO.getContractFinalDay()) ||
			StringUtils.isEmpty(_projectContractVO.getMonetaryUnit()) ||
			StringUtils.isEmpty(_projectContractVO.getPono()) ||
			StringUtils.isEmpty(_projectContractVO.getRevenueStamp()) ||
			StringUtils.isEmpty(_projectContractVO.getContractFiles()) ||
			StringUtils.isEmpty(String.valueOf(_projectContractVO.getReguser()))
		) {
			rtn.put("ResultType",	"Error");
			rtn.put("ValueType",	"String");
			if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getProjectNo()))) {
				rtn.put("Value",	"projectNo 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getTitle())) {
				rtn.put("Value",	"title 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getCno()))) {
				rtn.put("Value",	"cno 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getCnoManager())) {
				rtn.put("Value",	"cnoManager 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getDownPayment()))) {
				rtn.put("Value",	"downPayment 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getContractDay())) {
				rtn.put("Value",	"contractDay 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getContractFinalDay())) {
				rtn.put("Value",	"contractDay 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getMonetaryUnit())) {
				rtn.put("Value",	"monetaryUnit 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getPono())) {
				rtn.put("Value",	"pono 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getRevenueStamp())) {
				rtn.put("Value",	"revenueStamp 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectContractVO.getContractFiles())) {
				rtn.put("Value",	"contractFiles 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectContractVO.getReguser()))) {
				rtn.put("Value",	"reguser 필수 값입니다.");
			}
		} else {

			File file = new File(_projectContractVO.getContractFiles());
			if(file.exists()) {
				result = projectContractService.projectContractApiIns(_projectContractVO);
			}else {
				/*
				 * 파일이 존재하지 않을 경우, 오류 처리
				 */
				rtn.put("ResultType",	"Error");
				rtn.put("ValueType",	"String");
				rtn.put("Value",		"contractFiles에 지정한 파일이 존재하지 않습니다.");
			}
		}
		
		if(result > 0) {
			rtn.put("ResultType",	"Success");
			rtn.put("ValueType",	"String");

			if(_projectContractVO.getDownPayment() * 1.1 <= 10000000 && _projectContractVO.getRevenueStamp().equals("Y")) {
				// revenueStamp값이 Y이고 기재금액(계약금 + VAT)이 1000만원 이하일경우 자동으로 revenueStamp값을 N으로 세팅 후 진행
				_projectContractVO.setRevenueStamp("N");
				rtn.put("Value", "CONTRACT_NO: " + _projectContractVO.getContractNo() + ", 계약금액 + VAT가 10,000,000원 이하일 경우 전자수입인지가 불가능하여 revenueStamp값을 N으로 세팅합니다");
			} else {
				rtn.put("Value",		String.valueOf(_projectContractVO.getContractNo()));
			}
		} else {
			rtn.put("ResultType",	"Error");
			rtn.put("ValueType",	"String");
			//rtn.put("Value",		"등록 도중 오류가 발생했습니다.");
		}

		return ResponseEntity.ok(rtn);
	}

    
    /**
     * 입찰 생성 API
     * @param _projectBidVO
     * @param bindingResult
     * @return
     */
    @PostMapping("/project/bidding/api/ins.do")
    public ResponseEntity<HashMap<String, String>> projectBiddingApiIns(@RequestBody ProjectBidVO _projectBidVO, BindingResult bindingResult) {

		HashMap<String, String> rtn = new HashMap<String, String> ();

		String dateReg = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$";
		Pattern pattern = Pattern.compile(dateReg);

		rtn.put("ResultType", "Error");
		rtn.put("ValueType", "String");

		if(
			StringUtils.isEmpty(String.valueOf(_projectBidVO.getCreateUno())) ||
			StringUtils.isEmpty(_projectBidVO.getCreateTel()) ||
			StringUtils.isEmpty(_projectBidVO.getCreateEmail()) ||
			StringUtils.isEmpty(String.valueOf(_projectBidVO.getProjectNo())) ||
			StringUtils.isEmpty(_projectBidVO.getBidType()) ||
			StringUtils.isEmpty(_projectBidVO.getBidTitle()) ||
			StringUtils.isEmpty(_projectBidVO.getBidBegin()) ||
			StringUtils.isEmpty(_projectBidVO.getBidEnd()) ||
			StringUtils.isEmpty(_projectBidVO.getBidNote()) ||
			StringUtils.isEmpty(_projectBidVO.getBidTbeYn()) ||
			StringUtils.isEmpty(_projectBidVO.getReguser())
		){
			rtn.put("ResultType",	"Error");
			rtn.put("ValueType",	"String");
			if(StringUtils.isEmpty(String.valueOf(_projectBidVO.getCreateUno()))) {
				rtn.put("Value",	"createUno 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getCreateTel())) {
				rtn.put("Value",	"createTel 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getCreateEmail())) {
				rtn.put("Value",	"createEmail 필수 값입니다.");
			}else if(StringUtils.isEmpty(String.valueOf(_projectBidVO.getProjectNo()))) {
				rtn.put("Value",	"projectNo 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getBidType())) {
				rtn.put("Value",	"bidType 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getBidTitle())) {
				rtn.put("Value",	"bidTitle 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getBidBegin())) {
				rtn.put("Value",	"bidBegin 필수 값입니다.");
			}else if(!pattern.matcher(_projectBidVO.getBidBegin()).matches()) {
				rtn.put("Value",	"bidBegin 입력 형식이 맞지 않습니다.(yyyy-MM-dd)");
			}else if(StringUtils.isEmpty(_projectBidVO.getBidEnd())) {
				rtn.put("Value",	"bidEnd 필수 값입니다.");
			}else if(!pattern.matcher(_projectBidVO.getBidEnd()).matches()) {
				rtn.put("Value",	"bidEnd 입력 형식이 맞지 않습니다.(yyyy-MM-dd)");
			} else if(StringUtils.isEmpty(_projectBidVO.getBidNote())) {
				rtn.put("Value",	"bidNote 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getBidTbeYn())) {
				rtn.put("Value",	"bidTbeYn 필수 값입니다.");
			}else if(StringUtils.isEmpty(_projectBidVO.getReguser())) {
				rtn.put("Value",	"reguser 필수 값입니다.");
			}
		}else {

			int result			= 0;
			int fileCnt			= 0;
			int fileExistCnt	= 0;
			File file			= null;
			if(_projectBidVO.getBidFiles()!=null) {

				fileCnt = _projectBidVO.getBidFiles().length;
		        for(int i=0;i<_projectBidVO.getBidFiles().length;i++) {
		        	file = new File(_projectBidVO.getBidFiles()[i]);
		        	if(file.exists()) {
		        		fileExistCnt++;
		        	}
		        }

		        if(fileCnt == fileExistCnt) {
					result = projectBidService.projectBidApiIns(_projectBidVO);
		        }else {
					rtn.put("ResultType",	"Error");
					rtn.put("ValueType",	"String");
					rtn.put("Value",		"bidFiles에 지정한 파일이 존재하지 않습니다.");
		        }

			}else {
				result = projectBidService.projectBidApiIns(_projectBidVO);
	        }

			if(result > 0) {
				rtn.put("ResultType",	"Success");
				rtn.put("ValueType",	"String");
				rtn.put("Value",		String.valueOf(_projectBidVO.getBidNo()));
			}else {
				rtn.put("ResultType",	"Error");
				rtn.put("ValueType",	"String");
			}

		}
		
        return ResponseEntity.ok(rtn);
    }

	/**
	 * 전자계약 계약 취소/복원 API
	 * @param _projectContractVO
	 * @return
	 */
	@PostMapping("/project/contract/cancel/api/upd.do")
	public ResponseEntity<HashMap<String, String>> projectContractCancelApiUpd(@RequestBody ProjectContractVO _projectContractVO) {

		HashMap<String, String> rtn = new HashMap<>();

		rtn.put("ResultType", "Error");
		rtn.put("ValueType", "String");

		var paramUpduser = Optional.ofNullable(_projectContractVO.getUpduser());
		var paramProjectNo = Optional.ofNullable(_projectContractVO.getProjectNo());
		var paramContractNo = Optional.ofNullable(_projectContractVO.getContractNo());
		var paramContractState = Optional.ofNullable(_projectContractVO.getContractState());

		if(paramUpduser.isEmpty()) {
			rtn.put("Value", "필수 값이 없습니다.(REQ-1)");
		} else if(paramProjectNo.isEmpty() ) {
			rtn.put("Value", "필수 값이 없습니다.(REQ-2)");
		} else if(paramContractNo.isEmpty()) {
			rtn.put("Value", "필수 값이 없습니다.(REQ-3)");
		} else if(paramContractState.isEmpty()) {
			rtn.put("Value", "필수 값이 없습니다.(REQ-4)");
		} else if(!(paramContractState.get().equals("C") || paramContractState.get().equals("F")) ) {
			rtn.put("Value", "값이 잘못되었습니다.(INV-1)");
		} else {
			rtn = projectContractService.projectContractCancelApiUpd(_projectContractVO);
		}


		return ResponseEntity.ok(rtn);
	}
}
