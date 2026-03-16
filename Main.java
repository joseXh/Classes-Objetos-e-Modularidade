import java.util.ArrayList;
import java.util.List;

class Jogador {
    private String nome;
    private String posicao;
    private int numero;

    public Jogador(String nome, String posicao, int numero) {
        this.nome = nome;
        this.posicao = posicao;
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public int getNumero() {
        return numero;
    }
}

class Premiacao {
    private String titulo;
    private int ano;

    public Premiacao(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }
}

class TimeDeFutebol {
    private String nome;
    private List<Jogador> jogadores;
    private List<Premiacao> premiacoes;

    public TimeDeFutebol(String nome) {
        this.nome = nome;
        jogadores = new ArrayList<>();
        premiacoes = new ArrayList<>();
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
    }

    public void adicionarPremiacao(Premiacao premiacao) {
        premiacoes.add(premiacao);
    }

    public String getNome() {
        return nome;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public List<Premiacao> getPremiacoes() {
        return premiacoes;
    }
}

public class Main {
    public static void main(String[] args) {
        TimeDeFutebol time = new TimeDeFutebol("Time Exemplo");

        Jogador j1 = new Jogador("Neymar", "Atacante", 9);
        Jogador j2 = new Jogador("Carlos Miguel", "Goleiro", 1);

        Premiacao p1 = new Premiacao("Campeonato Paulista", 2022);
        Premiacao p2 = new Premiacao("Copa São Paulo", 2023);

        time.adicionarJogador(j1);
        time.adicionarJogador(j2);

        time.adicionarPremiacao(p1);
        time.adicionarPremiacao(p2);
    }
}