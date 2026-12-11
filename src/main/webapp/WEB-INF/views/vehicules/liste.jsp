<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Véhicules"/>
  <jsp:param name="actif" value="vehicules"/>
</jsp:include>

<c:set var="admin" value="${sessionScope.utilisateur.admin}"/>

<c:if test="${admin}">
  <div class="d-flex justify-content-end mb-3">
    <a class="btn btn-accent" href="${pageContext.request.contextPath}/app/vehicules/formulaire">
      <i class="bi bi-plus-lg"></i> Nouveau véhicule
    </a>
  </div>
</c:if>

<form method="get" action="${pageContext.request.contextPath}/app/vehicules" class="carte p-3 mb-3">
  <div class="row g-2 align-items-end">
    <div class="col-md-4">
      <label for="q" class="form-label">Recherche</label>
      <input type="search" id="q" name="q" class="form-control"
             placeholder="Marque, modèle ou immatriculation" value="<c:out value='${critere.texte}'/>">
    </div>
    <div class="col-md-3">
      <label for="categorie" class="form-label">Catégorie</label>
      <select id="categorie" name="categorie" class="form-select">
        <option value="">Toutes</option>
        <c:forEach var="cat" items="${categories}">
          <option value="${cat.id}" ${critere.idCategorie == cat.id ? 'selected' : ''}><c:out value="${cat.libelle}"/></option>
        </c:forEach>
      </select>
    </div>
    <div class="col-md-2">
      <label for="statut" class="form-label">Statut</label>
      <select id="statut" name="statut" class="form-select">
        <option value="">Tous</option>
        <c:forEach var="s" items="${statuts}">
          <option value="${s}" ${critere.statut == s ? 'selected' : ''}><c:out value="${s.libelle}"/></option>
        </c:forEach>
      </select>
    </div>
    <div class="col-md-2">
      <label for="carburant" class="form-label">Carburant</label>
      <select id="carburant" name="carburant" class="form-select">
        <option value="">Tous</option>
        <c:forEach var="carb" items="${carburants}">
          <option value="${carb}" ${critere.carburant == carb ? 'selected' : ''}><c:out value="${carb.libelle}"/></option>
        </c:forEach>
      </select>
    </div>
    <div class="col-md-1 d-flex gap-1">
      <button type="submit" class="btn btn-principal" title="Rechercher"><i class="bi bi-search"></i></button>
      <a class="btn btn-light" title="Réinitialiser" href="${pageContext.request.contextPath}/app/vehicules"><i class="bi bi-x-lg"></i></a>
    </div>
  </div>
</form>

<div class="carte p-3 table-responsive">
  <table class="table table-hover align-middle mb-0">
    <thead>
      <tr>
        <th>Immatriculation</th><th>Véhicule</th><th>Année</th><th>Carburant</th>
        <th class="text-end">Km</th><th class="text-end">Prix / jour</th><th>Catégorie</th><th>Statut</th>
        <c:if test="${admin}"><th class="text-end">Actions</th></c:if>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="v" items="${vehicules}">
        <tr>
          <td class="fw-semibold"><c:out value="${v.immatriculation}"/></td>
          <td><c:out value="${v.marque} ${v.modele}"/></td>
          <td><c:out value="${v.annee}"/></td>
          <td><c:out value="${v.carburant.libelle}"/></td>
          <td class="text-end"><fmt:formatNumber value="${v.kilometrage}"/></td>
          <td class="text-end"><fmt:formatNumber value="${v.prixJour}" minFractionDigits="2"/> DH</td>
          <td><c:out value="${v.libelleCategorie}"/></td>
          <td><span class="badge text-bg-${v.statut.couleur}"><c:out value="${v.statut.libelle}"/></span></td>
          <c:if test="${admin}">
            <td class="text-end text-nowrap">
              <a class="btn btn-sm btn-outline-primary" title="Modifier"
                 href="${pageContext.request.contextPath}/app/vehicules/formulaire?id=${v.id}"><i class="bi bi-pencil"></i></a>
              <button type="button" class="btn btn-sm btn-outline-danger" title="Supprimer"
                      data-bs-toggle="modal" data-bs-target="#modalSuppression"
                      data-id="${v.id}" data-nom="<c:out value='${v.immatriculation}'/>"><i class="bi bi-trash"></i></button>
            </td>
          </c:if>
        </tr>
      </c:forEach>
      <c:if test="${empty vehicules}">
        <tr><td colspan="9" class="text-center text-muted py-4">Aucun véhicule ne correspond à la recherche.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<c:if test="${admin}">
  <jsp:include page="/WEB-INF/views/fragments/confirmation-suppression.jsp">
    <jsp:param name="action" value="${pageContext.request.contextPath}/app/vehicules/supprimer"/>
  </jsp:include>
</c:if>
<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>