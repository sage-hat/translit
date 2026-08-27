package cyrillic;
class Latin {
    private String input;
    private static final Map<Character, String> CYRILLIC_TO_LATIN_MAP;

    static {
        var tempMap = new HashMap<Character, String>();
        tempMap.put('А', "A"); tempMap.put('а', "a");
        tempMap.put('Б', "B"); tempMap.put('б', "b");
        tempMap.put('В', "V"); tempMap.put('в', "v");
        tempMap.put('Г', "G"); tempMap.put('г', "g");
        tempMap.put('Д', "D"); tempMap.put('д', "d");
        tempMap.put('Е', "E"); tempMap.put('е', "e");
        tempMap.put('Ё', "Yo"); tempMap.put('ё', "yo");
        tempMap.put('Ж', "Zh"); tempMap.put('ж', "zh");
        tempMap.put('З', "Z"); tempMap.put('з', "z");
        tempMap.put('И', "I"); tempMap.put('и', "i");
        tempMap.put('Й', "J"); tempMap.put('й', "j");
        tempMap.put('К', "K"); tempMap.put('к', "k");
        tempMap.put('Л', "L"); tempMap.put('л', "l");
        tempMap.put('М', "M"); tempMap.put('м', "m");
        tempMap.put('Н', "N"); tempMap.put('н', "n");
        tempMap.put('О', "O"); tempMap.put('о', "o");
        tempMap.put('П', "P"); tempMap.put('п', "p");
        tempMap.put('Р', "R"); tempMap.put('р', "r");
        tempMap.put('С', "S"); tempMap.put('с', "s");
        tempMap.put('Т', "T"); tempMap.put('т', "t");
        tempMap.put('У', "U"); tempMap.put('у', "u");
        tempMap.put('Ф', "F"); tempMap.put('ф', "f");
        tempMap.put('Х', "Kh"); tempMap.put('х', "kh");
        tempMap.put('Ц', "C"); tempMap.put('ц', "c");
        tempMap.put('Ч', "Ch"); tempMap.put('ч', "ch");
        tempMap.put('Ш', "Sh"); tempMap.put('ш', "sh");
        tempMap.put('Щ', "Sh"); tempMap.put('щ', "sh");
        tempMap.put('Ь', ""); tempMap.put('ь', "");
        tempMap.put('Ы', "Y"); tempMap.put('ы', "y");
        tempMap.put('Ъ', ""); tempMap.put('ъ', "");
        tempMap.put('Э', "E"); tempMap.put('э', "e");
        tempMap.put('Ю', "Yu"); tempMap.put('ю', "yu");
        tempMap.put('Я', "Ya"); tempMap.put('я', "ya");
        CYRILLIC_TO_LATIN_MAP = tempMap;
    }

    Latin(String str) {
        input = str;
    }

    private boolean isCyrillic(int c) {
        return  (c >= 'А' && c <= 'Я') ||
                (c >= 'а' && c <= 'я') ||
                (c == 'Ё') || (c == 'ё');
    }

    private String getLatinChar(int ch) {
        String res = "";
        if(isCyrillic(ch)) {
            var key = (char) ch;
            res = CYRILLIC_TO_LATIN_MAP.get(key);
        } else {
            res = Character.toString(ch);
        }
        return res;
    }

    public String getTranslit() {
        int ch;
        StringBuilder latinStr = new StringBuilder();
        for (int i = 0; i < input.length();) {
            ch = input.codePointAt(i);
            latinStr.append(getLatinChar(ch));
            i += Character.charCount(ch);
        }
        return latinStr.toString();
    }
}
publi class Latin {
    private String input;
    private static final Map<Character, String> CYRILLIC_TO_LATIN_MAP;

    static {
        var tempMap = new HashMap<Character, String>();
        tempMap.put('А', "A"); tempMap.put('а', "a");
        tempMap.put('Б', "B"); tempMap.put('б', "b");
        tempMap.put('В', "V"); tempMap.put('в', "v");
        tempMap.put('Г', "G"); tempMap.put('г', "g");
        tempMap.put('Д', "D"); tempMap.put('д', "d");
        tempMap.put('Е', "E"); tempMap.put('е', "e");
        tempMap.put('Ё', "Yo"); tempMap.put('ё', "yo");
        tempMap.put('Ж', "Zh"); tempMap.put('ж', "zh");
        tempMap.put('З', "Z"); tempMap.put('з', "z");
        tempMap.put('И', "I"); tempMap.put('и', "i");
        tempMap.put('Й', "J"); tempMap.put('й', "j");
        tempMap.put('К', "K"); tempMap.put('к', "k");
        tempMap.put('Л', "L"); tempMap.put('л', "l");
        tempMap.put('М', "M"); tempMap.put('м', "m");
        tempMap.put('Н', "N"); tempMap.put('н', "n");
        tempMap.put('О', "O"); tempMap.put('о', "o");
        tempMap.put('П', "P"); tempMap.put('п', "p");
        tempMap.put('Р', "R"); tempMap.put('р', "r");
        tempMap.put('С', "S"); tempMap.put('с', "s");
        tempMap.put('Т', "T"); tempMap.put('т', "t");
        tempMap.put('У', "U"); tempMap.put('у', "u");
        tempMap.put('Ф', "F"); tempMap.put('ф', "f");
        tempMap.put('Х', "Kh"); tempMap.put('х', "kh");
        tempMap.put('Ц', "C"); tempMap.put('ц', "c");
        tempMap.put('Ч', "Ch"); tempMap.put('ч', "ch");
        tempMap.put('Ш', "Sh"); tempMap.put('ш', "sh");
        tempMap.put('Щ', "Sh"); tempMap.put('щ', "sh");
        tempMap.put('Ь', ""); tempMap.put('ь', "");
        tempMap.put('Ы', "Y"); tempMap.put('ы', "y");
        tempMap.put('Ъ', ""); tempMap.put('ъ', "");
        tempMap.put('Э', "E"); tempMap.put('э', "e");
        tempMap.put('Ю', "Yu"); tempMap.put('ю', "yu");
        tempMap.put('Я', "Ya"); tempMap.put('я', "ya");
        CYRILLIC_TO_LATIN_MAP = tempMap;
    }

    Latin(String str) {
        input = str;
    }

    private boolean isCyrillic(int c) {
        return  (c >= 'А' && c <= 'Я') ||
                (c >= 'а' && c <= 'я') ||
                (c == 'Ё') || (c == 'ё');
    }

    private String getLatinChar(int ch) {
        String res = "";
        if(isCyrillic(ch)) {
            var key = (char) ch;
            res = CYRILLIC_TO_LATIN_MAP.get(key);
        } else {
            res = Character.toString(ch);
        }
        return res;
    }

    public String getTranslit() {
        int ch;
        StringBuilder latinStr = new StringBuilder();
        for (int i = 0; i < input.length();) {
            ch = input.codePointAt(i);
            latinStr.append(getLatinChar(ch));
            i += Character.charCount(ch);
        }
        return latinStr.toString();
    }
}
