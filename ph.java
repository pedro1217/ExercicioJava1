//exercicio 10//
import java.util.Scanner;
public class ph {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = -1;
        while (option != 0) {
            System.out.println("Menu;");
            System.out.println("1-Mostrar ola ");
            System.out.println("2-Mostrar Bem vindo");
            System.out.println("3-Sair");
             
            option = scanner.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Ola");
                    break;
                case 2:
                    System.out.println("Bem vindo");
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
        }
            
        }
    }
    }

//exercicio 11//
public class ph {
    public static void main(String[] args) {
    int soma = 0;
    for(int ram = 1; ram <= 100; ram++){
    if (ram %2 == 0) {
        soma += ram;}
    }
    System.out.println("A soma dos numeros pares de 1 a 100 é: " + soma);
}
}
//exercicio 12//
public class ph {
    public static void main(String[] args) {
        int positivo = 0;
        int negativo = 0;
        for(ram = 1; ram <= 10; ram++){
        if(numero > 0 ){
            positivo++;
        } else if (numero < 0){
            negativo++;
        }
        }
        System.out.println("quantidade de numeros positivos: " + positivo);
        System.out.println("quantidade de numeros negativos: " + negativo);
        }
    
    }

//exercicio 13//

public class ph {
    public static void main(String[] args) {
        
        for(int ram = 1; ram <= 5; ram++){
            System.out.println("Tabuada do " + ram + ":");
            for(int a = 1; a <= 10; a++){
                int resultado = ram * a;
                System.out.println(ram + " x " + a + "= " +resultado);
            }
          
    }
}

//exercicio 14//
public class ph {
    public static void main(String[] args) {
        double nota1 = 20;
        double nota2 = 80;
        double nota3 = 30;
        double nota4 = 50;
        double nota5 = 90;
        double media = (nota1 + nota2 + nota3 + nota4 + nota5) / 5;
        if(media >= 60){
            System.out.println("Aprovado");
        } else if (media >= 40){
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }
        }
    }
}

//exercicio 15//
import java.util.Scanner;
public class ph {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = -1;
        while (option != 0) {
            System.out.println("1-Mostrar de 1 ate 10;");
            System.out.println("2-Mostrar pares de 1 ate 20 ");
            System.out.println("3-Tabuada do 9");
            System.out.println("0-Sair");
             
            option = scanner.nextInt();
            switch (option) {
                case 1:
                    for(int ram = 1; ram <= 10; ram++){
                        System.out.println(ram);
                    }
                    break;
                case 2:
                    for(int ram = 1; ram <= 20; ram++){
                        if(ram % 2 == 0){
                            System.out.println(ram);
                        }
                    }
                    break;
                case 3 :
                    for(int a = 1; a <= 10; a++){
                        int resultado = 9 * a;
                        System.out.println("9 x " + a + "= " +resultado);
                    }
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            
        }
    }
}

//exercicio 16//
public static void main(String[] args) {
    int numero = 5;
    int fatorial = 1;
    for(int ram = 1; ram <= numero; ram++){
        fatorial *= ram;
    }
    System.out.println("O fatorial de " + numero + " é: " + fatorial);
}

//exercicio 17//
public static void main(String[] args) {
     int contador = 0;
	
	for(int ram = 1; ram <= 100; ram++){
	
	if (ram % 3 == 0){
	contador++;
	
	System.out.println("Quantidade de multiplos de 3: "+contador);
    }
}
}
}

//exercicio 19//
import java.util.Scanner;
public static void main(String[] args) {
canner scanner = new Scanner(System.in);
    int numero = 10;
    int soma = 0;

   while (numero != 0){
   System.out.println("Digite um numero (0 para sair): ");
  numero = scanner.nextInt();
    soma += numero;
   }
    System.out.println("A soma dos numeros digitados é: " + soma);
}

//exercicio 20//
import java.util.Scanner;
public static void main(String[] args) {
Scanner scanner = new scanner(System.in);

int opcao = -1;
while (opcao != 0) {
System.out.println("1- Somar numeros");     
System.out.println("2- Subtrair numeros");
System.out.println("3- multiplicar numeros");
System.out.println("4- Dividir numeros");
System.out.println("0- Sair");
opcao = scanner.nextInt();

if (opcao != 0) {
System.out.println("Digite o primeiro numero: ");
double num1 = scanner.nextDouble();
System.out.println("Digite o segundo numero: ");
double num2 = scanner.nextDouble();

switch (opcao) {
   case 1:
double soma = num1 + num2;
System.out.println("Resultado: " + soma);
}
break;
   case 2:
double subtracao = num1 - num2;
System.out.println("Resultado: " + subtracao);
}
break;
   case 3:
double multiplicacao = num1 * num2;
System.out.println("Resultado: " + multiplicacao);
}
break;
case 4:
 double divisao = num1 / num2;
 System.out.println("Resultado: " + divisao);
}
break;
   default:
System.out.println("Opção inválida. Tente novamente.");
  }
}
  