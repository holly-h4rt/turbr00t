package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class int_byte_pair_vector extends AbstractList<int_byte_pair> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public int_byte_pair_vector() {
        this(libtorrent_jni.new_int_byte_pair_vector__SWIG_0(), true);
    }

    public int_byte_pair_vector(int i2, int_byte_pair int_byte_pairVar) {
        this(libtorrent_jni.new_int_byte_pair_vector__SWIG_2(i2, int_byte_pair.getCPtr(int_byte_pairVar), int_byte_pairVar), true);
    }

    public int_byte_pair_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public int_byte_pair_vector(int_byte_pair_vector int_byte_pair_vectorVar) {
        this(libtorrent_jni.new_int_byte_pair_vector__SWIG_1(getCPtr(int_byte_pair_vectorVar), int_byte_pair_vectorVar), true);
    }

    public int_byte_pair_vector(Iterable<int_byte_pair> iterable) {
        this();
        Iterator<int_byte_pair> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public int_byte_pair_vector(int_byte_pair[] int_byte_pairVarArr) {
        this();
        reserve(int_byte_pairVarArr.length);
        for (int_byte_pair int_byte_pairVar : int_byte_pairVarArr) {
            add(int_byte_pairVar);
        }
    }

    private void doAdd(int i2, int_byte_pair int_byte_pairVar) {
        libtorrent_jni.int_byte_pair_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, int_byte_pair.getCPtr(int_byte_pairVar), int_byte_pairVar);
    }

    private void doAdd(int_byte_pair int_byte_pairVar) {
        libtorrent_jni.int_byte_pair_vector_doAdd__SWIG_0(this.swigCPtr, this, int_byte_pair.getCPtr(int_byte_pairVar), int_byte_pairVar);
    }

    private int doCapacity() {
        return libtorrent_jni.int_byte_pair_vector_doCapacity(this.swigCPtr, this);
    }

    private int_byte_pair doGet(int i2) {
        return new int_byte_pair(libtorrent_jni.int_byte_pair_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private int_byte_pair doRemove(int i2) {
        return new int_byte_pair(libtorrent_jni.int_byte_pair_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.int_byte_pair_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.int_byte_pair_vector_doReserve(this.swigCPtr, this, i2);
    }

    private int_byte_pair doSet(int i2, int_byte_pair int_byte_pairVar) {
        return new int_byte_pair(libtorrent_jni.int_byte_pair_vector_doSet(this.swigCPtr, this, i2, int_byte_pair.getCPtr(int_byte_pairVar), int_byte_pairVar), true);
    }

    private int doSize() {
        return libtorrent_jni.int_byte_pair_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(int_byte_pair_vector int_byte_pair_vectorVar) {
        if (int_byte_pair_vectorVar == null) {
            return 0L;
        }
        return int_byte_pair_vectorVar.swigCPtr;
    }

    public static long swigRelease(int_byte_pair_vector int_byte_pair_vectorVar) {
        if (int_byte_pair_vectorVar == null) {
            return 0L;
        }
        if (!int_byte_pair_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = int_byte_pair_vectorVar.swigCPtr;
        int_byte_pair_vectorVar.swigCMemOwn = false;
        int_byte_pair_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, int_byte_pair int_byte_pairVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, int_byte_pairVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(int_byte_pair int_byte_pairVar) {
        ((AbstractList) this).modCount++;
        doAdd(int_byte_pairVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.int_byte_pair_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_int_byte_pair_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public int_byte_pair get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.int_byte_pair_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public int_byte_pair remove(int i2) {
        ((AbstractList) this).modCount++;
        return doRemove(i2);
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
    public int_byte_pair set(int i2, int_byte_pair int_byte_pairVar) {
        return doSet(i2, int_byte_pairVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
