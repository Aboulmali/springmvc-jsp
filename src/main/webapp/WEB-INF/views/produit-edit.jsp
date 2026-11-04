<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<%@ include file="fragments/head.jspf" %>
<body>
<%@ include file="fragments/navbar.jspf" %>

<main class="page-shell py-5">
    <div class="container">
        <div class="page-heading d-flex align-items-center gap-3 mb-4">
            <span class="category-icon"><i class="fa-solid fa-pen"></i></span>
            <div>
                <div class="eyebrow mb-2">Catalogue</div>
                <h1 class="section-title mb-1">Modifier le produit</h1>
                <p class="text-muted mb-0">Mettez à jour les informations du produit.</p>
            </div>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fa-solid fa-triangle-exclamation me-2"></i>${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
            </div>
        </c:if>

        <div class="row justify-content-center">
            <div class="col-lg-7">
                <div class="page-card p-4 p-md-5">
                    <form method="post" action="<c:url value='/produits/${produit.id}'/>">
                        <label for="nom" class="form-label fw-semibold">Nom du produit</label>
                        <input type="text" id="nom" name="nom" class="form-control mb-3"
                               value="${produit.nom}" maxlength="150" required>

                        <label for="prix" class="form-label fw-semibold">Prix</label>
                        <div class="input-group mb-3">
                            <input type="number" id="prix" name="prix" class="form-control"
                                   value="${produit.prix}" min="0" step="0.01" required>
                            <span class="input-group-text">€</span>
                        </div>

                        <label for="categorieId" class="form-label fw-semibold">Catégorie</label>
                        <select id="categorieId" name="categorieId" class="form-select mb-4" required>
                            <option value="">Choisir une catégorie</option>
                            <c:forEach items="${categories}" var="categorie">
                                <option value="${categorie.id}"
                                        ${categorie.id == produit.categorieId ? 'selected' : ''}>
                                    ${categorie.nom}
                                </option>
                            </c:forEach>
                        </select>

                        <div class="d-flex gap-2">
                            <a href="<c:url value='/produits'/>" class="btn btn-light flex-fill">
                                Annuler
                            </a>
                            <button type="submit" class="btn btn-primary flex-fill">
                                <i class="fa-solid fa-check me-2"></i>Enregistrer
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
