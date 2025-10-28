package KndFood;

public class Article {
    private String id;
    private String libelle;
    private int prixCentimes;
    private int stock;

    public Article(String id, String libelle, int prixCentimes, int stock) throws InvalidArticleException {
        if (id == null || id.isEmpty()) throw new InvalidArticleException("ID vide");
        if (libelle == null || libelle.isEmpty()) throw new InvalidArticleException("Libellé vide");
        if (prixCentimes < 0) throw new InvalidArticleException("Prix négatif");
        if (stock < 0) throw new InvalidArticleException("Stock négatif");
        this.id = id;
        this.libelle = libelle;
        this.prixCentimes = prixCentimes;
        this.stock = stock;
    }

    
	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getLibelle() {
		return libelle;
	}


	public void setLibelle(String libelle) {
		this.libelle = libelle;
	}


	public int getPrixCentimes() {
		return prixCentimes;
	}


	public void setPrixCentimes(int prixCentimes) {
		this.prixCentimes = prixCentimes;
	}


	public int getStock() {
		return stock;
	}


	public void setStock(int stock) {
		this.stock = stock;
	}
	
	@Override 
	public String toString() {
		return  id + "|" + libelle + "|" + prixCentimes + "|" + stock
				+ "\n";
	}
	
}
