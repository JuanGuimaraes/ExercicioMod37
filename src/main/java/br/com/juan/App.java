package br.com.juan;

import com.google.gson.Gson;

public class App {
	    public static void main(String[] args) {
	        Gson gson = new Gson();
	        Pessoa pessoa = new Pessoa("João", 30);
	        System.out.println(gson.toJson(pessoa));
	    }
	}

	class Pessoa {
	    String nome;
	    int idade;

	    Pessoa(String nome, int idade) {
	        this.nome = nome;
	        this.idade = idade;
	    }
	}
