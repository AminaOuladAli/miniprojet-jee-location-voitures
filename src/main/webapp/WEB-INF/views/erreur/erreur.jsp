<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="code" value="${pageContext.errorData.statusCode}"/>
<c:choose>
  <c:when test="${code == 403}">
    <c:set var="icone" value="bi-shield-lock text-danger"/>
    <c:set var="message" value="Vous n'avez pas le droit d'accéder à cette page."/>
  </c:when>
  <c:when test="${code == 404}">
    <c:set var="icone" value="bi-compass text-warning"/>
    <c:set var="message" value="La page demandée est introuvable."/>
  </c:when>
  <c:otherwise>
    <c:set var="code" value="500"/>
    <c:set var="icone" value="bi-exclamation-octagon text-danger"/>
    <c:set var="message" value="Une erreur est survenue. Veuillez réessayer plus tard."/>
  </c:otherwise>
</c:choose>
<!DOCTYPE html>
<html lang="fr">
<head>
  <jsp:include page="/WEB-INF/views/fragments/tete.jsp">
    <jsp:param name="titre" value="Erreur ${code}"/>
  </jsp:include>
</head>
<body class="page-erreur">
  <div class="carte p-5 text-center">
    <i class="bi ${icone} display-3"></i>
    <h1 class="display-4 fw-bold mt-2"><c:out value="${code}"/></h1>
    <p class="lead"><c:out value="${message}"/></p>
    <a class="btn btn-accent" href="${pageContext.request.contextPath}/app/dashboard">
      <i class="bi bi-house"></i> Retour à l'accueil
    </a>
  </div>
</body>
</html>