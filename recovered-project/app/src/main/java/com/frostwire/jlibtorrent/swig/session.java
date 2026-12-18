package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class session extends session_handle {
    private transient long swigCPtr;

    public session() {
        this(libtorrent_jni.new_session__SWIG_2(), true);
    }

    public session(long j, boolean z) {
        super(libtorrent_jni.session_SWIGUpcast(j), z);
        this.swigCPtr = j;
    }

    public session(session sessionVar) {
        this(libtorrent_jni.new_session__SWIG_3(swigRelease(sessionVar), sessionVar), true);
    }

    public session(session_params session_paramsVar) {
        this(libtorrent_jni.new_session__SWIG_0(session_params.getCPtr(session_paramsVar), session_paramsVar), true);
    }

    public session(session_params session_paramsVar, session_flags_t session_flags_tVar) {
        this(libtorrent_jni.new_session__SWIG_1(session_params.getCPtr(session_paramsVar), session_paramsVar, session_flags_t.getCPtr(session_flags_tVar), session_flags_tVar), true);
    }

    public static long getCPtr(session sessionVar) {
        if (sessionVar == null) {
            return 0L;
        }
        return sessionVar.swigCPtr;
    }

    public static long swigRelease(session sessionVar) {
        if (sessionVar == null) {
            return 0L;
        }
        if (!sessionVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = sessionVar.swigCPtr;
        sessionVar.swigCMemOwn = false;
        sessionVar.delete();
        return j;
    }

    public session_proxy abort() {
        return new session_proxy(libtorrent_jni.session_abort(this.swigCPtr, this), true);
    }

    @Override // com.frostwire.jlibtorrent.swig.session_handle
    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_session(j);
            }
            this.swigCPtr = 0L;
        }
        super.delete();
    }
}
