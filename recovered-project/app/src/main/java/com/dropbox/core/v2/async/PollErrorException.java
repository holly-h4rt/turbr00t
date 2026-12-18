package com.dropbox.core.v2.async;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PollErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PollError errorValue;

    public PollErrorException(String str, String str2, LocalizedText localizedText, PollError pollError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, pollError));
        if (pollError != null) {
            this.errorValue = pollError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
