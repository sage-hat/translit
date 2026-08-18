enum FlagCode {
    TRANSIT,
    EMAIL,
    HELP,
    NONE
}

class EmptyArgumentsException extends Exception {
    public EmptyArgumentsException(String message) {
        super(message);
    }
}

class InvalidFlagException extends Exception {
    public InvalidFlagException(String message) {
        super(message);
    }
}

class MissingInputString extends Exception {
    public MissingInputString(String message) {
        super(message);
    }
}

class InputChecker {
    private static final String translit = "-t";
    private static final String emailFormat = "-email";
    private static final String help = "-help";

    static void checkArgumentsNumber(String[] args) throws EmptyArgumentsException {
        if (args == null || args.length == 0) {
            throw new EmptyArgumentsException("No arguments");
        }
    }
    static boolean haveInputString(String[] args) {
        return args.length == 2;
    }

    private static boolean isCorrectFlag(String arg) {
        switch (arg) {
            case translit:
                return true;
            case emailFormat:
                return true;
            case help:
                return true;
            default:
                return false;
        }
    }

    static FlagCode checkFlag(String[] args) throws InvalidFlagException, MissingInputString {
        FlagCode res = FlagCode.NONE;
        if(isCorrectFlag(args[0])) {
            if(args[0].equals(translit)) {
                if(haveInputString(args)) {
                    res  = FlagCode.TRANSIT;
                } else {
                    throw new MissingInputString("No Input String");
                }
            }
            if(args[0].equals(emailFormat)) {
                if(haveInputString(args)) {
                    res = FlagCode.EMAIL;
                } else {
                    throw new MissingInputString("No Input String");
                }
            }
            if(args[0].equals(help)) {
                res = FlagCode.HELP;
            }
        } else {
            throw new InvalidFlagException("Invalid flag " + args[0]);
        }
        return res;
    }
}

class Latin {
    private String input;

    public void setInputStr(String str) {
        input = str;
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

    private String getLatinChar(char ch) {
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

    public String getTranslit() {
        char ch;
        StringBuilder latinStr = new StringBuilder();
        String res = "";
        for (int i = 0; i < input.length(); i++) {
            ch = input.charAt(i);
            latinStr.append(getLatinChar(ch));
        }
        res = latinStr.toString();
        return res;
    }
}

class Email {
    private String input = "";

    public void setInputStr(String str) {
        input = str;
    }
    public String getFormatStr() {
        String tmp = input.replace(' ', '.');
        return tmp.toLowerCase();
    }
}

class HelpMessage {
    public static void printHelp() {
        System.out.println("\nThis program allows converting Cyrillic to Latin script using transliteration.");
        System.out.println("This program does not follow any specific transliteration system.");
        System.out.println("Please keep this in mind if you require transliteration that adheres to standards.");
        System.out.println();
        System.out.println("To run the program, pass it two arguments.");
        System.out.println("The first argument is a flag that determines the operating mode,\nand the second is the string to be transliterated.");
        System.out.println("\nFlags:");
        System.out.println("\t\"-t\" Transliteration mode");
        System.out.println("\tExample: -t \"Иванов Иван\"\n\tResult: Ivanov Ivan");
        System.out.println("\t\"-email\" Email string formatting mode.\n\tReplaces spaces with dots and converts uppercase letters to lowercase.");
        System.out.println("\tExample: -email \"Иванов Иван\"\n\tResult: ivanov.ivan");
        System.out.println("\nThis program is an educational project and assumes no liability for the transliteration results; please always verify the output yourself.\n");
    }
}

class Dispatcher {
    private String[] argsInput;
    Dispatcher(String[] args) {
        argsInput = args;
    }

    public void run() {
        FlagCode flagCode = FlagCode.NONE;
        try {
            InputChecker.checkArgumentsNumber(argsInput);
            flagCode = InputChecker.checkFlag(argsInput);
        } catch (EmptyArgumentsException error) {
            System.err.println(error.getMessage());
            return;
        } catch (InvalidFlagException error) {
            System.err.println(error.getMessage());
        } catch (MissingInputString error) {
            System.err.println(error.getMessage());
        }

        switch (flagCode) {
            case TRANSIT:
                Latin input = new Latin();
                input.setInputStr(argsInput[1]);
                System.out.println(input.getTranslit());
                break;
            case EMAIL:
                String tmp = "";
                Latin inputLatin = new Latin();
                Email inputEmail = new Email();
                inputLatin.setInputStr(argsInput[1]);
                tmp = inputLatin.getTranslit();
                inputEmail.setInputStr(tmp);
                System.out.println(inputEmail.getFormatStr());
                break;
            case HELP:
                HelpMessage.printHelp();
                break;
            default:
                break;
        }
    }
}

class Translit {
    public static void main(String args[]) {
        Dispatcher dispatcher = new Dispatcher(args);
        dispatcher.run();
    }
}

