class Exp10_1 {
    public static void main(String args[]) {
        String s = "Experiment no:4";
        String s1 = "Java";
        String s2 = "java";
        String s3 = "java";
        String s4 = new String("java");

        System.out.println(s.replace("Experiment no:4", "Practical no:4"));
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.concat("Concat"));
        System.out.println(s.replace('e', 'p'));
        System.out.println(s.contains("Concat"));

        System.out.println(s1 == s2);
        System.out.println(s2 == s3);
        System.out.println(s1.equals(s2));
        System.out.println(s2.equals(s3));
        System.out.println(s2 == s4);
        System.out.println(s2.equals(s4));
    }
}