package com.dropbox.core.v2.teamlog;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetTeamEventsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetTeamEventsError errorValue;

    public GetTeamEventsErrorException(String str, String str2, LocalizedText localizedText, GetTeamEventsError getTeamEventsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getTeamEventsError));
        if (getTeamEventsError != null) {
            this.errorValue = getTeamEventsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
