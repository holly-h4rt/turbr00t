package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DownloadZipErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DownloadZipError errorValue;

    public DownloadZipErrorException(String str, String str2, LocalizedText localizedText, DownloadZipError downloadZipError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, downloadZipError));
        if (downloadZipError != null) {
            this.errorValue = downloadZipError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
