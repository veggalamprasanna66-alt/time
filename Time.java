//package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Demo
 */

public class Time extends HttpServlet {
	private static final long serialVersionUID = 1L;

 

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		
		
	 //   RequestDispatcher rd=request.getRequestDispatcher("web.html");
	//	rd.forward(request, response); 
		String name=request.getParameter("std");
		out.println("Welcome"+name);
		
		LocalTime today=LocalTime.now();
		int hr=today.getHour();
		int min=today.getMinute();
		
		
		
		
		String greeting;
		String bgColor;
		String textColor;
		
		if(hr>=5 && hr<=11) {
			greeting="Good Morning";
			bgColor="#FFD700";
			textColor="white";
		}
		else if(hr>=12 && hr<=19) {
			greeting="Good Afternoon";
			bgColor="#FFA500";
			textColor="white";
		}
		else {
				greeting="Good Night";
				bgColor="#2C3E50";
				textColor="white";
			
		}
	
		
	
	
	out.println("<html>");
    out.println("<body style='background-color:" + bgColor +
                "; color:" + textColor +
                "; text-align:center; padding-top:100px;'>");
    out.println("<h1>" + greeting + "</h1>");
    out.println("<h2>Current Time: " +LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))  + "</h2>");
    out.println("</body>");
    out.println("</html>");
}
	
	
		
		
		


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 * 
	 */
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}