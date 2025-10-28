package KndFood;

public class CodePromo {
    private String code;
    private int pourcentage;

    public CodePromo(String code, int pourcentage) {
        if (code == null || code.isEmpty() || pourcentage < 1 || pourcentage > 50) {
            throw new IllegalArgumentException("Code promo invalide");
        }
        this.code = code;
        this.pourcentage = pourcentage;
    }

    public String getCode() { return code; }
    public int getPourcentage() { return pourcentage; }
}
