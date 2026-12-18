package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.swig.session_stats_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class SessionStatsAlert extends AbstractAlert<session_stats_alert> {
    public SessionStatsAlert(session_stats_alert session_stats_alertVar) {
        super(session_stats_alertVar);
    }

    public long value(int i2) {
        return ((session_stats_alert) this.alert).get_value(i2);
    }
}
