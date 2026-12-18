package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class partial_piece_info {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public partial_piece_info() {
        this(libtorrent_jni.new_partial_piece_info(), true);
    }

    public partial_piece_info(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(partial_piece_info partial_piece_infoVar) {
        if (partial_piece_infoVar == null) {
            return 0L;
        }
        return partial_piece_infoVar.swigCPtr;
    }

    public static long swigRelease(partial_piece_info partial_piece_infoVar) {
        if (partial_piece_infoVar == null) {
            return 0L;
        }
        if (!partial_piece_infoVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = partial_piece_infoVar.swigCPtr;
        partial_piece_infoVar.swigCMemOwn = false;
        partial_piece_infoVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_partial_piece_info(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int getBlocks_in_piece() {
        return libtorrent_jni.partial_piece_info_blocks_in_piece_get(this.swigCPtr, this);
    }

    public int getFinished() {
        return libtorrent_jni.partial_piece_info_finished_get(this.swigCPtr, this);
    }

    public int getPiece_index() {
        return libtorrent_jni.partial_piece_info_piece_index_get(this.swigCPtr, this);
    }

    public int getRequested() {
        return libtorrent_jni.partial_piece_info_requested_get(this.swigCPtr, this);
    }

    public int getWriting() {
        return libtorrent_jni.partial_piece_info_writing_get(this.swigCPtr, this);
    }

    public void setBlocks_in_piece(int i2) {
        libtorrent_jni.partial_piece_info_blocks_in_piece_set(this.swigCPtr, this, i2);
    }

    public void setFinished(int i2) {
        libtorrent_jni.partial_piece_info_finished_set(this.swigCPtr, this, i2);
    }

    public void setPiece_index(int i2) {
        libtorrent_jni.partial_piece_info_piece_index_set(this.swigCPtr, this, i2);
    }

    public void setRequested(int i2) {
        libtorrent_jni.partial_piece_info_requested_set(this.swigCPtr, this, i2);
    }

    public void setWriting(int i2) {
        libtorrent_jni.partial_piece_info_writing_set(this.swigCPtr, this, i2);
    }
}
