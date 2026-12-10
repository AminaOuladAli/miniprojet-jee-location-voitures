<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Page introuvable · Location de voitures</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
  <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body class="page-erreur">
  <div class="carte p-5 text-center">
    <i class="bi bi-compass display-3 text-warning"></i>
    <h1 class="display-4 fw-bold mt-2">404</h1>
    <p class="lead">La page demandée est introuvable.</p>
    <a class="btn btn-accent" href="${pageContext.request.contextPath}/app/dashboard">
      <i class="bi bi-house"></i> Retour à l'accueil
    </a>
  </div>
</body>
</html>