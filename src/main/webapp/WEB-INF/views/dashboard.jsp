<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<jsp:include page="/WEB-INF/views/fragments/entete.jsp">
  <jsp:param name="titre" value="Tableau de bord"/>
  <jsp:param name="actif" value="dashboard"/>
</jsp:include>

<div class="carte p-4">
  <h2 class="h5">Bienvenue</h2>
  <p class="mb-0 text-muted">Le socle technique fonctionne. Les indicateurs seront ajoutés plus tard.</p>
</div>

<jsp:include page="/WEB-INF/views/fragments/pied.jsp"/>