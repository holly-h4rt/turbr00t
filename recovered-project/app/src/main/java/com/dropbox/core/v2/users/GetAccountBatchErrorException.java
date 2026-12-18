package com.dropbox.core.v2.users;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetAccountBatchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetAccountBatchError errorValue;

    public GetAccountBatchErrorException(String str, String str2, LocalizedText localizedText, GetAccountBatchError getAccountBatchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getAccountBatchError));
        if (getAccountBatchError != null) {
            this.errorValue = getAccountBatchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
