package dexcore.common.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

import javax.xml.bind.DatatypeConverter;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import dexcore.common.security.SecurityUser;


public class SecurityUtil {

	private static byte[] default_salt = new String("12345").getBytes();

	public static String getSecurityMd5(String _text) {

        byte[] digest		= null;
        MessageDigest md	= null;
		try {
			md = MessageDigest.getInstance("MD5");
			digest = md.digest(_text.getBytes(StandardCharsets.UTF_8));
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

        return DatatypeConverter.printHexBinary(digest);
	}
	
	

	public static String md5(String input) {
	    try {
	        // MessageDigest를 이용하여 MD5 해시 객체를 생성
	        java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");

	        // 입력 데이터를 바이트 배열로 변환하여 업데이트
	        md.update(input.getBytes());

	        // 해시 값 얻기
	        byte[] digest = md.digest();

	        // 해시 값을 16진수 문자열로 변환
	        StringBuilder result = new StringBuilder();
	        for (byte b : digest) {
	            result.append(String.format("%02x", b));
	        }

	        return result.toString();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	
	/**
	 * UUID(Universally Unique Identifier)를 생성하여 문자열로 반환
	 * @return
	 */
	public static String getUuid() {
		return UUID.randomUUID().toString();
	}

	/**
	 * 패스워드를 저장시 패스워드와 솔트를 해시함수에 함께 입력하여 얻은 해시값을 저장
	 * @param password
	 * @param salt
	 * @return
	 * @throws Exception
	 */
	public static String getSecurityHash(String password, byte[] salt) throws Exception {
		
		MessageDigest md = MessageDigest.getInstance("SHA-256");
		md.update(password.getBytes());
		if(salt==null) {
			md.update(default_salt);
		}else {
			md.update(salt);
		}
		
		byte byteData[] = md.digest();
		StringBuffer hexString = new StringBuffer();
		for (int i=0;i<byteData.length;i++) {
			String hex=Integer.toHexString(0xff & byteData[i]);
			if (hex.length() == 1) {
				hexString.append("0");
			}
			hexString.append(hex);
		}
		return hexString.toString();
	}


	/**
	 * 사용자 정보 추출
	 * @return
	 */
	public static SecurityUser getSecurityUser() { 
		SecurityUser securityUser = null;
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    if (authentication != null && authentication.getPrincipal() instanceof SecurityUser) {
	    	securityUser = (SecurityUser) authentication.getPrincipal();
	    }
	    return securityUser;
	}

	
}