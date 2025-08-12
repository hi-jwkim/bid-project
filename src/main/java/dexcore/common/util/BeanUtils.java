package dexcore.common.util;

import dexcore.common.config.acp.ApplicationContextProvider;
import org.springframework.context.ApplicationContext;

/**
 * Bean 유틸
 */
public class BeanUtils {

    /**
     * Bean에 등록되어있지 않은 클래스 내에서 IoC 컨테이너 내부의 객체를 참조 해야할 때 사용
     *
     * @param beanName
     * @return
     */
    public static Object getBean(String beanName) {
        ApplicationContext applicationContext = ApplicationContextProvider.getApplicationContext();
        return applicationContext.getBean(beanName);
    }

}