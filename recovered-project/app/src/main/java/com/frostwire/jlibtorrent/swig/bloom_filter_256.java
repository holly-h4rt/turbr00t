package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class bloom_filter_256 {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public bloom_filter_256() {
        this(libtorrent_jni.new_bloom_filter_256(), true);
    }

    public bloom_filter_256(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(bloom_filter_256 bloom_filter_256Var) {
        if (bloom_filter_256Var == null) {
            return 0L;
        }
        return bloom_filter_256Var.swigCPtr;
    }

    public static long swigRelease(bloom_filter_256 bloom_filter_256Var) {
        if (bloom_filter_256Var == null) {
            return 0L;
        }
        if (!bloom_filter_256Var.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = bloom_filter_256Var.swigCPtr;
        bloom_filter_256Var.swigCMemOwn = false;
        bloom_filter_256Var.delete();
        return j;
    }

    public void clear() {
        libtorrent_jni.bloom_filter_256_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_bloom_filter_256(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public boolean find(sha1_hash sha1_hashVar) {
        return libtorrent_jni.bloom_filter_256_find(this.swigCPtr, this, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar);
    }

    public void from_bytes(byte_vector byte_vectorVar) {
        libtorrent_jni.bloom_filter_256_from_bytes(this.swigCPtr, this, byte_vector.getCPtr(byte_vectorVar), byte_vectorVar);
    }

    public void set(sha1_hash sha1_hashVar) {
        libtorrent_jni.bloom_filter_256_set(this.swigCPtr, this, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar);
    }

    public float size() {
        return libtorrent_jni.bloom_filter_256_size(this.swigCPtr, this);
    }

    public byte_vector to_bytes() {
        return new byte_vector(libtorrent_jni.bloom_filter_256_to_bytes(this.swigCPtr, this), true);
    }
}
