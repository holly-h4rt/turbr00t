package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class set_piece_hashes_listener {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public set_piece_hashes_listener() {
        this(libtorrent_jni.new_set_piece_hashes_listener(), true);
        libtorrent_jni.set_piece_hashes_listener_director_connect(this, this.swigCPtr, true, true);
    }

    public set_piece_hashes_listener(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(set_piece_hashes_listener set_piece_hashes_listenerVar) {
        if (set_piece_hashes_listenerVar == null) {
            return 0L;
        }
        return set_piece_hashes_listenerVar.swigCPtr;
    }

    public static long swigRelease(set_piece_hashes_listener set_piece_hashes_listenerVar) {
        if (set_piece_hashes_listenerVar == null) {
            return 0L;
        }
        if (!set_piece_hashes_listenerVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = set_piece_hashes_listenerVar.swigCPtr;
        set_piece_hashes_listenerVar.swigCMemOwn = false;
        set_piece_hashes_listenerVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_set_piece_hashes_listener(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public void progress(int i2) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        if (cls == set_piece_hashes_listener.class) {
            libtorrent_jni.set_piece_hashes_listener_progress(j, this, i2);
        } else {
            libtorrent_jni.set_piece_hashes_listener_progressSwigExplicitset_piece_hashes_listener(j, this, i2);
        }
    }

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        libtorrent_jni.set_piece_hashes_listener_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        libtorrent_jni.set_piece_hashes_listener_change_ownership(this, this.swigCPtr, true);
    }
}
