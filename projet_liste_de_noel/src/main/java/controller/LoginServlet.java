package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet(name = "loginServlet", value = "/login")
public class LoginServlet extends HttpServlet {

    // Stockage en mémoire des comptes : clé = login, valeur = mot de passe
    private Map<String, String> users;

    @Override
    public void init() {
        this.users = new HashMap<>();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String savedLogin = "";
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("userLogin".equals(cookie.getName())) {
                    savedLogin = cookie.getValue();
                }
            }
        }

        if (request.getParameter("error") != null) {
            request.setAttribute("error", "Ce login existe déjà mais le mot de passe est incorrect.");
        }

        request.setAttribute("savedLogin", savedLogin);
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        boolean isAuthenticated = false;
        boolean isNewAccount = false;

        if (!this.users.containsKey(login)) {
            // 1er cas : le login n'existe pas encore -> création et sauvegarde automatique
            this.users.put(login, password);
            isAuthenticated = true;
            isNewAccount = true;
        } else {
            // 2e cas : le login existe déjà -> vérification du mot de passe sauvegardé
            String savedPassword = this.users.get(login);
            if (savedPassword.equals(password)) {
                isAuthenticated = true;
            }
        }

        if (isAuthenticated) {
            // Sauvegarde du login dans un cookie pour les prochaines reconnexions
            Cookie loginCookie = new Cookie("userLogin", login);
            loginCookie.setMaxAge(60 * 60 * 24 * 7); // Valide 7 jours
            response.addCookie(loginCookie);

            // Création de la session utilisateur
            HttpSession session = request.getSession();
            session.setAttribute("login", login);
            session.setAttribute("isNewAccount", isNewAccount);

            response.sendRedirect(request.getContextPath() + "/welcome");
        } else {
            // Le login existait déjà mais le mot de passe ne correspond pas
            response.sendRedirect(request.getContextPath() + "/login?error=1");
        }
    }
}