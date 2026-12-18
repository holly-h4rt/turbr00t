package acr.browser.lightning.database;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HistoryRecord {
    private String domain;
    private CharSequence header;
    private long id;

    @md2("modifiedDate")
    @xh0
    private long modifiedDate;
    private CharSequence time;

    @md2("mTitle")
    @xh0
    private String title;

    @md2("mUrl")
    @xh0
    private String url;

    public String getDomain() {
        return this.domain;
    }

    public CharSequence getHeader() {
        return this.header;
    }

    public long getId() {
        return this.id;
    }

    public long getModifiedDate() {
        return this.modifiedDate;
    }

    public CharSequence getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDomain(String str) {
        if (str == null) {
            str = "";
        }
        this.domain = str;
    }

    public void setHeader(CharSequence charSequence) {
        this.header = charSequence;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setModifiedDate(long j) {
        this.modifiedDate = j;
    }

    public void setTime(CharSequence charSequence) {
        this.time = charSequence;
    }

    public void setTitle(String str) {
        if (str == null) {
            str = "";
        }
        this.title = str;
    }

    public void setUrl(String str) {
        if (str == null) {
            str = "";
        }
        this.url = str;
    }
}
