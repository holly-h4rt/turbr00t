package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFileRequestsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFileRequestsError errorValue;

    public ListFileRequestsErrorException(String str, String str2, LocalizedText localizedText, ListFileRequestsError listFileRequestsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFileRequestsError));
        if (listFileRequestsError != null) {
            this.errorValue = listFileRequestsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
