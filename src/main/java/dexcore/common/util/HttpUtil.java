package dexcore.common.util;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

public class HttpUtil {


	/**
	 * 필드 값을 추출하여 URL 매개변수 형식으로 반환하는 메서드
	 * @param _key
	 * @param _obj
	 * @return
	 */
	public static String getParameter(String _key, Object _obj){
		
		String[] keyList = _key.split(",");
		StringBuffer parameter = new StringBuffer();
        for (Field field : _obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
			if(keyList!=null) {
				for(int i=0;i<keyList.length;i++) {
					
					if(field.getName().equals(StringUtils.trim(keyList[i]))) {
						try {
							if(StringUtils.isNotEmpty(String.valueOf(field.get(_obj)))) {
								parameter.append(field.getName());
								parameter.append("=");
								if(field.get(_obj) == null) {
									parameter.append("");
								}else {
									parameter.append(field.get(_obj));
								}
								parameter.append("&amp;");	
							}
						} catch (IllegalArgumentException e) {
							e.printStackTrace();
						} catch (IllegalAccessException e) {
							e.printStackTrace();
						}	
					}
				}
			}
        }
		
		return parameter.toString();
	}

	
	/**
	 * CNO API 호출
	 * @param _url
	 * @param _json
	 * @return
	 */
	public static HashMap<String, Object> createCnoApi(String _url, String _json) {
		
		URL url = null;
		StringBuffer sb = new StringBuffer();
		BufferedReader in = null;

		try {
			url = new URL(_url);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		HttpURLConnection con = null;
		try {
			con = (HttpURLConnection) url.openConnection();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		con.setDoOutput(true);
		con.setDoInput(true);
		con.setRequestProperty("Cache-Control", "no-cache");
		con.setRequestProperty("Content-Type", "application/json");
		con.setRequestProperty("Accept", "application/json");	
		con.setRequestProperty("Accept", "*/*");
		try {
			con.setRequestMethod("POST");
		} catch (ProtocolException e) {
			e.printStackTrace();
		}

		OutputStreamWriter wr = null;

		try {
			wr = new OutputStreamWriter(con.getOutputStream());
			wr.write(_json);
			wr.flush();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				wr.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		int httpResult = -1;
		try {
			httpResult = con.getResponseCode();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		InputStreamReader isr = null;
		
		if (httpResult == HttpURLConnection.HTTP_OK) {
			try {
				isr = new InputStreamReader(con.getInputStream(), "UTF-8");
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}

			in = new BufferedReader(isr);
			
			String line = null;
			
			try {
				while ((line = in.readLine()) != null) {
					sb.append(line);
				}
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					in.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
				try {
					isr.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			
			con.disconnect();

		}
		
		HashMap<String, Object> resultMap = null;
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            resultMap = objectMapper.readValue(sb.toString(), HashMap.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
		
		return resultMap;
	}

	
	/**
	 * 웹사이트상의 html을 읽어 들인다.
	 * @param url	: 
	 * @param enc	: encoding 종류, [euc-kr,utf8)
	 * @return
	 */
	public static StringBuffer getHttpReader(String url, String enc){
		
		BufferedInputStream in = null;
		StringBuffer sb = new StringBuffer();
	
		try {
			URLConnection urlConnection = new URL(url).openConnection();
			in = new BufferedInputStream(urlConnection.getInputStream());
			
			byte[] bufRead = new byte[4096];
			int lenRead = 0;
			while ((lenRead = in.read(bufRead)) > 0){
				sb.append(new String(bufRead, 0, lenRead, enc));
			}
			if(in!=null){
				in.close();
				in = null;
			}
			
		} catch (IOException ioe) {
			ioe.printStackTrace();
		}

		return sb;
	}		

	/**
	 * 매개변수의 값을 URL 매개변수 형식으로 반환
	 * @param _req
	 * @return
	 */
	public static String getCommonParam(HttpServletRequest _req){
		
		StringBuffer text = new StringBuffer();
		if(StringUtils.isNotEmpty(_req.getParameter("mnId"))) {
			text.append("mnId=");
			text.append(_req.getParameter("mnId"));
			text.append("&");
		}
		
		return text.toString();
	}

	/**
	 * SSO API
	 * @param _userId
	 * @param _ip
	 * @return
	 */
	public static HashMap<String, Object> sso(String _userId, String _ip) {
		
		StringBuffer sb		= new StringBuffer();
		BufferedReader in	= null;
		String toDay		= LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String user_id		= _userId;
		String check		= SecurityUtil.md5(_userId + "/" + toDay); //(md5) “로그인ID” + ”/” + “오늘날짜
		String param01		= _ip;
		String param02		= SecurityUtil.md5(toDay); //(md5) “오늘날짜”

		URL object = null;
		
		try {
			object = new URL( "https://gw.htenc.co.kr/api/login/check/?user_id="+user_id+"&check="+check+"&param01="+param01+"&param02="+param02+"" );
		} catch (MalformedURLException e1) {
			e1.printStackTrace();
		}
		
		HttpURLConnection con = null;
		
		try {
			con = (HttpURLConnection) object.openConnection();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
		con.setDoOutput(true);
		con.setDoInput(true);
		con.setRequestProperty("Cache-Control", "no-cache");
		con.setRequestProperty("Content-Type", "text/html");
		con.setRequestProperty("Accept", "text/html");	
		con.setRequestProperty("Accept", "*/*");
		con.setRequestProperty("X-Requested-With", "XMLHttpRequest");

		try {
			con.setRequestMethod("POST");
		} catch (ProtocolException e1) {
			e1.printStackTrace();
		}
		con.setConnectTimeout(1000); //1초
		con.setReadTimeout(5000); //5초
		
		OutputStreamWriter wr = null;
		try {
			wr = new OutputStreamWriter(con.getOutputStream());
		} catch (IOException e1) {
			e1.printStackTrace();
		} finally {
			try {
				wr.flush();
				wr.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		int HttpResult = -1;
		try {
			HttpResult = con.getResponseCode();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		
		if (HttpResult == HttpURLConnection.HTTP_OK) {
			try {
				in = new BufferedReader( new InputStreamReader(con.getInputStream(), "UTF-8"));
				String line = null;
				while ((line = in.readLine()) != null) {
					sb.append(line);
				}
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				try {
					in.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}	

		HashMap<String, Object> resultMap = null;
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            resultMap = objectMapper.readValue(sb.toString(), HashMap.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
		
		return resultMap;
	}
	
}
