package Sistema_de_Compra_Online.Entities;

import java.util.Random;

public class Pagamento {

    public boolean verificacaoCartao (String numeroCartao) {
        if (numeroCartao.length() == 16) {
            return true;
        } else {
            return false;
        }
    }

    public int geradorPedido (Random rand) {
        return  rand.nextInt(1000000);
    }
}
