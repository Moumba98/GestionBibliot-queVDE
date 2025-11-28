package Livre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class GestionnaireLivre {
	
	private Connection connection;

	
	
	  
	// le gestionnaire recois une connection server sql deja  ouverte // CONSTRUCTEUR
	
	public GestionnaireLivre (Connection connection) {
		
		this.connection = connection;
						
		}	
	
	// mes methodes 
			// AJOUTER UN LIVRE
			
			public void ajouterLivre(Livre livre) {
				
				String sql = "INSERT INTO Livres (titre, auteur, isbn, annee_publication , genre ) VALUES (?,?,?,?,?)";
				
				try (PreparedStatement ps = connection.prepareStatement(sql)){
					
				//	On remplace les ? par des valleurs
					
					ps.setString(1, livre.getTitre());
					ps.setString(2, livre.getAuteur());
					ps.setString(3, livre.getIsbn());
					ps.setInt(4, livre.getAnnee_publication());
					ps.setString(5, livre.getGenre());
					
					int ligne = ps.executeUpdate();
					
					if (ligne >0) {
						
						System.out.println("le livre ayant pour titre "+"  "+ livre.getTitre() + "  "+" est ajouter avec succès");
					} else {
						
						System.out.println("livre pas ajouter. il ya un probleme");
					}
								
					
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
			
			// Afficher les livres
			
			public void afficherTousLesLivres() {
				
				String sql = "SELECT * FROM Livres";
				
				try (PreparedStatement ps = connection.prepareStatement(sql)){
					
					ResultSet resultat = ps.executeQuery();
					
					 Boolean auMoinUn = false;
					 
					 while(resultat.next()) {
						 
						 auMoinUn = true;
						 
						 // creation d'un objet livre a partir des données SQL
						 
						 Livre livre = new Livre(
			                        resultat.getInt("id"),
			                        resultat.getString("titre"),
			                        resultat.getString("auteur"),
			                        resultat.getString("isbn"),
			                        resultat.getInt("annee_publication"),
			                        resultat.getString("genre")
			                );
						 // affichage du livre 
						 
						 System.out.println("-------------------------");
						 System.out.println("ID :" +livre.getId());
						 System.out.println("Titre :" + livre.getTitre());
						 System.out.println("Auteur :" + livre.getAuteur());
						 System.out.println("IsBn :"+ livre.getIsbn());
						 System.out.println("anne de publiction :" + livre.getAnnee_publication());
						 System.out.println("genre :" +livre.getGenre());	
						 
					 }
					 
					 if (!auMoinUn) {
						 
						 System.out.println("aucun livre dans la base de donnée");
					 }
					 
					 
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
			}
			
			
			
			public List<Livre>  rechercherUnuLivreParTitre  (String titre){
				
				String sql = "SELECT * FROM Livres WHERE titre LIKE ?";
				
				List<Livre> livreTrouver = new ArrayList<>();
				
				try (PreparedStatement ps = connection.prepareStatement(sql)){
					
					ps.setString(1, "%"+ titre + "%"); // recherche partielle
					
					ResultSet resultat = ps.executeQuery();
					
					while (resultat.next()) {
						
						Livre livre = new Livre (
								
								resultat.getInt("id"),
								resultat.getString("titre"),
								resultat.getString("auteur"),
								resultat.getString("isbn"),
								resultat.getInt("annee_publication"),
								resultat.getString("genre")
								);
						
						
						livreTrouver.add(livre);

				            System.out.println("---------------");
				            System.out.println("ID : " + livre.getId());
				            System.out.println("Titre : " + livre.getTitre());
				            System.out.println("Auteur : " + livre.getAuteur());
				            System.out.println("ISBN : " + livre.getIsbn());
				            System.out.println("Année : " + livre.getAnnee_publication());
				            System.out.println("Genre : " + livre.getGenre());
					}
					
					if (livreTrouver.isEmpty()) {
			            System.out.println("⚠ Aucun livre ne correspond au titre recherché.");
			        }
					
					
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return livreTrouver;
				
			}
			
			
			
			
			public void modifierLivre(int id, Livre nouveauLivre) {
				
			    String sqlVerif = "SELECT * FROM Livres WHERE id=?";
			    String sqlModif = "UPDATE Livres SET titre=?, auteur=?, isbn=?, annee_publication=?, genre=? WHERE id=?";

			    try (
			        PreparedStatement verifStmt = connection.prepareStatement(sqlVerif);
			        PreparedStatement modifStmt = connection.prepareStatement(sqlModif)
			    ) {

			        // Vérification de l'existence
			    	
			        verifStmt.setInt(1, id);
			        
			        ResultSet resultat = verifStmt.executeQuery();

			        if (!resultat.next()) {
			            System.out.println(" Aucun livre trouvé avec l’ID : " + id);
			            return;
			        }

			        // Mise à jour
			        
			        modifStmt.setString(1, nouveauLivre.getTitre());
			        modifStmt.setString(2, nouveauLivre.getAuteur());
			        modifStmt.setString(3, nouveauLivre.getIsbn());
			        modifStmt.setInt(4, nouveauLivre.getAnnee_publication());
			        modifStmt.setString(5, nouveauLivre.getGenre());
			        modifStmt.setInt(6, id);

			        int livreModif = modifStmt.executeUpdate();

			        if (livreModif > 0) {
			            System.out.println(" Livre modifié avec succès ");
			        }

			    } catch (SQLException e) {
			        System.out.println(" Erreur lors de la modification : " + e.getMessage());
			    }
			}
			
			
			
			
			
			public boolean suprimerLivre(int id) {
			    String verificationSql = "SELECT * FROM Livres WHERE id = ?";
			    String supprimerSql = "DELETE FROM Livres WHERE id = ?";

			    try (PreparedStatement verifStmt = connection.prepareStatement(verificationSql);
			         PreparedStatement supprimerStmt = connection.prepareStatement(supprimerSql)) {

			        verifStmt.setInt(1, id);
			        ResultSet resultat = verifStmt.executeQuery();

			        if (!resultat.next()) {
			            System.out.println("Aucun livre trouvé avec cet ID : " + id);
			            return false;
			        }

			        // suppression
			        supprimerStmt.setInt(1, id);
			        int suppression = supprimerStmt.executeUpdate();

			        if (suppression > 0) {
			            System.out.println("Livre avec ID " + id + " supprimé avec succès");
			            return true;
			        } else {
			            System.out.println("Problème : livre non supprimé");
			            return false;
			        }

			    } catch (SQLException e) {
			        System.out.println("Erreur lors de la suppression : " + e.getMessage());
			        return false;
			    }
			}


	
	
}
