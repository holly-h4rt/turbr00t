package acr.browser.lightning.database.passwords;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PasswordEntry {
    private String bindingId;
    private long createdTime;
    private String decryptedPassword;
    private String domain;
    private String encryptedPayload;
    private boolean httpsOnly = true;
    private long id;
    private long modifiedTime;
    private String notes;
    private String username;

    public PasswordEntry copyForUpdate() {
        PasswordEntry passwordEntry = new PasswordEntry();
        passwordEntry.id = this.id;
        passwordEntry.bindingId = getBindingId();
        passwordEntry.domain = getDomain();
        passwordEntry.username = getUsername();
        passwordEntry.encryptedPayload = getEncryptedPayload();
        passwordEntry.decryptedPassword = this.decryptedPassword;
        passwordEntry.notes = getNotes();
        passwordEntry.httpsOnly = this.httpsOnly;
        passwordEntry.createdTime = this.createdTime;
        passwordEntry.modifiedTime = this.modifiedTime;
        return passwordEntry;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && getClass() == obj.getClass() && this.id == ((PasswordEntry) obj).id;
        }
        return true;
    }

    public String getBindingId() {
        String str = this.bindingId;
        return str == null ? "" : str;
    }

    public long getCreatedTime() {
        return this.createdTime;
    }

    public String getDecryptedPassword() {
        String str = this.decryptedPassword;
        return str == null ? "" : str;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getEncryptedPayload() {
        String str = this.encryptedPayload;
        return str == null ? "" : str;
    }

    public long getId() {
        return this.id;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public String getNotes() {
        String str = this.notes;
        return str == null ? "" : str;
    }

    public String getUsername() {
        String str = this.username;
        return str == null ? "" : str;
    }

    public boolean hasDecryptedPassword() {
        return this.decryptedPassword != null;
    }

    public boolean hasStoredPassword() {
        String str = this.decryptedPassword;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public int hashCode() {
        return Long.valueOf(this.id).hashCode();
    }

    public boolean isHttpsOnly() {
        return this.httpsOnly;
    }

    public void setBindingId(String str) {
        if (str == null) {
            str = "";
        }
        this.bindingId = str;
    }

    public void setCreatedTime(long j) {
        this.createdTime = j;
    }

    public void setDecryptedPassword(String str) {
        if (str == null) {
            str = "";
        }
        String str2 = this.decryptedPassword;
        if (str2 == null || !str.equals(str2)) {
            this.encryptedPayload = "";
        }
        this.decryptedPassword = str;
    }

    public void setDomain(String str) {
        if (!str.equals(this.domain)) {
            this.encryptedPayload = "";
        }
        this.domain = str;
    }

    public void setEncryptedPayload(String str) {
        if (str == null) {
            str = "";
        }
        this.encryptedPayload = str;
    }

    public void setHttpsOnly(boolean z) {
        if (this.httpsOnly != z) {
            this.encryptedPayload = "";
        }
        this.httpsOnly = z;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setNotes(String str) {
        if (str == null) {
            str = "";
        }
        if (!str.equals(this.notes)) {
            this.encryptedPayload = "";
        }
        this.notes = str;
    }

    public void setUsername(String str) {
        if (str == null) {
            str = "";
        }
        if (!str.equals(this.username)) {
            this.encryptedPayload = "";
        }
        this.username = str;
    }
}
