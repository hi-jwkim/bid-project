package dexcore.cmmn.web;

import com.google.gson.Gson;
import dexcore.cmmn.service.FileService;
import dexcore.cmmn.vo.FileVO;
import dexcore.common.security.SecurityUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

@Controller
@Slf4j
public class FileViewController {

    @Autowired FileService fileService;

    /**
     * 매뉴얼 view
     */
    @GetMapping("/bid/pdf/view.do")
    public String showBidManualAJAX(@AuthenticationPrincipal SecurityUser _securityUser, ModelMap _model) throws UnsupportedEncodingException {
        var level1 = new ArrayList<>(Arrays.asList("GUEST", "COMPANY", "MANAGER", "ADMIN", "SUPERADMIN", "ROOT", "USER"));
        var level2 = new ArrayList<>(Arrays.asList("MANAGER", "ADMIN", "SUPERADMIN", "ROOT", "USER"));
        var userRole = Optional.ofNullable(_securityUser.getUserInfoVO().getArrUserRole()[0]).get();

        List<HashMap<String,String>> linkList = new LinkedList<>();
        if(Optional.ofNullable(userRole).isPresent()) {
            if(level2.contains(userRole)) {
                linkList.add(new HashMap<>(){{
                    put("key", "creator");
                    put("name", "담당자 매뉴얼");
                    put("url", "/pdf/manual/" + URLEncoder.encode("HTE-RND-M-013 전자입찰시스템 매뉴얼 (담당자용).pdf", "UTF-8").replaceAll("\\+", "%20"));
                }});
            }
            if(level1.contains(userRole)) {
                linkList.add(new HashMap<>(){{
                    put("key", "company");
                    put("name", "협력업체 매뉴얼");
                    put("url", "/pdf/manual/" + URLEncoder.encode("HTE-RND-M-012 전자입찰시스템 매뉴얼 (협력업체용).pdf", "UTF-8").replaceAll("\\+", "%20"));
                }});
            }

            _model.addAttribute("linkList", linkList);
        }

        return "common.pdf.viewer";
    }

    /**
     * 협력업체 등록 가이드 view
     */
    @GetMapping("/sign/register/help.do")
    public String showSignRegisterHelpAJAX(ModelMap _model) throws UnsupportedEncodingException {

        List<HashMap<String,String>> linkList = new LinkedList<>();
        linkList.add(new HashMap<>(){{
            put("key", "register");
            put("name", "협력업체 <br />등록 가이드");
            put("url", "/pdf/manual/public/" + URLEncoder.encode("HTE-RND-G-006 전자입찰시스템 협력업체 등록 가이드.pdf", "UTF-8").replaceAll("\\+", "%20"));
        }});

        _model.addAttribute("linkList", linkList);

        return "common.pdf.viewer";
    }

    @RestController
    public class FileViewRestContoller {
        /**
         * api pdf 파일 view
         *
         * @param   linkId  : file link id
         * @param   fileSn  : file sn
         * @return  byte stream
         * @throws  IOException
         */
        @GetMapping(
                value = "/cmmn/file/api/{linkId}/{fileSn}/view.do",
                produces = MediaType.APPLICATION_PDF_VALUE
        )
        public @ResponseBody byte[] fileApiViewAJAX(@PathVariable String linkId, @PathVariable String fileSn) throws IOException {
            FileVO file = fileService.fileSel(FileVO.builder().linkId(linkId).fileSn(fileSn).build());
            if(Optional.ofNullable(file).isPresent()) {
                String path = file.getFileRootPath() + file.getFileRealPath() + file.getPfile();
                return Files.readAllBytes(Paths.get(path));
            }
            return null;
        }
    }

}
