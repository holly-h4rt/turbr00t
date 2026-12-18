package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class list_files_listener {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public list_files_listener() {
        this(libtorrent_jni.new_list_files_listener(), true);
    }

    public list_files_listener(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(list_files_listener list_files_listenerVar) {
        if (list_files_listenerVar == null) {
            return 0L;
        }
        return list_files_listenerVar.swigCPtr;
    }

    public static long swigRelease(list_files_listener list_files_listenerVar) {
        if (list_files_listenerVar == null) {
            return 0L;
        }
        if (!list_files_listenerVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = list_files_listenerVar.swigCPtr;
        list_files_listenerVar.swigCMemOwn = false;
        list_files_listenerVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_list_files_listener(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public boolean pred(String str) {
        return libtorrent_jni.list_files_listener_pred(this.swigCPtr, this, str);
    }
}
