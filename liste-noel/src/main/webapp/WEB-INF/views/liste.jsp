<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ma Liste de Noël</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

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

    <header class="topbar">
        <h1>🎄 Ma Liste de Noël</h1>
        <a href="${pageContext.request.contextPath}/logout" class="btn-secondary">Déconnexion</a>
    </header>

    <main class="container">
        <div class="filters">
            <button type="button" class="filter-btn active" data-filter="all">Tous</button>
            <button type="button" class="filter-btn" data-filter="disponible">Disponibles</button>
            <button type="button" class="filter-btn" data-filter="reserve">Déjà pris</button>
        </div>

        <div class="gift-grid">
            <c:forEach var="cadeau" items="${cadeaux}">
                <div class="card gift-card ${cadeau.reserve ? 'is-reserved' : ''}"
                     data-status="${cadeau.reserve ? 'reserve' : 'disponible'}">
                    <div class="gift-header">
                        <h2>${cadeau.nom}</h2>
                        <span class="price">${cadeau.prix} €</span>
                    </div>

                    <p class="description">${cadeau.description}</p>

                    <div class="gift-actions">
                        <a href="${cadeau.lien}" target="_blank" rel="noopener" class="link-btn">Voir le produit</a>

                        <form action="${pageContext.request.contextPath}/liste" method="post" class="reserve-form">
                            <input type="hidden" name="cadeauId" value="${cadeau.id}">
                            <c:choose>
                                <c:when test="${cadeau.reserve}">
                                    <button type="submit" class="btn-reserved" data-action="annuler">Réservé (annuler)</button>
                                </c:when>
                                <c:otherwise>
                                    <button type="submit" class="btn-primary" data-action="reserver">Je le prends</button>
                                </c:otherwise>
                            </c:choose>
                        </form>
                    </div>
                </div>
            </c:forEach>
        </div>
    </main>

    <script src="${pageContext.request.contextPath}/js/app.js"></script>
</body>
</html>