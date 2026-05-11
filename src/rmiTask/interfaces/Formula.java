package rmiTask.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Formula extends Remote {
    // Реалізуємо формулу: y = sqrt(x^2 + z^2) + sin(x * z)
    double calculate(double x, double z) throws RemoteException;
}