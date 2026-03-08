public class Main {
    public static void main(String[] args) {
        String originalString1 = "abdullah";
        //breakWordsAsACharacter And Save Into Array
        String[] breakWordsAsACharacter = originalString1.split("");
        //Initialize StringBuilder To Perform Logic
        StringBuilder stringBuilder1 = new StringBuilder();
        //Using For-each loop
        for (String characters : breakWordsAsACharacter) {
            stringBuilder1.append(Character.toUpperCase(characters.charAt(0))).append(characters.substring(1)).append("");
        }
        System.out.println("Original String Is: " + originalString1 + " After Using StringBuilder: " + stringBuilder1);

        String originalString2 = "software engineer";
        String[] breakAsAWords = originalString2.split("//s+");
        StringBuilder stringBuilder2 = new StringBuilder();
        for (String word : breakAsAWords) {
            if (!word.isEmpty()) {
                stringBuilder2.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        System.out.println("\nOrignal String Is: " + originalString2);
        System.out.println("After Initialize The First Letter Of String: " + stringBuilder2);

        //Using for loop
        String originalString3 = "hello pakistan";
        String[] breakAsAWords1 = originalString3.split("//s+");
        for (int i = 0; i < breakAsAWords1.length; i++) {
            breakAsAWords1[i] = breakAsAWords1[i].substring(0, 1).toUpperCase() + breakAsAWords1[i].substring(1);
        }
        String result = String.join(" ", breakAsAWords1);
        System.out.println("\nOriginal String Is: " + originalString3);
        System.out.println("Using For loop: " + result);

        //Using String into StringBuilder
        String stringInStringBuilder = "Hello World";
        StringBuilder stringBuilder3 = new StringBuilder(stringInStringBuilder);
        for (int i = 0; i < stringBuilder3.length(); i++) {
            char char2 = Character.toUpperCase(stringBuilder3.charAt(i));
            stringBuilder3.setCharAt(i, char2);
        }
        System.out.println("\nOriginal String Is: " + stringInStringBuilder);
        System.out.println("Using String Into StringBuilder: " + stringBuilder3);


    }
}