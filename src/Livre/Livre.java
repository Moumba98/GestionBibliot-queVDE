package Livre;

public class Livre {

	
	private int id;
    private String titre;
    private String auteur;
    private String isbn;
    private int annee_publication;
    private String genre;

    
    //constructeur avec id 
    
  public Livre (int id , String titre, String auteur, String isbn, int annee_publication, String genre ) {
    	
        this.id= id;	  
    	this.titre = titre;
    	this.auteur= auteur;
    	this.isbn = isbn;
    	this.annee_publication = annee_publication;  
    	this.genre = genre;
    	
    }
    
  // constructeur sans id
   
    public Livre (String titre, String auteur, String isbn, int annee_publication, String genre ) {
    	
    	this.titre = titre;
    	this.auteur= auteur;
    	this.isbn = isbn;
    	this.annee_publication = annee_publication;  
    	this.genre = genre;
    	
    }
    
    
    
    //  getters
    
    
    public int getId() {
    	
    	return id;
    }
    
    public String getTitre () {
    	
    	return titre;
    }
    public String getAuteur () {
    	
    	return auteur;
    }
    public String getIsbn () {
    	
    	return isbn;
    }
    public int getAnnee_publication () {
    	
    	return annee_publication;
    }
    public String getGenre() {
    	return genre;
    }
    
    // Setters
    
    
    public void setId(int id) { 
    	
    	this.id = id;
    }
    
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public void setAuteur (String auteur) {
    	this.auteur = auteur;
    }
    public void setIsbn( String isbn) {
    	
    	this.isbn = isbn;
    }
    public void setAnnee_publication (int annee_publication) {
    	
    	
    	this.annee_publication = annee_publication;
    }
    public void setGenre (String genre) {
    	
    	this.genre = genre;
    }
    
    
    // to string 
    
   @Override
   
   public String toString () {
	   
	   return "  titre =" + titre +
			   "auteur = "+ auteur +
			   " Isbn = " + isbn +
			   "anné de publication = " + annee_publication +
			   "genre = "+ genre  ;
   }
   	  
   
}
