<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<%@ include file="fragments/head.jspf" %>
<body>
<%@ include file="fragments/navbar.jspf" %>

<main>
    <section class="hero">
        <div class="container">
            <div class="row align-items-center g-5">
                <div class="col-lg-7">
                    <div class="eyebrow mb-3">La gestion simplifiée</div>
                    <h1 class="mb-4">Gardez le contrôle de votre <span>inventaire.</span></h1>
                    <p class="hero-copy mb-4">
                        Gérez vos produits et vos catégories depuis un espace clair,
                        rapide et pensé pour vous faire gagner du temps au quotidien.
                    </p>
                    <div class="d-flex flex-wrap gap-3">
                        <a class="btn btn-primary btn-lg px-4" href="#demarrer">Découvrir la plateforme <i class="fa-solid fa-arrow-right ms-2"></i></a>
                        <a class="btn btn-outline-dark btn-lg px-4" href="#fonctionnalites">En savoir plus</a>
                    </div>
                </div>
                <div class="col-lg-5">
                    <div class="dashboard-card p-3">
                        <div class="card-header d-flex justify-content-between align-items-center">
                            <div>
                                <small class="text-muted">Vue d'ensemble</small>
                                <h5 class="mb-0 mt-1">Votre inventaire</h5>
                            </div>
                            <span class="badge rounded-pill text-bg-success"><i class="fa-solid fa-circle-check me-1"></i> À jour</span>
                        </div>
                        <div class="row g-3 p-2 mt-2">
                            <div class="col-6"><div class="metric metric-purple"><small>Produits</small><h3 class="mb-0 mt-2">248</h3></div></div>
                            <div class="col-6"><div class="metric metric-blue"><small>Catégories</small><h3 class="mb-0 mt-2">18</h3></div></div>
                            <div class="col-12"><div class="metric metric-green d-flex align-items-center justify-content-between"><div><small>Disponibilité</small><h3 class="mb-0 mt-2">94,8 %</h3></div><i class="fa-solid fa-chart-line fa-2x"></i></div></div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <section class="py-5" id="fonctionnalites">
        <div class="container py-5">
            <div class="text-center mb-5">
                <div class="eyebrow mb-2">Tout au même endroit</div>
                <h2 class="section-title mb-3">Une gestion qui vous ressemble</h2>
                <p class="text-muted mx-auto" style="max-width: 550px;">Les outils essentiels pour organiser votre activité sans complexité inutile.</p>
            </div>
            <div class="row g-4">
                <div class="col-md-4"><div class="feature-card"><div class="feature-icon"><i class="fa-solid fa-boxes-stacked"></i></div><h5>Produits organisés</h5><p class="mb-0">Retrouvez rapidement chaque produit et gardez vos informations à jour.</p></div></div>
                <div class="col-md-4"><div class="feature-card"><div class="feature-icon"><i class="fa-solid fa-tags"></i></div><h5>Catégories claires</h5><p class="mb-0">Structurez votre catalogue avec une organisation simple et intuitive.</p></div></div>
                <div class="col-md-4"><div class="feature-card"><div class="feature-icon"><i class="fa-solid fa-gauge-high"></i></div><h5>Vue instantanée</h5><p class="mb-0">Visualisez les données importantes et prenez de meilleures décisions.</p></div></div>
            </div>
        </div>
    </section>

    <section class="container pb-5" id="demarrer">
        <div class="cta p-4 p-md-5 d-md-flex align-items-center justify-content-between gap-4">
            <div><h2 class="fw-bold mb-2">Prêt à mieux gérer votre stock ?</h2><p class="mb-0 opacity-75">Commencez dès maintenant avec GestionStock.</p></div>
            <a class="btn btn-light btn-lg mt-4 mt-md-0 px-4" href="#fonctionnalites">Commencer <i class="fa-solid fa-arrow-right ms-2"></i></a>
        </div>
    </section>
</main>

<%@ include file="fragments/footer.jspf" %>
</body>
</html>