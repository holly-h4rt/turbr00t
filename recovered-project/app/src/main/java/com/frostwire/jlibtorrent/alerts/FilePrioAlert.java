package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.ErrorCode;
import com.frostwire.jlibtorrent.Operation;
import com.frostwire.jlibtorrent.swig.file_prio_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FilePrioAlert extends TorrentAlert<file_prio_alert> {
    public FilePrioAlert(file_prio_alert file_prio_alertVar) {
        super(file_prio_alertVar);
    }

    public ErrorCode error() {
        return new ErrorCode(((file_prio_alert) this.alert).getError());
    }

    public Operation operation() {
        return Operation.fromSwig(((file_prio_alert) this.alert).getOp());
    }
}
