
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% String ctx = request.getServletContext().getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Accueil - Tricot Passion</title>
<link rel="stylesheet" href="css/style.css">
   
</head>
<body>
<c:if test="${display==0}">
<div style="width:100%;border-bottom:4px solid #d181eb;height:5%;">
<a style="width:20%;text-decoration:none;position:relative;float:right;" href="<%=ctx %>/main?action=connexion">Connexion</a>

</div>
</c:if>
<div class="accueil-container">
	

    
    <div class="titre-accueil">Bienvenue sur Tricot Passion</div>
    <c:choose>
        <c:when test="${display==2}">
            <div class="bloc-center mot-de-passe-oubliee">
                <!-- Formulaire pour le mot de passe oublié -->
                <h3>Mot de passe oublié</h3>
                <form action="main" method="post">
                    <input type="hidden" name="form" value="forgetpsw">
       
                    <label for="nom">Pseudo</label>
                    <input type="text" name="pseudo" id="nom" placeholder="Votre pseudo" required>
                    <label for="mail-forgot">Entrer votre email</label>
                    <input type="text" name="mail" id="mail-forgot" placeholder="Votre email" required>
                    <input type="submit" class="envoyer" value="Envoyer">
                </form>
            </div>
        </c:when>
        <c:when test="${display==1}">
            <div class="bloc-center connexion">
                <h2>Connexion</h2>
                <c:if test="${type_error==2 }"><h4>${error_mess}</h4></c:if>
                <form action="main" method="post">
                    <input type="hidden" name="form" value="connexion">
                    <label for="nom">Pseudo</label>
                    <input type="text" name="pseudo" id="nom" placeholder="Votre pseudo" required>
                    <label for="mdp">Mot de passe</label>
                    <input type="password" name="mdp" id="mdp" placeholder="Votre mot de passe" required>
                    <input type="submit" class="envoyer" value="Connexion">
                </form>
                <div class="actions">
                    <a href="<%=ctx %>/main?action=motdepasseoubliee">Mot de passe oublié ?</a>
                    <a href="<%=ctx %>/main?action=insc">Créer un compte</a>
                </div>
            </div>
        </c:when>
        <c:when test="${display==3 }">
            <div class="bloc-center inscription">
                <h2>Inscription</h2>
                <c:if test="${type_error==1 }"><h4>${error_mess}</h4></c:if>
                <h4 id="erreur-psw"></h4>
                <form action="main" method="post" id="inscription">
                
                    <input type="hidden" name="form" value="inscription">
                    <label for="nom">Nom</label>
                    <input type="text" name="nom" id="nom" placeholder="Votre nom" required>
                    <label for="prenom">Prénom</label>
                    <input type="text" name="prenom" id="prenom" placeholder="Votre prénom" required>
                    <label for="nom">Pseudo</label>
                    <input type="text" name="pseudo" id="nom" placeholder="Votre pseudo" required>
                    <label for="mail">Email</label>
                    <input type="text" name="mail" id="mail" placeholder="Votre email" required>
                    <label for="tel">Téléphone</label>
                    <input type="number" name="tel" id="tel" placeholder="Votre téléphone" required>
                    <label for="mdp">Mot de passe</label>
                    <input type="password" name="mdp" id="mdp_1" class="mdp_1" placeholder="Choisissez un mot de passe" required>
                    <label for="mdpverif">Mot de passe Validation</label>
                    <input type="password" name="mdpverif" id="mdp_2" class="mdp_2" placeholder="validez votre mot de passe" required>
                    <label for="naissance">Date de naissance</label>
                    <input type="date" name="naissance" id="naissance" required>
              
                    <input type="submit" class="envoyer" value="Inscription">
                </form>
            </div>
        </c:when>
        <c:when test="${display==4 }">
        <div class="bloc-center mot-de-passe-oubliee">
        <h2>Nouveau mot de passe</h2>
        	<form action="main" method="post">
        			<input type="hidden" name="pseudo_in_forgot" value="${pseudo_mdp_forgot}">
                    <input type="hidden" name="mail_in_forgot" value="${mail_mdp_forgot }">
                    <input type="hidden" name="form" value="forgetpswvalidate">
                    <label for="mdp">Mot de passe</label>
                    <input type="password" name="mdp_new" id="mdp_1" placeholder="Choisissez un mot de passe" required>
                    <label for="mdp">Mot de passe</label>
                    <input type="password" name="mdp_2" id="mdp_2" placeholder="Choisissez un mot de passe" required>
                    <input type="submit" class="envoyer" value="changer mot de passe">
          	</form>
        </div>
        </c:when>
        <c:otherwise></c:otherwise>
    </c:choose>
</div>
</body>
</html>
