package com.spring.springInterceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/pds")
public class PdsController {

	@GetMapping("/pdsList")
	public String pdsListGet() {
		log.info("==> pdsListGet");
		return "pds/pdsList";
	}
	
	@GetMapping("/pdsDelete")
	public String pdsDeleteGet() {
		log.info("==> pdsDeleteGet");
		return "pds/pdsDelete";
	}
	
	@GetMapping("/pdsInput")
	public String pdsInputGet() {
		log.info("==> pdsInputGet");
		return "pds/pdsInput";
	}
	
	@GetMapping("/pdsUpdate")
	public String pdsUpdateGet() {
		log.info("==> pdsUpdateGet");
		return "pds/pdsUpdate";
	}
}
