
var globalRegexUserId			= /^[A-Za-z]{1}[A-Za-z0-9]{6,24}$/;	// 사용자 아이디 정규식
var globalRegexPasswd			= /^(?=.*[A-Za-z])(?=.*\d)(?=.*[$@$!%*#?&])[A-Za-z\d$@$!%*#?&]{8,12}$/;			
var globalRegexEmail			= /^[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*.[a-zA-Z]{2,3}$/i;
var globalRegexTel				= /^[0-9]{3}-[0-9]{3,4}-[0-9]{4}/;
var globalRegexUrl				= /(http|https):\/\/(\w+:{0,1}\w*@)?(\S+)(:[0-9]+)?(\/|\/([\w#!:.?+=&%@!\-\/]))?/;
var globalRegexBirthday			= /^(19[0-9][0-9]|20\d{2})-(0[0-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])$/;
var globalRegexHp				= /01[0179]-\d{3,4}-\d{4}/;
var globalRegexSpecial			= /[`~!@#$%^&*|\\\'\";:\/?]/gi;	// 특수문자 유무체크
var globalRegexDay				= /^(19[0-9][0-9]|20\d{2})-(0[0-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])$/;
var globalRegexNumber			= /^[0-9]*$/;
var globalRegexEngNumSpecial	= /^[A-Za-z0-9!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]*$/;


/**
* 비밀번호 반복 약점
* 1. 숫자 체크
* 2. 공백, 특수문자
*
*	globalRegexEngNumSpecial : 영어,숫자,특수문자
*
*
**/


// 사용자 아이디, 6 ~ 20자
var userId = /^[a-z]+[a-z0-9]{5,19}$/g;

// 이메일
var email = /^[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_.]?[0-9a-zA-Z])*.[a-zA-Z]{2,3}$/i;


/**
*	1. 사용자 아이디
*	2. 이메일
*	3. 비밀번호
*	4. 휴대폰번호
*	5. 전화번호
*	6. 사업자번호
*	7.
*	8.
*	9.
*	10.
*	11.
*	12.
*	13.
*	14.
**/