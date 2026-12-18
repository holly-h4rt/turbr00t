package com.aspsine.multithreaddownload.util;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class WebsiteLimit {

    @md2("domain")
    @xh0
    private String domain;

    @md2("downloadLink")
    @xh0
    private boolean downloadLink;

    @md2("id")
    @xh0
    private long id;

    @md2("limit")
    @xh0
    private int limit;

    @md2("refererLink")
    @xh0
    private boolean refererLink;

    public WebsiteLimit() {
    }

    public WebsiteLimit(long j, String str, int i2, boolean z, boolean z2) {
        this.id = j;
        this.domain = str;
        this.limit = i2;
        this.downloadLink = z;
        this.refererLink = z2;
    }

    public String getDomain() {
        return this.domain;
    }

    public long getId() {
        return this.id;
    }

    public int getLimit() {
        return this.limit;
    }

    public boolean isDownloadLink() {
        return this.downloadLink;
    }

    public boolean isRefererLink() {
        return this.refererLink;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setDownloadLink(boolean z) {
        this.downloadLink = z;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setLimit(int i2) {
        this.limit = i2;
    }

    public void setRefererLink(boolean z) {
        this.refererLink = z;
    }
}
