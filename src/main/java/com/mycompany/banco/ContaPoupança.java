package com.mycompany.banco;

public class ContaPoupança extends Conta{
    
    private double rendimento = 0.005; 
    
    public ContaPoupança(Cliente titular, String numero, String agencia, String banco) {
    super(titular, numero, agencia, banco);
        
        

        
        }

    @Override
    public boolean sacar(double valor) {
        if (valor > getSaldo()) {
            System.out.println("Saque Indisponível. Saldo insuficiente!");
            return false;
        } else {
            setSaldo(getSaldo() - valor);
            return true;
        }
    }
    
public void aplicarRendimento() {
        double valorRendimento = getSaldo() * rendimento;
        
        setSaldo(getSaldo() + valorRendimento);
        
        System.out.println("Rendimento de 0,5% aplicado com sucesso!");
    }
}


