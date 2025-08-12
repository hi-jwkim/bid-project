package dexcore.project.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import dexcore.common.vo.SearchVO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProjectSearchVO extends SearchVO{

	private Integer jno					= null;
	private Integer jobYear				= null;
	private String jobNo				= null;
	private String jobName				= null;
	private String compName				= null;
	private String orderCompName		= null;
	private String jobPmName			= null;
	private String jobSd				= null;
	private String jobEd				= null;
	private String jobState				= null;
	private String myProjectFilter		= null;
	
	private String searchAdminProject	= null;
	private String searchManagerProject	= null;
	private String searchCompanyProject	= null;
	private Integer uno					= null;
	private Integer cno					= null;
	private String type					= null;
	
}