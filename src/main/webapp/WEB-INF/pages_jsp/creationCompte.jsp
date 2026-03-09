<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Créer un compte</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <h1>Inscription</h1>
    <form action="main" method="post">
        <input type="hidden" name="form" value="inscription" />
        
        <label for="email">Email :</label>
        <input type="email" name="mail" id="email" required>
        <br>
        
        <label for="pseudo">Pseudo :</label>
        <input type="text" name="pseudo" id="pseudo" required>
        <br>
        
        <label for="nom">Nom :</label>
        <input type="text" name="nom" id="nom" required>
        <br>
        
        <label for="prenom">Prénom :</label>
        <input type="text" name="prenom" id="prenom" required>
        <br>
        
        <label for="tel">Téléphone :</label>
        <input type="text" name="tel" id="tel" required>
        <br>
        
        <label for="naissance">Date de naissance :</label>
        <input type="date" name="naissance" id="naissance" required>
        <br>
       
        <!-- ==== Début modification : ajout du champ de confirmation du mot de passe ==== -->
       
        <label for="mdp">Mot de passe :</label>
        <input type="password" name="mdp" id="mdp" required >
        <br>
        
        <label for="mdpverif">Confirmer le mot de passe :</label>
        <input type="password" name="mdpverif" id="mdpverif" required >
        <br>
        
         <!-- ==== Fin modification ==== -->
        
        <input type="submit" value="Valider">
    </form>
    <% if (request.getAttribute("error_mess") != null) { %>
      <p style="color:red;"><%= request.getAttribute("error_mess") %></p>
    <% } %>
    <% if (request.getAttribute("info") != null) { %>
      <p style="color:green;"><%= request.getAttribute("info") %></p>
    <% } %>
    <a href="connexion.jsp">Retour à la connexion</a>
</body>
</html>