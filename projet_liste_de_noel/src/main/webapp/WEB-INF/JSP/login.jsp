<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
</head>
<body>
    <h1>Connexion / Création rapide de compte</h1>

    <%
        String savedLogin = (String) request.getAttribute("savedLogin");
        if (savedLogin == null) {
            savedLogin = "";
        }

        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color: red;"><%= error %></p>
    <%
        }
    %>

    <form action="<%= request.getContextPath() %>/login" method="post">
        <div>
            <label for="login">Login :</label>
            <input type="text" id="login" name="login" value="<%= savedLogin %>" required>
        </div>
        <br>
        <div>
            <label for="password">Mot de passe :</label>
            <input type="password" id="password" name="password" required>
        </div>
        <br>
        <button type="submit">Se connecter</button>
    </form>
</body>
</html>