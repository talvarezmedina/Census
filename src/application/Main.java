package application;
import presentation.Interface;

public class Main {
    public static void main(String[] args) {
        Interface ui = new Interface();
        String[] request;
        Interface.help(); // to show the help at the beginning
        do {
            request = ui.readRequest();
        } while (ui.processRequest(request));
    }
}
