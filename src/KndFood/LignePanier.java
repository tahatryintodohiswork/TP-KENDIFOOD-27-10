package KndFood;

public class LignePanier {
	private Article article;
	private int quantite;
	
	public LignePanier(Article article,int quantite) {
		if (article == null || quantite <= 0) {
		    throw new IllegalArgumentException("Ligne Panier Invalide");
		}
		
		this.article = article;
		this.quantite = quantite;
	}

	public Article getArticle() {
		return article;
	}

	public void setArticle(Article article) {
		this.article = article;
	}

	public int getQuantite() {
		return quantite;
	}

	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}
	public int total() {
		return article.getPrixCentimes()*quantite;
	}
    @Override
    public String toString() {
        return String.format("%-10s x %d => %d cts", article.getId(), quantite, total());
    }
}
