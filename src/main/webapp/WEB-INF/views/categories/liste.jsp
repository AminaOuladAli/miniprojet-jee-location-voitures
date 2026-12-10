<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Catégories"/>
  <jsp:param name="actif" value="categories"/>
</jsp:include>

<div class="carte p-3">
  <table class="table table-hover align-middle mb-0">
    <thead>
      <tr><th>#</th><th>Libellé</th><th class="text-end">Prix de base / jour</th></tr>
    </thead>
    <tbody>
      <c:forEach var="categorie" items="${categories}">
        <tr>
          <td><c:out value="${categorie.id}"/></td>
          <td><c:out value="${categorie.libelle}"/></td>
          <td class="text-end">
            <fmt:formatNumber value="${categorie.prixBaseJour}" minFractionDigits="2"/> DH
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty categories}">
        <tr><td colspan="3" class="text-center text-muted py-4">Aucune catégorie enregistrée.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>