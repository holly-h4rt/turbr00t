package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UpdateFolderPolicyErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UpdateFolderPolicyError errorValue;

    public UpdateFolderPolicyErrorException(String str, String str2, LocalizedText localizedText, UpdateFolderPolicyError updateFolderPolicyError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, updateFolderPolicyError));
        if (updateFolderPolicyError != null) {
            this.errorValue = updateFolderPolicyError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
