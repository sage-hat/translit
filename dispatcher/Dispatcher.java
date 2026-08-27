packeage dispatcher;

import cyrillic.*;
import tools.*;

enum FlagCode {
    TRANSIT,
    EMAIL,
    HELP
}

private class EmptyArgumentsException extends Exception {
    public EmptyArgumentsException(String message) {
        super(message);
    }
}

private class InvalidFlagException extends Exception {
    public InvalidFlagException(String message) {
        super(message);
    }
}

private class MissingInputString extends Exception {
    public MissingInputString(String message) {
        super(message);
    }
}

private class InputChecker {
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
        FlagCode res = null;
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

private class HelpMessage {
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

publi class Dispatcher {
    private String[] argsInput;
    Dispatcher(String[] args) {
        argsInput = args;
    }

    public void run() {
        FlagCode flagCode = null;
        try {
            InputChecker.checkArgumentsNumber(argsInput);
            Objects.requireNonNull(InputChecker.checkFlag(argsInput),
                            "InputChecker.checkFlag has critical error");
            flagCode = InputChecker.checkFlag(argsInput);
        } catch (EmptyArgumentsException error) {
            System.err.println(error.getMessage());
            return;
        } catch (InvalidFlagException error) {
            System.err.println(error.getMessage());
            return;
        } catch (MissingInputString error) {
            System.err.println(error.getMessage());
            return;
        }

        switch (flagCode) {
            case TRANSIT:
                Latin input = new Latin(argsInput[1]);
                System.out.println(input.getTranslit());
                break;
            case EMAIL:
                Latin inputLatin = new Latin(argsInput[1]);
                Email inputEmail = new Email(inputLatin.getTranslit());
                System.out.println(inputEmail.getFormatStr());
                break;
            case HELP:
                HelpMessage.printHelp();
                break;
        }
    }
}
