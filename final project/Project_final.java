// nikki

import java.util.ArrayList;

public class projeto_final {

    static boolean quadrado(int a) {

        double quad = Math.sqrt(a);

        return quad % 1 == 0;

    }

    static ArrayList<ArrayList<Character>> gera_chave2(char[] letras) {

        ArrayList<ArrayList<Character>> chave = new ArrayList<>();

        int calculo_tuplos = letras.length;

        while (true) {

            if (quadrado(calculo_tuplos)) {
                break;
            } else {
                calculo_tuplos += 1;
                continue;
            }

        }

        int nr_tuplos = (int) Math.sqrt(calculo_tuplos); // nr de tuplos
        float nr_elem = (float) letras.length / (float) nr_tuplos;
        double ceil = Math.ceil(nr_elem); // nr elementos por tuplo arredondado
        double nr_ult = letras.length % ceil; // nr elementos ultimo tuplo

        int it = 0; // calculo iteracao

        for (int i = 0; i < nr_tuplos; i++) {

            if (i < nr_tuplos - 1) { // todas iteracoes menos ultima

                ArrayList<Character> tuplo = new ArrayList<>();

                for (int j = 0; j < ceil; j++) {

                    tuplo.add(letras[it]);
                    it += 1;

                }

                chave.add(tuplo);

            } else { // ultima iteracao

                ArrayList<Character> tuplo = new ArrayList<>();

                for (int j = 0; j < nr_ult; j++) {

                    tuplo.add(letras[it]);
                    it += 1;

                }

                chave.add(tuplo);
            }
        }

        return chave;
    }

    static String obtem_codigo2(char car, ArrayList<ArrayList<Character>> chave) {

        String s = "";

        for (int i = 0; i < chave.size(); i++) {

            ArrayList<Character> a = chave.get(i);

            for (int j = 0; j < a.size(); j++) {
                if (car == a.get(j)) {
                    s += i;
                    s += j;
                }
            }
        }

        if (s.equals("")) { // se o caracter nao estiver na chave == empty string
            s += "XX";
        }

        return s;
    }

    static String codifica2(String cad, ArrayList<ArrayList<Character>> chave) {

        String s = "";

        for (int i = 0; i < cad.length(); i++) {
            s += obtem_codigo2(cad.charAt(i), chave);
        }

        return s;
    }

    static char obtem_car2(String cod, ArrayList<ArrayList<Character>> chave) {

        if (cod.equals("XX")) {

            char x = '?';
            return x;

        } else {

            int primeiro = cod.charAt(0) - '0';
            int segundo = cod.charAt(1) - '0';

            ArrayList<Character> array = chave.get(primeiro); // calcular array com o primeiro digito

            char resultado = array.get(segundo); // calcular caracter com o segundo digito
            return resultado;

        }
    }

    static String descodifica2(String cad_codificada, ArrayList<ArrayList<Character>> chave) {

        String s = "";

        for (int i = 0; i < cad_codificada.length(); i++) {

            String cod = "";

            cod += cad_codificada.charAt(i);
            cod += cad_codificada.charAt(i += 1); // grrrrrr deve haver forma melhor

            s += obtem_car2(cod, chave);

        }

        return s;
    }

    public static void main(String[] args) {

        char[] letras = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'X', 'Z' };
        ArrayList<ArrayList<Character>> chave = gera_chave2(letras);

        System.out.println(descodifica2("1034220300210422332332XX0300XX2431231131002100020023", chave));
    
    }
}