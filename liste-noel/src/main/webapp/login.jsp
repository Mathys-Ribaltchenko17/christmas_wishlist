<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion - Liste de Noël</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="centered-page">

    <!-- Boules de neige décoratives (n'empêchent pas de cliquer) -->
    <div class="neige" aria-hidden="true">
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
        <span class="boule"></span>
    </div>

    <div class="card login-card">
        <h1>🎄 Liste de Noël</h1>
        <p>Entre le mot de passe partagé pour accéder aux idées cadeaux.</p>

        <c:if test="${not empty erreur}">
            <div class="alert-error">${erreur}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <input type="password" name="motDePasse" placeholder="Mot de passe" required autofocus>
            <button type="submit" class="btn-primary">Accéder à la liste</button>
        </form>
    </div>
</body>
</html>