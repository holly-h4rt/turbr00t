package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class add_files_listener {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public add_files_listener() {
        this(libtorrent_jni.new_add_files_listener(), true);
        libtorrent_jni.add_files_listener_director_connect(this, this.swigCPtr, true, true);
    }

    public add_files_listener(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(add_files_listener add_files_listenerVar) {
        if (add_files_listenerVar == null) {
            return 0L;
        }
        return add_files_listenerVar.swigCPtr;
    }

    public static long swigRelease(add_files_listener add_files_listenerVar) {
        if (add_files_listenerVar == null) {
            return 0L;
        }
        if (!add_files_listenerVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = add_files_listenerVar.swigCPtr;
        add_files_listenerVar.swigCMemOwn = false;
        add_files_listenerVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_add_files_listener(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public boolean pred(String str) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        return cls == add_files_listener.class ? libtorrent_jni.add_files_listener_pred(j, this, str) : libtorrent_jni.add_files_listener_predSwigExplicitadd_files_listener(j, this, str);
    }

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        libtorrent_jni.add_files_listener_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        libtorrent_jni.add_files_listener_change_ownership(this, this.swigCPtr, true);
    }
}
