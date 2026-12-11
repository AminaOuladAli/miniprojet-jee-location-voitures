<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Fiche client"/>
  <jsp:param name="actif" value="clients"/>
</jsp:include>

<div class="carte p-4 mb-4">
  <div class="d-flex justify-content-between align-items-start flex-wrap gap-2">
    <div>
      <h2 class="h4 mb-1"><c:out value="${client.nom} ${client.prenom}"/></h2>
      <p class="text-muted mb-0">
        CIN <c:out value="${client.cin}"/> · Permis <c:out value="${client.numeroPermis}"/>
      </p>
    </div>
    <div class="d-flex gap-2">
      <a class="btn btn-outline-primary"
         href="${pageContext.request.contextPath}/app/clients/formulaire?id=${client.id}"><i class="bi bi-pencil"></i> Modifier</a>
      <a class="btn btn-accent"
         href="${pageContext.request.contextPath}/app/locations/formulaire?idClient=${client.id}"><i class="bi bi-key"></i> Nouvelle location</a>
    </div>
  </div>
  <hr>
  <div class="row g-2">
    <div class="col-md-4"><i class="bi bi-telephone me-1"></i><c:out value="${client.telephone}"/></div>
    <div class="col-md-4"><i class="bi bi-envelope me-1"></i><c:out value="${client.email}" default="—"/></div>
    <div class="col-md-4"><i class="bi bi-geo-alt me-1"></i><c:out value="${client.adresse}" default="—"/></div>
  </div>
</div>

<div class="carte p-3 table-responsive">
  <h3 class="h6 px-2 pt-1">Historique des locations (<c:out value="${locations.size()}"/>)</h3>
  <table class="table table-hover align-middle mb-0">
    <thead>
      <tr><th>Véhicule</th><th>Période</th><th class="text-end">Prix total</th><th>Statut</th></tr>
    </thead>
    <tbody>
      <c:forEach var="l" items="${locations}">
        <tr>
          <td><c:out value="${l.libelleVehicule}"/> <small class="text-muted">(<c:out value="${l.immatriculation}"/>)</small></td>
          <td class="text-nowrap"><t:date valeur="${l.dateDebut}"/> <i class="bi bi-arrow-right-short"></i> <t:date valeur="${l.dateFin}"/></td>
          <td class="text-end"><fmt:formatNumber value="${l.prixTotal}" minFractionDigits="2"/> DH</td>
          <td><span class="badge text-bg-${l.statut.couleur}"><c:out value="${l.statut.libelle}"/></span></td>
        </tr>
      </c:forEach>
      <c:if test="${empty locations}">
        <tr><td colspan="4" class="text-center text-muted py-4">Ce client n'a encore aucune location.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>