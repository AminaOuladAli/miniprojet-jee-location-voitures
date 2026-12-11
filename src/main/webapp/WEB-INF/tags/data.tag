<%@ tag body-content="empty" pageEncoding="UTF-8" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ attribute name="valeur" required="true" type="java.time.LocalDate" %>
<fmt:parseDate value="${valeur}" pattern="yyyy-MM-dd" var="dateAnalysee" type="date"/>
<fmt:formatDate value="${dateAnalysee}" pattern="dd/MM/yyyy"/>