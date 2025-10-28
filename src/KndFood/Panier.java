package KndFood;

public class Panier {
	private int taille = 0 ;
	private LignePanier[] lignes = new LignePanier[5];
	
	public void ajouterAuPanier(Catalogue catalogue,String id, int qte) {
		Article a = catalogue.getArticle(id);
		if(a == null) throw new IllegalArgumentException("Article Introuvable");
		if(a.getStock() < qte) throw new IllegalArgumentException("Stock insuffisant");
		a.setStock(a.getStock()-qte);
		
		for(int i = 0 ; i<taille ; i++) {
			if(lignes[i].getArticle().getId().equals(id)) {
				lignes[i].setQuantite(lignes[i].getQuantite()+qte);
				return;
			}
		}
		if(taille == lignes.length) agrandirPanier();
		lignes[taille++] = new LignePanier(a,qte);
		
	}
	public boolean supprimerDuPanier(String id) {
		for(int i = 0 ; i<taille ; i++) {
			if(lignes[i].getArticle().getId().equals(id)) {
				lignes[i].getArticle().setStock(lignes[i].getArticle().getStock() + lignes[i].getQuantite());
                for (int j = i; j < taille - 1; j++) {
                    lignes[j] = lignes[j + 1];
                }
                lignes[--taille] = null;
                return true;
            }
        }
        return false;
	}
    private void agrandirPanier() {
        LignePanier[] nouveau = new LignePanier[lignes.length + 5];
        System.arraycopy(lignes, 0, nouveau, 0, lignes.length);
        lignes = nouveau;
    }
    public int totalBrut() {
    	int total = 0;
    	for(int i = 0 ; i<taille ; i++) {
    		total += lignes[i].total() ;
    		
    	}
    	return total;
    }
    public void afficherPanier() {
        for (int i = 0; i < taille; i++) {
            System.out.println(lignes[i]);
        }
        System.out.println("Total brut : " + totalBrut() + " cts");
    }
    public String genererRecu(String code, CodePromo[] codes) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== REÇU KendiFood =====\n");
        for (int i = 0; i < taille; i++) {
            sb.append(lignes[i]).append("\n");
        }
        int brut = totalBrut();
        sb.append("Total brut : ").append(brut).append(" cts\n");

        int net = brut;
        if (code != null && !code.isEmpty()) {
            for (CodePromo c : codes) {
                if (c.getCode().equals(code)) {
                    int reduction = brut * c.getPourcentage() / 100;
                    net = brut - reduction;
                    sb.append("Code appliqué : ").append(code).append(" (-").append(c.getPourcentage()).append("%)\n");
                    break;
                }
            }
            if (net == brut) sb.append("Code promo inconnu : \"").append(code).append("\"\n");
        }

        sb.append("Total à payer : ").append(net).append(" cts\n");
        return sb.toString();
    }
    
}
