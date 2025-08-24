import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Cartao cartao = new Cartao(
                1L,
                "**** **** **** 1234",
                TipoCartao.CREDITO,
                LocalDate.of(2027, 12, 31),
                100L,
                5000.0
        );

        cartao.detalhes();

        System.out.println("\n// Uso de getId() e setId()");
        System.out.println("ID atual: " + cartao.getId());
        cartao.setId(2L);
        System.out.println("ID atualizado: " + cartao.getId());

        System.out.println("\n// Uso de getNumeroMascarado() e setNumeroMascarado()");
        System.out.println("Número atual: " + cartao.getNumeroMascarado());
        cartao.setNumeroMascarado("**** **** **** 5678");
        System.out.println("Número atualizado: " + cartao.getNumeroMascarado());

        System.out.println("\n// Uso de getTipoCartao() e setTipoCartao()");
        cartao.setTipoCartao(TipoCartao.DEBITO);
        System.out.println("Tipo após alteração 1: " + cartao.getTipoCartao());
        cartao.setTipoCartao(TipoCartao.PRE_PAGO);
        System.out.println("Tipo após alteração 2: " + cartao.getTipoCartao());

        System.out.println("\n// Uso de getValidade() e setValidade()");
        System.out.println("Validade atual: " + cartao.getValidade());
        cartao.setValidade(LocalDate.of(2029, 1, 1));
        System.out.println("Validade atualizada: " + cartao.getValidade());

        System.out.println("\n// Uso de getIdConta() e setIdConta()");
        System.out.println("IdConta atual: " + cartao.getIdConta());
        cartao.setIdConta(200L);
        System.out.println("IdConta atualizado: " + cartao.getIdConta());

        System.out.println("\n// Uso de getLimite() e setLimite()");
        System.out.println("Limite atual: " + cartao.getLimite());
        cartao.setLimite(cartao.getLimite() + 1000.0);
        System.out.println("Limite atualizado: " + cartao.getLimite());

        System.out.println("\n--- Detalhes finais do cartão ---");
        cartao.detalhes();
    }
}

