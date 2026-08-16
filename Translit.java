class CyrillicCharToLatin {
    String CyrillInput;

    CyrillicCharToLatin(String str) {
        CyrillInput = str;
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

    String getLatin(char ch) {
        String res = "";
        if(isCyrillic(ch)) {
            if(Character.isUpperCase(ch)) {
                res = toLatinUpper(ch);
            } else {
                res = toLatinLower(ch);
            }
        } else {
            res = String.valueOf(ch);
        }
        return res;
    }
    String makeLatinStr() {
        char ch;
        StringBuilder latinStr = new StringBuilder();
        String result = "";
        for (int i = 0; i < CyrillInput.length(); i++) {
            ch = CyrillInput.charAt(i);
            latinStr.append(getLatin(ch));
        }
        result = latinStr.toString();
        return result;
    }
    static String makeEmail(String str) {
        String tmp = str.replace(' ', '.');
       return tmp.toLowerCase();
    }
}

class Flag {
    public static final String translit = "-t";
    public static final String emailFormat = "-email";

    String inputFlag;
    Flag(String f) {
        inputFlag = f;
    }

    private boolean isCorrectFlag() {
        switch (inputFlag) {
            case translit: 
                return true;
            case emailFormat:
                return true;
            default:
                return false;
        }
    }

    public String handleFlag() {
        String res = "";
        if(isCorrectFlag()) {
            if(inputFlag.equals(translit)) {
                res  = translit;
            }
            if(inputFlag.equals(emailFormat)) {
                res  = emailFormat;
            }
        } else {
            res  = "error";
        }
        return res;
    }
    public static boolean checkFlagNumber(String[] args) {
        return args != null && args.length > 0;
    }
}

class Translit {
    public static void main(String args[]) {

        if(Flag.checkFlagNumber(args)) {
            Flag flag = new Flag(args[0]);
            switch(flag.handleFlag()) {
                case Flag.translit:
                    CyrillicCharToLatin input = new CyrillicCharToLatin(args[1]);
                    System.out.println(input.makeLatinStr());
                    break;
                case Flag.emailFormat:
                    CyrillicCharToLatin emailInput = new CyrillicCharToLatin(args[1]);
                    String emailInputStr = "";
                    emailInputStr = emailInput.makeLatinStr();
                    System.out.println(CyrillicCharToLatin.makeEmail(emailInputStr));
                    break;
                case "error":
                    System.out.println("Yet");
                    break;
                default:
                    System.out.println("Error Flag");
                    break;
            }
        } else {
            System.out.println("Er1ror flag");
            return;
        }
    }
}

