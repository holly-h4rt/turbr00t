package com.aspsine.multithreaddownload.util;

import i.d43;
import i.md2;
import i.xh0;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Credential {

    @md2("domain")
    @xh0
    private String domain;

    @md2("id")
    @xh0
    private long id;

    @md2("password")
    @xh0
    private String password;

    @md2("use4SubDomain")
    @xh0
    private boolean use4SubDomain;

    @md2("username")
    @xh0
    private String username;

    public Credential() {
    }

    public Credential(long j, String str, String str2, String str3, boolean z) {
        this.id = j;
        this.domain = str;
        this.username = str2;
        this.password = str3;
        this.use4SubDomain = z;
    }

    public String getBasicAuthorization() {
        return d43.m4455(this.username, this.password);
    }

    public String getDomain() {
        String str = this.domain;
        return str == null ? "" : str;
    }

    public long getId() {
        return this.id;
    }

    public String getPassword() {
        String str = this.password;
        return str == null ? "" : str;
    }

    public String getPasswordMasked() {
        String str = this.password;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < this.password.length(); i2++) {
            sb.append("*");
        }
        return sb.toString();
    }

    public String getUsername() {
        String str = this.username;
        return str == null ? "" : str;
    }

    public boolean isUse4SubDomain() {
        return this.use4SubDomain;
    }

    public void setId(long j) {
        this.id = j;
    }
}
