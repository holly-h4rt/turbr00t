package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class bt_peer_connection_handle extends peer_connection_handle {
    private transient long swigCPtr;

    public bt_peer_connection_handle(long j, boolean z) {
        super(libtorrent_jni.bt_peer_connection_handle_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public bt_peer_connection_handle(peer_connection_handle peer_connection_handleVar) {
        this(libtorrent_jni.new_bt_peer_connection_handle(peer_connection_handle.getCPtr(peer_connection_handleVar), peer_connection_handleVar), true);
    }

    public static long getCPtr(bt_peer_connection_handle bt_peer_connection_handleVar) {
        if (bt_peer_connection_handleVar == null) {
            return 0L;
        }
        return bt_peer_connection_handleVar.swigCPtr;
    }

    public static long swigRelease(bt_peer_connection_handle bt_peer_connection_handleVar) {
        if (bt_peer_connection_handleVar == null) {
            return 0L;
        }
        if (!bt_peer_connection_handleVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = bt_peer_connection_handleVar.swigCPtr;
        bt_peer_connection_handleVar.swigCMemOwn = false;
        bt_peer_connection_handleVar.delete();
        return j;
    }

    @Override // com.frostwire.jlibtorrent.swig.peer_connection_handle
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_bt_peer_connection_handle(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }

    public boolean packet_finished() {
        return libtorrent_jni.bt_peer_connection_handle_packet_finished(this.swigCPtr, this);
    }

    public boolean support_extensions() {
        return libtorrent_jni.bt_peer_connection_handle_support_extensions(this.swigCPtr, this);
    }

    public boolean supports_encryption() {
        return libtorrent_jni.bt_peer_connection_handle_supports_encryption(this.swigCPtr, this);
    }
}
