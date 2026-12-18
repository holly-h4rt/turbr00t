package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class int_vector extends AbstractList<Integer> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public int_vector() {
        this(libtorrent_jni.new_int_vector__SWIG_0(), true);
    }

    public int_vector(int i2, int i3) {
        this(libtorrent_jni.new_int_vector__SWIG_2(i2, i3), true);
    }

    public int_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int_vector(int_vector int_vectorVar) {
        this(libtorrent_jni.new_int_vector__SWIG_1(getCPtr(int_vectorVar), int_vectorVar), true);
    }

    public int_vector(Iterable<Integer> iterable) {
        this();
        for (Integer num : iterable) {
            num.getClass();
            add(num);
        }
    }

    public int_vector(int[] iArr) {
        this();
        reserve(iArr.length);
        for (int i2 : iArr) {
            add(Integer.valueOf(i2));
        }
    }

    private void doAdd(int i2) {
        libtorrent_jni.int_vector_doAdd__SWIG_0(this.swigCPtr, this, i2);
    }

    private void doAdd(int i2, int i3) {
        libtorrent_jni.int_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, i3);
    }

    private int doCapacity() {
        return libtorrent_jni.int_vector_doCapacity(this.swigCPtr, this);
    }

    private int doGet(int i2) {
        return libtorrent_jni.int_vector_doGet(this.swigCPtr, this, i2);
    }

    private int doRemove(int i2) {
        return libtorrent_jni.int_vector_doRemove(this.swigCPtr, this, i2);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.int_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.int_vector_doReserve(this.swigCPtr, this, i2);
    }

    private int doSet(int i2, int i3) {
        return libtorrent_jni.int_vector_doSet(this.swigCPtr, this, i2, i3);
    }

    private int doSize() {
        return libtorrent_jni.int_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(int_vector int_vectorVar) {
        if (int_vectorVar == null) {
            return 0L;
        }
        return int_vectorVar.swigCPtr;
    }

    public static long swigRelease(int_vector int_vectorVar) {
        if (int_vectorVar == null) {
            return 0L;
        }
        if (!int_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = int_vectorVar.swigCPtr;
        int_vectorVar.swigCMemOwn = false;
        int_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, Integer num) {
        ((AbstractList) this).modCount++;
        doAdd(i2, num.intValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Integer num) {
        ((AbstractList) this).modCount++;
        doAdd(num.intValue());
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.int_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_int_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer get(int i2) {
        return Integer.valueOf(doGet(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.int_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Integer remove(int i2) {
        ((AbstractList) this).modCount++;
        return Integer.valueOf(doRemove(i2));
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
    public Integer set(int i2, Integer num) {
        return Integer.valueOf(doSet(i2, num.intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
