package com.example.BackEnd_Consultorio_EstruturaDeDados.utils;

public class TabelaHash<K, V> {
    private No<K, V>[] tabela;
    private int capacidade;
    private int tamanho;
    private final double fatorDeCarga = 0.75;

    private static class No<K, V> {
        K chave;
        V valor;
        No<K, V> proximo;

        public No(K chave, V valor) {
            this.chave = chave;
            this.valor = valor;
            this.proximo = null;
        }
    }

    @SuppressWarnings("unchecked")
    public TabelaHash(int capacidade) {
        this.capacidade = capacidade;
        this.tamanho = 0;
        this.tabela = (No<K, V>[]) new No[capacidade];
    }

    private int hash(K chave) {
        return Math.floorMod(chave.hashCode(), capacidade);
    }

    @SuppressWarnings("unchecked")
    private void redimensionar() {
        int novaCapacidade = capacidade * 2;
        No<K, V>[] novaTabela = (No<K, V>[]) new No[novaCapacidade];

        for (int i = 0; i < capacidade; i++) {
            No<K, V> atual = tabela[i];
            while (atual != null) {
                No<K, V> proximo = atual.proximo;
                int novoIndice = Math.floorMod(atual.chave.hashCode(), novaCapacidade);
                atual.proximo = novaTabela[novoIndice];
                novaTabela[novoIndice] = atual;
                atual = proximo;
            }
        }

        tabela = novaTabela;
        capacidade = novaCapacidade;
    }

    public void put(K chave, V valor) {
        int indice = hash(chave);
        No<K, V> atual = tabela[indice];

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                atual.valor = valor;
                return;
            }
            atual = atual.proximo;
        }

        No<K, V> novo = new No<>(chave, valor);
        novo.proximo = tabela[indice];
        tabela[indice] = novo;
        tamanho++;

        if ((double) tamanho / capacidade > fatorDeCarga) {
            redimensionar();
        }
    }

    public V get(K chave) {
        int indice = hash(chave);
        No<K, V> atual = tabela[indice];

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                return atual.valor;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public boolean contemChave(K chave) {
        return get(chave) != null;
    }

    public boolean remove(K chave) {
        int indice = hash(chave);
        No<K, V> atual = tabela[indice];
        No<K, V> anterior = null;

        while (atual != null) {
            if (atual.chave.equals(chave)) {
                if (anterior == null) {
                    tabela[indice] = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }
                tamanho--;
                return true;
            }
            anterior = atual;
            atual = atual.proximo;
        }
        return false;
    }

    public Object[] obterTodos() {
        Object[] valores = new Object[tamanho];
        int posicao = 0;

        for (int i = 0; i < capacidade; i++) {
            No<K, V> atual = tabela[i];
            while (atual != null) {
                valores[posicao] = atual.valor;
                posicao++;
                atual = atual.proximo;
            }
        }
        return valores;
    }

    public int getTamanho() {
        return tamanho;
    }
}