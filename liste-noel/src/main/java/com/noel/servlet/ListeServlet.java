package com.noel.servlet;

import com.noel.model.Cadeau;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/liste")
public class ListeServlet extends HttpServlet {

    private static final List<Cadeau> CADEAUX = new ArrayList<>();

    static {
        CADEAUX.add(new Cadeau(1, "Clavier mécanique", "Switchs tactiles silencieux, format 75%", "https://exemple.com", 89.99));
        CADEAUX.add(new Cadeau(2, "Livre : Clean Code", "Édition anglaise ou française", "https://exemple.com", 35.00));
        CADEAUX.add(new Cadeau(3, "Lampe de bureau LED", "Température réglable pour le setup", "https://exemple.com", 42.50));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("cadeaux", CADEAUX);
        request.getRequestDispatcher("/WEB-INF/views/liste.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("cadeauId");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            basculerReservation(id);
        }

        // Pattern Post-Redirect-Get pour éviter de renvoyer le formulaire en actualisant
        response.sendRedirect(request.getContextPath() + "/liste");
    }

    private synchronized void basculerReservation(int id) {
        for (int i = 0; i < CADEAUX.size(); i++) {
            Cadeau cadeau = CADEAUX.get(i);
            if (cadeau.getId() == id) {
                cadeau.setReserve(!cadeau.isReserve());
                break;
            }
        }
    }
}