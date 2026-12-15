import java.util.Date;

public class Avaliacoes {

    private String usuario;
    private int estrelas;
    private String resenhaCritica;
    private Date dataDeAvaliacao;

    public Avaliacoes(){}

    public Avaliacoes(String usuario, int estrelas, String resenhaCritica, Date dataDeAvaliacao) {
        this.usuario = usuario;
        this.estrelas = estrelas;
        this.resenhaCritica = resenhaCritica;
        this.dataDeAvaliacao = dataDeAvaliacao;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getEstrelas() {
        return estrelas;
    }

    public void setEstrelas(int estrelas) {
        this.estrelas = estrelas;
    }

    public String getResenhaCritica() {
        return resenhaCritica;
    }

    public void setResenhaCritica(String resenhaCritica) {
        this.resenhaCritica = resenhaCritica;
    }

    public Date getDataDeAvaliacao() {
        return dataDeAvaliacao;
    }

    public void setDataDeAvaliacao(Date dataDeAvaliacao) {
        this.dataDeAvaliacao = dataDeAvaliacao;
    }
}
