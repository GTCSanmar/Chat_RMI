package common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IStringService extends Remote {

    boolean isPalindrome(String S) throws RemoteException;

    String reverseString(String S) throws RemoteException;

    String toUpperCase(String S) throws RemoteException;

    String toLowerCase(String S) throws RemoteException;

    int countVowels(String S) throws RemoteException;

    int countConsonants(String S) throws RemoteException;

    String getVowelsOnly(String S) throws RemoteException;

    String getConsonantsOnly(String S) throws RemoteException;

    int findChar(String S, char C) throws RemoteException;

    int findSubstring(String S, String Substring) throws RemoteException;
}