package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class peer_connection_handle {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public peer_connection_handle(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public peer_connection_handle(SWIGTYPE_p_std__weak_ptrT_peer_connection_t sWIGTYPE_p_std__weak_ptrT_peer_connection_t) {
        this(libtorrent_jni.new_peer_connection_handle(SWIGTYPE_p_std__weak_ptrT_peer_connection_t.getCPtr(sWIGTYPE_p_std__weak_ptrT_peer_connection_t)), true);
    }

    public static long getCPtr(peer_connection_handle peer_connection_handleVar) {
        if (peer_connection_handleVar == null) {
            return 0L;
        }
        return peer_connection_handleVar.swigCPtr;
    }

    public static long swigRelease(peer_connection_handle peer_connection_handleVar) {
        if (peer_connection_handleVar == null) {
            return 0L;
        }
        if (!peer_connection_handleVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = peer_connection_handleVar.swigCPtr;
        peer_connection_handleVar.swigCMemOwn = false;
        peer_connection_handleVar.delete();
        return j;
    }

    public torrent_handle associated_torrent() {
        return new torrent_handle(libtorrent_jni.peer_connection_handle_associated_torrent(this.swigCPtr, this), true);
    }

    public boolean can_disconnect(error_code error_codeVar) {
        return libtorrent_jni.peer_connection_handle_can_disconnect(this.swigCPtr, this, error_code.getCPtr(error_codeVar), error_codeVar);
    }

    public void choke_this_peer() {
        libtorrent_jni.peer_connection_handle_choke_this_peer(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_peer_connection_handle(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void disconnect(error_code error_codeVar, operation_t operation_tVar) {
        libtorrent_jni.peer_connection_handle_disconnect__SWIG_1(this.swigCPtr, this, error_code.getCPtr(error_codeVar), error_codeVar, operation_tVar.swigValue());
    }

    public void disconnect(error_code error_codeVar, operation_t operation_tVar, int i2) {
        libtorrent_jni.peer_connection_handle_disconnect__SWIG_0(this.swigCPtr, this, error_code.getCPtr(error_codeVar), error_codeVar, operation_tVar.swigValue(), i2);
    }

    public boolean failed() {
        return libtorrent_jni.peer_connection_handle_failed(this.swigCPtr, this);
    }

    public void get_peer_info(peer_info peer_infoVar) {
        libtorrent_jni.peer_connection_handle_get_peer_info(this.swigCPtr, this, peer_info.getCPtr(peer_infoVar), peer_infoVar);
    }

    public long get_time_of_last_unchoke() {
        return libtorrent_jni.peer_connection_handle_get_time_of_last_unchoke(this.swigCPtr, this);
    }

    public boolean has_metadata() {
        return libtorrent_jni.peer_connection_handle_has_metadata(this.swigCPtr, this);
    }

    public boolean has_peer_choked() {
        return libtorrent_jni.peer_connection_handle_has_peer_choked(this.swigCPtr, this);
    }

    public boolean has_piece(int i2) {
        return libtorrent_jni.peer_connection_handle_has_piece(this.swigCPtr, this, i2);
    }

    public boolean ignore_unchoke_slots() {
        return libtorrent_jni.peer_connection_handle_ignore_unchoke_slots(this.swigCPtr, this);
    }

    public boolean in_handshake() {
        return libtorrent_jni.peer_connection_handle_in_handshake(this.swigCPtr, this);
    }

    public boolean is_choked() {
        return libtorrent_jni.peer_connection_handle_is_choked(this.swigCPtr, this);
    }

    public boolean is_connecting() {
        return libtorrent_jni.peer_connection_handle_is_connecting(this.swigCPtr, this);
    }

    public boolean is_disconnecting() {
        return libtorrent_jni.peer_connection_handle_is_disconnecting(this.swigCPtr, this);
    }

    public boolean is_interesting() {
        return libtorrent_jni.peer_connection_handle_is_interesting(this.swigCPtr, this);
    }

    public boolean is_outgoing() {
        return libtorrent_jni.peer_connection_handle_is_outgoing(this.swigCPtr, this);
    }

    public boolean is_peer_interested() {
        return libtorrent_jni.peer_connection_handle_is_peer_interested(this.swigCPtr, this);
    }

    public boolean is_seed() {
        return libtorrent_jni.peer_connection_handle_is_seed(this.swigCPtr, this);
    }

    public long last_seen_complete() {
        return libtorrent_jni.peer_connection_handle_last_seen_complete(this.swigCPtr, this);
    }

    public tcp_endpoint local_endpoint() {
        return new tcp_endpoint(libtorrent_jni.peer_connection_handle_local_endpoint(this.swigCPtr, this), true);
    }

    public void maybe_unchoke_this_peer() {
        libtorrent_jni.peer_connection_handle_maybe_unchoke_this_peer(this.swigCPtr, this);
    }

    public boolean on_local_network() {
        return libtorrent_jni.peer_connection_handle_on_local_network(this.swigCPtr, this);
    }

    public boolean op_eq(peer_connection_handle peer_connection_handleVar) {
        return libtorrent_jni.peer_connection_handle_op_eq(this.swigCPtr, this, getCPtr(peer_connection_handleVar), peer_connection_handleVar);
    }

    public boolean op_lt(peer_connection_handle peer_connection_handleVar) {
        return libtorrent_jni.peer_connection_handle_op_lt(this.swigCPtr, this, getCPtr(peer_connection_handleVar), peer_connection_handleVar);
    }

    public boolean op_ne(peer_connection_handle peer_connection_handleVar) {
        return libtorrent_jni.peer_connection_handle_op_ne(this.swigCPtr, this, getCPtr(peer_connection_handleVar), peer_connection_handleVar);
    }

    public sha1_hash pid() {
        return new sha1_hash(libtorrent_jni.peer_connection_handle_pid(this.swigCPtr, this), false);
    }

    public tcp_endpoint remote() {
        return new tcp_endpoint(libtorrent_jni.peer_connection_handle_remote(this.swigCPtr, this), false);
    }

    public void send_buffer(String str, int i2) {
        libtorrent_jni.peer_connection_handle_send_buffer(this.swigCPtr, this, str, i2);
    }

    public connection_type type() {
        return connection_type.swigToEnum(libtorrent_jni.peer_connection_handle_type(this.swigCPtr, this));
    }

    public boolean upload_only() {
        return libtorrent_jni.peer_connection_handle_upload_only(this.swigCPtr, this);
    }
}
