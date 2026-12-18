package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListMemberDevicesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListMemberDevicesError errorValue;

    public ListMemberDevicesErrorException(String str, String str2, LocalizedText localizedText, ListMemberDevicesError listMemberDevicesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listMemberDevicesError));
        if (listMemberDevicesError != null) {
            this.errorValue = listMemberDevicesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
