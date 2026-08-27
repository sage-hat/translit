package tools;

publi class Email {
    private String input = "";

    Email(String str) {
        input = str;
    }
    public String getFormatStr() {
        String tmp = input.replace(' ', '.');
        return tmp.toLowerCase();
    }
}
