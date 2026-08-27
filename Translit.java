import dispatcher.*;

/**
 * This is a console utility for transliterating Cyrillic into Latin.
 * @version 1.1 2026-08-27
 * @author sage
*/
public class Translit {
    public static void main(String args[]) {
        Dispatcher dispatcher = new Dispatcher(args);
        dispatcher.run();
    }
}

