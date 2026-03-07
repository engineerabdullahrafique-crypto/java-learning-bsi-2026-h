public class Main {

    public static void main(String[] args) {
        StringBuffer stringBuffer1 = new StringBuffer("Abdullah");
        System.out.println(stringBuffer1.capacity());
        System.out.println("\n"+stringBuffer1.length());
        stringBuffer1.append(" Rafique");
        System.out.println("\nBuffer String 1: " + stringBuffer1);
        stringBuffer1.deleteCharAt(9);
        System.out.println("\nBuffer String 1: " + stringBuffer1);
        stringBuffer1.insert(0, "Java ");
        System.out.println("\nBuffer String 1: " + stringBuffer1);
        System.out.println("\n-------StringBuffer-------");
        StringBuffer stringBuffer2 = new StringBuffer();
        //stringBuffer2.append("Java is an Object Oriented Language");
        stringBuffer2.append("Java ");
        stringBuffer2.append("is ");
        stringBuffer2.append("an ");
        stringBuffer2.append("object ");
        stringBuffer2.append("Oriented ");
        stringBuffer2.append("Language");
        long startTimeOfStringBuffer = System.currentTimeMillis();
        for (int i = 0; i < stringBuffer2.length(); i++) {
            char charForStringBuffer = stringBuffer2.charAt(i);
            System.out.print(charForStringBuffer);
        }
        long endTimeOfStringBuffer = System.currentTimeMillis();
        long differenceOfTimeBuffer = endTimeOfStringBuffer - startTimeOfStringBuffer;
        System.out.println("\nTraversal Time In StringBuffer: " + differenceOfTimeBuffer + "ms");

        System.out.println("\n-------StringBuilder-------");
        StringBuilder stringBuilder1 = new StringBuilder();
        stringBuilder1.append("Java ");
        stringBuilder1.append("is ");
        stringBuilder1.append("an ");
        stringBuilder1.append("object ");
        stringBuilder1.append("Oriented ");
        stringBuilder1.append("Language");
        long startTimeOfStringBuilder = System.currentTimeMillis();
        for (int i = 0; i < stringBuilder1.length(); i++) {
            char charForStringBuilder = stringBuilder1.charAt(i);
            System.out.print(charForStringBuilder);
        }
        long endTimOfStringBuilder = System.currentTimeMillis();
        long differenceOfTimeOfBuilder = endTimOfStringBuilder - startTimeOfStringBuilder;
        System.out.println("\nTraversal Time In StringBuilder: " + differenceOfTimeOfBuilder + "ms");

        //comparing time
        if(differenceOfTimeBuffer < differenceOfTimeOfBuilder){
            System.out.println("\nStringBuffer Is Faster");
        } else if (differenceOfTimeBuffer>differenceOfTimeOfBuilder) {
            System.out.println("\nStringBuilder Is Faster");
        }else{
            System.out.println("\nBoth Are Equal");
        }

    }

}