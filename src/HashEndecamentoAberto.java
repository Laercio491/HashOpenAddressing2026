// Hash com Endereçamento Aberto

public class HashEndecamentoAberto<T> {
    private static final int VAZIO = 0;
    private static final int REMOVIDO = 1;
    private static final int OCUPADO = 2;
    private static final double LOAD_FACTOR = 0.75;
    private HashEntry<T>[] tabela;
    private int tamanho;
    private int numElementos;
    private int comparacoes;

    // ------------------Classe interna para representar cada dado armazenado na
    // tabela hash----------------------
    private static class Dado<T> {
        long key;
        T value;

        Dado(long key, T value) {
            this.key = key;
            this.value = value;
        }
    }

    // ------------------Classe interna para representar cada entrada da tabela
    // hash----------------------
    private static class HashEntry<T> {
        Dado<T> dado;
        int estado;

        HashEntry() {
            this.estado = VAZIO;
        }
    }

    // ------------------Construtor------------------------------------
    public HashEndecamentoAberto(int tamanho) {
        this.tamanho = tamanho;
        tabela = new HashEntry[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new HashEntry<>();
        }
    }

    public HashEndecamentoAberto() {
        this.tamanho = 10; // Tamanho default
        tabela = new HashEntry[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new HashEntry<>();
        }
    }

    // ------------------------------------------------------
    private int funcaoHash(long chave, int i) {
        return (int) ((chave + i) % tamanho);
    }

    // ------------------------------------------------------
    public boolean put(long key, T value) {
        if ((double) numElementos / tamanho >= LOAD_FACTOR) {
            redimensiona();
        }

        Dado<T> dado = new Dado<>(key, value);
        int deslocamento = 0;
        int posicao;
        comparacoes = 0;
        do {
            posicao = funcaoHash(key, deslocamento);
            if (tabela[posicao].estado != OCUPADO) {
                tabela[posicao].dado = dado;
                tabela[posicao].estado = OCUPADO;
                numElementos++;
                return true;
            }
            comparacoes++;
            deslocamento++;
        } while (deslocamento < tamanho);
        return false;
    }// fim funcao put
     // ------------------------------------------------------

    public int containsKey(long chaveBusca) {
        int deslocamento = 0;
        int posicao;
        do {
            posicao = funcaoHash(chaveBusca, deslocamento);
            if (tabela[posicao].estado == VAZIO) {
                return -1;
            }
            if (tabela[posicao].estado == OCUPADO && tabela[posicao].dado.key == chaveBusca) {
                return deslocamento;
            }
            deslocamento++;
        } while (deslocamento < tamanho);
        return -1;
    }

    // ------------------------------------------------------
    private int getIndex(long key) {
        int i = 0;
        int map;
        do {
            map = funcaoHash(key, i);
            if (tabela[map].estado == VAZIO) {
                return -1;
            }
            if (tabela[map].estado == OCUPADO && tabela[map].dado.key == key) {
                return map;
            }
            i++;
        } while (i < tamanho);
        return -1;
    }

    // ------------------------------------------------------
    public boolean deleteHash(long key) {
        int achou = getIndex(key);
        if (achou == -1) {
            return false;
        } else {
            tabela[achou].estado = REMOVIDO;
            return true;
        }
    }

    public void printHash() {
        for (int i = 0; i < tamanho; i++) {
            if (tabela[i].estado == OCUPADO) {
                System.out.printf("[%d] - %d - %s |%n", i, tabela[i].dado.key, tabela[i].dado.value.toString());
            } else {
                System.out.printf("[%d] -___|%n", i);
            }
        }
    }

    private void redimensiona() {
        int novoTamanho = tamanho * 2;
        HashEntry<T>[] novaTabela = new HashEntry[novoTamanho];
        for (int i = 0; i < novoTamanho; i++) {
            novaTabela[i] = new HashEntry<>();
        }

        for (HashEntry<T> entry : tabela) {
            if (entry.estado == OCUPADO) {
                int i = 0;
                int map;
                do {
                    map = (int) ((entry.dado.key + i) % novoTamanho);
                    if (novaTabela[map].estado != OCUPADO) {
                        novaTabela[map].dado = entry.dado;
                        novaTabela[map].estado = OCUPADO;
                        break;
                    }
                    i++;
                } while (i < novoTamanho);
            }
        }

        tabela = novaTabela;
        tamanho = novoTamanho;
    }

}
