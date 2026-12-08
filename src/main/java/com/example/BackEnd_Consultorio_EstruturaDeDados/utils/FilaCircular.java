package com.example.BackEnd_Consultorio_EstruturaDeDados.utils;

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

    public boolean estaCheia() {
        return this.tamanho == this.capacidade;
    }

    public int getTamanho() {
        return this.tamanho;
    }
}