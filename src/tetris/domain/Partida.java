package tetris.domain;

import java.io.Serializable;

public class Partida implements Serializable {

    private final Jogador jogador;
    private final Tabuleiro tabuleiro;
    private final SistemaPontuacao sistemaPontuacao;
    private Tetromino pecaAtual;
    private boolean gameOver = false;

    public Partida(Jogador jogador) {
        this.jogador = jogador;
        this.tabuleiro = new Tabuleiro();
        this.sistemaPontuacao = new SistemaPontuacao();
        this.pecaAtual = Tetromino.gerarAleatorio();
        this.pecaAtual.setPosicao(new Posicao(4, 0)); // início visível
    }

    public void tick() {
        if (gameOver) return;

        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                pecaAtual.getPosicao().moverParaBaixo()
        );

        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        } else {
            tabuleiro.fixarPeca(pecaAtual);
            int linhas = tabuleiro.eliminarLinhasCompletas();
            sistemaPontuacao.adicionarLinhas(linhas);
            pecaAtual = Tetromino.gerarAleatorio();
            pecaAtual.setPosicao(new Posicao(4, 0));
            if (!tabuleiro.posicaoValida(pecaAtual)) gameOver = true;
        }
    }

    // Movimento lateral
    public void moverEsquerda() {
        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                new Posicao(pecaAtual.getPosicao().getX() - 1, pecaAtual.getPosicao().getY())
        );
        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        }
    }

    public void moverDireita() {
        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                new Posicao(pecaAtual.getPosicao().getX() + 1, pecaAtual.getPosicao().getY())
        );
        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        }
    }

    // Movimento rápido para baixo
    public void moverBaixoManual() {
        Tetromino temp = pecaAtual.cloneComNovaPosicao(
                pecaAtual.getPosicao().moverParaBaixo()
        );
        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        } else {
            tabuleiro.fixarPeca(pecaAtual);
            int linhas = tabuleiro.eliminarLinhasCompletas();
            sistemaPontuacao.adicionarLinhas(linhas);
            pecaAtual = Tetromino.gerarAleatorio();
            pecaAtual.setPosicao(new Posicao(4, 0));
            if (!tabuleiro.posicaoValida(pecaAtual)) gameOver = true;
        }
    }

    // 🔹 Novo método: rotacionar peça atual
    public void rotacionarPeca() {
        Tetromino temp = pecaAtual.cloneRotacionado();
        if (tabuleiro.posicaoValida(temp)) {
            pecaAtual = temp;
        }
    }

    // Getters
    public boolean isGameOver() { return gameOver; }
    public Jogador getJogador() { return jogador; }
    public Tabuleiro getTabuleiro() { return tabuleiro; }
    public SistemaPontuacao getSistemaPontuacao() { return sistemaPontuacao; }
    public Tetromino getPecaAtual() { return pecaAtual; }
}
