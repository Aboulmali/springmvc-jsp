<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<%@ include file="fragments/head.jspf" %>
<body>
<%@ include file="fragments/navbar.jspf" %>

<main class="page-shell py-5">
    <div class="container">
        <div class="page-heading d-flex flex-column flex-md-row justify-content-between align-items-md-center gap-4 mb-4">
            <div class="d-flex align-items-center">
                <span class="category-icon me-3"><i class="fa-solid fa-boxes-stacked"></i></span>
                <div>
                    <div class="eyebrow mb-2">Catalogue</div>
                    <h1 class="section-title mb-1">Produits</h1>
                    <p class="text-muted mb-0">Gérez vos produits et leur classement.</p>
                </div>
            </div>
            <a href="<c:url value='/welcome'/>" class="btn btn-outline-dark">
                <i class="fa-solid fa-arrow-left me-2"></i>Retour à l'accueil
            </a>
        </div>

        <c:if test="${not empty success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fa-solid fa-circle-check me-2"></i>${success}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
            </div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fa-solid fa-triangle-exclamation me-2"></i>${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
            </div>
        </c:if>

        <div class="row g-4 align-items-start">
            <div class="col-lg-4">
                <div class="page-card p-4">
                    <div class="d-flex align-items-center mb-4">
                        <span class="category-icon"><i class="fa-solid fa-plus"></i></span>
                        <div>
                            <h5 class="mb-1">Nouveau produit</h5>
                            <small class="text-muted">Ajoutez un produit au catalogue</small>
                        </div>
                    </div>
                    <form method="post" action="<c:url value='/produits'/>">
                        <label for="nom" class="form-label fw-semibold">Nom du produit</label>
                        <input type="text" id="nom" name="nom" class="form-control mb-3"
                               placeholder="Ex. Ordinateur portable" maxlength="150" required>

                        <label for="prix" class="form-label fw-semibold">Prix</label>
                        <div class="input-group mb-3">
                            <input type="number" id="prix" name="prix" class="form-control"
                                   placeholder="0,00" min="0" step="0.01" required>
                            <span class="input-group-text">€</span>
                        </div>

                        <label for="categorieId" class="form-label fw-semibold">Catégorie</label>
                        <select id="categorieId" name="categorieId" class="form-select mb-4" required>
                            <option value="">Choisir une catégorie</option>
                            <c:forEach items="${categories}" var="categorie">
                                <option value="${categorie.id}">${categorie.nom}</option>
                            </c:forEach>
                        </select>
                        <button type="submit" class="btn btn-primary w-100">
                            <i class="fa-solid fa-plus me-2"></i>Ajouter le produit
                        </button>
                    </form>
                </div>
            </div>

            <div class="col-lg-8">
                <div class="page-card overflow-hidden">
                    <div class="page-card-header d-flex justify-content-between align-items-center">
                        <div>
                            <h5 class="mb-1">Tous les produits</h5>
                            <small class="text-muted">Gérez les produits de votre catalogue</small>
                        </div>
                        <span class="badge rounded-pill text-bg-light px-3 py-2">${produits.size()} produit(s)</span>
                    </div>
                    <c:choose>
                        <c:when test="${empty produits}">
                            <div class="text-center text-muted py-5">
                                <i class="fa-solid fa-box-open fa-2x mb-3"></i>
                                <p class="mb-0">Aucun produit n'a encore été créé.</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div>
                                <c:forEach items="${produits}" var="produit" varStatus="status">
                                    <div class="category-row d-flex align-items-center justify-content-between">
                                        <div class="d-flex align-items-center">
                                            <span class="category-icon"><i class="fa-solid fa-box"></i></span>
                                            <div>
                                                <div class="fw-semibold">${produit.nom}</div>
                                                <small class="text-muted">Produit #${status.count} · Catégorie #${produit.categorieId}</small>
                                            </div>
                                        </div>
                                        <div class="d-flex align-items-center gap-3">
                                            <span class="fw-bold text-primary">${produit.prix} €</span>
                                            <a href="<c:url value='/produits/${produit.id}/edit'/>"
                                               class="btn btn-sm btn-light text-primary"
                                               aria-label="Modifier ${produit.nom}">
                                                <i class="fa-solid fa-pen"></i>
                                            </a>
                                            <form method="post"
                                                  action="<c:url value='/produits/${produit.id}/delete'/>"
                                                  onsubmit="return confirm('Supprimer ce produit ?');">
                                                <button type="submit" class="btn btn-sm btn-light text-danger"
                                                        aria-label="Supprimer ${produit.nom}">
                                                    <i class="fa-solid fa-trash"></i>
                                                </button>
                                            </form>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
