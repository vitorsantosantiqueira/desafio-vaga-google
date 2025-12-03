import java.util.List;

public class AutoCorretor {

    //Breve esplicação sobre a LevenshteinDistance, e o numero minimo de operações necessarias para
    // transformar uma palavra em outra

    //Pega os tamanhos, cria a matriz, preenche o restante da matriz, calcula o minimo entre (Remover, Inserir
    // substituir), e retorna novamente a distância final!
    public static int LevenshteinDistance(String a, String b) {
        int len1 = a.length();
        int len2 = b.length();

        int[][] dp = new int[len1 + 1][len2 + 1];

        for (int i = 0; i <= len1; i++) dp[i][0] = i;
        for (int j = 0; j <= len2; j++) dp[0][j] = j;

        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                int custo = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;

                dp[i][j] = Math.min(
                        Math.min(
                                dp[i - 1][j] + 1,
                                dp[i][j - 1] + 1
                        ),
                        dp[i - 1][j - 1] + custo
                );
            }
        }

        return dp[len1][len2];
    }

    //Metodo para corrigir a palavra
    public static String corrigirPalavra(List<String> dicionario, String palavraDigitada) {

        if (dicionario.contains(palavraDigitada)) {
            return palavraDigitada;
        }

        String palavraCorrigida = null;
        int menorDistancia = Integer.MAX_VALUE;

        for (String palavra : dicionario) {
            int distancia = LevenshteinDistance(palavraDigitada, palavra);

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                palavraCorrigida = palavra;
            }
        }

        if (menorDistancia > 2) return "";

        return palavraCorrigida;
    }

    //Metodo main que serve mais para testar as palavras que serão ultilizadas quando testar o arquivo
    public static void main(String[] args) {

        List<String> dicionario = List.of("casa", "cama", "carro", "gato", "pato");

        String[] testes = {"casa", "caso", "gatu", "xyz"};

        for (String palavra : testes) {
            System.out.println("Entrada: " + palavra +
                    " -> Correção: " + corrigirPalavra(dicionario, palavra));
        }
    }
}
