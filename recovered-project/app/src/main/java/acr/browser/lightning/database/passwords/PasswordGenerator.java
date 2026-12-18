package acr.browser.lightning.database.passwords;

import i.jk;
import java.security.SecureRandom;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordGenerator {
    static final int MAX_GENERATED_PASSWORD_LENGTH = 200;
    static final int MIN_STRONG_PASSWORD_LENGTH = 8;
    private static final int MIN_SYMBOL_COUNT = 2;
    private static final String PASSWORD_CHARS = "abcdefghijkmnpqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ23456789-_.:!";
    private static final String PASSWORD_DIGIT_CHARS = "23456789";
    private static final String PASSWORD_LOWER_CHARS = "abcdefghijkmnpqrstuvwxyz";
    private static final String PASSWORD_SYMBOL_CHARS = "-_.:!";
    private static final String PASSWORD_UPPER_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ";
    private static final int STANDARD_STRONG_PASSWORD_LENGTH = 15;

    private PasswordGenerator() {
    }

    public static boolean canGenerate(int i2, int i3) {
        if (i2 < 0 || i3 < 0 || i2 > 200) {
            return false;
        }
        return i3 <= 0 || (i3 >= 8 && i2 <= i3);
    }

    public static String generate() {
        return generate(0);
    }

    public static String generate(int i2) {
        return generate(0, i2);
    }

    public static String generate(int i2, int i3) {
        int i4;
        if (!canGenerate(i2, i3)) {
            jk.m6316("Password length constraints are infeasible");
            return null;
        }
        SecureRandom secureRandom = new SecureRandom();
        int max = Math.max(15, i2);
        if (i3 > 0) {
            max = Math.min(max, i3);
        }
        int min = Math.min(max, 200);
        char[] cArr = new char[min];
        if (min > 0) {
            try {
                cArr[0] = PASSWORD_LOWER_CHARS.charAt(secureRandom.nextInt(24));
                i4 = 1;
            } finally {
                Arrays.fill(cArr, (char) 0);
            }
        } else {
            i4 = 0;
        }
        if (i4 < min) {
            cArr[i4] = PASSWORD_UPPER_CHARS.charAt(secureRandom.nextInt(24));
            i4++;
        }
        if (i4 < min) {
            cArr[i4] = PASSWORD_DIGIT_CHARS.charAt(secureRandom.nextInt(8));
            i4++;
        }
        int i5 = 0;
        while (i5 < 2 && i4 < min) {
            cArr[i4] = PASSWORD_SYMBOL_CHARS.charAt(secureRandom.nextInt(5));
            i5++;
            i4++;
        }
        while (i4 < min) {
            cArr[i4] = PASSWORD_CHARS.charAt(secureRandom.nextInt(61));
            i4++;
        }
        for (int i6 = min - 1; i6 > 0; i6--) {
            int nextInt = secureRandom.nextInt(i6 + 1);
            char c = cArr[i6];
            cArr[i6] = cArr[nextInt];
            cArr[nextInt] = c;
        }
        return new String(cArr);
    }
}
