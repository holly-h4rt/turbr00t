package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class tracker_alert extends torrent_alert {
    private transient long swigCPtr;

    public tracker_alert(long j, boolean z) {
        super(libtorrent_jni.tracker_alert_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public static long getCPtr(tracker_alert tracker_alertVar) {
        if (tracker_alertVar == null) {
            return 0L;
        }
        return tracker_alertVar.swigCPtr;
    }

    public static long swigRelease(tracker_alert tracker_alertVar) {
        if (tracker_alertVar == null) {
            return 0L;
        }
        if (!tracker_alertVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = tracker_alertVar.swigCPtr;
        tracker_alertVar.swigCMemOwn = false;
        tracker_alertVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_tracker_alert(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public tcp_endpoint get_local_endpoint() {
        return new tcp_endpoint(libtorrent_jni.tracker_alert_get_local_endpoint(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public String message() {
        return libtorrent_jni.tracker_alert_message(this.swigCPtr, this);
    }

    public String tracker_url() {
        return libtorrent_jni.tracker_alert_tracker_url(this.swigCPtr, this);
    }
}
