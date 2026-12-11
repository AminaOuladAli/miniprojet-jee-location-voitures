<%@ tag body-content="empty" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ attribute name="nom" required="true" %>
<%@ attribute name="libelle" required="true" %>
<%@ attribute name="valeur" required="false" type="java.lang.Object" %>
<%@ attribute name="erreurs" required="false" type="java.util.Map" %>
<%@ attribute name="type" required="false" %>
<%@ attribute name="max" required="false" %>
<div class="mb-3">
  <label for="${nom}" class="form-label"><c:out value="${libelle}"/></label>
  <input type="${empty type ? 'text' : type}" id="${nom}" name="${nom}" maxlength="${max}"
         class="form-control ${not empty erreurs[nom] ? 'is-invalid' : ''}"
         value="<c:out value='${valeur}'/>">
  <div class="invalid-feedback"><c:out value="${erreurs[nom]}"/></div>
</div>