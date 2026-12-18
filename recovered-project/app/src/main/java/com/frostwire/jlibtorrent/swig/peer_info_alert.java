package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class peer_info_alert extends torrent_alert {
    private transient long swigCPtr;
    public static final alert_priority priority = alert_priority.swigToEnum(libtorrent_jni.peer_info_alert_priority_get());
    public static final int alert_type = libtorrent_jni.peer_info_alert_alert_type_get();
    public static final alert_category_t static_category = new alert_category_t(libtorrent_jni.peer_info_alert_static_category_get(), false);

    public peer_info_alert(long j, boolean z) {
        super(libtorrent_jni.peer_info_alert_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public static long getCPtr(peer_info_alert peer_info_alertVar) {
        if (peer_info_alertVar == null) {
            return 0L;
        }
        return peer_info_alertVar.swigCPtr;
    }

    public static long swigRelease(peer_info_alert peer_info_alertVar) {
        if (peer_info_alertVar == null) {
            return 0L;
        }
        if (!peer_info_alertVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = peer_info_alertVar.swigCPtr;
        peer_info_alertVar.swigCMemOwn = false;
        peer_info_alertVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public alert_category_t category() {
        return new alert_category_t(libtorrent_jni.peer_info_alert_category(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_peer_info_alert(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public peer_info_vector getPeer_info() {
        long peer_info_alert_peer_info_get = libtorrent_jni.peer_info_alert_peer_info_get(this.swigCPtr, this);
        if (peer_info_alert_peer_info_get == 0) {
            return null;
        }
        return new peer_info_vector(peer_info_alert_peer_info_get, false);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public String message() {
        return libtorrent_jni.peer_info_alert_message(this.swigCPtr, this);
    }

    public void setPeer_info(peer_info_vector peer_info_vectorVar) {
        libtorrent_jni.peer_info_alert_peer_info_set(this.swigCPtr, this, peer_info_vector.getCPtr(peer_info_vectorVar), peer_info_vectorVar);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public int type() {
        return libtorrent_jni.peer_info_alert_type(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String what() {
        return libtorrent_jni.peer_info_alert_what(this.swigCPtr, this);
    }
}
