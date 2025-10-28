package KndFood;

public class Catalogue {
	private Article[] articles = new Article[10];
	private int taille =0 ;
	public Article[] getArticles() {
		return articles;
	}
	public void setArticles(Article[] articles) {
		this.articles = articles;
	}
	public int getTaille() {
		return taille;
	}
	public void setTaille(int taille) {
		this.taille = taille;
	}
	public void ajouterArticle(Article a) {
	    if (taille == articles.length) {
	        agrandirCatalogue(); // agrandir si plein
	    }
	    articles[taille++] = a; // ajouter l’article
	}

	public int trouverIndexParId(String id) {
		for(int i = 0 ; i<taille ; i++) {
			if(articles[i].getId().equals(id)) {
				return i;
			}
		}
		return -1;
	}
	public void afficherCatalogue() {
		for(int i = 0 ; i<taille ; i++) {
			System.out.println(articles[i].toString());
		}
	}
    private void agrandirCatalogue() {
        Article[] nouveau = new Article[articles.length + 10];
        System.arraycopy(articles, 0, nouveau, 0, articles.length);
        articles = nouveau;
    }

    public Article getArticle(String id) {
        int idx = trouverIndexParId(id);
        return idx != -1 ? articles[idx] : null;
    }

    
}
