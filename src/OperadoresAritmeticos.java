public class OperadoresAritmeticos {
    public static void main(String[] args) {

        double pao = 10.50;
        double queijo = 7.00;
        double acucar = 1.0;
        double desconto = 5.0;
        int totalDiasMes = 30;


        double valorTotal = pao + queijo + acucar;
        double valorTotalComDesconto = valorTotal - desconto;
        double valorTotalDividido = valorTotalComDesconto / 2;
        double valorTotalMensal = valorTotalComDesconto * totalDiasMes;


        System.out.println("Valor Total = R$" + valorTotalMensal);

    }
}
