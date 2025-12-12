package server;

import common.IStringService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerMain {
    private static final int RMI_PORT = 1099; 
    private static final String SERVICE_NAME = "StringService";

    public static void main(String[] args) {
        try {
            IStringService service = new StringServiceImpl();
            
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            
            registry.rebind(SERVICE_NAME, service);
            
            System.out.println("✅ Servidor RMI iniciado com sucesso.");
            System.out.println("Serviço registrado como: " + SERVICE_NAME + " na porta: " + RMI_PORT);

        } catch (Exception e) {
            System.err.println("❌ Erro ao iniciar o Servidor RMI: " + e.getMessage());
            e.printStackTrace();
        }
    }
}