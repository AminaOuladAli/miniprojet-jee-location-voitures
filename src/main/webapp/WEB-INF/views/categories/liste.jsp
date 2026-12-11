<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Catégories"/>
  <jsp:param name="actif" value="categories"/>
</jsp:include>

<div class="d-flex justify-content-end mb-3">
  <a class="btn btn-accent" href="${pageContext.request.contextPath}/app/categories/formulaire">
    <i class="bi bi-plus-lg"></i> Nouvelle catégorie
  </a>
</div>

<div class="carte p-3 table-responsive">
  <table class="table table-hover align-middle mb-0">
    <thead>
      <tr><th>#</th><th>Libellé</th><th class="text-end">Prix de base / jour</th><th class="text-end">Actions</th></tr>
    </thead>
    <tbody>
      <c:forEach var="categorie" items="${categories}">
        <tr>
          <td><c:out value="${categorie.id}"/></td>
          <td><c:out value="${categorie.libelle}"/></td>
          <td class="text-end"><fmt:formatNumber value="${categorie.prixBaseJour}" minFractionDigits="2"/> DH</td>
          <td class="text-end text-nowrap">
            <a class="btn btn-sm btn-outline-primary" title="Modifier"
               href="${pageContext.request.contextPath}/app/categories/formulaire?id=${categorie.id}"><i class="bi bi-pencil"></i></a>
            <button type="button" class="btn btn-sm btn-outline-danger" title="Supprimer"
                    data-bs-toggle="modal" data-bs-target="#modalSuppression"
                    data-id="${categorie.id}" data-nom="<c:out value='${categorie.libelle}'/>"><i class="bi bi-trash"></i></button>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty categories}">
        <tr><td colspan="4" class="text-center text-muted py-4">Aucune catégorie enregistrée.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<jsp:include page="/WEB-INF/views/fragments/confirmation-suppression.jsp">
  <jsp:param name="action" value="${pageContext.request.contextPath}/app/categories/supprimer"/>
</jsp:include>
<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>