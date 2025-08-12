package dexcore.texteditor.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TextEditorController {

    /**
     * (요청) 텍스트에디터 값 추출 컨트롤러
     *
     * @param _model
     * @return
     */
    @GetMapping("/api/get/text/editor.do")
    public String textEditor(ModelMap _model) {

        return "api.get.text.editor";
    }

}
