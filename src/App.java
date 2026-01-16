public class App {
    public static void main(String[] args) throws Exception {
        
        //Declaraão de Variável - tipo nome = valor
        //Tipo primitivo
        //Variáveis do tipo Inteiro
        byte numeroPequeno = 127;
        short numeroMedio = 32767;
        int numeroMaior = 2147483647;
        long numeroEnorme = 922337203685477000l;

        //Variavéis do tipo Ponto Flutuante
        float peso = 90.2f;
        double pi = 3.1433333333333333333;


        //Variavéis do tipo Caractere 
        char especial = '@';
        
        //Variavéis do Booleano
        boolean estouComFome = false;

        //Tipo não primitivo
        String frase = "Meu nome é Daniel";
        
        System.out.println(numeroPequeno);
        System.out.println(numeroMedio);
        System.out.println(numeroMaior);
        System.out.println(numeroEnorme);
        System.out.println(peso);
        System.out.println(pi);
        System.out.println(especial);
        System.out.println(estouComFome);
        System.out.println(frase);

    }
}
