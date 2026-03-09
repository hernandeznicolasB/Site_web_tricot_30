<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <% String ctx = request.getServletContext().getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Espace Admin | Tricot Passion</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <header>
    <h1>Espace administration</h1>
    <nav>
      <a href="index.jsp">Accueil</a> | <a href="main?action=logout">Déconnexion</a>
    </nav>
  </header>
  <main>
    <ul>
      <li><a href="<%=ctx %>/main?action=ListerArticlesServlet">Lister les articles</a></li>
      <li><a href="<%=ctx %>/main?action=AjouterArticle">Ajouter un article</a></li>
      <li><a href="<%=ctx %>/main?action=ModifierArticle">Modifier un article</a></li>
      <li><a href="<%=ctx %>/main?action=SupprimerArticle">Retirer un article</a></li>
    </ul>
  </main>
  
</body>
</html>
