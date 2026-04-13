package com.mycompany.banco;


public class ContaCorrente extends Conta{

        public ContaCorrente(Cliente titular, String numero, String agencia, String banco) {
        super(titular, numero, agencia, banco);
        

        }
     @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O Saldo está zerado!");
            return false;
            
        }else if (valor > getSaldo()) {
            System.out.println("Saque Indisponível. Saldo insuficiente!");
            return false;
        } else {
            setSaldo(getSaldo() - valor);
            return true;
        }
    }
   
        
}
