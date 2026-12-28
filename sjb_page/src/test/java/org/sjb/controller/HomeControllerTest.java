package org.sjb.controller;

import java.util.Locale;
import org.junit.Test;
import org.springframework.mock.web.MockServletContext;
import org.springframework.web.context.support.XmlWebApplicationContext;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.core.io.FileSystemResourceLoader;
import static org.junit.Assert.*;

public class HomeControllerTest {
    @Test
    public void homeKeepsOriginalViewAndModel() {
        ExtendedModelMap model = new ExtendedModelMap();
        assertEquals("home", new HomeController().home(Locale.KOREA, model));
        assertNotNull(model.get("serverTime"));
    }

    @Test
    public void legacyMvcXmlLoadsOnUpdatedSpring() {
        try (XmlWebApplicationContext context = new XmlWebApplicationContext()) {
            context.setServletContext(new MockServletContext("src/main/webapp", new FileSystemResourceLoader()));
            context.setConfigLocations("/WEB-INF/spring/root-context.xml", "/WEB-INF/spring/appServlet/servlet-context.xml");
            context.refresh();
            assertNotNull(context.getBean(HomeController.class));
            assertNotNull(context.getBean(RequestMappingHandlerMapping.class));
        }
    }
}
