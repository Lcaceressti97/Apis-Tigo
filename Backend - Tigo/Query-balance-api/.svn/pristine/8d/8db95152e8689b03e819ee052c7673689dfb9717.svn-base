/**
 * 
 */
package hn.com.tigo.balance.api.util;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ApiOriginFilter implements Filter {

	
	public void init(FilterConfig filterConfig) throws ServletException {
		//
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletResponse res = (HttpServletResponse) response;
		HttpServletRequest req = (HttpServletRequest) request;
	    res.addHeader("Access-Control-Allow-Origin", "*");
	    res.addHeader("Access-Control-Allow-Methods", "GET, POST, DELETE, PUT, OPTIONS");
	    res.addHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
	    if("OPTIONS".equalsIgnoreCase(req.getMethod())) {
	    	res.setStatus(HttpServletResponse.SC_OK);
	    }else {
	    	chain.doFilter(request, response);
	    }
	}

	public void destroy() {
		//
	}
}
