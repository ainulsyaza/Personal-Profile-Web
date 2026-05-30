/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.profile.control;

import java.io.IOException;
import java.util.regex.Pattern;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
/**
 *
 * @author HP
 */
@WebServlet(name = "ProfileController", urlPatterns = {"/ProfileController"})
public class ProfileController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
   protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String fullname = request.getParameter("fullname");
        String studentid = request.getParameter("studentid");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String bio = request.getParameter("bio");

        if(fullname.isEmpty() || studentid.isEmpty()
                || program.isEmpty() || email.isEmpty()
                || hobbies.isEmpty() || bio.isEmpty()) {

            request.setAttribute("error",
                    "Please fill in all fields!");

            RequestDispatcher rd =
                    request.getRequestDispatcher("index.jsp");

            rd.forward(request, response);
            return;
        }

        String emailPattern =
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if(!Pattern.matches(emailPattern, email)) {

            request.setAttribute("error",
                    "Invalid email format!");

            RequestDispatcher rd =
                    request.getRequestDispatcher("index.jsp");

            rd.forward(request, response);
            return;
        }

        request.setAttribute("fullname", fullname);
        request.setAttribute("studentid", studentid);
        request.setAttribute("program", program);
        request.setAttribute("email", email);
        request.setAttribute("hobbies", hobbies);
        request.setAttribute("bio", bio);

        RequestDispatcher rd =
                request.getRequestDispatcher("display.jsp");

        rd.forward(request, response);
    }
}