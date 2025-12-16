public class Conta {

    private double saldo;
    private double limite;
    private boolean taxaChequeEspecialCobrada;
    public Conta(double saldoInicial) {
        this.saldo = saldoInicial;
        this.taxaChequeEspecialCobrada = false;
        calcularLimite();

        if(saldoInicial<=500){
            this.limite =50;
        }
        else{
            this.limite = saldoInicial * 0.5;
        }
    }

    public double getSaldo(){
        return saldo;
    }
     public double getLimite(){
        return limite;
    }
    
    public boolean sacar(double valor){
         if(valor<=0){
            return false;
        }
        
        if(valor > saldo + limite){
            return false;
        }
       
            saldo -=valor;
            calcularLimite();
            return true;
        
    }
    
    public boolean deposito (double valorDeposito){
         if(valorDeposito<=0){
            return false;
        }
         if(usandoChequeEspecial()&& !taxaChequeEspecialCobrada){
            double valorUsado = Math.abs(saldo);
            double taxa = valorUsado * 0.20;

            valorDeposito -= taxa;
            taxaChequeEspecialCobrada = true;
         }
            
         saldo +=valorDeposito;
         calcularLimite();

         
         if (saldo >=0){
            taxaChequeEspecialCobrada = false;
         }
         return true;
         }
    public boolean boleto(double valorBoleto){
        return sacar(valorBoleto);
        
    }
    public boolean usandoChequeEspecial(){
            return saldo < 0;


        }
    
    private void calcularLimite() {
        if (saldo <= 500) {
            this.limite = 50;
        } else {
            this.limite = saldo * 0.5;
        }
   
    }
    }
    
    






    
    

