package empresa.utils;

import java.text.NumberFormat;
import java.util.Locale;

// Classe utilitária responsável por formatar valores numéricos no padrão monetário brasileiro.
public class FormatadorMoeda {

    // Recebe um valor double e retorna a string formatada com o símbolo R$ e duas casas decimais.
    public static String formatar(double valor) {
        NumberFormat formatador = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatador.format(valor);
    }
}
