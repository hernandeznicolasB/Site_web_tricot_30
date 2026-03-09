package fr.test.tricot.requests;

public interface Requests {
	public static String SELECT_CLIENTS = """
			SELECT idclient,nom,prenom,email,tel,datenaissance,datecreation,datemodification
			FROM clients
			WHERE 1;
			""";
	public static String SELECT_PRODUITS = """
			SELECT `idproduit`,`marque`,`type`,
			`reference`,`designation`,
			`composition`,`couleur`,`poids`,
			`longueur`,`groupe_fil`,`aiguilles`,
			`crochet`,`lavage` ,`idImages`,
			`description`,`prix`,`disponible`,
			`consulte`,`idAiguille`,`idCouleurs`,
			`idmatieres`,`idTVA`,`idRemises` FROM web_tricot_2.produits
			WHERE produits.suprimer=1;
			""";
	public static String SELECT_PRODUITS_FROM_ID = """
			SELECT `idproduit`,`marque`,`type`,
			`reference`,`designation`,
			`composition`,`couleur`,`poids`,
			`longueur`,`groupe_fil`,`aiguilles`,
			`crochet`,`lavage` ,`idImages`,
			`description`,`prix`,`disponible`,
			`consulte`,`idAiguille`,`idCouleurs`,
			`idmatieres`,`idTVA`,`idRemises` FROM web_tricot_2.produits
            WHERE idproduit=?;
			""";
	
	public static String UPDATE_CLIENT_FROM_EMAIL = """
			UPDATE clients as RR
			set prenom=?, nom=?, email=?,
			tel=?,datenaissance=?,
			datemodification=?
			WHERE RR.idclient=(SELECT DD.idc
								FROM (SELECT DISTINCT TT.idclient as idc
									  FROM clients as TT
									  WHERE TT.email=?)AS DD); 
									  
			""";
	public static String UPDATE_PRODUITS_FROM_IDPRODUIT = """
			UPDATE produits SET `marque`=?,`type`=?,
			`reference`=?,`designation`=?,
			`composition`=?,`couleur`=?,`poids`=?,
			`longueur`=?,`groupe_fil`=?,`aiguilles`=?,
			`crochet`=?,`lavage`=? ,`idImages`=?,
			`description`=?,`prix`=?,`disponible`=?,
			`consulte`=?,`idAiguille`=?,`idCouleurs`=?,
			`idmatieres`=?,`idTVA`=?,`idRemises`=?
			WHERE produits.idproduit=?;
			""";
	
	public static String EXISTS_EMAIL = """
			SELECT DISTINCT email
			FROM clients
			WHERE email = ?; 
			
			""";
	public static String EXISTS_PSEUDO = """
			select distinct pseudo 
			from comptes 
			where pseudo=?;
			""";
	
	public static String SELECT_FROM_EMAIL ="""
			SELECT DISTINCT idclient,nom,prenom,email,tel,datenaissance,datecreation,datemodification 
			FROM clients 
			WHERE email=?; 
			
			""";
	public static String SELECT_FROM_IDCLIENT ="""
			SELECT DISTINCT nom,prenom,email,tel,datenaissance,datecreation
			FROM clients
			WHERE idclient=?; 
			
			""";
	
	public static String INSERT_NEW_CLIENTS = """
			INSERT INTO clients(nom,prenom,email,tel,datenaissance,datecreation) values(?,?,?,?,?,?);
			""";
	public static String INSERT_NEW_PRODUITS = """
			INSERT INTO produits(`marque`,`type`,
			`reference`,`designation`,
			`composition`,`couleur`,`poids`,
			`longueur`,`groupe_fil`,`aiguilles`,
			`crochet`,`lavage` ,`idImages`,
			`description`,`prix`,`disponible`,
			`consulte`,`idAiguille`,`idCouleurs`,
			`idmatieres`,`idTVA`,`idRemises`) 
			VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,
			?,?,?,?,?,?,?,?,?);
			""";
	
	public static String NB_CLIENTS_INSCRIT="""
			SELECT count(*)
			FROM clients
			WHERE 1;
			""";
	
	public static String SELECT_TEMPO_FROM_EMAIL ="""
			SELECT DISTINCT nom,prenom,email,tel,datenaissance,datecreation
			FROM tempo_clients
			WHERE email=?; 
			
			""";
	
	
	public static String DELETE_CLIENT_FROM_EMAIL = """
									DELETE FROM clients as RR
									WHERE RR.idclient =(SELECT DD.idc
									FROM (SELECT DISTINCT TT.idclient as idc
											FROM clients as TT
											WHERE TT.email=?)AS DD);
			""";
	public static String INSERT_NEW_COMPTES = """
									insert into comptes(idclient,pseudo,psw,datecreation,actif,permanent,`role`,datemodification) 
									values (?,?,?,?,?,?,?,?);
			
			""";
	public static String SELECT_COMPTE="""
									SELECT idcompte,idclient,pseudo,psw FROM comptes WHERE pseudo=? AND psw=?;
			""";
	public static String EXISTS_COMPTE_FROM_PSEUDO="""
			SELECT DISTINCT pseudo 
		    FROM comptes WHERE 
		    pseudo=?; 
			""";
	
	public static String UPDATE_MOT_DE_PASSE="""
			update comptes set psw=? 
			where pseudo=?  
			and idclient=(select idclient from clients where email=?); 

			""";
	public static String RETIRER_ARTCILE = """
			UPDATE produits SET produits.suprimer=0
			WHERE produits.idproduit=?;
			""";
	
}
