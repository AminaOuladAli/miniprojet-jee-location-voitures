<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="${vehicule.id == 0 ? 'Nouveau véhicule' : 'Modifier le véhicule'}"/>
  <jsp:param name="actif" value="vehicules"/>
</jsp:include>

<div class="carte p-4 formulaire">
  <form method="post" action="${pageContext.request.contextPath}/app/vehicules/enregistrer" novalidate>
    <input type="hidden" name="id" value="${vehicule.id}">
    <div class="row">
      <div class="col-md-6">
        <t:champ nom="immatriculation" libelle="Immatriculation" valeur="${vehicule.immatriculation}" erreurs="${erreurs}" max="20"/>
      </div>
      <div class="col-md-6">
        <div class="mb-3">
          <label for="idCategorie" class="form-label">Catégorie</label>
          <select id="idCategorie" name="idCategorie" class="form-select ${not empty erreurs.idCategorie ? 'is-invalid' : ''}">
            <option value="">— Choisir —</option>
            <c:forEach var="cat" items="${categories}">
              <option value="${cat.id}" data-prix="${cat.prixBaseJour}" ${vehicule.idCategorie == cat.id ? 'selected' : ''}><c:out value="${cat.libelle}"/></option>
            </c:forEach>
          </select>
          <div class="invalid-feedback"><c:out value="${erreurs.idCategorie}"/></div>
        </div>
      </div>
      <div class="col-md-6">
        <t:champ nom="marque" libelle="Marque" valeur="${vehicule.marque}" erreurs="${erreurs}" max="50"/>
      </div>
      <div class="col-md-6">
        <t:champ nom="modele" libelle="Modèle" valeur="${vehicule.modele}" erreurs="${erreurs}" max="50"/>
      </div>
      <div class="col-md-4">
        <t:champ nom="annee" libelle="Année" valeur="${vehicule.annee}" erreurs="${erreurs}" type="number"/>
      </div>
      <div class="col-md-4">
        <t:champ nom="kilometrage" libelle="Kilométrage" valeur="${vehicule.kilometrage}" erreurs="${erreurs}" type="number"/>
      </div>
      <div class="col-md-4">
        <t:champ nom="prixJour" libelle="Prix par jour (DH)" valeur="${vehicule.prixJour}" erreurs="${erreurs}"/>
      </div>
      <div class="col-md-6">
        <div class="mb-3">
          <label for="carburant" class="form-label">Carburant</label>
          <select id="carburant" name="carburant" class="form-select ${not empty erreurs.carburant ? 'is-invalid' : ''}">
            <option value="">— Choisir —</option>
            <c:forEach var="carb" items="${carburants}">
              <option value="${carb}" ${vehicule.carburant == carb ? 'selected' : ''}><c:out value="${carb.libelle}"/></option>
            </c:forEach>
          </select>
          <div class="invalid-feedback"><c:out value="${erreurs.carburant}"/></div>
        </div>
      </div>
      <div class="col-md-6">
        <div class="mb-3">
          <label for="statut" class="form-label">Statut</label>
          <select id="statut" name="statut" class="form-select ${not empty erreurs.statut ? 'is-invalid' : ''}">
            <c:forEach var="s" items="${statuts}">
              <option value="${s}" ${vehicule.statut == s ? 'selected' : ''}><c:out value="${s.libelle}"/></option>
            </c:forEach>
          </select>
          <div class="invalid-feedback"><c:out value="${erreurs.statut}"/></div>
        </div>
      </div>
    </div>
    <div class="d-flex justify-content-end gap-2">
      <a class="btn btn-light" href="${pageContext.request.contextPath}/app/vehicules">Annuler</a>
      <button type="submit" class="btn btn-accent"><i class="bi bi-check-lg"></i> Enregistrer</button>
    </div>
  </form>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>    