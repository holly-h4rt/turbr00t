package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class session_proxy {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public session_proxy() {
        this(libtorrent_jni.new_session_proxy__SWIG_0(), true);
    }

    public session_proxy(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public session_proxy(session_proxy session_proxyVar) {
        this(libtorrent_jni.new_session_proxy__SWIG_1(getCPtr(session_proxyVar), session_proxyVar), true);
    }

    public static long getCPtr(session_proxy session_proxyVar) {
        if (session_proxyVar == null) {
            return 0L;
        }
        return session_proxyVar.swigCPtr;
    }

    public static long swigRelease(session_proxy session_proxyVar) {
        if (session_proxyVar == null) {
            return 0L;
        }
        if (!session_proxyVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = session_proxyVar.swigCPtr;
        session_proxyVar.swigCMemOwn = false;
        session_proxyVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_session_proxy(j);
            }
            this.swigCPtr = 0L;
        }
    }
}
