package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersDeleteProfilePhotoErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersDeleteProfilePhotoError errorValue;

    public MembersDeleteProfilePhotoErrorException(String str, String str2, LocalizedText localizedText, MembersDeleteProfilePhotoError membersDeleteProfilePhotoError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersDeleteProfilePhotoError));
        if (membersDeleteProfilePhotoError != null) {
            this.errorValue = membersDeleteProfilePhotoError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
