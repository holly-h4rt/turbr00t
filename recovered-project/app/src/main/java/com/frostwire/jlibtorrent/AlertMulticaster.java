package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.alerts.Alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class AlertMulticaster implements AlertListener {
    private final AlertListener a;
    private final AlertListener b;

    public AlertMulticaster(AlertListener alertListener, AlertListener alertListener2) {
        this.a = alertListener;
        this.b = alertListener2;
    }

    public static AlertListener add(AlertListener alertListener, AlertListener alertListener2) {
        return addInternal(alertListener, alertListener2);
    }

    private static AlertListener addInternal(AlertListener alertListener, AlertListener alertListener2) {
        return alertListener == null ? alertListener2 : alertListener2 != null ? new AlertMulticaster(alertListener, alertListener2) : alertListener;
    }

    private AlertListener remove(AlertListener alertListener) {
        AlertListener alertListener2 = this.a;
        AlertListener alertListener3 = this.b;
        if (alertListener == alertListener2) {
            return alertListener3;
        }
        if (alertListener == alertListener3) {
            return alertListener2;
        }
        AlertListener removeInternal = removeInternal(alertListener2, alertListener);
        AlertListener removeInternal2 = removeInternal(this.b, alertListener);
        return (removeInternal == this.a && removeInternal2 == this.b) ? this : addInternal(removeInternal, removeInternal2);
    }

    public static AlertListener remove(AlertListener alertListener, AlertListener alertListener2) {
        return removeInternal(alertListener, alertListener2);
    }

    private static AlertListener removeInternal(AlertListener alertListener, AlertListener alertListener2) {
        if (alertListener == alertListener2 || alertListener == null) {
            return null;
        }
        return alertListener instanceof AlertMulticaster ? ((AlertMulticaster) alertListener).remove(alertListener2) : alertListener;
    }

    @Override // com.frostwire.jlibtorrent.AlertListener
    public void alert(Alert<?> alert) {
        this.a.alert(alert);
        this.b.alert(alert);
    }

    @Override // com.frostwire.jlibtorrent.AlertListener
    public int[] types() {
        return null;
    }
}
