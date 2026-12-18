package org.jsoup;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HttpStatusException extends IOException {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f18379;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f18380;

    public HttpStatusException(String str, int i2, String str2) {
        super(str + ". Status=" + i2 + ", URL=[" + str2 + "]");
        this.f18379 = i2;
        this.f18380 = str2;
    }

    public int getStatusCode() {
        return this.f18379;
    }

    public String getUrl() {
        return this.f18380;
    }
}
