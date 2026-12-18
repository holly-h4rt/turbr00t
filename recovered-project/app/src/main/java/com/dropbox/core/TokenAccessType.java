package com.dropbox.core;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum TokenAccessType {
    ONLINE("online"),
    OFFLINE("offline");

    private String string;

    TokenAccessType(String str) {
        this.string = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.string;
    }
}
