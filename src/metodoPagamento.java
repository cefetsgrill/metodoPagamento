import java.time.LocalDateTime;

public class metodoPagamento {
    // Atributos da classe, todos privados para segurança.
    private int idTransacao;
    private String moedaUsadaTransacao;
    private double valorTransacao;
    private LocalDateTime dataHoraTransacao;
    private String statusTransacao;

    public metodoPagamento() {}

    //region Construtor.
    public metodoPagamento(int idTransacao, String moedaUsadaTransacao, double valorTransacao, LocalDateTime dataHoraTransacao, String statusTransacao){
        idTransacao = idTransacao;
        moedaUsadaTransacao = moedaUsadaTransacao;
        valorTransacao = valorTransacao;
        dataHoraTransacao = dataHoraTransacao;
        statusTransacao = statusTransacao;
    }
    //endregion

    // Metodos da classe, usados para operações.
    public boolean processarPagamentoTransacao(){
        return true;
    }

    //region Getters e Setters.
    public int getIdTransacao() {
        return idTransacao;
    }
    public void setIdTransacao(int idTransacao){
        this.idTransacao = idTransacao;
    }
    public String getMoedaUsadaTransacao(){
        return moedaUsadaTransacao;
    }
    public void setMoedaUsadaTransacao(String moedaUsadaTransacao){
        this.moedaUsadaTransacao = moedaUsadaTransacao;
    }
    public double getValorTransacao(){
        return valorTransacao;
    }
    public void setValorTransacao(double valorTransacao){
        this.valorTransacao = valorTransacao;
    }
    public LocalDateTime getDataHoraTransacao(){
        return dataHoraTransacao;
    }
    public void setDataHoraTransacao(LocalDateTime dataHoraTransacao){
        this.dataHoraTransacao = dataHoraTransacao;
    }
    public String getStatusTransacao(){
        return statusTransacao;
    }
    public void setStatusTransacao(String statusTransacao){
        this.statusTransacao = statusTransacao;
    }
    //endregion



}
