import java.math.BigDecimal;
public class Main {
    
    public static void main(String[] args){

        Conta cc = new ContaCorrente(new Banco("Banco 1"));
        Conta cp = new ContaPoupanca(new Banco("Banco 2"));
        cc.depositar(new BigDecimal(100));
        cc.transferir(new BigDecimal(50), cp);

        

        cc.imprimirExtrato();
        cp.imprimirExtrato();
    }
}
