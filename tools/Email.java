package tools;

public class Email {
    private String input = "";

    public Email(String str) {
        input = str;
    }
    public String getFormatStr() {
        String tmp = input.replace(' ', '.');
        return tmp.toLowerCase();
    }
}
