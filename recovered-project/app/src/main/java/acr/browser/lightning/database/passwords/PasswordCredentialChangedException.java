package acr.browser.lightning.database.passwords;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordCredentialChangedException extends IllegalStateException {
    public PasswordCredentialChangedException() {
        super("Saved credentials changed while the action was pending");
    }
}
