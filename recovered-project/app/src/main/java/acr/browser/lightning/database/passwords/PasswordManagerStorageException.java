package acr.browser.lightning.database.passwords;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordManagerStorageException extends IllegalStateException {
    private final boolean keyFailure;

    public PasswordManagerStorageException(String str) {
        this(str, null, false);
    }

    public PasswordManagerStorageException(String str, Throwable th) {
        this(str, th, false);
    }

    private PasswordManagerStorageException(String str, Throwable th, boolean z) {
        super(str, th);
        this.keyFailure = z;
    }

    public static PasswordManagerStorageException findCause(Throwable th) {
        int i2 = 0;
        while (th != null && i2 < 32) {
            if (!(th instanceof PasswordManagerStorageException)) {
                Throwable cause = th.getCause();
                if (cause == th) {
                    break;
                }
                i2++;
                th = cause;
            } else {
                return (PasswordManagerStorageException) th;
            }
        }
        return null;
    }

    public static boolean isCausedBy(Throwable th) {
        return findCause(th) != null;
    }

    public static PasswordManagerStorageException keyFailure(String str) {
        return new PasswordManagerStorageException(str, null, true);
    }

    public static PasswordManagerStorageException keyFailure(String str, Throwable th) {
        return new PasswordManagerStorageException(str, th, true);
    }

    public boolean isKeyFailure() {
        return this.keyFailure;
    }
}
