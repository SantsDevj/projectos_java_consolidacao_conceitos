import java.util.List;

public class HistoricoAtendimento {
    private String id;
    private String data_Hora;
    private String desc;
    private List<String> exame_solic;
    private double valor_Cobrado;

    //Getters e Setters desta Classe
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getData_Hora() {
        return data_Hora;
    }
    public void setData_Hora(String data_Hora) {
        this.data_Hora = data_Hora;
    }
    public String getDesc() {
        return desc;
    }
    public void setDesc(String desc) {
        this.desc = desc;
    }
    public List<String> getExame_solic() {
        return exame_solic;
    }
    public void setExame_solic(List<String> exame_solic) {
        this.exame_solic = exame_solic;
    }
    public double getValor_Cobrado() {
        return valor_Cobrado;
    }
    public void setValor_Cobrado(double valor_Cobrado) {
        this.valor_Cobrado = valor_Cobrado;
    }
    //Método desta Classe
    public void adicionarReceitas(String receita){

    }
    public void adicionarExame(String exame){
        this.exame_solic.add(exame);
    }
    
}
