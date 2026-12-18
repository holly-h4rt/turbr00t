package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TransferFolderErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TransferFolderError errorValue;

    public TransferFolderErrorException(String str, String str2, LocalizedText localizedText, TransferFolderError transferFolderError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, transferFolderError));
        if (transferFolderError != null) {
            this.errorValue = transferFolderError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
