package acr.browser.lightning.database.passwords;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordAuthenticationChangedException extends IllegalStateException {
    public PasswordAuthenticationChangedException() {
        super("Password Manager authentication changed while the action was pending");
    }
}
