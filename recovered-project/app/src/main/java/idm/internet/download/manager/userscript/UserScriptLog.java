package idm.internet.download.manager.userscript;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserScriptLog {
    public static final String LEVEL_ERROR = "ERROR";
    public static final String LEVEL_INFO = "INFO";
    public static final String PERMISSION_DENIED = "PERMISSION DENIED";
    private long id;
    private String level;
    private String message;
    private String method;
    private boolean permissionDenied;
    private String scriptId;
    private String scriptName;
    private transient String tempText;
    private long timestamp = System.currentTimeMillis();
    private String url;

    public UserScriptLog() {
    }

    public UserScriptLog(String str, String str2, String str3, String str4, String str5, String str6) {
        this.scriptId = str;
        this.scriptName = str2;
        this.level = str3;
        this.method = str4;
        this.message = str5;
        this.url = str6;
    }

    public long getId() {
        return this.id;
    }

    public String getLevel() {
        return this.level;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMethod() {
        return this.method;
    }

    public String getScriptId() {
        return this.scriptId;
    }

    public String getScriptName() {
        return this.scriptName;
    }

    public String getTempText() {
        return this.tempText;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isPermissionDenied() {
        return this.permissionDenied;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public UserScriptLog setPermissionDenied(boolean z) {
        this.permissionDenied = z;
        return this;
    }

    public void setScriptId(String str) {
        this.scriptId = str;
    }

    public void setScriptName(String str) {
        this.scriptName = str;
    }

    public UserScriptLog setTempText(String str) {
        this.tempText = str;
        return this;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "UserScriptLog{id=" + this.id + ", scriptId='" + this.scriptId + "', level='" + this.level + "', message='" + this.message + "', timestamp=" + this.timestamp + '}';
    }
}
