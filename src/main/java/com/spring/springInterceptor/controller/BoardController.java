package com.spring.springInterceptor.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/board")
public class BoardController {

	@GetMapping("/boardContent")
	public String boardContentGet() {
		log.info("==> boardContentGet");
		return "board/boardContent";
	}
	
	@GetMapping("/boardList")
	public String boardListGet() {
		log.info("==> boardListGet");
		return "board/boardList";
	}
	
	@GetMapping("/boardDelete")
	public String boardDeleteGet() {
		log.info("==> boardDeleteGet");
		return "board/boardDelete";
	}
	
	@GetMapping("/boardInput")
	public String boardInputGet() {
		log.info("==> boardInputGet");
		return "board/boardInput";
	}
	
	@GetMapping("/boardSearch")
	public String boardSearchGet() {
		log.info("==> boardSearchGet");
		return "board/boardSearch";
	}
	
	@GetMapping("/boardUpdate")
	public String boardUpdateGet() {
		log.info("==> boardUpdateGet");
		return "board/boardUpdate";
	}
}
