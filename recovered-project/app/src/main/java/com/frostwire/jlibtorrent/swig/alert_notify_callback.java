package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class alert_notify_callback {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public alert_notify_callback() {
        this(libtorrent_jni.new_alert_notify_callback(), true);
        libtorrent_jni.alert_notify_callback_director_connect(this, this.swigCPtr, true, true);
    }

    public alert_notify_callback(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(alert_notify_callback alert_notify_callbackVar) {
        if (alert_notify_callbackVar == null) {
            return 0L;
        }
        return alert_notify_callbackVar.swigCPtr;
    }

    public static long swigRelease(alert_notify_callback alert_notify_callbackVar) {
        if (alert_notify_callbackVar == null) {
            return 0L;
        }
        if (!alert_notify_callbackVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = alert_notify_callbackVar.swigCPtr;
        alert_notify_callbackVar.swigCMemOwn = false;
        alert_notify_callbackVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_alert_notify_callback(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void on_alert() {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        if (cls == alert_notify_callback.class) {
            libtorrent_jni.alert_notify_callback_on_alert(j, this);
        } else {
            libtorrent_jni.alert_notify_callback_on_alertSwigExplicitalert_notify_callback(j, this);
        }
    }

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        libtorrent_jni.alert_notify_callback_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        libtorrent_jni.alert_notify_callback_change_ownership(this, this.swigCPtr, true);
    }
}
