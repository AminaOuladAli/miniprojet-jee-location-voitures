<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="${categorie.id == 0 ? 'Nouvelle catégorie' : 'Modifier la catégorie'}"/>
  <jsp:param name="actif" value="categories"/>
</jsp:include>

<div class="carte p-4 formulaire">
  <form method="post" action="${pageContext.request.contextPath}/app/categories/enregistrer" novalidate>
    <input type="hidden" name="id" value="${categorie.id}">
    <t:champ nom="libelle" libelle="Libellé" valeur="${categorie.libelle}" erreurs="${erreurs}" max="50"/>
    <t:champ nom="prixBaseJour" libelle="Prix de base par jour (DH)" valeur="${categorie.prixBaseJour}" erreurs="${erreurs}"/>
    <div class="d-flex justify-content-end gap-2">
      <a class="btn btn-light" href="${pageContext.request.contextPath}/app/categories">Annuler</a>
      <button type="submit" class="btn btn-accent"><i class="bi bi-check-lg"></i> Enregistrer</button>
    </div>
  </form>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>