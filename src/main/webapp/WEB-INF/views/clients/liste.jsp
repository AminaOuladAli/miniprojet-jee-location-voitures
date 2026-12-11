<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Clients"/>
  <jsp:param name="actif" value="clients"/>
</jsp:include>

<c:set var="admin" value="${sessionScope.utilisateur.admin}"/>

<div class="d-flex justify-content-end mb-3">
  <a class="btn btn-accent" href="${pageContext.request.contextPath}/app/clients/formulaire">
    <i class="bi bi-plus-lg"></i> Nouveau client
  </a>
</div>

<div class="carte p-3 table-responsive">
  <table class="table table-hover align-middle mb-0">
    <thead>
      <tr><th>Nom</th><th>CIN</th><th>Permis</th><th>Téléphone</th><th>Email</th><th class="text-end">Actions</th></tr>
    </thead>
    <tbody>
      <c:forEach var="client" items="${clients}">
        <tr>
          <td class="fw-semibold"><c:out value="${client.nom} ${client.prenom}"/></td>
          <td><c:out value="${client.cin}"/></td>
          <td><c:out value="${client.numeroPermis}"/></td>
          <td><c:out value="${client.telephone}"/></td>
          <td><c:out value="${client.email}" default="—"/></td>
          <td class="text-end text-nowrap">
          <a class="btn btn-sm btn-outline-secondary" title="Fiche et historique"
               href="${pageContext.request.contextPath}/app/clients/fiche?id=${client.id}"><i class="bi bi-eye"></i></a>
            <a class="btn btn-sm btn-outline-primary" title="Modifier"
               href="${pageContext.request.contextPath}/app/clients/formulaire?id=${client.id}"><i class="bi bi-pencil"></i></a>
            <c:if test="${admin}">
              <button type="button" class="btn btn-sm btn-outline-danger" title="Supprimer"
                      data-bs-toggle="modal" data-bs-target="#modalSuppression"
                      data-id="${client.id}" data-nom="<c:out value='${client.nom} ${client.prenom}'/>"><i class="bi bi-trash"></i></button>
            </c:if>
          </td>
        </tr>
      </c:forEach>
      <c:if test="${empty clients}">
        <tr><td colspan="6" class="text-center text-muted py-4">Aucun client enregistré.</td></tr>
      </c:if>
    </tbody>
  </table>
</div>

<c:if test="${admin}">
  <jsp:include page="/WEB-INF/views/fragments/confirmation-suppression.jsp">
    <jsp:param name="action" value="${pageContext.request.contextPath}/app/clients/supprimer"/>
  </jsp:include>
</c:if>
<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>