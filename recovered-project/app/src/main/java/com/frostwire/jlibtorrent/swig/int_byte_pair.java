package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class int_byte_pair {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public int_byte_pair() {
        this(libtorrent_jni.new_int_byte_pair__SWIG_0(), true);
    }

    public int_byte_pair(int i2, byte b) {
        this(libtorrent_jni.new_int_byte_pair__SWIG_1(i2, b), true);
    }

    public int_byte_pair(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int_byte_pair(int_byte_pair int_byte_pairVar) {
        this(libtorrent_jni.new_int_byte_pair__SWIG_2(getCPtr(int_byte_pairVar), int_byte_pairVar), true);
    }

    public static long getCPtr(int_byte_pair int_byte_pairVar) {
        if (int_byte_pairVar == null) {
            return 0L;
        }
        return int_byte_pairVar.swigCPtr;
    }

    public static long swigRelease(int_byte_pair int_byte_pairVar) {
        if (int_byte_pairVar == null) {
            return 0L;
        }
        if (!int_byte_pairVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = int_byte_pairVar.swigCPtr;
        int_byte_pairVar.swigCMemOwn = false;
        int_byte_pairVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_int_byte_pair(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int getFirst() {
        return libtorrent_jni.int_byte_pair_first_get(this.swigCPtr, this);
    }

    public byte getSecond() {
        return libtorrent_jni.int_byte_pair_second_get(this.swigCPtr, this);
    }

    public void setFirst(int i2) {
        libtorrent_jni.int_byte_pair_first_set(this.swigCPtr, this, i2);
    }

    public void setSecond(byte b) {
        libtorrent_jni.int_byte_pair_second_set(this.swigCPtr, this, b);
    }
}
