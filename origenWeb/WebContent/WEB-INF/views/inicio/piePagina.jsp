<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="now" class="java.util.Date" />
<fmt:formatDate var="year" value="${now}" pattern="yyyy" />

<%@ page import="mx.com.origen.utils.Constantes" %>

<footer class="footer">
  <div class="container">
    <p>Copyright © ${year}., ${Constantes.NOMBRE_EMPRESA_SISTEMA}</p>
  </div>
</footer>
