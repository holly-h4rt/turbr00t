package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class torrent_delete_failed_alert extends torrent_alert {
    private transient long swigCPtr;
    public static final alert_priority priority = alert_priority.swigToEnum(libtorrent_jni.torrent_delete_failed_alert_priority_get());
    public static final int alert_type = libtorrent_jni.torrent_delete_failed_alert_alert_type_get();
    public static final alert_category_t static_category = new alert_category_t(libtorrent_jni.torrent_delete_failed_alert_static_category_get(), false);

    public torrent_delete_failed_alert(long j, boolean z) {
        super(libtorrent_jni.torrent_delete_failed_alert_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public static long getCPtr(torrent_delete_failed_alert torrent_delete_failed_alertVar) {
        if (torrent_delete_failed_alertVar == null) {
            return 0L;
        }
        return torrent_delete_failed_alertVar.swigCPtr;
    }

    public static long swigRelease(torrent_delete_failed_alert torrent_delete_failed_alertVar) {
        if (torrent_delete_failed_alertVar == null) {
            return 0L;
        }
        if (!torrent_delete_failed_alertVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = torrent_delete_failed_alertVar.swigCPtr;
        torrent_delete_failed_alertVar.swigCMemOwn = false;
        torrent_delete_failed_alertVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public alert_category_t category() {
        return new alert_category_t(libtorrent_jni.torrent_delete_failed_alert_category(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_torrent_delete_failed_alert(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public error_code getError() {
        long j = libtorrent_jni.torrent_delete_failed_alert_error_get(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new error_code(j, false);
    }

    public info_hash_t getInfo_hashes() {
        long j = libtorrent_jni.torrent_delete_failed_alert_info_hashes_get(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new info_hash_t(j, false);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public String message() {
        return libtorrent_jni.torrent_delete_failed_alert_message(this.swigCPtr, this);
    }

    public void setInfo_hashes(info_hash_t info_hash_tVar) {
        libtorrent_jni.torrent_delete_failed_alert_info_hashes_set(this.swigCPtr, this, info_hash_t.getCPtr(info_hash_tVar), info_hash_tVar);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public int type() {
        return libtorrent_jni.torrent_delete_failed_alert_type(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String what() {
        return libtorrent_jni.torrent_delete_failed_alert_what(this.swigCPtr, this);
    }
}
