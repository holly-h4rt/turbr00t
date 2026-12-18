package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetProfilePhotoErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersSetProfilePhotoError errorValue;

    public MembersSetProfilePhotoErrorException(String str, String str2, LocalizedText localizedText, MembersSetProfilePhotoError membersSetProfilePhotoError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersSetProfilePhotoError));
        if (membersSetProfilePhotoError != null) {
            this.errorValue = membersSetProfilePhotoError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
