package com.dropbox.core.v2.teamlog;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetTeamEventsContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetTeamEventsContinueError errorValue;

    public GetTeamEventsContinueErrorException(String str, String str2, LocalizedText localizedText, GetTeamEventsContinueError getTeamEventsContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getTeamEventsContinueError));
        if (getTeamEventsContinueError != null) {
            this.errorValue = getTeamEventsContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
