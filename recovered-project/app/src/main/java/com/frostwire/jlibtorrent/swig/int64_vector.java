package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class int64_vector extends AbstractList<Long> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public int64_vector() {
        this(libtorrent_jni.new_int64_vector__SWIG_0(), true);
    }

    public int64_vector(int i2, long j) {
        this(libtorrent_jni.new_int64_vector__SWIG_2(i2, j), true);
    }

    public int64_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int64_vector(int64_vector int64_vectorVar) {
        this(libtorrent_jni.new_int64_vector__SWIG_1(getCPtr(int64_vectorVar), int64_vectorVar), true);
    }

    public int64_vector(Iterable<Long> iterable) {
        this();
        for (Long l : iterable) {
            l.getClass();
            add(l);
        }
    }

    public int64_vector(long[] jArr) {
        this();
        reserve(jArr.length);
        for (long j : jArr) {
            add(Long.valueOf(j));
        }
    }

    private void doAdd(int i2, long j) {
        libtorrent_jni.int64_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, j);
    }

    private void doAdd(long j) {
        libtorrent_jni.int64_vector_doAdd__SWIG_0(this.swigCPtr, this, j);
    }

    private int doCapacity() {
        return libtorrent_jni.int64_vector_doCapacity(this.swigCPtr, this);
    }

    private long doGet(int i2) {
        return libtorrent_jni.int64_vector_doGet(this.swigCPtr, this, i2);
    }

    private long doRemove(int i2) {
        return libtorrent_jni.int64_vector_doRemove(this.swigCPtr, this, i2);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.int64_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.int64_vector_doReserve(this.swigCPtr, this, i2);
    }

    private long doSet(int i2, long j) {
        return libtorrent_jni.int64_vector_doSet(this.swigCPtr, this, i2, j);
    }

    private int doSize() {
        return libtorrent_jni.int64_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(int64_vector int64_vectorVar) {
        if (int64_vectorVar == null) {
            return 0L;
        }
        return int64_vectorVar.swigCPtr;
    }

    public static long swigRelease(int64_vector int64_vectorVar) {
        if (int64_vectorVar == null) {
            return 0L;
        }
        if (!int64_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = int64_vectorVar.swigCPtr;
        int64_vectorVar.swigCMemOwn = false;
        int64_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, Long l) {
        ((AbstractList) this).modCount++;
        doAdd(i2, l.longValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l) {
        ((AbstractList) this).modCount++;
        doAdd(l.longValue());
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.int64_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_int64_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i2) {
        return Long.valueOf(doGet(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.int64_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long remove(int i2) {
        ((AbstractList) this).modCount++;
        return Long.valueOf(doRemove(i2));
    }

    @Override // java.util.AbstractList
    public void removeRange(int i2, int i3) {
        ((AbstractList) this).modCount++;
        doRemoveRange(i2, i3);
    }

    public void reserve(int i2) {
        doReserve(i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long set(int i2, Long l) {
        return Long.valueOf(doSet(i2, l.longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
