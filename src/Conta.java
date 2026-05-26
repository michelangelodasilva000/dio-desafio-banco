import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;;
public abstract class Conta implements IConta {

    private final static int AGENCIA_PADRAO = 1;

    private static final AtomicInteger SEQUENCIAL = new AtomicInteger(1);


    protected int agencia;
    protected int numero;
    protected BigDecimal saldo;
    protected Banco banco;

    

    public Conta(Banco banco){
        validarBanco(banco);

        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL.getAndIncrement();
        this.banco = banco;
        this.saldo = BigDecimal.ZERO;
    }
    

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }
    @Override
    public void sacar(BigDecimal valor){
        validarValor(valor);
        if(saldo.compareTo(valor) < 0){
            throw new IllegalArgumentException("Saldo insuficiente. ");
        }

        saldo = saldo.subtract(valor);
        
    }
    @Override
    public void depositar(BigDecimal valor){
        validarValor(valor);
        saldo = saldo.add(valor);
    }
    @Override
    public void transferir(BigDecimal valor, Conta destino){
        validarContaDestico(destino);
        this.sacar(valor);
        destino.depositar(valor);

    }

    private void validarValor(BigDecimal valor){
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("O valor deve ser positivo.");
        }
    }

    private void validarBanco(Banco banco){
        if (banco == null){
            throw new IllegalArgumentException("Banco não pode ser nulo.");
        }
    }
    private void validarContaDestico(Conta destino){
        if (destino == null){
            throw new IllegalArgumentException("Conta destino inválida.");
        }
    }

    protected void imprimirInfosComuns(){
        System.out.println(String.format("Banco: %s", this.banco.getNome()));
        System.out.println(String.format("Agencia: %d", this.agencia));
        System.out.println(String.format("Numero: %d", this.numero));
        System.out.println(String.format("Saldo: %.2f", this.saldo.setScale(2, RoundingMode.HALF_EVEN)));
    }

}
