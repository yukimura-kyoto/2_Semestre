import java.util.Date;

public class Avaliacoes {

    public String usuario;
    public int estrelas;
    public String resenhaCritica;
    public Date dataDeAvaliacao;

    public Avaliacoes(String usuario, int estrelas, String resenhaCritica, Date dataDeAvaliacao) {
        this.usuario = usuario;
        this.estrelas = estrelas;
        this.resenhaCritica = resenhaCritica;
        this.dataDeAvaliacao = dataDeAvaliacao;
    }
}
