package com.noel.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(urlPatterns = {"", "/login"})
public class LoginServlet extends HttpServlet {

    private static final String MOT_DE_PASSE_SECRET = "noel2026";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null && Boolean.TRUE.equals(session.getAttribute("connecte"))) {
            response.sendRedirect(request.getContextPath() + "/liste");
            return;
        }

        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String motDePasseSaisi = request.getParameter("motDePasse");

        if (motDePasseSaisi != null && motDePasseSaisi.equals(MOT_DE_PASSE_SECRET)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("connecte", true);
            response.sendRedirect(request.getContextPath() + "/liste");
        } else {
            request.setAttribute("erreur", "Mot de passe incorrect.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}