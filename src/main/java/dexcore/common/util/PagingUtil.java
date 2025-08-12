package dexcore.common.util;

public class PagingUtil {

	/**
	 * 총 페이지 
	 * @param total
	 * @param scale
	 * @return
	 */
	public static int totalPage(int total, int scale){
		int totalPage = total % scale;
		if(totalPage == 0){
			totalPage = total / scale;
		}else{
			totalPage = ( total / scale ) + 1;
		}
		return totalPage;
	}

	/**
	 * scale 설정
	 * @param _searchScale
	 * @param _configScale
	 * @param _maxScale
	 * @return
	 */
	public static int configScale(int _searchScale, int _configScale, int _maxScale) {
		if(_searchScale <= 0) {
			// 검색 값이 0 이하 이거나 없을 경우, 설정 값을 적용
			return _configScale;
		}else if(_searchScale >= _maxScale) {
			// 검색 값이 maxScale 이상일 경우 최대치를 설정
			return _maxScale;
		}else {
			// 검색 값이 0 이상 일 경우, 검색 값을 적용
			return _searchScale;
		}
	}
	
	/**
	 * 목록에 순번 출력하는 메서드
	 * @param total, nowPage, scale, id
	 * total 총페이지
	 * nowPage 현재 페이지
	 * scale 게시물 출력 갯수
	 * id 현재 id값
	 */
	public static int getListNumber(int totalPage, int nowPage, int scale, int id){
		return totalPage - (nowPage - 1) * scale  - id;
	}

	/**
	 * Query 시작 위치 구하는 메서드
	 * @param page
	 * @param scale
	 * @return
	 */
	public static int getStartUnitNumber(int _nowPage, int _unitScale){
		if ( _nowPage <= 1 ){
			return 1;	//@@ 현재 페이지 값이 없을경우 값을 0으로 셋팅
		}else{
			return ((_nowPage * _unitScale) -_unitScale) + 1;	//@@ 시작번호 계산
		}
	}
	
}