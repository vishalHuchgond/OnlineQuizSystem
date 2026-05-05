package Main;

import Gui.LoginFrame;
import Database.DBConnection;

public class Main {
    public static void main(String args[]) {
        DBConnection.getConnection();
        new LoginFrame();
    }
}