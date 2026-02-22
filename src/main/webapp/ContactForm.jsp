<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="ex2.model.ContactBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
  <title>Confirmation</title>
</head>
<body>
 <h2>Confirmation de soumission</h2>

<%
    ContactBean contact = (ContactBean) request.getAttribute("contact");
%>

<p>Nom : <%= contact.getNom() %></p>
<p>Email : <%= contact.getEmail() %></p>
<p>Message : <%= contact.getMessage() %></p>
 

</body>
</html>