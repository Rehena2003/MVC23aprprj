package com.nms;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/home")
public class MyController {
	
	@GetMapping("mes")
	public String printMsg(ModelMap model) {
		
		model.addAttribute("message", "Message from MVC");
		
		return "mes";
	}
	
	@GetMapping("/hello")
	public String newMsg(ModelMap model) {
		
		model.addAttribute("message","Hello from another view");
		
		return "hello";
	}

}
