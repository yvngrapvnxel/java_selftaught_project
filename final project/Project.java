import java.util.ArrayList;

public class Project {

    public static ArrayList<ArrayList<Character>> gerachave1(char[] letras) {
        ArrayList<ArrayList<Character>> chave = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            ArrayList<Character> line = new ArrayList<>();

            for (int j = 0; j < 5; j++) {
                line.add(letras[i * 5 + j]);
            }
            chave.add(line);
        }

        return chave;
    }

    public static int get_nr_tuplos(int length) {
        int nr_tuplos = (int) Math.sqrt(length);

        if (nr_tuplos * nr_tuplos == length) {
            return nr_tuplos;
        }

        return nr_tuplos + 1;
    }

    public static ArrayList<ArrayList<Character>> gerachave2(char[] letras) {
        ArrayList<ArrayList<Character>> chave = new ArrayList<>();

        int nr_tuplos = get_nr_tuplos(letras.length);
        int nr_elements_per_tuple = letras.length / nr_tuplos;

        if (nr_elements_per_tuple * nr_tuplos != letras.length) {
            // means division gave a decimal number
            nr_elements_per_tuple += 1;
        }

        int nr_elements_last_tuple = nr_elements_per_tuple - (nr_tuplos * nr_elements_per_tuple - letras.length);

        int k = 0;
        for (int i = 0; i < nr_tuplos; i++) {
            ArrayList<Character> line = new ArrayList<>();

            int max_elements = nr_elements_per_tuple;

            if (i == nr_tuplos - 1) {
                max_elements = nr_elements_last_tuple;
            }
            for (int j = 0; j < max_elements; j++) {
                line.add(letras[k++]);
            }
            chave.add(line);
        }

        return chave;
    }

    public static String obtem_codigo1(char car, ArrayList<ArrayList<Character>> chave) {
        String codigo = "";

        for (int i = 0; i < chave.size(); i++) {
            for (int j = 0; j < chave.get(i).size(); j++) {
                Character c = chave.get(i).get(j);

                if (c == car) {
                    codigo += i;
                    codigo += j;
                    return codigo;
                }
            }
        }
        // this should never be reached if input is correct, could raise exception but
        // project does not ask for it
        return codigo;
    }

    public static String obtem_codigo2(char car, ArrayList<ArrayList<Character>> chave) {
        String codigo = "";

        // CTRL+C CTRL+V

        for (int i = 0; i < chave.size(); i++) {
            for (int j = 0; j < chave.get(i).size(); j++) {
                Character c = chave.get(i).get(j);

                if (c == car) {
                    codigo += i;
                    codigo += j;
                    return codigo;
                }
            }
        }

        return "XX";
    }

    public static String codifica1(String cad, ArrayList<ArrayList<Character>> chave) {
        String cod = "";

        for (int i = 0; i < cad.length(); i++) {
            char c = cad.charAt(i);

            cod += obtem_codigo1(c, chave);
        }

        return cod;
    }

    public static String codifica2(String cad, ArrayList<ArrayList<Character>> chave) {
        String cod = "";

        // ctrl+c,ctrl+v
        for (int i = 0; i < cad.length(); i++) {
            char c = cad.charAt(i);

            cod += obtem_codigo2(c, chave);
        }

        return cod;
    }

    public static char obtem_car1(String cod, ArrayList<ArrayList<Character>> chave) {
        // dont forget to get the real number otherwise we get the ascii number
        // for instance "31" => i = 3, j = 1 and not i = 51, j = 49
        int i = cod.charAt(0) - '0';
        int j = cod.charAt(1) - '0';

        return chave.get(i).get(j);
    }

    public static char obtem_car2(String cod, ArrayList<ArrayList<Character>> chave) {
        // dont forget to get the real number otherwise we get the ascii number
        // for instance "31" => i = 3, j = 1 and not i = 51, j = 49
        if (cod.equals("XX")) {
            return '?';
        }

        int i = cod.charAt(0) - '0';
        int j = cod.charAt(1) - '0';

        return chave.get(i).get(j);
    }

    public static String descodifica1(String cad_codificada, ArrayList<ArrayList<Character>> chave) {
        String plain = "";

        for (int i = 0; i < cad_codificada.length() - 1; i += 2) {
            String cod = "";

            cod += cad_codificada.charAt(i);
            cod += cad_codificada.charAt(i + 1);

            plain += obtem_car1(cod, chave);
        }

        return plain;
    }

    public static String descodifica2(String cad_codificada, ArrayList<ArrayList<Character>> chave) {
        String plain = "";

        for (int i = 0; i < cad_codificada.length() - 1; i += 2) {
            String cod = "";

            cod += cad_codificada.charAt(i);
            cod += cad_codificada.charAt(i + 1);

            plain += obtem_car2(cod, chave);
        }

        return plain;
    }

    public static void main(String[] args) {
        // char[] letras1 = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', ' ',
        // 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
        // 'S', 'T', 'U', 'V', 'X', 'Z', '.' };

        // ArrayList<ArrayList<Character>> chave = gerachave1(letras1);

        // System.err.println(chave);
        // String cod = codifica1("FUNDAMENTOS DA PROGRAMACAO", chave);
        // System.out.println(descodifica1(cod, chave));

        // char[] letras2 = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
        //         'S', 'T', 'U', 'V', 'X', 'Z' };

        // ArrayList<ArrayList<Character>> chave = gerachave2(letras2);
        // String cod = codifica2("FUNDAMENTOS DA PROGRAMACAO", chave);
        // System.err.println(descodifica2(cod, chave));


        int n = get_nr_tuplos(11);

        System.out.println(n);
    }
}