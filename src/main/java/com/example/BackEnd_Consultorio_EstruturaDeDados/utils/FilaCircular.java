package com.example.BackEnd_Consultorio_EstruturaDeDados.utils;

public class FilaCircular<T> {
    private final T[] elementos;
    private int inicio;
    private int fim;
    private int tamanho;
    private final int capacidade;

    public FilaCircular(int capacidade){
        this.capacidade = capacidade;
        this.inicio = 0;
        this.fim = 0;
        this.tamanho = 0;
        this.elementos = (T[]) new Object[capacidade];
    }

    public boolean enfileirar(T elemento){
        if (this.tamanho == this.capacidade){
            return false;
        }
        elementos[fim] = elemento;
        fim++;
        if(fim == capacidade){
            fim = 0;
        }
        tamanho++;
        return true;
    }

    public T desenfileirar(){
        if(this.tamanho == 0){
            return null;
        }
        T elemento = elementos[inicio];
        elementos[inicio] = null;
        inicio++;
        if(inicio == capacidade){
            inicio = 0;
        }
        tamanho--;
        return elemento;
    }
}
