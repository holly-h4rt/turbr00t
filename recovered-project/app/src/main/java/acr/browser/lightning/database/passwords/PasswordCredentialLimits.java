package acr.browser.lightning.database.passwords;

import i.f30;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordCredentialLimits {
    public static final int MAX_NOTES_CHARACTERS = 10000;
    public static final int MAX_PASSWORD_CHARACTERS = 500;
    public static final int MAX_TARGET_CHARACTERS = 512;
    public static final long MAX_TRANSFER_BYTES = 20971520;
    public static final int MAX_TRANSFER_RECORDS = 10000;
    public static final int MAX_USERNAME_CHARACTERS = 500;

    private PasswordCredentialLimits() {
    }

    public static boolean isWellFormedUtf16(CharSequence charSequence) {
        int i2 = 0;
        while (i2 < charSequence.length()) {
            char charAt = charSequence.charAt(i2);
            if (Character.isHighSurrogate(charAt)) {
                i2++;
                if (i2 >= charSequence.length() || !Character.isLowSurrogate(charSequence.charAt(i2))) {
                    return false;
                }
            } else if (Character.isLowSurrogate(charAt)) {
                return false;
            }
            i2++;
        }
        return true;
    }

    public static void requireValidCredential(String str, String str2, String str3, String str4) {
        requireValidText("target", str, 512);
        requireValidText("username", str2, 500);
        requireValidText("password", str3, 500);
        if (str4 != null) {
            requireValidText("notes", str4, 10000);
        }
        if (str2.isEmpty() && str3.isEmpty()) {
            jk.m6316("Credential username and password are both empty");
        }
    }

    private static void requireValidText(String str, String str2, int i2) {
        if (str2.length() <= i2) {
            if (isWellFormedUtf16(str2)) {
                return;
            }
            jk.m6316(f30.m5288("Credential ", str, " contains malformed UTF-16"));
        } else {
            throw new IllegalArgumentException("Credential " + str + " exceeds " + i2 + " characters");
        }
    }
}
