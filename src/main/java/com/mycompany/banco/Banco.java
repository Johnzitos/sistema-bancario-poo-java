package com.mycompany.banco;

import java.util.Scanner;
import java.util.ArrayList;

public class Banco {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<Cliente>();
        ArrayList<Conta> contas = new ArrayList<Conta>();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Banco ===");
            System.out.println("1 - Cadastrar Titular");
            System.out.println("2 - Cadastrar Conta");
            System.out.println("3 - Sacar");
            System.out.println("4 - Depositar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Ver Saldo");
            System.out.println("7 - Ver Dados da Conta");
            System.out.println("8 - Aplicar Rendimento (Poupança)");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = leitor.nextInt();

            if (opcao == 1) {
                leitor.nextLine();
                System.out.println("Tipo de Cliente: 1 - Pessoa Física | 2 - Pessoa Jurídica");
                int tipoCliente = leitor.nextInt();
                leitor.nextLine();

                System.out.print("Nome: ");
                String nome = leitor.nextLine();
                System.out.print("Endereço: ");
                String endereco = leitor.nextLine();

                if (tipoCliente == 1) {
                    System.out.print("CPF: ");
                    String cpf = leitor.nextLine();
                    clientes.add(new PessoaFisica(nome, endereco, cpf));
                    System.out.println("Titular Pessoa Física cadastrado!");
                } else if (tipoCliente == 2) {
                    System.out.print("CNPJ: ");
                    String cnpj = leitor.nextLine();
                    clientes.add(new PessoaJuridica(nome, endereco, cnpj));
                    System.out.println("Titular Pessoa Jurídica cadastrado!");
                } else {
                    System.out.println("Opção de cliente inválida.");
                }
            } else if (opcao == 2) {
                leitor.nextLine();

                System.out.print("CPF ou CNPJ titular: ");
                String docBusca = leitor.nextLine();
                Cliente titularEncontrado = null;

                for (Cliente c : clientes) {
                    if (c.getClass() == PessoaFisica.class) {
                        PessoaFisica pf = (PessoaFisica) c;
                        if (pf.getCpf().equals(docBusca)) {
                            titularEncontrado = c;
                            break;
                        }
                    } else if (c.getClass() == PessoaJuridica.class) {
                        PessoaJuridica pj = (PessoaJuridica) c;
                        if (pj.getCnpj().equals(docBusca)) {
                            titularEncontrado = c;
                            break;
                        }
                    }
                }

                if (titularEncontrado != null) {
                    System.out.print("Número: ");
                    String num = leitor.nextLine();
                    System.out.print("Agência: ");
                    String ag = leitor.nextLine();
                    System.out.print("Banco: ");
                    String bc = leitor.nextLine();

                    System.out.println("Qual tipo de conta? 1-Corrente | 2-Poupança | 3-Especial | 4-Empresarial");
                    int tipoConta = leitor.nextInt();
                    leitor.nextLine();

                    if (tipoConta >= 1 && tipoConta <= 3) {
                        if (titularEncontrado.getClass() == PessoaFisica.class) {
                            if (tipoConta == 1) {
                                contas.add(new ContaCorrente(titularEncontrado, num, ag, bc));
                                System.out.println("Conta Corrente criada!");
                            } else if (tipoConta == 2) {
                                contas.add(new ContaPoupança(titularEncontrado, num, ag, bc));
                                System.out.println("Conta Poupança criada!");
                            } else if (tipoConta == 3) {
                                System.out.print("Qual o limite do cheque especial? ");
                                double cheque = leitor.nextDouble();
                                contas.add(new ContaEspecial(titularEncontrado, num, ag, bc, cheque));
                                System.out.println("Conta Especial criada!");
                            }
                        } else {
                            System.out.println("Erro: Estas contas sao destinadas apenas a Pessoas Fisicas.");
                        }
                    } else if (tipoConta == 4) {
                        if (titularEncontrado.getClass() == PessoaJuridica.class) {
                            System.out.print("Qual o limite do cheque especial? ");
                            double cheque = leitor.nextDouble();
                            contas.add(new ContaEmpresarial(titularEncontrado, num, ag, bc, cheque));
                            System.out.println("Conta Empresarial criada!");
                        } else {
                            System.out.println("Erro: Conta Empresarial e exclusiva para Pessoas Juridicas.");
                        }
                    } else {
                        System.out.println("Tipo de conta invalido.");
                    }
                } else {
                    System.out.println("Titular não encontrado!");
                }
            } else if (opcao == 3) {
                leitor.nextLine();
                System.out.println("Digite o numero da sua conta:");
                String numeroBusca = leitor.nextLine();
                Conta numeroEncontrado = null;

                for (Conta c : contas) {
                    if (c.getNumero().equals(numeroBusca)) {
                        numeroEncontrado = c;
                        break;
                    }
                }

                if (numeroEncontrado != null) {
                    System.out.print("Valor saque: ");
                    double valor = leitor.nextDouble();
                    if (numeroEncontrado.sacar(valor)) {
                        System.out.println("Sucesso!");
                    } else {
                        System.out.println("Erro ao realizar o saque!");
                    }
                } else {
                    System.out.println("Conta não encontrada!");
                }
            } else if (opcao == 4) {
                leitor.nextLine();
                System.out.println("Digite o numero da sua conta:");
                String numeroBusca = leitor.nextLine();
                Conta numeroEncontrado = null;

                for (Conta c : contas) {
                    if (c.getNumero().equals(numeroBusca)) {
                        numeroEncontrado = c;
                        break;
                    }
                }

                if (numeroEncontrado != null) {
                    System.out.print("Valor de deposito: ");
                    double valor = leitor.nextDouble();
                    if (numeroEncontrado.depositar(valor)) {
                        System.out.println("Sucesso!");
                    }
                } else {
                    System.out.println("Conta não encontrada!");
                }
            } else if (opcao == 5) {
                leitor.nextLine();
                System.out.print("Conta de Origem: ");
                String origem = leitor.nextLine();

                Conta cOrigem = null;
                for (Conta c : contas) {
                    if (c.getNumero().equals(origem)) {
                        cOrigem = c;
                    }
                }

                if (cOrigem != null) {
                    System.out.print("Conta destino: ");
                    String destino = leitor.nextLine();

                    Conta cDestino = null;
                    for (Conta c : contas) {
                        if (c.getNumero().equals(destino)) {
                            cDestino = c;
                        }
                    }

                    if (cDestino != null) {
                        if (cOrigem != cDestino) {
                            System.out.print("Valor de transferencia: ");
                            double valor = leitor.nextDouble();
                            if (cOrigem.transferirDinheiro(valor, cDestino)) {
                                System.out.println("Sucesso!");
                            } else {
                                System.out.println("Transferencia não realizada!");
                            }
                        } else {
                            System.out.println("O número das contas são iguais!");
                        }
                    } else {
                        System.out.println("Conta de Destino não encontrada!");
                    }
                } else {
                    System.out.println("Conta de Origem não encontrada!");
                }
            } else if (opcao == 6) {
                leitor.nextLine();
                System.out.println("Digite o numero da sua conta:");
                String numeroBusca = leitor.nextLine();
                Conta numeroEncontrado = null;

                for (Conta c : contas) {
                    if (c.getNumero().equals(numeroBusca)) {
                        numeroEncontrado = c;
                        break;
                    }
                }
                if (numeroEncontrado != null) {
                    System.out.println("Saldo: " + numeroEncontrado.getSaldo());
                }
            } else if (opcao == 7) {
                leitor.nextLine();
                System.out.println("Digite o numero da sua conta:");
                String numeroBusca = leitor.nextLine();
                Conta numeroEncontrado = null;

                for (Conta c : contas) {
                    if (c.getNumero().equals(numeroBusca)) {
                        numeroEncontrado = c;
                        break;
                    }
                }
                if (numeroEncontrado != null) {
                    System.out.println(numeroEncontrado.getTitular().getNome() + " | " + numeroEncontrado.getNumero() + " | " + numeroEncontrado.getAgencia() + " | " + numeroEncontrado.getSaldo());
                }
            } else if (opcao == 8) {
                leitor.nextLine();
                System.out.println("Digite o numero da sua conta:");
                String numeroBusca = leitor.nextLine();
                Conta numeroEncontrado = null;

                for (Conta c : contas) {
                    if (c.getNumero().equals(numeroBusca)) {
                        numeroEncontrado = c;
                        break;
                    }
                }

                if (numeroEncontrado != null) {
                    if (numeroEncontrado.getClass() == ContaPoupança.class) {
                        ContaPoupança cp = (ContaPoupança) numeroEncontrado;
                        cp.aplicarRendimento();
                    } else {
                        System.out.println("Operação Negada!");
                    }
                } else {
                    System.out.println("Conta não encontrada!");
                }
            }
        }
    }
}