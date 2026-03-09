<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
        <% String ctx = request.getServletContext().getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Espace Admin | Liste des produits</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<header>
 <h1>Modifier un produit</h1>
    <nav>
      <a href="<%=ctx %>/main?action=index">Accueil</a> | <a href="main?action=logout">Déconnexion</a>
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
  <c:if test="${idproduit!=null }">
  <div class="produits-add-container">
 
  <form action="main" method="post">
  <input type="hidden" name="form" value="ModifierProduit" />
  <input type="hidden" name="idproduit_modif" value="${produit.idproduit }" />
  <table style="border:none;border-spacing:3vw;">
  <tr  style="border:none;gap:300px;">
  	<td style="border:none;gap:30px;">
  	      <label for="marque">La marque : </label>
		  <input type="text" name="marque" id="marque" value="${produit.marque }"/>
		  <label for="designation">Nom du produit (ou désignation) : </label>
		  <input type="text" name="designation" id="designation" value="${produit.designation }"/>
		  <label for="type">Le type : </label>
		  <select name="type" id="type" value="${produit.type}">
		  	<option value="fil">fil</option>
		  	<option value="crochet">crochet</option>
		  	<option value="pelotte">pelotte</option>
		  	<option value="aiguille">aiguille</option>
		  </select>
		  <label for="reference">Reference</label>
		  <input type="text" name="reference" id="reference" value="${produit.reference }"/>
		  <label for="composition">Composition</label>
		  <input type="text" name="composition" id="composition" value="${produit.composition }"/>
		  <div style="display:flex">
			  <label for="color">La couleur :</label>
			  <input type="hidden" name="color" value="${produit.color }"/>
			  <label for="black" style="color:black;size:17px">■</label>
			  <input type="radio" name="color" value="black"/>
			  <label for="white" style="color:white;size:17px;">■</label>
			  <input type="radio" name="color" value="white"/>
			  <label for="red" style="color:red;size:17px">■</label>
			  <input type="radio" name="color" value="red"/>
			  <label for="green" style="color:green;size:17px">■</label>
			  <input type="radio" name="color" value="green"/>
		  </div>
	</td>
  	<td style="border:none;gap:30px;">
  	      <label for="poids">Le poids: </label>
		  <input type="number" name="poids" id="poids" value="${produit.poids }"/>
		  <label for="longueur">La longueur : </label>
		  <input type="number" name="longueur" id="longueur" value="${produit.longueur }"/>
		  <label for="groupe_fil">A quel groupe de fil ?</label>
		  <input type="text" name="groupe_fil" id="groupe_fil" value="${produit.groupe_fil }"/>
		  <label for="aiguilles">Aiguille</label>
		  <input type="text" name="aiguilles" id="aiguilles" value="${produit.aiguilles }"/>
		  <label for="lavage">Lavage</label>
		  <input type="text" name="lavage" id="lavage" value="${produit.lavage }"/>
	</td>
	<td style="border:none;gap:30px;"> 
		  <label for="crochet">La crochet : </label>
		  <input type="text" name="crochet" id="crochet" value="${produit.crochet }"/>
		  <label for="prix">Le prix : </label>
		  <input type="number" name="prix" id="prix" value="${produit.prix }"/>
		   <label for="description">Décrivez-nous le produit :</label>

			<textarea id="description" name="description" rows="5" cols="33" >${produit.description }

		</textarea>
		  <input type="submit" value="valider"/>
  </td>
  </tr>
  </table>
  
  </form>
  <li><a href="<%=ctx %>/main?action=ModifierArticle">Retour</a></li>
  </div>
  </c:if>
  <c:if test="${idproduit==null }">
     <div class="produits-container">
  	
  	<table>
  		<tr>
	  		<th>Marque</th>
	  		<th>Type</th>
	  		<th>Reference</th>
	  		<th>Désignation</th>
	  		<th>Composition</th>
	  		<th>Couleur</th>
	  		<th>Poids</th>
	  		<th>Longueur</th>
	  		<th>Groupe de fil</th>
	  		<th>Aguilles ?</th>
	  		<th>Lavage ?</th>
	  		<th>Description</th>
	  		<th>prix</th>
	  		<th>Disponible</th>
	  		<th>Vues</th>
	  		<th>modifier</th>
  		</tr>
  	<c:forEach var="P" items="${produits }">
  		<tr>
	  		<td><c:out value="${P.marque }"/></td>
	  		<td><c:out value="${P.type }"/></td>
	  		<td><c:out value="${P.reference }"/></td>
	  		<td><c:out value="${P.designation }"/></td>
	  		<td><c:out value="${P.composition }"/></td>
	  		<td><c:out value="${P.color }"/></td>
	  		<td><c:out value="${P.poids }"/></td>
	  		<td><c:out value="${P.longueur }"/></td>
	  		<td><c:out value="${P.groupe_fil }"/></td>
	  		<td><c:out value="${P.aiguilles }"/></td>
	  		<td><c:out value="${P.lavage }"/></td>
	  		<td><c:out value="${P.description }"/></td>
	  		<td><c:out value="${P.prix }"/></td>
	  		<td><c:out value="${P.disponible }"/></td>
	  		<td><a href="<%=ctx %>/main?form=modifierArt&idproduit=${P.idproduit }">Modifier cet article</a></td>
  		</tr>
  	</c:forEach>
  	</table>
  	</div>
  </c:if>
</body>
</html>