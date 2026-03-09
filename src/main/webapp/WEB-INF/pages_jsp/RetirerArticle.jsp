<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<% String ctx = request.getServletContext().getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Espace Admin | Liste des produits</title>
    <link rel="stylesheet" href="<%=ctx %>/css/style.css">
</head>
<body>
    <header>
        <h1>Retirer un produit</h1>
        <nav>
            <a href="<%=ctx %>/main?action=index">Accueil</a> | 
            <a href="<%=ctx %>/main?action=logout">Déconnexion</a>
        </nav>
    </header>
    <main>
        <ul>
            <li><a href="<%=ctx %>/main?action=ListerArticlesServlet">Lister les articles</a></li>
            <li><a href="<%=ctx %>/main?action=AjouterArticle">Ajouter un article</a></li>
            <li><a href="<%=ctx %>/ModifierArticle.jsp">Modifier un article</a></li>
            <li><a href="<%=ctx %>/SupprimerArticle.jsp">Retirer un article</a></li>
        </ul>
        <div class="produits-container">
            <table>
                <thead>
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
                        <th>Aiguilles ?</th>
                        <th>Lavage ?</th>
                        <th>Description</th>
                        <th>Prix</th>
                        <th>Disponible</th>
                        <th>Supprimer</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="P" items="${produits_suppr}">
                    <tr>
                        <td><c:out value="${P.marque}"/></td>
                        <td><c:out value="${P.type}"/></td>
                        <td><c:out value="${P.reference}"/></td>
                        <td><c:out value="${P.designation}"/></td>
                        <td><c:out value="${P.composition}"/></td>
                        <td><c:out value="${P.color}"/></td>
                        <td><c:out value="${P.poids}"/></td>
                        <td><c:out value="${P.longueur}"/></td>
                        <td><c:out value="${P.groupe_fil}"/></td>
                        <td><c:out value="${P.aiguilles}"/></td>
                        <td><c:out value="${P.lavage}"/></td>
                        <td><c:out value="${P.description}"/></td>
                        <td><c:out value="${P.prix}"/></td>
                        <td><c:out value="${P.disponible}"/></td>
                        <td>
                            <a href="<%=ctx %>/main?action=RetirerArt&idproduit=${P.idproduit}" 
                               onclick="return confirm('Confirmer la suppression ?');">
                                Supprimer cet article
                            </a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </main>
</body>
</html>