package com.mycompany.banco;


public class PessoaFisica extends Cliente{
    
    private String cpf;
    
       public PessoaFisica(String nome, String endereco, String cpf) {
        super(nome, endereco);     
         this.cpf = cpf;
       }


    public String getCpf() {
        return cpf;
    }


    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
}
