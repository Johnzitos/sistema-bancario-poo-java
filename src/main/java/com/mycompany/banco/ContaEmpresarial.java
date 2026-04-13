package com.mycompany.banco;

public class ContaEmpresarial extends ContaEspecial {
    private String pessoa = "Pessoa Jurídica";

    public ContaEmpresarial(Cliente titular, String numero, String agencia, String banco, double cheque) {

        super(titular, numero, agencia, banco, cheque);
    }

    public boolean validacao(String ps) {
        if (ps.equals(pessoa)) {
            System.out.println("O cliente é " + pessoa);
            return true;
        }
        System.out.println("O cliente não é " + pessoa);
        return false;
    }
    
    public String getPessoa() {
        return pessoa;
    }

    public void setPessoa(String pessoa) {
        this.pessoa = pessoa;
    }
}