import java.time.LocalDate;
import java.util.List;

public class Paciente extends Usuario{
    private LocalDate data_nasc;
    private List<HistoricoAtendimento> hist_atend;

    //Métodos desta classe
    public void adicionarAtendimento(HistoricoAtendimento atendimento) throws ValidacaoException{
        if (atendimento == null) {
            hist_atend.add(atendimento);
        }
    }

    public List<HistoricoAtendimento> getHistorico(){
        return null;
    }
}
