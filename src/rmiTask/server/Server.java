package rmiTask.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            FormulaImpl obj = new FormulaImpl();
            // Створюємо реєстр на порті 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("FormulaService", obj);
            System.out.println("RMI Server is ready.");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}