import java.util.Date;

public class Sessao {

    private String tipoIngresso; // isso vira um Enum depois
    private int sala;
    private Date horario;
    private String local;
    private Date dia;
    private String tipoSessao; // isso vira um Enum depois

    public Sessao(String tipoIngresso, int sala, Date horario, String local, Date dia, String tipoSessao) {
        this.tipoIngresso = tipoIngresso;
        this.sala = sala;
        this.horario = horario;
        this.local = local;
        this.dia = dia;
        this.tipoSessao = tipoSessao;
    }

    public String getTipoIngresso() {
        return tipoIngresso;
    }

    public void setTipoIngresso(String tipoIngresso) {
        this.tipoIngresso = tipoIngresso;
    }

    public int getSala() {
        return sala;
    }

    public void setSala(int sala) {
        this.sala = sala;
    }

    public Date getHorario() {
        return horario;
    }

    public void setHorario(Date horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Date getDia() {
        return dia;
    }

    public void setDia(Date dia) {
        this.dia = dia;
    }

    public String getTipoSessao() {
        return tipoSessao;
    }

    public void setTipoSessao(String tipoSessao) {
        this.tipoSessao = tipoSessao;
    }
}
