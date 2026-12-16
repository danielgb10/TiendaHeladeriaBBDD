package base.enums;

public enum HeladoSabor {

    CHOCOLATE("Chocolate"),
    VAINILLA("Vainilla"),
    FRESA("Fresa"),
    LIMON("Limón"),
    PISTACHO("Pistacho"),
    NATA("Nata"),
    COCO("Coco"),
    MANGO("Mango"),
    YOGUR("Yogur"),
    MENTA("Menta"),
    TURRON("Turrón"),
    CAFE("Café"),
    AVELLANA("Avellana"),
    CARAMELO("Caramelo"),
    PLATANO("Plátano"),
    OREO("Oreo"),
    CHEESECAKE("Cheesecake"),
    FRAMBUESA("Frambuesa"),
    VAINILLA_COOKIE("Vainilla Cookie"),
    STRACCIATELLA("Stracciatella");

    private String valor;

    HeladoSabor(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
