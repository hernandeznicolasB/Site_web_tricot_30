<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <% String ctx = request.getServletContext().getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Espace Admin | Ajouter un article</title>
 <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <header>
    <h1>Ajouter un article</h1>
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
<div class="produits-add-container">
 
  <form action="main" method="post">
  <input type="hidden" name="form" value="ajouterProduit" />
  <table style="border:none;border-spacing:3vw;">
  <tr  style="border:none;gap:300px;">
  	<td style="border:none;gap:30px;">
  	      <label for="marque">La marque : </label>
		  <input type="text" name="marque" id="marque"/>
		  <label for="designation">Nom du produit (ou désignation) : </label>
		  <input type="text" name="designation" id="designation"/>
		  <label for="type">Le type : </label>
		  <select name="type" id="type">
		  	<option value="fil">fil</option>
		  	<option value="crochet">crochet</option>
		  	<option value="pelotte">pelotte</option>
		  	<option value="aiguille">aiguille</option>
		  </select>
		  <label for="reference">Reference</label>
		  <input type="text" name="reference" id="reference"/>
		  <label for="composition">Composition</label>
		  <input type="text" name="composition" id="composition"/>
		<div class="color-block">
  <label>La couleur :</label>
  <label title="Noir" style="display:inline-flex;align-items:center;gap:4px;cursor:pointer;">
    <span style="display:inline-block;width:22px;height:22px;background:black;border-radius:4px;border:2px solid #888;"></span>
    <input type="radio" name="color" value="black" />
  </label>
  <label title="Blanc" style="display:inline-flex;align-items:center;gap:4px;cursor:pointer;">
    <span style="display:inline-block;width:22px;height:22px;background:white;border-radius:4px;border:2px solid #888;"></span>
    <input type="radio" name="color" value="white" />
  </label>
  <label title="Rouge" style="display:inline-flex;align-items:center;gap:4px;cursor:pointer;">
    <span style="display:inline-block;width:22px;height:22px;background:red;border-radius:4px;border:2px solid #888;"></span>
    <input type="radio" name="color" value="red" />
  </label>
  <label title="Vert" style="display:inline-flex;align-items:center;gap:4px;cursor:pointer;">
    <span style="display:inline-block;width:22px;height:22px;background:green;border-radius:4px;border:2px solid #888;"></span>
    <input type="radio" name="color" value="green" />
  </label>
</div>
	</td>
  	<td style="border:none;gap:30px;">
  	      <label for="poids">Le poids: </label>
		  <input type="number" name="poids" id="poids"/>
		  <label for="longueur">La longueur : </label>
		  <input type="number" name="longueur" id="longueur"/>
		  <label for="groupe_fil">A quel groupe de fil ?</label>
		  <input type="text" name="groupe_fil" id="groupe_fil"/>
		  <label for="aiguilles">Aiguille</label>
		  <input type="text" name="aiguilles" id="aiguilles"/>
		  <label for="lavage">Lavage</label>
		  <input type="text" name="lavage" id="lavage"/>
	</td>
	<td style="border:none;gap:30px;"> 
		  <label for="crochet">La crochet : </label>
		  <input type="text" name="crochet" id="crochet"/>
		  <label for="prix">Le prix : </label>
		  <input type="number" name="prix" id="prix"/>
		   <label for="description">Décrivez-nous le produit :</label>

			<textarea id="description" name="description" rows="5" cols="33">

		</textarea>
		  <input type="submit" value="valider"/>
  </td>
  </tr>
  </table>
  </form>
  
  </div>
</body>
</html>