<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <jsp:include page="/WEB-INF/views/fragments/tete.jsp">
    <jsp:param name="titre" value="Connexion"/>
  </jsp:include>
</head>
<body class="page-connexion">
  <div class="carte connexion-carte p-4 p-md-5">
    <div class="text-center mb-4">
      <i class="bi bi-car-front-fill connexion-logo"></i>
      <h1 class="h3 fw-bold mt-2">LocAuto</h1>
      <p class="text-muted mb-0">Connectez-vous pour accéder à l'application</p>
    </div>

    <c:if test="${not empty messageSucces}">
      <div class="alert alert-success"><c:out value="${messageSucces}"/></div>
    </c:if>
    <c:if test="${not empty messageErreur}">
      <div class="alert alert-danger"><c:out value="${messageErreur}"/></div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/app/login">
      <div class="mb-3">
        <label for="nomUtilisateur" class="form-label">Nom d'utilisateur</label>
        <div class="input-group">
          <span class="input-group-text"><i class="bi bi-person"></i></span>
          <input type="text" class="form-control" id="nomUtilisateur" name="nomUtilisateur"
                 value="<c:out value='${nomUtilisateur}'/>" autofocus required>
        </div>
      </div>
      <div class="mb-4">
        <label for="motDePasse" class="form-label">Mot de passe</label>
        <div class="input-group">
          <span class="input-group-text"><i class="bi bi-lock"></i></span>
          <input type="password" class="form-control" id="motDePasse" name="motDePasse" required>
        </div>
      </div>
      <button type="submit" class="btn btn-accent w-100 py-2">Se connecter</button>
    </form>
  </div>
</body>
</html>