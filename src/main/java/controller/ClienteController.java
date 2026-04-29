package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class ClienteController {
	private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	private Gson gson = new Gson();
	private String tokenSessao;
	
	public ClienteController() {
		super();
	}
	
	public void cadastrarCliente(Socket socket) {
		try {
			PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
			JsonObject request = new JsonObject();
			String usuario;
			String nome;
			String senha;
			
			System.out.println("Digite o nome");
			nome = br.readLine();
			
			System.out.println("Digite o nome de usuario");
			usuario = br.readLine();
			
			System.out.println("digite sua senha");
			senha = br.readLine();
			
			request.addProperty("op", "cadastrarUsuario");
			request.addProperty("nome", nome);
			request.addProperty("usuario", usuario);
			request.addProperty("senha", senha);
			
			saida.println(gson.toJson(request));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void logarUsuario(Socket socket) {
		try {
			PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
			JsonObject request = new JsonObject();
			String usuario;
			String senha;
			
			System.out.println("Digite o nome de usuario");
			usuario = br.readLine();
			
			System.out.println("digite sua senha");
			senha = br.readLine();
			
			request.addProperty("op", "login");
			request.addProperty("usuario", usuario);
			request.addProperty("senha", senha);
			
			saida.println(gson.toJson(request));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Método auxiliar para salvar o token recebido no ClienteView
	public void setTokenSessao(String tokenSessao) {
		this.tokenSessao = tokenSessao;
	}

	public void logout(Socket socket) {
		try {
			PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
			JsonObject request = new JsonObject();
			
			request.addProperty("op", "logout");
			request.addProperty("token", tokenSessao); // Manda o token
			
			saida.println(gson.toJson(request));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void consultarUsuario(Socket socket) {
		try {
			PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
			JsonObject request = new JsonObject();
			
			request.addProperty("op", "consultarUsuario");
			request.addProperty("token", tokenSessao);
			
			saida.println(gson.toJson(request));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void atualizarUsuario(Socket socket) {
		try {
			PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
			JsonObject request = new JsonObject();
			
			System.out.println("Digite o novo nome");
			String nome = br.readLine();
			
			System.out.println("Digite a nova senha");
			String senha = br.readLine();
			
			request.addProperty("op", "atualizarUsuario");
			request.addProperty("token", tokenSessao);
			request.addProperty("nome", nome);
			request.addProperty("senha", senha);
			
			saida.println(gson.toJson(request));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void deletarUsuario(Socket socket) {
		try {
			PrintWriter saida = new PrintWriter(socket.getOutputStream(),true);
			JsonObject request = new JsonObject();
			
			System.out.println("Para deletar sua conta, confirme seu nome:");
			String nome = br.readLine();
			
			System.out.println("Confirme sua senha:");
			String senha = br.readLine();
			
			request.addProperty("op", "deletarUsuario");
			request.addProperty("token", tokenSessao);
			request.addProperty("nome", nome);
			request.addProperty("senha", senha);
			
			saida.println(gson.toJson(request));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
