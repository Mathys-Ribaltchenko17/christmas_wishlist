<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Accueil</title>
</head>
<body>
    <%
        String login = (String) session.getAttribute("login");
        Boolean isNewAccount = (Boolean) session.getAttribute("isNewAccount");
    %>

    <h1>Bienvenue, <%= login %> !</h1>

    <%
        if (isNewAccount != null && isNewAccount) {
    %>
        <p>Votre login <strong><%= login %></strong> a bien été créé et sauvegardé pour vos prochaines connexions.</p>
    <%
        } else {
    %>
        <p>Ravi de vous revoir ! Votre compte a bien été reconnu.</p>
    <%
        }
    %>

    <p>
        <a href="<%= request.getContextPath() %>/products">Accéder au catalogue des produits</a>
    </p>
    <p>
        <a href="<%= request.getContextPath() %>/logout">Se déconnecter</a>
    </p>
</body>
</html>