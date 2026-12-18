package com.dropbox.core;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BadResponseCodeException extends BadResponseException {
    private static final long serialVersionUID = 0;
    private final int statusCode;

    public BadResponseCodeException(String str, String str2, int i2) {
        super(str, str2);
        this.statusCode = i2;
    }

    public BadResponseCodeException(String str, String str2, int i2, Throwable th) {
        super(str, str2, th);
        this.statusCode = i2;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
