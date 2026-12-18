package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListMembersDevicesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListMembersDevicesError errorValue;

    public ListMembersDevicesErrorException(String str, String str2, LocalizedText localizedText, ListMembersDevicesError listMembersDevicesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listMembersDevicesError));
        if (listMembersDevicesError != null) {
            this.errorValue = listMembersDevicesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
