package server;

import common.IStringService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class StringServiceImpl extends UnicastRemoteObject implements IStringService {

    public StringServiceImpl() throws RemoteException {
        super(); // Chama o construtor da classe base UnicastRemoteObject
    }


    @Override
    public boolean isPalindrome(String S) throws RemoteException {
        String cleanS = S.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversedS = new StringBuilder(cleanS).reverse().toString();
        return cleanS.equals(reversedS);
    }

    @Override
    public String reverseString(String S) throws RemoteException {
        return new StringBuilder(S).reverse().toString();
    }

    @Override
    public String toUpperCase(String S) throws RemoteException {
        return S.toUpperCase();
    }

    @Override
    public String toLowerCase(String S) throws RemoteException {
        return S.toLowerCase();
    }

    @Override
    public int countVowels(String S) throws RemoteException {
        String VOWELS = "aeiouAEIOU";
        int count = 0;
        for (char c : S.toCharArray()) {
            if (VOWELS.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int countConsonants(String S) throws RemoteException {
        String VOWELS_LOWER = "aeiou";
        int count = 0;
        for (char c : S.toLowerCase().toCharArray()) {
            if (Character.isLetter(c) && VOWELS_LOWER.indexOf(c) == -1) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String getVowelsOnly(String S) throws RemoteException {
        return S.replaceAll("[^aeiouAEIOU]", "");
    }

    @Override
    public String getConsonantsOnly(String S) throws RemoteException {
        return S.replaceAll("[^a-zA-Z]", "").replaceAll("[aeiouAEIOU]", "");
    }

    @Override
    public int findChar(String S, char C) throws RemoteException {
        return S.indexOf(C);
    }

    @Override
    public int findSubstring(String S, String Substring) throws RemoteException {
        return S.indexOf(Substring);
    }
}