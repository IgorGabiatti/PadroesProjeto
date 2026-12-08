package loja.model.visitor;

import java.time.format.DateTimeFormatter;
import loja.model.Alimento;
import loja.model.Eletronico;
import loja.model.Vestuario;


public class DetalhesVisitor implements ProdutoVisitor<DetalhesProduto> {
    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public DetalhesProduto visitar(Eletronico e) {
        return new DetalhesProduto("Eletrônico",
                "Marca: " + e.getMarca() + " | Garantia: " + e.getGarantiaMeses() + " meses");
    }

    @Override
    public DetalhesProduto visitar(Alimento a) {
        return new DetalhesProduto("Alimento",
                "Validade: " + a.getValidade().format(DATA)
                        + " | Peso: " + a.getPesoKg().toPlainString().replace('.', ',') + " kg");
    }

    @Override
    public DetalhesProduto visitar(Vestuario v) {
        return new DetalhesProduto("Vestuário",
                "Tamanho: " + v.getTamanho() + " | Material: " + v.getMaterial());
    }
}
