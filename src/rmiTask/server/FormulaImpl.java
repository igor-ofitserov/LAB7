package rmiTask.server;

import rmiTask.interfaces.Formula;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class FormulaImpl extends UnicastRemoteObject implements Formula {
    protected FormulaImpl() throws RemoteException {
        super();
    }

    @Override
    public double calculate(double x, double z) throws RemoteException {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(z, 2)) + Math.sin(x * z);
    }
}