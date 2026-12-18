package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class posix_wrapper {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public posix_wrapper() {
        this(libtorrent_jni.new_posix_wrapper(), true);
        libtorrent_jni.posix_wrapper_director_connect(this, this.swigCPtr, true, true);
    }

    public posix_wrapper(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(posix_wrapper posix_wrapperVar) {
        if (posix_wrapperVar == null) {
            return 0L;
        }
        return posix_wrapperVar.swigCPtr;
    }

    public static long swigRelease(posix_wrapper posix_wrapperVar) {
        if (posix_wrapperVar == null) {
            return 0L;
        }
        if (!posix_wrapperVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = posix_wrapperVar.swigCPtr;
        posix_wrapperVar.swigCMemOwn = false;
        posix_wrapperVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_posix_wrapper(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int mkdir(String str, int i2) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        return cls == posix_wrapper.class ? libtorrent_jni.posix_wrapper_mkdir(j, this, str, i2) : libtorrent_jni.posix_wrapper_mkdirSwigExplicitposix_wrapper(j, this, str, i2);
    }

    public int open(String str, int i2, int i3) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        return cls == posix_wrapper.class ? libtorrent_jni.posix_wrapper_open(j, this, str, i2, i3) : libtorrent_jni.posix_wrapper_openSwigExplicitposix_wrapper(j, this, str, i2, i3);
    }

    public int remove(String str) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        return cls == posix_wrapper.class ? libtorrent_jni.posix_wrapper_remove(j, this, str) : libtorrent_jni.posix_wrapper_removeSwigExplicitposix_wrapper(j, this, str);
    }

    public int rename(String str, String str2) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        return cls == posix_wrapper.class ? libtorrent_jni.posix_wrapper_rename(j, this, str, str2) : libtorrent_jni.posix_wrapper_renameSwigExplicitposix_wrapper(j, this, str, str2);
    }

    public int stat(String str, posix_stat_t posix_stat_tVar) {
        Class<?> cls = getClass();
        long j = this.swigCPtr;
        return cls == posix_wrapper.class ? libtorrent_jni.posix_wrapper_stat(j, this, str, posix_stat_t.getCPtr(posix_stat_tVar), posix_stat_tVar) : libtorrent_jni.posix_wrapper_statSwigExplicitposix_wrapper(j, this, str, posix_stat_t.getCPtr(posix_stat_tVar), posix_stat_tVar);
    }

    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        libtorrent_jni.posix_wrapper_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        libtorrent_jni.posix_wrapper_change_ownership(this, this.swigCPtr, true);
    }
}
