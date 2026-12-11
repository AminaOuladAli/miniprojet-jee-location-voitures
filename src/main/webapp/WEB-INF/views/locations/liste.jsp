<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Locations"/>
  <jsp:param name="actif" value="locations"/>
</jsp:include>

<div class="d-flex justify-content-between align-items-center flex-wrap gap-2 mb-3">
  <ul class="nav nav-pills">
    <li class="nav-item">
      <a class="nav-link ${empty statutFiltre ? 'active' : ''}"
         href="${pageContext.request.contextPath}/app/locations">Toutes</a>
    </li>
    <c:forEach var="s" items="${statuts}">
      <li class="nav-item">
        <a class="nav-link ${statutFiltre == s ? 'active' : ''}"
           href="${pageContext.request.contextPath}/app/locations?statut=${s}"><c:out value="${s.libelle}"/></a>
      </li>
    </c:forEach>
  </ul>
  <a class="btn btn-accent" href="${pageContext.request.contextPath}/app/locations/formulaire">
    <i class="bi bi-plus-lg"></i> Nouvelle location
  </a>
</div>

<div class="carte p-3 table-responsive">
  <table class="table table-hover align-middle mb-0">
    <thead>
      <tr>
        <th>#</th><th>Véhicule</th><th>Client</th><th>Période</th>
        <th class="text-end">Prix total</th><th>Statut</th><th class="text-end">Actions</th>
      </tr>
    </thead>
    <tbody>
      <c:forEach var="l" items="${locations}">
        <tr>
          <td><c:out value="${l.id}"/></td>
          <td>
            <div class="fw-semibold"><c:out value="${l.libelleVehicule}"/></div>
            <small class="text-muted"><c:out value="${l.immatriculation}"/></small>
          </td>
          <td><c:out value="${l.nomClient}"/></td>
          <td class="text-nowrap">
            <t:date valeur="${l.dateDebut}"/> <i class="bi bi-arrow-right-short"></i> <t:date valeur="${l.dateFin}"/>
          </td>
          <td class="text-end"><fmt:formatNumber value="${l.prixTotal}" minFractionDigits="2"/> DH</td>
          <td><span class="badge text-bg-${l.statut.couleur}"><c:out value="${l.statut.libelle}"/></span></td>
          <td class="text-end text-nowrap">
            <c:if test="${l.enCours}">
              <a class="btn btn-sm btn-outline-primary" title="Modifier"
                 href="${pageContext.request.contextPath}/app/locations/formulaire?id=${l.id}"><i class="bi bi-pencil"></i></a>
              <button type="button" class="btn btn-sm btn-outline-success" title="Clôturer"
                      data-bs-toggle="modal" data-bs-target="#modalCloture"
                      data-id="${l.id}" data-km="${l.kilometrageVehicule}"
                      data-nom="<c:out value='${l.libelleVehicule} – ${l.nomClient}'/>"><i class="bi bi-check2-circle"></i></button>
              <button type="button" class="btn btn-sm btn-outline-danger" title="Annuler"
                      data-bs-toggle="modal" data-bs-target="#modalAnnulation"
                      data-id="${l.id}"
                      data-nom="<c:out value='${l.libelleVehicule} – ${l.nomClient}'/>"><i class="bi bi-x-circle"></i></button>
            </c:if>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty locations}">
        <tr><td colspan="7" class="text-center text-muted py-4">Aucune location.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<div class="modal fade" id="modalCloture" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <form class="modal-content" method="post" action="${pageContext.request.contextPath}/app/locations/cloturer">
      <div class="modal-header">
        <h2 class="modal-title h5">Clôturer la location</h2>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
      </div>
      <div class="modal-body">
        <input type="hidden" name="id">
        <p>Location : <strong class="cible"></strong></p>
        <label for="kilometrageRetour" class="form-label">Kilométrage au retour</label>
        <input type="number" class="form-control" id="kilometrageRetour" name="kilometrageRetour" required>
        <div class="form-text">Le kilométrage du véhicule sera mis à jour.</div>
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-light" data-bs-dismiss="modal">Retour</button>
        <button type="submit" class="btn btn-success"><i class="bi bi-check2-circle"></i> Clôturer</button>
      </div>
    </form>
  </div>
</div>

<div class="modal fade" id="modalAnnulation" tabindex="-1" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <form class="modal-content" method="post" action="${pageContext.request.contextPath}/app/locations/annuler">
      <div class="modal-header">
        <h2 class="modal-title h5">Annuler la location</h2>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Fermer"></button>
      </div>
      <div class="modal-body">
        <input type="hidden" name="id">
        Voulez-vous vraiment annuler la location <strong class="cible"></strong> ?
      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-light" data-bs-dismiss="modal">Retour</button>
        <button type="submit" class="btn btn-danger"><i class="bi bi-x-circle"></i> Annuler la location</button>
      </div>
    </form>
  </div>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>