package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class file_slice {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public file_slice() {
        this(libtorrent_jni.new_file_slice(), true);
    }

    public file_slice(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(file_slice file_sliceVar) {
        if (file_sliceVar == null) {
            return 0L;
        }
        return file_sliceVar.swigCPtr;
    }

    public static long swigRelease(file_slice file_sliceVar) {
        if (file_sliceVar == null) {
            return 0L;
        }
        if (!file_sliceVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = file_sliceVar.swigCPtr;
        file_sliceVar.swigCMemOwn = false;
        file_sliceVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_file_slice(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int getFile_index() {
        return libtorrent_jni.file_slice_file_index_get(this.swigCPtr, this);
    }

    public long getOffset() {
        return libtorrent_jni.file_slice_offset_get(this.swigCPtr, this);
    }

    public long getSize() {
        return libtorrent_jni.file_slice_size_get(this.swigCPtr, this);
    }

    public void setFile_index(int i2) {
        libtorrent_jni.file_slice_file_index_set(this.swigCPtr, this, i2);
    }

    public void setOffset(long j) {
        libtorrent_jni.file_slice_offset_set(this.swigCPtr, this, j);
    }

    public void setSize(long j) {
        libtorrent_jni.file_slice_size_set(this.swigCPtr, this, j);
    }
}
