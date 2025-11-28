package Livre;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		
		 try {
			  
			 Connection connexion = ConnexionDB.getConnexion();
			 
			  if (connexion != null) {
				  
				  System.out.println("Connection reussi");
				  
			  // creer un gestionnaire livre:
				  
				  
				  GestionnaireLivre gestion = new  GestionnaireLivre (connexion);
				  
				  
				  Scanner scanner = new Scanner(System.in);
				  
				  int choix = 0;
				  
				  while (choix!=6) {
					  
					  System.out.println("=== MENU GESTION DES LIVRES ===");
	                    System.out.println("1: Ajouter un nouveau livre");
	                    System.out.println("2: Afficher tous les livres");
	                    System.out.println("3: Rechercher un livre par son titre");
	                    System.out.println("4: Modifier un livre");
	                    System.out.println("5: Supprimer un livre");
	                    System.out.println("6: QUITTER LA BIBLIOTHÈQUE");
	                    System.out.println("Ecrivez votre choix :");
					  
	                    choix = scanner.nextInt();
	                    scanner.nextLine();
	                  
	                    switch (choix) {
	                    
	                    case 1:
                            System.out.println("Titre : ");
                            String titre = scanner.nextLine();

                            System.out.println("Auteur : ");
                            String auteur = scanner.nextLine();

                            System.out.println("ISBN : ");
                            String isbn = scanner.nextLine();

                            System.out.println("Année de publication : ");
                            int annee = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Genre : ");
                            String genre = scanner.nextLine();
	                   
                            Livre nouveau = new Livre(titre, auteur, isbn, annee, genre);
                            gestion.ajouterLivre(nouveau);
                            System.out.println("Livre ajouté avec succès !");
                            break;
                            
                            
	                    case 2:
                            gestion.afficherTousLesLivres();
                            break;
                            
	                    case 3:
                            System.out.println("Titre du livre à rechercher :");
                            
                            String titreRechercher = scanner.nextLine();
                           
                            List<Livre> trouver = gestion.rechercherUnuLivreParTitre(titreRechercher);
                            if (trouver != null) {
                                System.out.println("Livre trouvé : " + trouver);
                            } else {
                                System.out.println("Titre non disponible dans la bibliothèque");
                            }
                            break;
                            
                            
	                    case 4:
	                    	
	                    	System.out.println("ID du livre à modifier :");
	                        int id = scanner.nextInt();   // récupère l'ID du livre
	                        scanner.nextLine();  
	                        
                           // System.out.println("Titre du livre à modifier :");
                           // String ancienTitre = scanner.nextLine();

                            System.out.println("Nouveau titre :");
                            String newTitre = scanner.nextLine();

                            System.out.println("Nouvel auteur :");
                            String newAuteur = scanner.nextLine();

                            System.out.println("Nouvel ISBN :");
                            String newIsbn = scanner.nextLine();

                            System.out.println("Nouvelle année :");
                            int newAnnee = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Nouveau genre :");
                            String newGenre = scanner.nextLine();
                            
                            
                            Livre modif = new Livre(newTitre, newAuteur, newIsbn, newAnnee, newGenre);
                            
                         // Appel de la méthode avec l'ID et le nouvel objet
                            gestion.modifierLivre(id, modif);
                            System.out.println("Livre modifié avec succès !");
                            
                            break;
                            
	                    case 5:
                           
	                    
	                    
	                        System.out.println("ID du livre à supprimer :");
	                        int idSupprimer = scanner.nextInt();
	                        scanner.nextLine(); // consommer le retour à la ligne

	                        if (gestion.suprimerLivre(idSupprimer)) {
	                            System.out.println("Suppression effectuée avec succès !");
	                        } else {
	                            System.out.println("Aucun livre supprimé.");
	                        }
	                        break;

	                    case 6 :
	        				
	      				  System.out.println("vous avez quitter");
	      				  scanner.close();
	      				  return; 
	      				
	      			      default:; 
	      			         System.out.println("le choix ne fais pas partie de la boucle");
	      				 break;
	                    
	                    }
	                    
					  
				  }
				  
			  }
			  
		  }catch (Exception e) {
	            System.out.println("Échec : " + e.getMessage());
	            

	}

}
	
}
