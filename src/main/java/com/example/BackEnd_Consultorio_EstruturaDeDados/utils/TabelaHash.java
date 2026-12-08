package com.example.BackEnd_Consultorio_EstruturaDeDados.utils;

import java.util.ArrayList;
import java.util.List;

public class TabelaHash<K, V> {
    private ArrayList<No>[] tabela;
    private int capacidade;
    private int tamanho;
    private final double fatorDeCarga = 0.75;

    private class No {
        K chave;
        V valor;

        public No(K chave, V valor) {
            this.chave = chave;
            this.valor = valor;
        }
    }

    @SuppressWarnings("unchecked")
    public TabelaHash(int capacidade) {
        this.capacidade = capacidade;
        this.tamanho = 0;
        tabela = new ArrayList[capacidade];

        for (int i = 0; i < capacidade; i++) {
            tabela[i] = new ArrayList<>();
        }
    }

    private int hash(K chave) {
        return Math.floorMod(chave.hashCode(), capacidade);
    }

    @SuppressWarnings("unchecked")
    private void redimensionar() {
        int novaCapacidade = capacidade * 2;
        ArrayList<No>[] novaTabela = new ArrayList[novaCapacidade];

        for (int i = 0; i < novaCapacidade; i++) {
            novaTabela[i] = new ArrayList<>();
        }
        for (int i = 0; i < capacidade; i++) {
            for (No atual : tabela[i]) {
                int novoIndice = Math.floorMod(atual.chave.hashCode(), novaCapacidade);
                novaTabela[novoIndice].add(atual);
            }
        }
        tabela = novaTabela;
        capacidade = novaCapacidade;
    }

    public void put(K chave, V valor) {
        int indice = hash(chave);

        for (No atual : tabela[indice]) {
            if (atual.chave.equals(chave)) {
                atual.valor = valor;
                return;
            }
        }
        tabela[indice].add(new No(chave, valor));
        tamanho++;

        if ((double) tamanho / capacidade > fatorDeCarga) {
            redimensionar();
        }
    }

    public V get(K chave) {
        int indice = hash(chave);

        for (No atual : tabela[indice]) {
            if (atual.chave.equals(chave)) {
                return atual.valor;
            }
        }
        return null;
    }

    public boolean contemChave(K chave) {
        return get(chave) != null;
    }

    public boolean remove(K chave) {
        int indice = hash(chave);

        for (int i = 0; i < tabela[indice].size(); i++) {
            if (tabela[indice].get(i).chave.equals(chave)) {
                tabela[indice].remove(i);
                tamanho--;
                return true;
            }
        }
        return false;
    }

    public List<V> listarTodos() {
        List<V> valores = new ArrayList<>();
        for (int i = 0; i < capacidade; i++) {
            for (No atual : tabela[i]) {
                valores.add(atual.valor);
            }
        }
        return valores;
    }

    public int getTamanho() {
        return tamanho;
    }
}