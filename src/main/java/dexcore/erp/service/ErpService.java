package dexcore.erp.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import dexcore.erp.dao.ErpDAO;
import dexcore.erp.vo.ErpVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 신규 ERP RESTful api 요청 비즈니스
 */
@Service
@Slf4j
public class ErpService {

    @Autowired ErpDAO erpDAO;

    /**
     * ERP 다음 시퀀스 조회 요청
     *
     * @param   type        // 시퀀스
     * @return  int
     */
    public int getErpSeqNextVal(String type) {
        int result = 0;
        String url = "";

        switch (type) {
            case "emp":
                url = "http://175.116.18.234:1630/api/v1/interface/checkVendorEmp";
                break;
            case "license":
                url = "http://175.116.18.234:1630/api/v1/interface/checkVendorLicense";
                break;
            case "service":
                url = "http://175.116.18.234:1630/api/v1/interface/checkVendorService";
                break;
            case "facilities":
                url = "http://175.116.18.234:1630/api/v1/interface/checkVendorFacilities";
                break;
            case "construction":
                url = "http://175.116.18.234:1630/api/v1/interface/checkVendorConstruction";
                break;
        }

        try {

            if("".equals(url)) {
                throw new Error("호출타입을 확인해주세요.");
            }

            HttpClient client = HttpClientBuilder.create().build();
            HttpGet getRequest = new HttpGet(url);

            HttpResponse res = client.execute(getRequest);

            if(res.getStatusLine().getStatusCode() == 200) {
                ResponseHandler<String> handler = new BasicResponseHandler();
                String body = handler.handleResponse(res);
                ObjectMapper mapper = new ObjectMapper();
                Map<String ,Object> map = mapper.readValue(body, new TypeReference<>() {});

                result = (int) map.get("result");
            } else {
                log.error("response Error >>> {}", res.getStatusLine().getStatusCode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * 협력업체 다음 시퀀스 호출
     *
     * @param vendorNo // 하이픈을 제외한 협력업체 사업자등록번호 ("xxx-xx-xxxxx"라면 "xxxxxxxxxx")
     */
    public int postVendorNextVal(String vendorNo) {
        int result = 0;

        try {
          HttpClient client = HttpClientBuilder.create().build();
//          HttpPost postRequest = new HttpPost("http://175.116.18.234:1630/api/v1/interface/checkVendor"); //개발
//            HttpPost postRequest = new HttpPost("https://erp.htenc.co.kr:1630/api/v1/interface/checkVendor"); //운영
            HttpPost postRequest = new HttpPost("http://erp.htenc.co.kr:16322/api/v1/interface/checkVendor"); //운영

          String param = "{\"companyId\": 1, \"vendorNo\":" + vendorNo + "}";
          postRequest.setHeader("Content-Type", "application/json");
          postRequest.setEntity(new StringEntity(param));

          HttpResponse res = client.execute(postRequest);

          if(res.getStatusLine().getStatusCode() == 200) {
              ResponseHandler<String> handler = new BasicResponseHandler();
              String body = handler.handleResponse(res);

              ObjectMapper mapper = new ObjectMapper();
              Map<String ,Object> map = mapper.readValue(body, new TypeReference<>() {});

              result = (int) map.get("result");
          } else {
              log.error("response Error >>> {}", res.getStatusLine().getStatusCode());
          }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    // 자바는 https프로토콜 api 인증시 JDK trust store에 인증서 체인이 등록이 되어야만 하기 때문에 curl로 통신을 하는 함수를 만듬
    public int postVendorNextValWithCurl(String vendorNo) {
        int result = 0;

        try {
//            String apiUrl = "https://erp.htenc.co.kr:1630/api/v1/interface/checkVendor";
            String apiUrl = "http://erp.htenc.co.kr:16322/api/v1/interface/checkVendor";

            int vendorNoInt = Integer.parseInt(vendorNo);

            // JSON 문자열을 ''로 감싸고 내부는 "" 유지
            String jsonParam = String.format("{\"companyId\": 1, \"vendorNo\": %d}", vendorNoInt);
            String curlCmd = String.format(
                    "curl -s -k -X POST %s -H \"Content-Type: application/json\" -d '%s'",
                    apiUrl,
                    jsonParam
            );
            System.out.println("curl command = " + curlCmd);

            ProcessBuilder pb = new ProcessBuilder("sh", "-c", curlCmd);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line);
            }

            int exitCode = process.waitFor();
            if (exitCode == 0) {
                System.out.println("curl response body = " + output);
                ObjectMapper mapper = new ObjectMapper();
                Map<String, Object> map = mapper.readValue(output.toString(), new TypeReference<>() {});

                if (map.containsKey("result") && map.get("result") != null) {
                    result = (int) map.get("result");
                } else {
                    System.err.println("응답에 result 없음: " + output);
                }
            } else {
                System.err.println("curl 실패: exitCode = " + exitCode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("result = " + result);
        return result;
    }


}
