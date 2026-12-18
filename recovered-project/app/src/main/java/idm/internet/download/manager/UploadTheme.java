package idm.internet.download.manager;

import acr.browser.lightning.view.BookmarksWriter;
import com.google.android.gms.common.Scopes;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UploadTheme {

    @md2("author")
    @xh0
    private String author;

    @md2("dark")
    @xh0
    private int dark;

    @md2("description")
    @xh0
    private String description;

    @md2("did")
    @xh0
    private String deviceId;

    @md2(Scopes.EMAIL)
    @xh0
    private String email;

    @md2("screenshot")
    @xh0
    private String screenshot;

    @md2("themedata")
    @xh0
    private String themedata;

    @md2(BookmarksWriter.TITLE)
    @xh0
    private String title;

    @md2("transaction")
    @xh0
    private String transaction;

    public UploadTheme() {
    }

    public UploadTheme(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8) {
        this.transaction = str;
        this.title = str2;
        this.description = str3;
        this.author = str4;
        this.email = str5;
        this.dark = i2;
        this.themedata = str6;
        this.screenshot = str7;
        this.deviceId = str8;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getDark() {
        return this.dark;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEmail() {
        return this.email;
    }

    public String getScreenshot() {
        return this.screenshot;
    }

    public String getThemedata() {
        return this.themedata;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTransaction() {
        return this.transaction;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setDark(int i2) {
        this.dark = i2;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setScreenshot(String str) {
        this.screenshot = str;
    }

    public void setThemedata(String str) {
        this.themedata = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTransaction(String str) {
        this.transaction = str;
    }
}
