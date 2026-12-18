package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.alerts.Alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface AlertListener {
    void alert(Alert<?> alert);

    int[] types();
}
