package model;

import java.util.HashMap;
import java.util.Map;

public class FabricaTipoArvore {
    private static final Map<String, TipoArvore> tipos = new HashMap<>();

    public static TipoArvore getTipo(String especie, String imagem, String cor) {
        String chave = especie + "|" + imagem + "|" + cor;
        TipoArvore tipo = tipos.get(chave);
        if (tipo == null) {
            tipo = new TipoArvore(especie, imagem, cor);
            tipos.put(chave, tipo);
        }
        return tipo;
    }

    public static int getQuantidadeTipos() {
        return tipos.size();
    }
}
