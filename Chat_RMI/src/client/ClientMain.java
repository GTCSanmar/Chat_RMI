package client;

import common.IStringService;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientMain {
    
    private static final int RMI_PORT = 1099;
    private static final String SERVICE_NAME = "StringService";

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Uso: java ClientMain <OP> <S> [ARG2]");
            System.err.println("Ex: java ClientMain F \"sistemas termicos\" \"te\"");
            return;
        }

        String operation = args[0]; // Código da operação (P, I, +, -, V, C, A, Z, W, F)
        String S = args[1];         // A string de entrada S
        String arg2 = args.length > 2 ? args[2] : null; // Argumento extra para W e F

        try {
            // 1. Localiza o RMI Registry
            Registry registry = LocateRegistry.getRegistry("localhost", RMI_PORT);
            
            // 2. Procura (lookup) o objeto remoto registrado
            IStringService service = (IStringService) registry.lookup(SERVICE_NAME);

            Object result = null;
            
            // 3. Executa a operação baseada no código (args[0])
            switch (operation) {
                case "P": // Palíndromo
                    result = service.isPalindrome(S);
                    break;
                case "I": // Inverter
                    result = service.reverseString(S);
                    break;
                case "+": // Maiúsculas
                    result = service.toUpperCase(S);
                    break;
                case "-": // Minúsculas
                    result = service.toLowerCase(S);
                    break;
                case "V": // Contar Vogais
                    result = service.countVowels(S);
                    break;
                case "C": // Contar Consoantes
                    result = service.countConsonants(S);
                    break;
                case "A": // Apenas Vogais
                    result = service.getVowelsOnly(S);
                    break;
                case "Z": // Apenas Consoantes
                    result = service.getConsonantsOnly(S);
                    break;
                case "W": // Local de Caractere
                    if (arg2 == null || arg2.length() != 1) {
                         System.err.println("Erro: Operação W requer um caractere como ARG2.");
                         return;
                    }
                    result = service.findChar(S, arg2.charAt(0));
                    break;
                case "F": // Local de Substring
                    if (arg2 == null) {
                         System.err.println("Erro: Operação F requer uma substring como ARG2.");
                         return;
                    }
                    result = service.findSubstring(S, arg2);
                    break;
                default:
                    System.err.println("Operação desconhecida: " + operation);
                    return;
            }

            System.out.println("Resposta: " + result);

        } catch (Exception e) {
            System.err.println("❌ Erro no Cliente RMI: " + e.getMessage());
            e.printStackTrace();
        }
    }
}