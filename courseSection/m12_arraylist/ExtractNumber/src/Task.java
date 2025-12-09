
 class Task {
    public static void main(String[] args) {
        System.out.println(extractNum("aa2aa3"));
    }

    public static String extractNum(String str) {

        StringBuilder result = new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (Character.isDigit(ch)) {
                result.append(ch);
            }
        }
        return result.toString();

    }

}