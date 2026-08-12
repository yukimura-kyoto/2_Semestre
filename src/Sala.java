import enums.TiposSala;

public class Sala {

    private int id;
    private String numAssentos;
    private String info;
    private TiposSala tipo; // isso vira um Enum depois

    public Sala(){}

    public Sala(int id, String numAssentos, String info, TiposSala tipo) {
        this.id = id;
        this.numAssentos = numAssentos;
        this.info = info;
        this.tipo = tipo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumAssentos() {
        return numAssentos;
    }

    public void setNumAssentos(String numAssentos) {
        this.numAssentos = numAssentos;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public TiposSala getTipo() {
        return tipo;
    }

    public void setTipo(TiposSala tipo) {
        this.tipo = tipo;
    }
}
