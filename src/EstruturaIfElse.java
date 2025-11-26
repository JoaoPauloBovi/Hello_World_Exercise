public class EstruturaIfElse {
    public static void main(String[] args) {

        //        && = e lógico (and)
//        || = ou lógico (or)
//        ! = negação lógica (not)


        int idade = 30;

        if (idade >= 18) {
            System.out.println("Você é maior de idade");
        }
        else{
            System.out.println("Você é menor de idade");
        }


        boolean estaChovendo = true;

        if(!estaChovendo){
            System.out.println("Bora sair !");
        }
        else {
            System.out.println("Vamos ficar em casa");
        }


        boolean temDinheiro = true;
        boolean temCartao = true;

        if(temDinheiro && temCartao) {
            System.out.println("Pede um Ifood e um Zé");
        }
        else if (temDinheiro || temCartao){
            System.out.println("Pede só o Ifood");
        }
        else {
            System.out.println("Então nao pede nada");
        }

        // Expressão ternária

        String mensagem = (temDinheiro) ? "Pede um Ifood" : "Não pede nada";
        System.out.println(mensagem);
    }
}
