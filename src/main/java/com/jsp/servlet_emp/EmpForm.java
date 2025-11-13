package com.jsp.servlet_emp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class EmpForm  extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String fname=req.getParameter("fname");
		String lname=req.getParameter("lname");
		String location=req.getParameter("loction");
		String mobileNo=req.getParameter("mobile");
		String age=req.getParameter("age");
		String gender=req.getParameter("gender");
		String position=req.getParameter("position");
		String Yop=req.getParameter("yop");
		
		PrintWriter pw = res.getWriter();
		pw.write("<head>");
		pw.write("<body>");
		
		pw.write("<h1>"+fname+"</h1>");
		pw.write("<h1>"+lname+"</h1>");
		pw.write("<h1>"+location+"</h1>");
		pw.write("<h1>"+mobileNo+"</h1>");
		pw.write("<h1>"+age+"</h1>");
		pw.write("<h1>"+gender+"</h1>");
		pw.write("<h1>"+position+"</h1>");
		pw.write("<h1>"+Yop+"</h1>");
		
		pw.write("</body>");
		pw.write("</head>");
		
		
		
		System.out.println(fname);
		System.out.println(lname);
		System.out.println(location);
		System.out.println(mobileNo);
		System.out.println(age);
		System.out.println(gender);
		System.out.println(position);
		System.out.println(Yop);
		
		
	}

}
