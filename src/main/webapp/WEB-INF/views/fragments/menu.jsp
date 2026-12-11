<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="menu">
  <div class="menu-logo"><i class="bi bi-car-front-fill"></i> LocAuto</div>
  <ul class="menu-liens">
    <li><a class="menu-lien ${param.actif == 'dashboard' ? 'actif' : ''}"
           href="${pageContext.request.contextPath}/app/dashboard"><i class="bi bi-speedometer2"></i> Tableau de bord</a></li>
    <li><a class="menu-lien ${param.actif == 'vehicules' ? 'actif' : ''}"
           href="${pageContext.request.contextPath}/app/vehicules"><i class="bi bi-car-front"></i> Véhicules</a></li>
    <li><a class="menu-lien ${param.actif == 'clients' ? 'actif' : ''}"
           href="${pageContext.request.contextPath}/app/clients"><i class="bi bi-people"></i> Clients</a></li>
    <li><a class="menu-lien ${param.actif == 'locations' ? 'actif' : ''}"
           href="${pageContext.request.contextPath}/app/locations"><i class="bi bi-key"></i> Locations</a></li>
    <c:if test="${sessionScope.utilisateur.admin}">
      <li><a class="menu-lien ${param.actif == 'categories' ? 'actif' : ''}"
             href="${pageContext.request.contextPath}/app/categories"><i class="bi bi-tags"></i> Catégories</a></li>
      <li><a class="menu-lien ${param.actif == 'utilisateurs' ? 'actif' : ''}"
             href="${pageContext.request.contextPath}/app/utilisateurs"><i class="bi bi-person-gear"></i> Utilisateurs</a></li>
    </c:if>
  </ul>
</nav>