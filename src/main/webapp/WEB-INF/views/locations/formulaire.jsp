<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="${location.id == 0 ? 'Nouvelle location' : 'Modifier la location'}"/>
  <jsp:param name="actif" value="locations"/>
</jsp:include>

<div class="carte p-4 formulaire">
  <form method="post" action="${pageContext.request.contextPath}/app/locations/enregistrer" novalidate>
    <input type="hidden" name="id" value="${location.id}">

    <div class="mb-3">
      <label for="idClient" class="form-label">Client</label>
      <select id="idClient" name="idClient" class="form-select ${not empty erreurs.idClient ? 'is-invalid' : ''}">
        <option value="">— Choisir un client —</option>
        <c:forEach var="cl" items="${clients}">
          <option value="${cl.id}" ${location.idClient == cl.id ? 'selected' : ''}>
            <c:out value="${cl.nom} ${cl.prenom} (${cl.cin})"/>
          </option>
        </c:forEach>
      </select>
      <div class="invalid-feedback"><c:out value="${erreurs.idClient}"/></div>
    </div>

    <div class="mb-3">
      <label for="idVehicule" class="form-label">Véhicule</label>
      <select id="idVehicule" name="idVehicule" class="form-select ${not empty erreurs.idVehicule ? 'is-invalid' : ''}">
        <option value="">— Choisir un véhicule —</option>
        <c:forEach var="v" items="${vehicules}">
          <option value="${v.id}" data-prix="${v.prixJour}" ${location.idVehicule == v.id ? 'selected' : ''}>
            <c:out value="${v.marque} ${v.modele} · ${v.immatriculation}"/>
            <c:if test="${v.statut == 'MAINTENANCE'}"> (maintenance)</c:if>
          </option>
        </c:forEach>
      </select>
      <div class="invalid-feedback"><c:out value="${erreurs.idVehicule}"/></div>
    </div>

    <div class="row">
      <div class="col-md-6">
        <t:champ nom="dateDebut" libelle="Date de début" valeur="${location.dateDebut}" erreurs="${erreurs}" type="date"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="dateFin" libelle="Date de fin (incluse)" valeur="${location.dateFin}" erreurs="${erreurs}" type="date"/>
      </div>
    </div>

    <div class="alert alert-info d-flex justify-content-between align-items-center">
      <span><i class="bi bi-calculator me-1"></i> Estimation du prix total</span>
      <strong id="estimationPrix">—</strong>
    </div>
    <p class="text-muted small">Estimation indicative : le prix définitif est calculé par le serveur.</p>

    <div class="d-flex justify-content-end gap-2">
      <a class="btn btn-light" href="${pageContext.request.contextPath}/app/locations">Annuler</a>
      <button type="submit" class="btn btn-accent"><i class="bi bi-check-lg"></i> Enregistrer</button>
    </div>
  </form>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>