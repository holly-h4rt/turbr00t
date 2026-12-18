package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.ErrorCode;
import com.frostwire.jlibtorrent.swig.session_error_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class SessionErrorAlert extends AbstractAlert<session_error_alert> {
    public SessionErrorAlert(session_error_alert session_error_alertVar) {
        super(session_error_alertVar);
    }

    public ErrorCode error() {
        return new ErrorCode(((session_error_alert) this.alert).getError());
    }
}
