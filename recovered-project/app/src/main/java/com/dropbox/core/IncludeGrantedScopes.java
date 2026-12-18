package com.dropbox.core;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum IncludeGrantedScopes {
    USER,
    TEAM;

    @Override // java.lang.Enum
    public String toString() {
        return name().toLowerCase();
    }
}
