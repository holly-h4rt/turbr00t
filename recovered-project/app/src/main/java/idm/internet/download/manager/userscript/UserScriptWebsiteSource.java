package idm.internet.download.manager.userscript;

import i.d43;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserScriptWebsiteSource {
    private long id;
    private String title;
    private String url;

    public UserScriptWebsiteSource() {
    }

    public UserScriptWebsiteSource(long j, String str, String str2) {
        this.id = j;
        this.title = str;
        this.url = str2;
    }

    public long getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return d43.m4429(this.title, this.url);
    }
}
