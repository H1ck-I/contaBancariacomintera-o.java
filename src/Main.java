import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
   Conta conta= new Conta(0);
   
   int opcao;
  while (true){
    System.out.println();
    System.out.println("Escolha uma das ações abaixo: \n 1 - Consultar saldo\r\n" +
              "2 - Consultar limite do cheque especial\r\n" +
              "3 - Depositar dinheiro\r\n" + 
              "4 - Sacar dinheiro\r\n" + 
              "5 - Pagar boleto\r\n" + 
              "6 - Verificar se está usando cheque especial\r\n" + 
              "0 - Sair ");
    opcao =sc.nextInt();
   switch (opcao){

    
   
    case 1: System.out.printf("O saldo é de: %.2f%n",conta.getSaldo());
            break;
    
    
    
    case 2: System.out.printf("O limite é de: %.2f%n", conta.getLimite());
            break;
   
   
    case 3: System.out.print("Digite o valor do depósito: ");
            double valor = sc.nextDouble();
            if(!conta.deposito(valor)){
                System.out.println("valor invalido.");
            }
           
            else{
            System.out.printf("Deposito no valor de: %.2f%n",valor);
            
            }
            break;
    
    
    case 4: System.out.println("informe o valor do saque:");
            valor = sc.nextDouble();

            
            if(!conta.sacar(valor)){
                System.out.println("saque invalido.");
            }
            else{
                System.out.printf("saque no valor de: %.2f%n",valor);
            }
            break;
    
            

    case 5: System.out.println("informe o valor do boleto: %n");
            valor = sc.nextDouble();

            if(!conta.boleto(valor)){
                System.out.println("valor indisponivel.");
            }
            
            else{
                System.out.printf("boleto pago no valor de: %.2f%n",valor);
            }
            break;
    


    case 6: if(conta.usandoChequeEspecial()){
                System.out.println("A conta esta usando o cheque especial.");
            }
            else{
                System.out.println("A conta não esta usando o cheque especial.");
            }
            break;
    
    
    case 0: System.out.println("obrigado, volte sempre.");
    sc.close();
    return;
        }
    


    }
}
    
   }
    
