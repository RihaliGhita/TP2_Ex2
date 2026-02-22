<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulaire de Contact</title>
</head>
<body>
<h2>Formulaire de Contact</h2>

<form action="ContactServlet" method="post">
    Nom : <input type="text" name="nom" required><br><br>
    
    Email : <input type="email" name="email" required><br><br>
    
    Message :<br>
    <textarea name="message" rows="5" cols="30" required></textarea><br><br>
    
    <input type="submit" value="Envoyer">
</form>


</body>
</html>