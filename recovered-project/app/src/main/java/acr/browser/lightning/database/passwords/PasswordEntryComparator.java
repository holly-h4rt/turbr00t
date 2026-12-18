package acr.browser.lightning.database.passwords;

import java.util.Comparator;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordEntryComparator implements Comparator<PasswordEntry> {
    private final boolean compareHost;
    public static final PasswordEntryComparator BY_USERNAME = new PasswordEntryComparator(false);
    public static final PasswordEntryComparator BY_HOST_AND_USERNAME = new PasswordEntryComparator(true);

    private PasswordEntryComparator(boolean z) {
        this.compareHost = z;
    }

    public static String credentialHostKey(PasswordEntry passwordEntry) {
        return credentialHostKey(passwordEntry.getDomain());
    }

    public static String credentialHostKey(String str) {
        String normalizeStoredTarget = PasswordCredentialTarget.normalizeStoredTarget(str);
        return normalizeStoredTarget == null ? "" : normalizeStoredTarget;
    }

    @Override // java.util.Comparator
    public int compare(PasswordEntry passwordEntry, PasswordEntry passwordEntry2) {
        int compare;
        if (passwordEntry == passwordEntry2) {
            return 0;
        }
        if (passwordEntry == null) {
            return -1;
        }
        if (passwordEntry2 == null) {
            return 1;
        }
        boolean z = this.compareHost;
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        if (z && (compare = comparator.compare(credentialHostKey(passwordEntry), credentialHostKey(passwordEntry2))) != 0) {
            return compare;
        }
        int compare2 = comparator.compare(passwordEntry.getUsername(), passwordEntry2.getUsername());
        return compare2 == 0 ? Long.compare(passwordEntry.getId(), passwordEntry2.getId()) : compare2;
    }
}
