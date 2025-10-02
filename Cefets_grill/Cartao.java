public class Cartao extends MetodoPagamento
{
    @Override
    void processarPagamentoCartao(double valorTotal, double taxa, int parcelas)
    {
        double total = valorTotal * taxa; // * 1.15? não sei se aplica o valor do desconto à vista

        double parcela = total/parcelas;

        IO.println(String.format("Valor total da compra: %.2f", total));
        IO.println(String.format("Parcelado em " + parcelas + " vezes"));
        IO.println(String.format("Valor da parcela: %.2f", parcela));

        try
        {
            Thread.sleep(2000);
        }
        catch (InterruptedException e)
        {
            IO.println("Ocorreu um erro durante o processo.......");
            e.printStackTrace();
        }

        IO.println("Pagamento concluido com sucesso.");
    }
}
