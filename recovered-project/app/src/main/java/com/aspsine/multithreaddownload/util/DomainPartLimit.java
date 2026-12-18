package com.aspsine.multithreaddownload.util;

import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DomainPartLimit {

    @md2("domain")
    @xh0
    private String domain;

    @md2("id")
    @xh0
    private long id;

    @md2("numberOfParts")
    @xh0
    private int numberOfParts;

    @md2("useForSubDomain")
    @xh0
    private boolean useForSubDomain;

    public DomainPartLimit() {
    }

    public DomainPartLimit(long j, String str, int i2, boolean z) {
        this.id = j;
        this.domain = str;
        this.numberOfParts = i2;
        this.useForSubDomain = z;
    }

    public String getDomain() {
        return this.domain;
    }

    public long getId() {
        return this.id;
    }

    public int getNumberOfParts() {
        return this.numberOfParts;
    }

    public boolean isUseForSubDomain() {
        return this.useForSubDomain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setNumberOfParts(int i2) {
        this.numberOfParts = i2;
    }

    public void setUseForSubDomain(boolean z) {
        this.useForSubDomain = z;
    }
}
