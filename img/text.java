}class Pattern {
    public static void main(String[] arg) {
        int m = 64;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                m = m + 1;
                System.out.print(" "+(char) m);
            }
            System.out.println();
        }
    }
}