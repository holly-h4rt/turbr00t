package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class byte_span {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public byte_span() {
        this(libtorrent_jni.new_byte_span(), true);
    }

    public byte_span(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(byte_span byte_spanVar) {
        if (byte_spanVar == null) {
            return 0L;
        }
        return byte_spanVar.swigCPtr;
    }

    public static long swigRelease(byte_span byte_spanVar) {
        if (byte_spanVar == null) {
            return 0L;
        }
        if (!byte_spanVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = byte_spanVar.swigCPtr;
        byte_spanVar.swigCMemOwn = false;
        byte_spanVar.delete();
        return j;
    }

    public byte back() {
        return libtorrent_jni.byte_span_back(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_byte_span(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public boolean empty() {
        return libtorrent_jni.byte_span_empty(this.swigCPtr, this);
    }

    public byte_span first(long j) {
        return new byte_span(libtorrent_jni.byte_span_first(this.swigCPtr, this, j), true);
    }

    public byte front() {
        return libtorrent_jni.byte_span_front(this.swigCPtr, this);
    }

    public byte get(long j) {
        return libtorrent_jni.byte_span_get(this.swigCPtr, this, j);
    }

    public byte_span last(long j) {
        return new byte_span(libtorrent_jni.byte_span_last(this.swigCPtr, this, j), true);
    }

    public void set(long j, byte b) {
        libtorrent_jni.byte_span_set(this.swigCPtr, this, j, b);
    }

    public long size() {
        return libtorrent_jni.byte_span_size(this.swigCPtr, this);
    }

    public byte_span subspan(long j) {
        return new byte_span(libtorrent_jni.byte_span_subspan__SWIG_0(this.swigCPtr, this, j), true);
    }

    public byte_span subspan(long j, long j2) {
        return new byte_span(libtorrent_jni.byte_span_subspan__SWIG_1(this.swigCPtr, this, j, j2), true);
    }
}
