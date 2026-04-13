package com.mycompany.banco;

public class ContaEspecial extends Conta {
    private double cheque;

public ContaEspecial(Cliente titular, String numero, String agencia, String banco, double cheque) {
        super(titular, numero, agencia, banco);
        this.cheque = cheque;
    }

    @Override
    public boolean sacar(double valor) {
        
        if (valor > getSaldo() + cheque) {
            System.out.println("Saque Indisponível. O valor ultrapassou o cheque Especial!");
            return false;
        } else {
            setSaldo(getSaldo() - valor);
            return true; 
        }
    }
}