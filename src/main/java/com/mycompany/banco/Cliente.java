package com.mycompany.banco;

public abstract class Cliente {
    private String nome;
    private String endereco;

    public Cliente(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        
      
    }
    public String getEndereco() {
    return endereco;
}
    

    public String getNome() {
    return nome;
}
}