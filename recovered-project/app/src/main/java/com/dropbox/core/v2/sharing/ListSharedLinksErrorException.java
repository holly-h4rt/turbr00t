package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListSharedLinksErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListSharedLinksError errorValue;

    public ListSharedLinksErrorException(String str, String str2, LocalizedText localizedText, ListSharedLinksError listSharedLinksError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listSharedLinksError));
        if (listSharedLinksError != null) {
            this.errorValue = listSharedLinksError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
