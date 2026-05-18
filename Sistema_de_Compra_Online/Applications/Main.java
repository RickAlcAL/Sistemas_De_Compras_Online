package Sistema_de_Compra_Online.Applications;

import Sistema_de_Compra_Online.Entities.Menu;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Menu menuCompra = new Menu();

        menuCompra.iniciar();
    }
}
