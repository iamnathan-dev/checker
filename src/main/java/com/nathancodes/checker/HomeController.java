package com.nathancodes.checker;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String index() {
        String viewName = getViewName("index.html");
        return viewName;
    }

    @RequestMapping("/about")
    public String about() {
        String viewName = getViewName("about.html");
        return viewName;
    }

    private String getViewName(String veiwNameArg) {
        return veiwNameArg;
    }
}
