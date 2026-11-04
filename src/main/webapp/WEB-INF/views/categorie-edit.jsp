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
                <h1 class="section-title mb-1">Modifier la catégorie</h1>
                <p class="text-muted mb-0">Mettez à jour le nom de la catégorie.</p>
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
                    <form method="post" action="<c:url value='/categories/${categorie.id}'/>">
                        <label for="nom" class="form-label fw-semibold">Nom de la catégorie</label>
                        <input type="text" id="nom" name="nom" class="form-control mb-4"
                               value="${categorie.nom}" maxlength="100" required>
                        <div class="d-flex gap-2">
                            <a href="<c:url value='/categories'/>" class="btn btn-light flex-fill">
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
