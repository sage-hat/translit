class Input {
    char inputKirill;

    Input(char str) {
        inputKirill = str;
    }

    private boolean isCyrillic(char c) {
        return  (c >= 'А' && c <= 'Я') ||
                (c >= 'а' && c <= 'я') ||
                (c == 'Ё') || (c == 'ё');
    }

    private String toLatinUpper(char ch) {
        String res = "";
        switch (ch) {
            case 'А':
                res = "A";
                break;
            case 'Б':
                res = "B";
                break;
            case 'В':
                res = "V";
                break;
            case 'Г':
                res = "G";
                break;
            case 'Д':
                res = "D";
                break;
            case 'Е':
                res = "E";
                break;
            case 'Ё':
                res = "Yo";
                break;
            case 'Ж':
                res = "Zh";
                break;
            case 'З':
                res = "Z";
                break;
            case 'И':
                res = "I";
                break;
            case 'Й':
                res = "J";
                break;
            case 'К':
                res = "K";
                break;
            case 'Л':
                res = "L";
                break;
            case 'М':
                res = "M";
                break;
            case 'Н':
                res = "N";
                break;
            case 'О':
                res = "O";
                break;
            case 'П':
                res = "P";
                break;
            case 'Р':
                res = "R";
                break;
            case 'С':
                res = "S";
                break;
            case 'Т':
                res = "T";
                break;
            case 'У':
                res = "U";
                break;
            case 'Ф':
                res = "F";
                break;
            case 'Х':
                res = "Kh";
                break;
            case 'Ц':
                res = "C";
                break;
            case 'Ч':
                res = "Ch";
                break;
            case 'Ш':
                res = "Sh";
                break;
            case 'Щ':
                res = "Sh";
                break;
            case 'Ъ':
                res = "";
                break;
            case 'Ы':
                res = "Y";
                break;
            case 'Ь':
                res = "";
                break;
            case 'Э':
                res = "E";
                break;
            case 'Ю':
                res = "Yu";
                break;
            case 'Я':
                res = "Ya";
                break;
        }
        return res;
    }

    private String toLatinLower(char ch) {
        String res = "";
        switch (ch) {
            case 'а':
                res = "a";
                break;
            case 'б':
                res = "b";
                break;
            case 'в':
                res = "v";
                break;
            case 'г':
                res = "g";
                break;
            case 'д':
                res = "d";
                break;
            case 'е':
                res = "e";
                break;
            case 'ё':
                res = "yo";
                break;
            case 'ж':
                res = "zh";
                break;
            case 'з':
                res = "z";
                break;
            case 'и':
                res = "i";
                break;
            case 'й':
                res = "j";
                break;
            case 'к':
                res = "k";
                break;
            case 'л':
                res = "l";
                break;
            case 'м':
                res = "m";
                break;
            case 'н':
                res = "n";
                break;
            case 'о':
                res = "o";
                break;
            case 'п':
                res = "p";
                break;
            case 'р':
                res = "r";
                break;
            case 'с':
                res = "s";
                break;
            case 'т':
                res = "t";
                break;
            case 'у':
                res = "u";
                break;
            case 'ф':
                res = "f";
                break;
            case 'х':
                res = "kh";
                break;
            case 'ц':
                res = "c";
                break;
            case 'ч':
                res = "ch";
                break;
            case 'ш':
                res = "sh";
                break;
            case 'щ':
                res = "sh";
                break;
            case 'ъ':
                res = "";
                break;
            case 'ы':
                res = "y";
                break;
            case 'ь':
                res = "";
                break;
            case 'э':
                res = "e";
                break;
            case 'ю':
                res = "yu";
                break;
            case 'я':
                res = "ya";
                break;
        }
        return res;
    }

    String getLatin() {
        String res = "";
        if(isCyrillic(inputKirill)) {
            if(Character.isUpperCase(inputKirill)) {
                res = toLatinUpper(inputKirill);
            } else {
                res = toLatinLower(inputKirill);
            }
        } else {
            res = String.valueOf(inputKirill);
        }
        return res;
    }
}

class Translit {
    public static void main(String args[]) {

        for (int i = 0; i < args[0].length(); i++) {
            Input ch = new Input(args[0].charAt(i));
            System.out.print(ch.getLatin());
        }
        System.out.println();
    }
}

