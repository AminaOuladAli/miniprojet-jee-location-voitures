<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <jsp:include page="/WEB-INF/views/fragments/tete.jsp">
    <jsp:param name="titre" value="${param.titre}"/>
  </jsp:include>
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
        <span><c:out value="${sessionScope.utilisateur.nomUtilisateur}"/></span>
        <span class="badge text-bg-secondary"><c:out value="${sessionScope.utilisateur.role}"/></span>
        <form method="post" action="${pageContext.request.contextPath}/app/logout" class="m-0">
          <button type="submit" class="btn btn-sm btn-outline-secondary">
            <i class="bi bi-box-arrow-right"></i> Déconnexion
          </button>
        </form>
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