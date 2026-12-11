<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="${client.id == 0 ? 'Nouveau client' : 'Modifier le client'}"/>
  <jsp:param name="actif" value="clients"/>
</jsp:include>

<div class="carte p-4 formulaire">
  <form method="post" action="${pageContext.request.contextPath}/app/clients/enregistrer" novalidate>
    <input type="hidden" name="id" value="${client.id}">
    <div class="row">
      <div class="col-md-6">
        <t:champ nom="nom" libelle="Nom" valeur="${client.nom}" erreurs="${erreurs}" max="50"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="prenom" libelle="Prénom" valeur="${client.prenom}" erreurs="${erreurs}" max="50"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="cin" libelle="CIN" valeur="${client.cin}" erreurs="${erreurs}" max="20"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="numeroPermis" libelle="Numéro de permis" valeur="${client.numeroPermis}" erreurs="${erreurs}" max="30"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="telephone" libelle="Téléphone" valeur="${client.telephone}" erreurs="${erreurs}" type="tel" max="20"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="email" libelle="Email (facultatif)" valeur="${client.email}" erreurs="${erreurs}" type="email" max="100"/>
      </div>
      <div class="col-12">
        <t:champ nom="adresse" libelle="Adresse (facultatif)" valeur="${client.adresse}" erreurs="${erreurs}" max="255"/>
      </div>
    </div>
    <div class="d-flex justify-content-end gap-2">
      <a class="btn btn-light" href="${pageContext.request.contextPath}/app/clients">Annuler</a>
      <button type="submit" class="btn btn-accent"><i class="bi bi-check-lg"></i> Enregistrer</button>
    </div>
  </form>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>