<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><c:out value="${param.titre}"/> · Location de voitures</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
  <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>
<div class="app">
  <jsp:include page="/WEB-INF/views/fragments/menu.jsp">
    <jsp:param name="actif" value="${param.actif}"/>
  </jsp:include>
  <div class="app-contenu">
    <header class="app-entete">
      <h1 class="h4 mb-0"><c:out value="${param.titre}"/></h1>
      <div class="app-utilisateur">
        <i class="bi bi-person-circle"></i>
        <c:out value="${sessionScope.utilisateur.nomUtilisateur}" default="Invité"/>
      </div>
    </header>
    <main class="app-page">
      <c:if test="${not empty messageSucces}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
          <i class="bi bi-check-circle-fill me-2"></i><c:out value="${messageSucces}"/>
          <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
        </div>
      </c:if>
      <c:if test="${not empty messageErreur}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
          <i class="bi bi-exclamation-triangle-fill me-2"></i><c:out value="${messageErreur}"/>
          <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Fermer"></button>
        </div>
      </c:if>