import java.time.LocalDateTime;

public class metodoPagamento {
    // Atributos da classe, todos privados para segurança.
    private int idTransacao;
    private String moedaUsadaTransacao;
    private double valorTransacao;
    private LocalDateTime dataHoraTransacao;
    private String statusTransacao;

    // Metodos da classe, usados para operações.
    public boolean processarPagamentoTransacao(){
        return true;
    };
}
