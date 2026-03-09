package controlers;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import fr.test.tricot.DAO.DAO_Clients;
import fr.test.tricot.DAO.DAO_Produits;
import fr.test.tricot.beans.Clients;
import fr.test.tricot.beans.Comptes;
import fr.test.tricot.beans.Produits;
import fr.test.tricot.tools.Configuration;
import fr.test.tricot.tools.ConnectionBdd;
import fr.test.tricot.tools.Mydate;

@WebServlet(urlPatterns="/main",
initParams = {
		@WebInitParam( name="pathRessources",
					  value="/WEB-INF/ressources/",
					  description="Emplacement des ressources pour le site")
		,@WebInitParam( name="configBdd",
						value="bddconf.properties",
						description="fichier contenant les informations de connexion à la "+"base de données(driver,url,user,psw)"
				)
})
public class main extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected static Connection cnx=null;
	protected static DAO_Clients daoclients = null;
	protected static DAO_Produits daoproduits = null;
	protected static String context = null;
	
	private static final String PAGE_INDEX = "/WEB-INF/pages_jsp/index.jsp";
	private static final String PAGE_LOGIN = "/WEB-INF/pages_jsp/login.jsp";
    private static final String PAGE_LISTE_PRODUITS = "/WEB-INF/pages_jsp/ListerArticlesServlet.jsp";
    private static final String PAGE_AJOUTER_PRODUIT = "/WEB-INF/pages_jsp/AjouterArticle.jsp";
    private static final String PAGE_MODIFIER_PRODUIT = "/WEB-INF/pages_jsp/ModifierArticle.jsp";
    private static final String PAGE_SUPPR_PRODUIT = "/WEB-INF/pages_jsp/RetirerArticle.jsp";

    public main() { super(); }

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		context = config.getServletContext().getRealPath("/");
		String pathRessources = config.getInitParameter("pathRessources");
		String configBdd = config.getInitParameter("configBdd");
		System.out.println("context ="+context);
		Configuration.getInstance().setPath(context+pathRessources);
		Configuration.getInstance().setPropertiesFile(configBdd);
		cnx = ConnectionBdd.getInstance().getCnx();
		System.out.println("cnx = "+cnx);
		daoclients = new DAO_Clients();
		daoproduits = new DAO_Produits();
	}

	public void destroy() {
		System.out.println("fermeture du site");
		System.out.println("context ="+context);
		ConnectionBdd.getInstance().close();
		daoclients=null;
		context=null;
	}

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String action = request.getParameter("action");
		String message = request.getParameter("message")!=""?request.getParameter("message"):"";
		String balise = request.getParameter("balise");
		
		boolean deleteFlag=false;
		String uri_m="?message="+message;
		if(action!=null) {
			
			switch(action) {
			case "motdepasseoubliee":
				request.setAttribute("display", "2");
				request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
				break;
				
				// Test pour la deconnexion
			case "logout":
			    // ==== Déconnexion utilisateur ====
			    request.getSession().invalidate(); // Invalide la session
			    response.sendRedirect(request.getContextPath() + "/main"); // Redirige vers l'accueil (ou PAGE_INDEX)
			    break;	
				
			case "insc":
				request.setAttribute("display", "3");
				request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
				break;
			case "nouveau_mot_de_passe":
				request.setAttribute("display", "4");
				request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
				break;
			case "connexion":
				request.setAttribute("display", "1");
				request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
				break;
			case "ListerArticlesServlet":
			    List<Produits> P = daoproduits.selectAll(cnx);
			    request.setAttribute("produits", P);
				request.getRequestDispatcher(PAGE_LISTE_PRODUITS).forward(request, response);
				break;
			case "AjouterArticle":
				request.getRequestDispatcher(PAGE_AJOUTER_PRODUIT).forward(request, response);
				break;
			case "ModifierArticle":
				List<Produits> MP = daoproduits.selectAll(cnx);
			    request.setAttribute("produits", MP);
				request.getRequestDispatcher(PAGE_MODIFIER_PRODUIT).forward(request, response);
				break;
			case "SupprimerArticle":
				List<Produits> SP = daoproduits.selectAll(cnx);
			    request.setAttribute("produits_suppr", SP);
				request.getRequestDispatcher(PAGE_SUPPR_PRODUIT).forward(request, response);
				break;
			}
			
		}else {
			String form = request.getParameter("form");
			if(form!=null) {
				doPost(request,response);
			}else {
				doGet(request,response);
			}
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("display", "0");
		request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String form = request.getParameter("form");
		switch (form) {
		case "connexion":
			String pseudo= request.getParameter("pseudo");
			String mdp = request.getParameter("mdp");
			Comptes c = new Comptes();
			c=daoclients.selectCpt(cnx, pseudo, mdp);
			System.out.println("Connexion réussi : "+daoclients.selectCpt(cnx, pseudo, mdp));
			Clients client = new Clients();
			if(c!=null) {
			client=daoclients.select(cnx, c.getIdClient());
			
			System.out.println("Client = "+client);
		
				request.setAttribute("connection", "yes");
				request.getRequestDispatcher(PAGE_LOGIN).forward(request, response);
				break;
			}else {
				String error_mess="pseudo ou mot de passe incorrect";
				request.setAttribute("type_error", 2);
				request.setAttribute("error_mess", error_mess);
				request.setAttribute("display", "1");
				request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
				break;
			}
			
		case "inscription":
			String nom = request.getParameter("nom");
			String prenom = request.getParameter("prenom");
			String tel = request.getParameter("tel");
			String mail = request.getParameter("mail");
			String naissance = request.getParameter("naissance");
			String pseudo_insc = request.getParameter("pseudo");
			String psw = request.getParameter("mdp");
			String psw2 = request.getParameter("mdpverif"); // <-- nouveau champ pour la vérification

			// === Vérification des deux mots de passe ===
			if (psw == null || psw2 == null || !psw.equals(psw2)) {
				String error_mess = "Les deux mots de passe ne sont pas identiques !";
				request.setAttribute("type_error", 1);
				request.setAttribute("error_mess", error_mess);	
				request.setAttribute("display", "3");
				request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
				break;
			}
			// === Fin vérification ===

			Clients client_insc = new Clients(nom,prenom,mail,tel,Mydate.stringToSqldate("yyyy-MM-dd",naissance),Mydate.now(),true);
			if(client_insc!=null) {
				if(!daoclients.existsEmail(cnx, mail) && !daoclients.existsPseudo(cnx, pseudo_insc)) {
					int insert = daoclients.insertInto(cnx, client_insc);
					System.out.println("insertin ="+insert);
					Clients client_tempo=daoclients.select(cnx, mail);
					System.out.println(client_tempo);
					
					if(daoclients.existsEmail(cnx, mail)) {
						int idclient = 	client_tempo.getIdclient();
						Comptes compte= new Comptes(idclient,pseudo_insc,psw);// pseudo provisoire
						daoclients.insertIntoCpt(cnx, compte);
						doGet(request,response);
						break;
					}else {
						System.out.println("le client n'a pas réussi a être écrit dans la BDD");
						break;
					}
				}else {
					System.out.println("ce pseudo ou ce mail existe déjà");
					String error_mess="ce pseudo ou ce mail déjà utilisé";
					request.setAttribute("type_error", 1);
					request.setAttribute("error_mess", error_mess);	
					request.setAttribute("display", "3");
					request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
					break;
				}
			}
			System.out.println("afficher message erreur objet client null");
			break;
		
		case "forgetpsw":
			String mail_mdp_forgot=request.getParameter("mail");
			String pseudo_mdp_forgot=request.getParameter("pseudo");
			if(daoclients.existsEmail(cnx, mail_mdp_forgot) && daoclients.existsCpt(cnx, pseudo_mdp_forgot)) {
			String uri="?action=nouveau_mot_de_passe";
			request.setAttribute("mail_mdp_forgot", mail_mdp_forgot);
			request.setAttribute("pseudo_mdp_forgot", pseudo_mdp_forgot);
			request.getRequestDispatcher(uri).forward(request, response);
			break;
			}
		case "forgetpswvalidate":
			System.out.println("SEND");
			String pseudo_forgot = request.getParameter("pseudo_in_forgot");
			String mail_forgot = request.getParameter("mail_in_forgot");
			String mdp_new = request.getParameter("mdp_new");
			System.out.println("mail après : "+mail_forgot);
			System.out.println("pseudo après : "+pseudo_forgot);
			System.out.println("mdp après : "+mdp_new);
			daoclients.update_mot_de_passe(cnx, pseudo_forgot, mail_forgot, mdp_new);
			request.setAttribute("display", "1");
			request.getRequestDispatcher(PAGE_INDEX).forward(request, response);
			break;
		case "ajouterProduit":
			String marque = request.getParameter("marque");
			String designation = request.getParameter("designation");
			String type = request.getParameter("type");
			String reference = request.getParameter("reference");
			String composition = request.getParameter("composition");
			String color = request.getParameter("color");
			Double poids = Double.parseDouble(request.getParameter("poids"));
			Double longueur = Double.parseDouble(request.getParameter("longueur"));
			String groupe_fil = request.getParameter("groupe_fil");
			String aiguilles = request.getParameter("aiguilles");
			String lavage = request.getParameter("lavage");
			String crochet = request.getParameter("crochet");
			Double prix = Double.parseDouble(request.getParameter("prix"));
			String description = request.getParameter("description");
			Produits NP = new Produits(marque,type,reference,designation,composition,
										color,poids,longueur,groupe_fil,aiguilles,
										crochet,lavage,-1,description,prix,true,1,1,1,1,1,1);
			System.out.println("Nouveau Produit = "+NP);
			daoproduits.insertInto(cnx, NP);
			request.getRequestDispatcher(PAGE_AJOUTER_PRODUIT).forward(request, response);
			break;
		case "modifierArt":
			int idproduit =Integer.parseInt(request.getParameter("idproduit"));
			Produits pdt = daoproduits.select(cnx, idproduit);
			request.setAttribute("idproduit", pdt.getIdproduit());
			request.setAttribute("produit",pdt);
			request.getRequestDispatcher(PAGE_MODIFIER_PRODUIT).forward(request, response);
			break;
		case "ModifierProduit":
			int idproduit_modif =Integer.parseInt(request.getParameter("idproduit_modif"));
			String marque_modif = request.getParameter("marque");
			String designation_modif = request.getParameter("designation");
			String type_modif = request.getParameter("type");
			String reference_modif = request.getParameter("reference");
			String composition_modif = request.getParameter("composition");
			String color_modif = request.getParameter("color");
			Double poids_modif = Double.parseDouble(request.getParameter("poids"));
			Double longueur_modif = Double.parseDouble(request.getParameter("longueur"));
			String groupe_fil_modif = request.getParameter("groupe_fil");
			String aiguilles_modif = request.getParameter("aiguilles");
			String lavage_modif = request.getParameter("lavage");
			String crochet_modif = request.getParameter("crochet");
			Double prix_modif = Double.parseDouble(request.getParameter("prix"));
			String description_modif = request.getParameter("description");
			Produits P_modif = new Produits(idproduit_modif,marque_modif,type_modif,reference_modif,designation_modif,composition_modif,
										color_modif,poids_modif,longueur_modif,groupe_fil_modif,aiguilles_modif,
										crochet_modif,lavage_modif,-1,description_modif,prix_modif,true,0,1,1,1,1,1);
			daoproduits.update(cnx, P_modif);
			List<Produits> MP = daoproduits.selectAll(cnx);
		    request.setAttribute("produits", MP);
			request.getRequestDispatcher(PAGE_MODIFIER_PRODUIT).forward(request, response);
			break;
		case "RetirerArt":
			int idproduit_suppr =Integer.parseInt(request.getParameter("idproduit"));
			daoproduits.update_supprimer(cnx, idproduit_suppr);
			List<Produits> SP = daoproduits.selectAll(cnx);
		    request.setAttribute("produits_suppr", SP);
			request.getRequestDispatcher(PAGE_SUPPR_PRODUIT).forward(request, response);
			break;
		default:
			// rien 
		}
	}
}