package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class bitfield {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public bitfield() {
        this(libtorrent_jni.new_bitfield__SWIG_0(), true);
    }

    public bitfield(int i2) {
        this(libtorrent_jni.new_bitfield__SWIG_1(i2), true);
    }

    public bitfield(int i2, boolean z) {
        this(libtorrent_jni.new_bitfield__SWIG_2(i2, z), true);
    }

    public bitfield(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public bitfield(bitfield bitfieldVar) {
        this(libtorrent_jni.new_bitfield__SWIG_3(getCPtr(bitfieldVar), bitfieldVar), true);
    }

    public bitfield(byte_vector byte_vectorVar) {
        this(libtorrent_jni.new_bitfield__SWIG_4(byte_vector.getCPtr(byte_vectorVar), byte_vectorVar), true);
    }

    public static long getCPtr(bitfield bitfieldVar) {
        if (bitfieldVar == null) {
            return 0L;
        }
        return bitfieldVar.swigCPtr;
    }

    public static long swigRelease(bitfield bitfieldVar) {
        if (bitfieldVar == null) {
            return 0L;
        }
        if (!bitfieldVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = bitfieldVar.swigCPtr;
        bitfieldVar.swigCMemOwn = false;
        bitfieldVar.delete();
        return j;
    }

    public boolean all_set() {
        return libtorrent_jni.bitfield_all_set(this.swigCPtr, this);
    }

    public void assign(byte_vector byte_vectorVar) {
        libtorrent_jni.bitfield_assign(this.swigCPtr, this, byte_vector.getCPtr(byte_vectorVar), byte_vectorVar);
    }

    public void clear() {
        libtorrent_jni.bitfield_clear(this.swigCPtr, this);
    }

    public void clear_all() {
        libtorrent_jni.bitfield_clear_all(this.swigCPtr, this);
    }

    public void clear_bit(int i2) {
        libtorrent_jni.bitfield_clear_bit(this.swigCPtr, this, i2);
    }

    public int count() {
        return libtorrent_jni.bitfield_count(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_bitfield(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public boolean empty() {
        return libtorrent_jni.bitfield_empty(this.swigCPtr, this);
    }

    public int find_first_set() {
        return libtorrent_jni.bitfield_find_first_set(this.swigCPtr, this);
    }

    public int find_last_clear() {
        return libtorrent_jni.bitfield_find_last_clear(this.swigCPtr, this);
    }

    public boolean get_bit(int i2) {
        return libtorrent_jni.bitfield_get_bit(this.swigCPtr, this, i2);
    }

    public boolean none_set() {
        return libtorrent_jni.bitfield_none_set(this.swigCPtr, this);
    }

    public int num_words() {
        return libtorrent_jni.bitfield_num_words(this.swigCPtr, this);
    }

    public boolean op_at(int i2) {
        return libtorrent_jni.bitfield_op_at(this.swigCPtr, this, i2);
    }

    public void resize(int i2) {
        libtorrent_jni.bitfield_resize__SWIG_1(this.swigCPtr, this, i2);
    }

    public void resize(int i2, boolean z) {
        libtorrent_jni.bitfield_resize__SWIG_0(this.swigCPtr, this, i2, z);
    }

    public void set_all() {
        libtorrent_jni.bitfield_set_all(this.swigCPtr, this);
    }

    public void set_bit(int i2) {
        libtorrent_jni.bitfield_set_bit(this.swigCPtr, this, i2);
    }

    public int size() {
        return libtorrent_jni.bitfield_size(this.swigCPtr, this);
    }

    public void swap(bitfield bitfieldVar) {
        libtorrent_jni.bitfield_swap(this.swigCPtr, this, getCPtr(bitfieldVar), bitfieldVar);
    }
}
