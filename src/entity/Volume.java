package entity;

public record Volume(
        Double altura,
        Double largura,
        Double comprimento,
        Medida medida
) {
    public Double getVolumeTotal() {
        return altura * largura * comprimento;
    }
}
