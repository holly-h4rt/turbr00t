package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.ErrorCode;
import com.frostwire.jlibtorrent.Operation;
import com.frostwire.jlibtorrent.swig.peer_error_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PeerErrorAlert extends PeerAlert<peer_error_alert> {
    public PeerErrorAlert(peer_error_alert peer_error_alertVar) {
        super(peer_error_alertVar);
    }

    public ErrorCode error() {
        return new ErrorCode(((peer_error_alert) this.alert).getError());
    }

    public Operation operation() {
        return Operation.fromSwig(((peer_error_alert) this.alert).getOp());
    }
}
