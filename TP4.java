

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TP4 {

    static Scanner read = new Scanner(System.in);
    static FakeBD meuBanco = new FakeBD();
    static int verificação = 1;
    static int verificaçãoEquipar;

    // a cada 2 rodadas = 1rodada real
    static int rodada = 0;

    public static void main(String[] args) {

        Jogador Jogador1 = new Jogador();
        Jogador Jogador2 = new Jogador();

        File LeituraMãoJogador1 = new File("CartasJogador1.txt");
        File LeituraMãoJogador2 = new File("CartasJogador2.txt");
        LeituraMãoJogador1.delete();
        LeituraMãoJogador2.delete();

        LeituraColeçãodeCartas(Jogador1, Jogador2);
        // Distribuição inicial
        int x = 1;
        while (x <= 2) {
            if (x == 1) {
                Distribuição(LeituraMãoJogador1, x, Jogador1, Jogador2);
            } else {
                if (x == 2) {
                    Distribuição(LeituraMãoJogador2, x, Jogador2, Jogador1);
                } else {
                    System.out.println("erro na chamada do distribue");
                }
            }

            System.out.println("\n________\n");
            x++;
        }
        int y = 1;
        // andamento das rodadas
        while (Jogador1.getVida() > 0 && Jogador2.getVida() > 0) {
            verificaçãoEquipar = 0;
            verificação = 1;
            System.out.println("Vez do Jogador " + y);
            if (y == 1) {
                RestartAtaques(Jogador1);
                if (rodada >= 2) {
                    Distribuição(LeituraMãoJogador1, y, Jogador1, Jogador2);
                }
                while (verificação == 1) {
                    Menu(Jogador1, Jogador2);

                }
                rodada++;
                y++;
            } else {
                if (y == 2) {
                    RestartAtaques(Jogador2);
                    if (rodada >= 2) {
                        Distribuição(LeituraMãoJogador2, y, Jogador2, Jogador1);
                    }
                    while (verificação == 1) {
                        Menu(Jogador2, Jogador1);

                    }
                    rodada++;
                    y--;
                }
            }

        }

    }

    public static void Menu(Jogador jogador, Jogador oponente) {
        System.out.println("\n--------------------------------------------------\n");
        System.out.println("""
                Por favor selecione uma dentre as opcoes
                0- Regras
                1- Posicionar novo monstro no tabuleiro
                2- Equipar um monstro com uma carta de equipamento
                3- Descartar uma carta da mao
                4- Realizar um ataque
                5- Alterar o estado de um monstro (ataque/defesa)
                6- Consultar Cartas
                7- Encerrar Jogada
                """);
        int op = read.nextInt();
        if (op == 0) {
            System.out.println("Em andamento...");
        } else {
            if (op == 1) {
                PosicionarNovoMonstro(jogador);
            } else {
                if (op == 2) {
                    if (verificaçãoEquipar == 0) {
                        EquiparMonstro(jogador);
                    } else {
                        System.out.println("So e possivel equipar um monstro por rodada");
                    }
                    verificaçãoEquipar++;
                } else {
                    if (op == 3) {
                        DescartarCarta(jogador);
                    } else {
                        if (op == 4) {
                            if (rodada > 1) {
                                Atacar(jogador, oponente);
                                System.out.println(
                                        "Voce possui " + jogador.getVida() + " de vida,\n enquanto seu oponente possui "
                                                + oponente.getVida() + " de vida");
                            } else {
                                System.out.println("Os ataques so podem ser efetuados a partir da segunda rodada");
                            }
                        } else {
                            if (op == 5) {
                                AlterarEstado(jogador);
                            } else {
                                if (op == 6) {
                                    System.out.println(
                                            "Deseja consultar todas as suas cartas(1), ou as cartas posicionadas por seu adversario(2)?");
                                    int resposta = read.nextInt();
                                    if (resposta == 1) {
                                        for (int i = 0; i < jogador.getMão().size(); i++) {
                                            System.out.println("\nNome: " + jogador.getMão().get(i).getNome() + ", "
                                                    + jogador.getMão().get(i).getTipo());
                                            System.out.println("Ataque: " + jogador.getMão().get(i).getAtaque());
                                            System.out.println("Defesa: " + jogador.getMão().get(i).getDefesa());
                                            if (jogador.getMão().get(i).isPosição() == true) {
                                                System.out.println("Está posicionada");
                                                if (jogador.getMão().get(i).isEstado() == true) {
                                                    System.out.println("Encontra-se em posicao de ataque");
                                                } else {
                                                    System.out.println("Encontra-se em posicao de defesa");
                                                }
                                            } else {
                                                System.out.println("Não esta posicionada");
                                            }
                                            if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("monstro")) {
                                                if (!jogador.getMão().get(i).getEquipamento().equalsIgnoreCase("")) {
                                                    System.out.println("O monstro encontra-se equipado com "
                                                            + jogador.getMão().get(i).getEquipamento());
                                                }
                                            }
                                        }
                                        System.out.println("\nVoce possui " + jogador.getVida() + " de vida");
                                    } else {
                                        if (resposta == 2) {
                                            for (int i = 0; i < oponente.getMão().size(); i++) {
                                                if (oponente.getMão().get(i).isPosição() == true) {
                                                    System.out.print(oponente.getMão().get(i).getNome() + " ");
                                                    if (oponente.getMão().get(i).isEstado() == true) {
                                                        System.out.println("com " + oponente.getMão().get(i).getAtaque()
                                                                + " de ataque");
                                                    } else {
                                                        System.out.println("com " + oponente.getMão().get(i).getDefesa()
                                                                + " de defesa");
                                                    }
                                                }
                                            }
                                            System.out
                                                    .println("Seu oponente possui " + oponente.getVida() + " de vida");
                                        } else {
                                            System.out.println("Insira uma opcao valida");
                                        }
                                    }
                                } else {
                                    if (op == 7) {
                                        verificação = 0;
                                    } else {
                                        System.out.println("Insira uma opcao valida por gentileza");
                                    }
                                }
                            }
                        }

                    }
                }

            }
        }
    }

    public static void LeituraColeçãodeCartas(Jogador J1, Jogador J2) {
        File arquivoCartas = new File("cartas.csv");

        if (arquivoCartas.exists() && arquivoCartas.canRead()) {

            // SEI que o arquivo existe e eu posso ler!!!
            // vamos marcar o arquivo como LEITURA
            try {
                FileReader marcaLeitura = new FileReader(arquivoCartas);

                BufferedReader buffLeitura = new BufferedReader(marcaLeitura);

                String linha;

                // procedimento para "ler" todas as linhas do arquivo
                do {
                    // ler uma linha do arquivo
                    linha = buffLeitura.readLine();

                    // não vamos processar a última linha (que é IGUAL a null)
                    if (linha != null) {
                        // aqui vamos separar os dados por ","
                        String dadosLinha[] = linha.split(",");

                        if (dadosLinha.length == 5) {
                            // 0 - código, 1 - nome, 2 - preço, 3 - quantidade
                            int atk = Integer.parseInt(dadosLinha[2]);
                            int def = Integer.parseInt(dadosLinha[3]);

                            Carta card = new Carta(dadosLinha[0], dadosLinha[1], atk, def, dadosLinha[4]);
                            meuBanco.insereNovaCarta(card);
                        }
                    }
                } while (linha != null);

            } catch (FileNotFoundException ex) {
                System.err.println("arquivo não existe no caminho espec.");
            } catch (InputMismatchException ex) {
                System.err.println("erro na entrada de dados");
            } catch (IOException ex) {
                System.err.println("Problema na leitura dos dados do arquivo...");
            }

        } else {
            System.out.println("ERRO");
        }

    }

    public static void Distribuição(File arquivo, int númeroJogador, Jogador jogador, Jogador oponente) {

        if (jogador.getMão().size() <= 10) {
            try {
                // aqui marcamos junto ao S.O.
                FileWriter marcaEscrita = new FileWriter(arquivo, true);

                // otim. de escrita dos dados em arquivo
                BufferedWriter bufEscrita = new BufferedWriter(marcaEscrita);

                int númeroDaCarta = 1;
                int limiteDeCartas = 0;
                if (rodada < 2) {
                    limiteDeCartas = 5;
                } else {
                    if (rodada >= 2) {
                        limiteDeCartas = 1;
                    }
                }
                while (númeroDaCarta <= limiteDeCartas) {
                    boolean VerificadorCartaRepetida = false;
                    Carta cartaAleatória = meuBanco.selecionaCartaAleatória();
                    for (int i = 0; i < jogador.getMão().size(); i++) {
                        if (jogador.getMão().get(i).getNome().equalsIgnoreCase(cartaAleatória.getNome())) {
                            VerificadorCartaRepetida = true;
                        }
                    }
                    if (VerificadorCartaRepetida == false) {
                        jogador.AdicionaCartas(cartaAleatória);
                        for (int i = 0; i < meuBanco.getCartas().size(); i++) {
                            if (cartaAleatória.getNome().equalsIgnoreCase(meuBanco.getCartas().get(i).getNome())) {
                                meuBanco.deletaCarta(i);
                            }
                        }
                        bufEscrita.write(
                                "\nCarta recebida\nNome: " + cartaAleatória.getNome() + ", " + cartaAleatória.getTipo()
                                        + "\nDescricao: " + cartaAleatória.getDesc() + "\n" + cartaAleatória.getAtaque()
                                        + " de  Ataque e " + cartaAleatória.getDefesa() + " de Defesa" + "\n");
                        bufEscrita.write("\n-x-x-x-x-x-x-x-x-x-x-x-x-\n");
                        númeroDaCarta++;
                    }
                }
                // OBRIGO que o buffer seja "descarregado"
                bufEscrita.flush();

                // liberando a marca de escrita
                bufEscrita.close();

            } catch (IOException ex) {
                System.err.println("Problema na escrita do arquivo (corrompuido ou utilizado em outro app)");
            }

            System.out.println("nova(s) carta(s) do Jogador " + númeroJogador + ": \n");
            try {
                FileReader marcaLeitura = new FileReader(arquivo);

                BufferedReader buffLeitura = new BufferedReader(marcaLeitura);

                String linha;
                int númerodaLinha = 0;

                // procedimento para "ler" todas as linhas do arquivo
                if (rodada < 2) {
                    do {
                        // ler uma linha do arquivo
                        linha = buffLeitura.readLine();

                        // não vamos processar a última linha (que é IGUAL a null)
                        if (linha != null) {
                            númerodaLinha++;
                            System.out.println(linha);
                            if (númerodaLinha % 7 == 0) {
                                Thread.sleep(500);
                            }
                        }
                    } while (linha != null);
                } else {
                    int contagemCartas = jogador.getMão().size();
                    contagemCartas--;
                    System.out.println("Carta recebida\nNome: " + jogador.getMão().get(contagemCartas).getNome() + ", "
                            + jogador.getMão().get(contagemCartas).getTipo() + "\nDescrição: "
                            + jogador.getMão().get(contagemCartas).getDesc() + "\n"
                            + jogador.getMão().get(contagemCartas).getAtaque() + " de  Ataque e "
                            + jogador.getMão().get(contagemCartas).getDefesa() + " de Defesa" + "\n");
                }

            } catch (FileNotFoundException ex) {
                System.err.println("arquivo não existe no caminho espec.");
            } catch (InputMismatchException ex) {
                System.err.println("erro na entrada de dados");
            } catch (IOException ex) {
                System.err.println("Problema na leitura dos dados do arquivo...");
            } catch (InterruptedException ex) {
                System.out.println("ERRO");
            }
            System.out.println(
                    "Foi disponibilizado em anexo documentos com todas as cartas de ambos os jogadores separadamente");
        } else {
            System.out.println("Numero maximo de cartas atingido");
        }
    }

    public static void PosicionarNovoMonstro(Jogador jogador) {
        int cartasPosicionadas = 0;
        int opçõesDePosicionamento = 0;
        for (int i = 0; i < jogador.getMão().size(); i++) {
            if (jogador.getMão().get(i).isPosição() == true) {
                cartasPosicionadas++;
            } else {
                if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("monstro")) {
                    opçõesDePosicionamento++;
                }
            }
        }
        if (cartasPosicionadas < 5) {
            System.out.println("Seus monstros ainda nao posicionados sao: ");
            for (int i = 0; i < jogador.getMão().size(); i++) {
                if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("monstro")
                        && jogador.getMão().get(i).isPosição() == false) {

                    System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome());
                }

            }
            if (opçõesDePosicionamento == 0) {
                System.out.println("voce nao possui cartas que possam ser posicionadas");
            } else {
                System.out.println("\n\nQual de suas cartas deseja posicionar no tabuleiro (informar número)?");
                int resposta = read.nextInt() - 1;
                if (resposta <= jogador.getMão().size() && resposta >= 0) {
                    if (jogador.getMão().get(resposta).isPosição() == true) {
                        System.out.println(jogador.getMão().get(resposta).getNome() + " já esta posicionado");
                    } else {
                        if (jogador.getMão().get(resposta).getTipo().equalsIgnoreCase("equipamento")) {
                            System.out.println(jogador.getMão().get(resposta).getNome()
                                    + " é um equipamento, apenas monstros podem ser posicionados");
                        } else {
                            jogador.getMão().get(resposta).setPosição(true);

                            System.out.println("Em qual estado deseja posicioná-la?\n1- ataque\n2- defesa");
                            int respost = read.nextInt();
                            if (respost == 1) {
                                jogador.getMão().get(resposta).setEstado(true);
                            } else {
                                if (respost == 2) {
                                    jogador.getMão().get(resposta).setEstado(false);
                                } else {
                                    System.out.println("insira uma opcao valida");
                                }
                            }
                            System.out.println(jogador.getMão().get(resposta).getNome() + " foi posicionado");
                        }
                    }
                } else {
                    System.out.println("por favor insira o numero de uma de suas cartas");
                }
            }
        } else {
            System.out.println("limite de Cartas posicinadas atingido");
        }

    }

    public static void EquiparMonstro(Jogador jogador) {
        int contadorDeEquipamentos = 0;
        System.out.println("Seus equipamentos são: \n");
        for (int i = 0; i < jogador.getMão().size(); i++) {
            if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("equipamento")) {
                contadorDeEquipamentos++;
                System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome());
            }
        }
        if (contadorDeEquipamentos == 0) {
            System.out.println("Você nao possui equipamentos :(");
        } else {
            System.out.println("Qual o numero do equipamento que deseja utilizar?");
            int resposta = read.nextInt() - 1;
            if (resposta <= jogador.getMão().size() && resposta >= 0) {

                if (resposta <= jogador.getMão().size() && resposta >= 0) {
                    if (resposta <= jogador.getMão().size()) {
                        if (jogador.getMão().get(resposta).getTipo().equalsIgnoreCase("equipamento")) {
                            System.out.println("Seus monstros são: \n");
                            for (int i = 0; i < jogador.getMão().size(); i++) {
                                if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("monstro")) {

                                    System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome());
                                }

                            }
                            System.out.println("Qual o numero da carta que deseja equipar?");
                            int monstroEquipado = read.nextInt() - 1;
                            if (monstroEquipado <= jogador.getMão().size()) {
                                if (jogador.getMão().get(monstroEquipado).getTipo().equalsIgnoreCase("monstro")) {
                                    jogador.getMão().get(monstroEquipado).setEquipamento(
                                            jogador.getMão().get(resposta).getAtaque(),
                                            jogador.getMão().get(resposta).getDefesa(),
                                            jogador.getMão().get(resposta).getNome());
                                    jogador.getMão().removeElementAt(resposta);
                                    System.out.println("Equipado");
                                } else {
                                    System.out.println("Apenas monstros podem ser equipados");
                                }

                            } else {
                                System.out.println("Carta não encontrada");
                            }
                        } else {
                            System.out.println("por favor, selecione um equipamento");
                        }
                    } else {
                        System.out.println("por favor insira um numero valido");
                    }
                }
            }
        }
    }

    public static void DescartarCarta(Jogador jogador) {
        System.out.println("Suas cartas sao: ");
        for (int i = 0; i < jogador.getMão().size(); i++) {

            System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome());

        }

        System.out.println("Qual carta deseja descartar?");
        int resposta = read.nextInt() - 1;
        if (resposta <= jogador.getMão().size() && resposta >= 0) {

            System.out.println(jogador.getMão().get(resposta).getNome() + " foi descartada");
            jogador.getMão().removeElementAt(resposta);
        } else {
            System.out.println("insira um numero valido");
        }

    }

    public static void Atacar(Jogador jogador, Jogador oponente) {
        System.out.println("Apenas monstros posicionados em modo de ataque podem atacar");
        System.out.println("Seus monstros em posicao de ataque são: \n");
        for (int i = 0; i < jogador.getMão().size(); i++) {
            if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("monstro")
                    && jogador.getMão().get(i).isPosição() == true) {
                System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome() + ", "
                        + jogador.getMão().get(i).getAtaque() + " de ataque");
            } else {
                if (jogador.getMão().get(i).isEstado() == true) {
                    System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome() + ", "
                            + jogador.getMão().get(i).getDefesa() + " de defesa");
                }
            }
        }
        System.out.println("Qual carta deseja utilizar para o ataque?");
        int cartaAtacante = read.nextInt() - 1;
        int MonstrosAdversários = 0;
        if (cartaAtacante <= jogador.getMão().size() && cartaAtacante >= 0
                && jogador.getMão().get(cartaAtacante).getAtqueEfetuado() == 0) {
            for (int i = 0; i < oponente.getMão().size(); i++) {
                if (oponente.getMão().get(i).isPosição() == true) {
                    MonstrosAdversários++;
                }
            }
            if (MonstrosAdversários > 0) {
                System.out.println("Qual das cartas adversarias deseja atacar?");
                for (int i = 0; i < oponente.getMão().size(); i++) {
                    if (oponente.getMão().get(i).getTipo().equalsIgnoreCase("monstro")
                            && oponente.getMão().get(i).isPosição() == true) {
                        if (oponente.getMão().get(i).isEstado() == true) {
                            System.out.println((i + 1) + "- " + oponente.getMão().get(i).getNome() + ", "
                                    + oponente.getMão().get(i).getAtaque() + " pontos (posicionado em ataque)");
                        } else {
                            System.out.println((i + 1) + "- " + oponente.getMão().get(i).getNome() + ", "
                                    + oponente.getMão().get(i).getDefesa() + " pontos (posicionado em defesa)");
                        }
                    }
                }
                int cartaAtacada = read.nextInt() - 1;
                if (cartaAtacada <= oponente.getMão().size() && cartaAtacada >= 0) {
                    if (oponente.getMão().get(cartaAtacada).isEstado() == true) {
                        if (jogador.getMão().get(cartaAtacante).getAtaque() > oponente.getMão().get(cartaAtacada)
                                .getAtaque()) {
                            int Dano = jogador.getMão().get(cartaAtacante).getAtaque()
                                    - oponente.getMão().get(cartaAtacada).getAtaque();
                            oponente.setVida(oponente.getVida() - Dano);
                        } else {
                            if (jogador.getMão().get(cartaAtacante).getAtaque() < oponente.getMão().get(cartaAtacada)
                                    .getAtaque()) {
                                int Dano = oponente.getMão().get(cartaAtacada).getAtaque()
                                        - jogador.getMão().get(cartaAtacante).getAtaque();
                                jogador.setVida(jogador.getVida() - Dano);
                            } else {
                                if (jogador.getMão().get(cartaAtacante).getAtaque() == oponente.getMão()
                                        .get(cartaAtacada).getAtaque()) {
                                    System.out.println("Ambos possuem os mesmos pontos de ataque, logo nada acontece");
                                }
                            }
                        }
                        System.out.println("Ataque efetuado");
                        jogador.getMão().get(cartaAtacante)
                                .setAtqueEfetuado(jogador.getMão().get(cartaAtacante).getAtqueEfetuado() + 1);
                    } else {
                        if (oponente.getMão().get(cartaAtacada).isEstado() == false) {
                            if (jogador.getMão().get(cartaAtacante).getAtaque() > oponente.getMão().get(cartaAtacada)
                                    .getDefesa()) {
                                System.out.println("O(a) " + oponente.getMão().get(cartaAtacada).getNome()
                                        + " do oponente foi eliminado(a)");
                                oponente.getMão().removeElementAt(cartaAtacada);
                                // System.out.println("Voce infilngiu "+Dano+" de Dano na vida do seu
                                // oponente");
                                // oponente.setVida(oponente.getVida()-Dano);
                            } else {
                                if (jogador.getMão().get(cartaAtacante).getAtaque() < oponente.getMão()
                                        .get(cartaAtacada).getDefesa()) {
                                    int Dano = oponente.getMão().get(cartaAtacada).getDefesa()
                                            - jogador.getMão().get(cartaAtacante).getAtaque();
                                    System.out.println(
                                            "Como a defesa do adversario era maior que seu ataque, voce recebeu " + Dano
                                                    + " de dano");
                                    jogador.setVida(jogador.getVida() - Dano);
                                }
                            }
                        }

                    }
                }
            } else {
                System.out.println(
                        "Uma vez que nao ha monstros adversarios posicionados, o ataque sera diretamente ao adversario");
                oponente.setVida(oponente.getVida() - jogador.getMão().get(cartaAtacante).getAtaque());
            }
        } else {
            if (jogador.getMão().get(cartaAtacante).getAtqueEfetuado() != 0) {
                System.out.println("Uma mesma carta pode efetuar apenas um ataque por rodada");
            } else {
                System.out.println("Insira uma opcao valida");
            }
        }
    }

    public static void AlterarEstado(Jogador jogador) {
        int monstrosPosicionados = 0;
        System.out.println("Seus monstros posicionados são: \n");
        for (int i = 0; i < jogador.getMão().size(); i++) {
            if (jogador.getMão().get(i).getTipo().equalsIgnoreCase("monstro")
                    && jogador.getMão().get(i).isPosição() == true) {
                String estado;
                if (jogador.getMão().get(i).isEstado() == true) {
                    estado = "ataque";
                } else {
                    estado = "defesa";
                }
                monstrosPosicionados++;
                System.out.println((i + 1) + "- " + jogador.getMão().get(i).getNome() + " posicao de " + estado);
            }
        }
        if (monstrosPosicionados > 0) {

            System.out.println("De qual carta deseja alterar o estado?");
            int resposta = read.nextInt() - 1;
            if (jogador.getMão().get(resposta).getAtqueEfetuado() == 0) {
                if (resposta <= jogador.getMão().size() && resposta >= 0) {
                    if (jogador.getMão().get(resposta).isEstado() == false) {
                        jogador.getMão().get(resposta).setEstado(true);
                    } else {
                        jogador.getMão().get(resposta).setEstado(false);
                    }
                }
            } else {
                System.out.println("Um monstro so pode efetuar um ataque por rodada");
            }
        } else {
            System.out.println("Voce nao possui monstros posicionados");
        }
    }

    public static void RestartAtaques(Jogador jogador) {
        for (int i = 0; i < jogador.getMão().size(); i++) {
            jogador.getMão().get(i).setAtqueEfetuado(0);
        }
    }

}
