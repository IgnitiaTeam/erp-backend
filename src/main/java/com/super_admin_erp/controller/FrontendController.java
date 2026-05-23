package com.super_admin_erp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class FrontendController {

	  @RequestMapping(value = {
		        "/", 
		        "/{path:^(?!api|assets|static|webjars|.*\\..*).*$}",
		        "/{path:^(?!api|assets|static|webjars|.*\\..*).*$}/**"
		    })
		    public String redirectToIndex() {
		        return "forward:/index.html";
		    }
}