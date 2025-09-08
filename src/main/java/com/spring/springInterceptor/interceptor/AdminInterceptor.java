package com.spring.springInterceptor.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

public class AdminInterceptor extends HandlerInterceptorAdapter {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

		System.out.println("preHandle : Admin 컨트롤러 수행 전...");
		
		HttpSession session = request.getSession();
		int level = session.getAttribute("sLevel") == null ? 99 : (int) session.getAttribute("sLevel");
		
		if (level != 0) {
			if (level == 99) {
//				RequestDispatcher dispatcher = request.getRequestDispatcher("");
//				dispatcher.forward(request, response);
					request.getRequestDispatcher("/message/loginError").forward(request, response);
			}
			else {
				request.getRequestDispatcher("/message/adminNo").forward(request, response);
			}
			return false;
		}
		return true;
	}

	@Override
	public void postHandle( HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
		
		System.out.println("postHandle : Admin 컨트롤러 수행 후...");
	}
}
