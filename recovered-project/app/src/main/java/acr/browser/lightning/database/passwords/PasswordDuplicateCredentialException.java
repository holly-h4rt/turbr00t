package acr.browser.lightning.database.passwords;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PasswordDuplicateCredentialException extends IllegalStateException {
    public PasswordDuplicateCredentialException() {
        super("A credential already exists for this site and username");
    }
}
