public class Main {
    public static void main(String[] args) {
        Cipher diaryCipher = new Cipher() {
            String lowerVowels = "аеиоуъюя";
            String upperVowels = "АЕИОУЪЮЯ";

            @Override
            public String encrypt(String text) {
                return transform(text, 1);
            }

            @Override
            public String decrypt(String text) {
                return transform(text, -1);
            }

            private String transform(String text, int shift) {
                String reversed = new StringBuilder(text).reverse().toString();
                StringBuilder result = new StringBuilder();

                for (int i = 0; i < reversed.length(); i++) {
                    char c = reversed.charAt(i);
                    int lowerIdx = lowerVowels.indexOf(c);
                    int upperIdx = upperVowels.indexOf(c);

                    if (lowerIdx != -1) {
                        int newIdx;

                        if (shift == 1) {
                            newIdx = (lowerIdx == lowerVowels.length() - 1) ? 0 : lowerIdx + 1;
                        } else {
                            newIdx = (lowerIdx == 0) ? lowerVowels.length() - 1 : lowerIdx - 1;
                        }

                        result.append(lowerVowels.charAt(newIdx));
                    } else if (upperIdx != -1) {
                        int newIdx;

                        if (shift == 1) {
                            newIdx = (upperIdx == upperVowels.length() - 1) ? 0 : upperIdx + 1;
                        } else {
                            newIdx = (upperIdx == 0) ? upperVowels.length() - 1 : upperIdx - 1;
                        }

                        result.append(upperVowels.charAt(newIdx));
                    } else {
                        result.append(c);
                    }
                }

                return result.toString();
            }
        };

        System.out.println(diaryCipher.encrypt("Днес е прекрасен ден."));
        System.out.println(diaryCipher.decrypt(".нид нисеркирп и синД"));
    }
}
