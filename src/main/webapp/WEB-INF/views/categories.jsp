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
            <span class="category-icon me-3"><i class="fa-solid fa-tags"></i></span>
            <div>
                <div class="eyebrow mb-2">Catalogue</div>
                <h1 class="section-title mb-1">Catégories</h1>
                <p class="text-muted mb-0">Structurez votre catalogue simplement.</p>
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
                        <h5 class="mb-1">Nouvelle catégorie</h5>
                        <small class="text-muted">Ajoutez une catégorie au catalogue</small>
                    </div>
                </div>
                <form method="post" action="<c:url value='/categories'/>">
                    <label for="nom" class="form-label fw-semibold">Nom de la catégorie</label>
                    <input type="text" id="nom" name="nom" class="form-control mb-3"
                           placeholder="Ex. Informatique" maxlength="100" required>
                    <button type="submit" class="btn btn-primary w-100">
                        <i class="fa-solid fa-plus me-2"></i>Ajouter la catégorie
                    </button>
                </form>
            </div>
        </div>

        <div class="col-lg-8">
            <div class="page-card overflow-hidden">
                <div class="page-card-header d-flex justify-content-between align-items-center">
                    <div>
                        <h5 class="mb-1">Toutes les catégories</h5>
                        <small class="text-muted">Gérez les catégories de vos produits</small>
                    </div>
                    <span class="badge rounded-pill text-bg-light px-3 py-2">${categories.size()} catégorie(s)</span>
                </div>
                <div>
                    <c:choose>
                        <c:when test="${empty categories}">
                            <div class="text-center text-muted py-5">
                                <i class="fa-solid fa-tags fa-2x mb-3"></i>
                                <p class="mb-0">Aucune catégorie n'a encore été créée.</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div>
                                    <c:forEach items="${categories}" var="categorie" varStatus="status">
                                        <div class="category-row d-flex align-items-center justify-content-between">
                                            <div class="d-flex align-items-center">
                                                <span class="category-icon"><i class="fa-solid fa-tag"></i></span>
                                                <div>
                                                    <div class="fw-semibold">${categorie.nom}</div>
                                                    <small class="text-muted">Catégorie #${status.count}</small>
                                                </div>
                                            </div>
                                            <div class="d-flex gap-2">
                                                <a href="<c:url value='/categories/${categorie.id}/edit'/>"
                                                   class="btn btn-sm btn-light text-primary"
                                                   aria-label="Modifier ${categorie.nom}">
                                                    <i class="fa-solid fa-pen"></i>
                                                </a>
                                                <form method="post"
                                                      action="<c:url value='/categories/${categorie.id}/delete'/>"
                                                      onsubmit="return confirm('Supprimer cette catégorie ?');">
                                                    <button type="submit" class="btn btn-sm btn-light text-danger"
                                                            aria-label="Supprimer ${categorie.nom}">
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
  </div>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>
