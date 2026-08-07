import java.util.Date;

public class Sessao {

    public String tipoIngresso; // isso vira um Enum depois
    public int sala;
    public Date horario;
    public String local;
    public Date dia;
    public String tipoSessao; // isso vira um Enum depois

    public Sessao(String tipoIngresso, int sala, Date horario, String local, Date dia, String tipoSessao) {
        this.tipoIngresso = tipoIngresso;
        this.sala = sala;
        this.horario = horario;
        this.local = local;
        this.dia = dia;
        this.tipoSessao = tipoSessao;
    }
}
