package org.jsoup;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UnsupportedMimeTypeException extends IOException {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f18381;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f18382;

    public UnsupportedMimeTypeException(String str, String str2, String str3) {
        super(str);
        this.f18381 = str2;
        this.f18382 = str3;
    }

    public String getMimeType() {
        return this.f18381;
    }

    public String getUrl() {
        return this.f18382;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + ". Mimetype=" + this.f18381 + ", URL=" + this.f18382;
    }
}
