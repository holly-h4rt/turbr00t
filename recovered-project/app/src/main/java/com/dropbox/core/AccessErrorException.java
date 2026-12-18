package com.dropbox.core;

import com.dropbox.core.v2.auth.AccessError;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AccessErrorException extends DbxException {
    private static final long serialVersionUID = 0;
    private final AccessError accessError;

    public AccessErrorException(String str, String str2, AccessError accessError) {
        super(str, str2);
        this.accessError = accessError;
    }

    public AccessError getAccessError() {
        return this.accessError;
    }
}
