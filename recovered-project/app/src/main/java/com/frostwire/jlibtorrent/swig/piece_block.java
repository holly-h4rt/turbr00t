package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class piece_block {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public piece_block() {
        this(libtorrent_jni.new_piece_block__SWIG_0(), true);
    }

    public piece_block(int i2, int i3) {
        this(libtorrent_jni.new_piece_block__SWIG_1(i2, i3), true);
    }

    public piece_block(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(piece_block piece_blockVar) {
        if (piece_blockVar == null) {
            return 0L;
        }
        return piece_blockVar.swigCPtr;
    }

    public static piece_block getInvalid() {
        long piece_block_invalid_get = libtorrent_jni.piece_block_invalid_get();
        if (piece_block_invalid_get == 0) {
            return null;
        }
        return new piece_block(piece_block_invalid_get, false);
    }

    public static long swigRelease(piece_block piece_blockVar) {
        if (piece_blockVar == null) {
            return 0L;
        }
        if (!piece_blockVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = piece_blockVar.swigCPtr;
        piece_blockVar.swigCMemOwn = false;
        piece_blockVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_piece_block(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int getBlock_index() {
        return libtorrent_jni.piece_block_block_index_get(this.swigCPtr, this);
    }

    public int getPiece_index() {
        return libtorrent_jni.piece_block_piece_index_get(this.swigCPtr, this);
    }

    public boolean op_eq(piece_block piece_blockVar) {
        return libtorrent_jni.piece_block_op_eq(this.swigCPtr, this, getCPtr(piece_blockVar), piece_blockVar);
    }

    public boolean op_lt(piece_block piece_blockVar) {
        return libtorrent_jni.piece_block_op_lt(this.swigCPtr, this, getCPtr(piece_blockVar), piece_blockVar);
    }

    public boolean op_ne(piece_block piece_blockVar) {
        return libtorrent_jni.piece_block_op_ne(this.swigCPtr, this, getCPtr(piece_blockVar), piece_blockVar);
    }

    public void setBlock_index(int i2) {
        libtorrent_jni.piece_block_block_index_set(this.swigCPtr, this, i2);
    }

    public void setPiece_index(int i2) {
        libtorrent_jni.piece_block_piece_index_set(this.swigCPtr, this, i2);
    }
}
