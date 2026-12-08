package com.example.BackEnd_Consultorio_EstruturaDeDados.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class FilaCircular<T> {
    private final T[] elementos;
    private int inicio;
    private int fim;
    private int tamanho;
    private final int capacidade;

    @SuppressWarnings("unchecked")
    public FilaCircular(int capacidade) {
        this.capacidade = capacidade;
        this.inicio = 0;
        this.fim = 0;
        this.tamanho = 0;
        this.elementos = (T[]) new Object[capacidade];
    }

    public boolean enfileirar(T elemento) {
        if (this.tamanho == this.capacidade) {
            return false;
        }
        elementos[fim] = elemento;
        fim = (fim + 1) % capacidade;
        tamanho++;
        return true;
    }

    public T desenfileirar() {
        if (this.tamanho == 0) {
            return null;
        }
        T elemento = elementos[inicio];
        elementos[inicio] = null;
        inicio = (inicio + 1) % capacidade;
        tamanho--;
        return elemento;
    }

    public T espiar() {
        if (this.tamanho == 0) {
            return null;
        }
        return elementos[inicio];
    }

    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public List<T> listarTodos() {
        List<T> lista = new ArrayList<>();
        for (int i = 0; i < tamanho; i++) {
            int indice = (inicio + i) % capacidade;
            lista.add(elementos[indice]);
        }
        return lista;
    }

    public boolean contem(Predicate<T> condicao) {
        for (int i = 0; i < tamanho; i++) {
            int indice = (inicio + i) % capacidade;
            if (condicao.test(elementos[indice])) {
                return true;
            }
        }
        return false;
    }

    public boolean remover(Predicate<T> condicao) {
        List<T> restantes = new ArrayList<>();
        boolean removido = false;

        while (!estaVazia()) {
            T atual = desenfileirar();
            if (!removido && condicao.test(atual)) {
                removido = true;
            } else {
                restantes.add(atual);
            }
        }

        for (T item : restantes) {
            enfileirar(item);
        }
        return removido;
    }
}