package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DeleteAllClosedFileRequestsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DeleteAllClosedFileRequestsError errorValue;

    public DeleteAllClosedFileRequestsErrorException(String str, String str2, LocalizedText localizedText, DeleteAllClosedFileRequestsError deleteAllClosedFileRequestsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, deleteAllClosedFileRequestsError));
        if (deleteAllClosedFileRequestsError != null) {
            this.errorValue = deleteAllClosedFileRequestsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
