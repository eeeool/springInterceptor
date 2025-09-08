package com.spring.springInterceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@GetMapping("/adminMenu")
	public String adminMenuGet() {
		log.info("==> adminMenuGet");
		return "admin/adminMenu";
	}
	
	@GetMapping("/noticeWrite")
	public String noticeWriteGet() {
		log.info("==> noticeWriteGet");
		return "admin/noticeWrite";
	}
	
	@GetMapping("/statistics")
	public String statisticsGet() {
		log.info("==> statisticsGet");
		return "admin/statistics";
	}
}
