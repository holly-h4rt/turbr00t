package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersTransferFormerMembersFilesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersTransferFormerMembersFilesError errorValue;

    public MembersTransferFormerMembersFilesErrorException(String str, String str2, LocalizedText localizedText, MembersTransferFormerMembersFilesError membersTransferFormerMembersFilesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersTransferFormerMembersFilesError));
        if (membersTransferFormerMembersFilesError != null) {
            this.errorValue = membersTransferFormerMembersFilesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
