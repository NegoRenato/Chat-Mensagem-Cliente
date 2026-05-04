package view;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

import com.google.gson.JsonObject;

import controller.ClienteController;

public class ClienteView {
	public static void main(String[] args) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Socket clientSocket = null;
		ClienteController clienteController = new ClienteController();

		try {
			System.out.println("Digite o ip do Servidor");
			String serverIp = br.readLine();
			
			System.out.println("-----------------------------------------------");
			System.out.println("Digite a porta do Servidor");
			int porta = Integer.parseInt(br.readLine());
			
			System.out.println("-----------------------------------------------");
			System.out.println("Tentando conectar com host " + serverIp + " na porta " + porta);
			System.out.println("-----------------------------------------------");
			
			clientSocket = new Socket(serverIp, porta);
			BufferedReader entrada = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			
			System.out.println("conectado ao server");
			while(true) {
				String stringResponse = null;
				String Token = null;
				
				System.out.println("----------------------------------------------------------------");
				System.out.println("Digite o numero de acordo com a opcão que voce deseja executar");
				System.out.println("----------------------------------------------------------------");
				System.out.println(" 1 - CadastrarUsuario");
				System.out.println(" 2 - Logar usuario");
				System.out.println(" 3 - Consultar usuario");
				System.out.println(" 4 - Atualizar usuario");
				System.out.println(" 5 - Deletar usuario");
				System.out.println(" 6 - Logout");
				System.out.println("----------------------------------------------------------------");
				int op = Integer.parseInt(br.readLine());
				
				// Usaremos o Gson aqui para extrair o token da resposta do servidor
				com.google.gson.Gson gsonClient = new com.google.gson.Gson();
				
				switch (op) {
				case 1:
					clienteController.cadastrarCliente(clientSocket);
					stringResponse = entrada.readLine();
					System.out.println(stringResponse);
					break;
					
				case 2:
					clienteController.logarUsuario(clientSocket);
					stringResponse = entrada.readLine();
					System.out.println(stringResponse);
					
					// Se logou com sucesso, pega o token do JSON e salva no controller
					JsonObject jsonResponse = gsonClient.fromJson(stringResponse, JsonObject.class);
					if (jsonResponse.has("resposta") && jsonResponse.get("resposta").getAsString().equals("200")) {
						if(jsonResponse.has("token")) {
							clienteController.setTokenSessao(jsonResponse.get("token").getAsString());
						}
					}
					break;
					
				case 3:
					clienteController.consultarUsuario(clientSocket);
					stringResponse = entrada.readLine();
					System.out.println(stringResponse);
					break;
					
				case 4:
					clienteController.atualizarUsuario(clientSocket);
					stringResponse = entrada.readLine();
					System.out.println(stringResponse);
					break;
					
				case 5:
					clienteController.deletarUsuario(clientSocket);
					stringResponse = entrada.readLine();
					System.out.println(stringResponse);
					break;
					
				case 6:
					clienteController.logout(clientSocket);
					stringResponse = entrada.readLine();
					System.out.println(stringResponse);
					break;
					
				default:
					System.out.println("Opção inválida");
					break;
				}
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(NumberFormatException e) {
			System.err.println("argumento invalido: " + e.getMessage());
		}
	}
}
