package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class piece_finished_alert extends torrent_alert {
    private transient long swigCPtr;
    public static final alert_priority priority = alert_priority.swigToEnum(libtorrent_jni.piece_finished_alert_priority_get());
    public static final int alert_type = libtorrent_jni.piece_finished_alert_alert_type_get();
    public static final alert_category_t static_category = new alert_category_t(libtorrent_jni.piece_finished_alert_static_category_get(), false);

    public piece_finished_alert(long j, boolean z) {
        super(libtorrent_jni.piece_finished_alert_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public static long getCPtr(piece_finished_alert piece_finished_alertVar) {
        if (piece_finished_alertVar == null) {
            return 0L;
        }
        return piece_finished_alertVar.swigCPtr;
    }

    public static long swigRelease(piece_finished_alert piece_finished_alertVar) {
        if (piece_finished_alertVar == null) {
            return 0L;
        }
        if (!piece_finished_alertVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = piece_finished_alertVar.swigCPtr;
        piece_finished_alertVar.swigCMemOwn = false;
        piece_finished_alertVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public alert_category_t category() {
        return new alert_category_t(libtorrent_jni.piece_finished_alert_category(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_piece_finished_alert(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public int getPiece_index() {
        return libtorrent_jni.piece_finished_alert_piece_index_get(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.torrent_alert, com.frostwire.jlibtorrent.swig.alert
    public String message() {
        return libtorrent_jni.piece_finished_alert_message(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public int type() {
        return libtorrent_jni.piece_finished_alert_type(this.swigCPtr, this);
    }

    @Override // com.frostwire.jlibtorrent.swig.alert
    public String what() {
        return libtorrent_jni.piece_finished_alert_what(this.swigCPtr, this);
    }
}
