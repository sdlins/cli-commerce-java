package entity;

public enum Medida {
    METRO("m"),
    CENTIMETRO("cm"),
    MILIMETRO("mm");

    private final String sigla;

    Medida(String sigla) {
        this.sigla = sigla;
    }

    public String getSigla() {
        return this.sigla;
    }
}
