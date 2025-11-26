public class TrabalhandoComStrings {
    public static void main(String[] args) {

        String nome = "João";
        String nomeDois = "Paulo";
        String sobrenome = "Bovi";

        int tamanhoString = nome.length();
        Boolean saoIguais = nome.equals(nomeDois);
        String nomeCompleto = nome.concat(nomeDois + sobrenome);


        System.out.println("Olá "+ nome.toLowerCase() + " seu nome tem " + tamanhoString + " caracteres");
        System.out.println("Os nomes são iguais: " + saoIguais);
        System.out.println("Nome Completo: " + nomeCompleto);
    }
}
