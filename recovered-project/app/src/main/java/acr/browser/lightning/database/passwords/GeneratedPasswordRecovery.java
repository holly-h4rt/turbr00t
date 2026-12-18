package acr.browser.lightning.database.passwords;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class GeneratedPasswordRecovery {
    private final String bindingId;
    private final long createdTime;
    private final long expiresTime;
    private final boolean httpsOnly;
    private final long id;
    private final String password;
    private final String target;
    private final String username;

    public GeneratedPasswordRecovery(long j, String str, String str2, String str3, String str4, boolean z, long j2, long j3) {
        this.id = j;
        this.bindingId = str;
        this.target = str2;
        this.username = str3;
        this.password = str4;
        this.httpsOnly = z;
        this.createdTime = j2;
        this.expiresTime = j3;
    }

    public String getBindingId() {
        return this.bindingId;
    }

    public long getCreatedTime() {
        return this.createdTime;
    }

    public long getExpiresTime() {
        return this.expiresTime;
    }

    public long getId() {
        return this.id;
    }

    public String getPassword() {
        return this.password;
    }

    public String getTarget() {
        return this.target;
    }

    public String getUsername() {
        return this.username;
    }

    public boolean isHttpsOnly() {
        return this.httpsOnly;
    }
}
