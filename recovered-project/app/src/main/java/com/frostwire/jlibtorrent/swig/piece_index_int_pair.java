package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class piece_index_int_pair {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public piece_index_int_pair() {
        this(libtorrent_jni.new_piece_index_int_pair__SWIG_0(), true);
    }

    public piece_index_int_pair(int i2, int i3) {
        this(libtorrent_jni.new_piece_index_int_pair__SWIG_1(i2, i3), true);
    }

    public piece_index_int_pair(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public piece_index_int_pair(piece_index_int_pair piece_index_int_pairVar) {
        this(libtorrent_jni.new_piece_index_int_pair__SWIG_2(getCPtr(piece_index_int_pairVar), piece_index_int_pairVar), true);
    }

    public static long getCPtr(piece_index_int_pair piece_index_int_pairVar) {
        if (piece_index_int_pairVar == null) {
            return 0L;
        }
        return piece_index_int_pairVar.swigCPtr;
    }

    public static long swigRelease(piece_index_int_pair piece_index_int_pairVar) {
        if (piece_index_int_pairVar == null) {
            return 0L;
        }
        if (!piece_index_int_pairVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = piece_index_int_pairVar.swigCPtr;
        piece_index_int_pairVar.swigCMemOwn = false;
        piece_index_int_pairVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_piece_index_int_pair(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int getFirst() {
        return libtorrent_jni.piece_index_int_pair_first_get(this.swigCPtr, this);
    }

    public int getSecond() {
        return libtorrent_jni.piece_index_int_pair_second_get(this.swigCPtr, this);
    }

    public void setFirst(int i2) {
        libtorrent_jni.piece_index_int_pair_first_set(this.swigCPtr, this, i2);
    }

    public void setSecond(int i2) {
        libtorrent_jni.piece_index_int_pair_second_set(this.swigCPtr, this, i2);
    }
}
