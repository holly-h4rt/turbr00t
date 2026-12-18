package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class bool_vector_vector extends AbstractList<bool_vector> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public bool_vector_vector() {
        this(libtorrent_jni.new_bool_vector_vector__SWIG_0(), true);
    }

    public bool_vector_vector(int i2, bool_vector bool_vectorVar) {
        this(libtorrent_jni.new_bool_vector_vector__SWIG_2(i2, bool_vector.getCPtr(bool_vectorVar), bool_vectorVar), true);
    }

    public bool_vector_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public bool_vector_vector(bool_vector_vector bool_vector_vectorVar) {
        this(libtorrent_jni.new_bool_vector_vector__SWIG_1(getCPtr(bool_vector_vectorVar), bool_vector_vectorVar), true);
    }

    public bool_vector_vector(Iterable<bool_vector> iterable) {
        this();
        Iterator<bool_vector> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public bool_vector_vector(bool_vector[] bool_vectorVarArr) {
        this();
        reserve(bool_vectorVarArr.length);
        for (bool_vector bool_vectorVar : bool_vectorVarArr) {
            add(bool_vectorVar);
        }
    }

    private void doAdd(int i2, bool_vector bool_vectorVar) {
        libtorrent_jni.bool_vector_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, bool_vector.getCPtr(bool_vectorVar), bool_vectorVar);
    }

    private void doAdd(bool_vector bool_vectorVar) {
        libtorrent_jni.bool_vector_vector_doAdd__SWIG_0(this.swigCPtr, this, bool_vector.getCPtr(bool_vectorVar), bool_vectorVar);
    }

    private int doCapacity() {
        return libtorrent_jni.bool_vector_vector_doCapacity(this.swigCPtr, this);
    }

    private bool_vector doGet(int i2) {
        return new bool_vector(libtorrent_jni.bool_vector_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private bool_vector doRemove(int i2) {
        return new bool_vector(libtorrent_jni.bool_vector_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.bool_vector_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.bool_vector_vector_doReserve(this.swigCPtr, this, i2);
    }

    private bool_vector doSet(int i2, bool_vector bool_vectorVar) {
        return new bool_vector(libtorrent_jni.bool_vector_vector_doSet(this.swigCPtr, this, i2, bool_vector.getCPtr(bool_vectorVar), bool_vectorVar), true);
    }

    private int doSize() {
        return libtorrent_jni.bool_vector_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(bool_vector_vector bool_vector_vectorVar) {
        if (bool_vector_vectorVar == null) {
            return 0L;
        }
        return bool_vector_vectorVar.swigCPtr;
    }

    public static long swigRelease(bool_vector_vector bool_vector_vectorVar) {
        if (bool_vector_vectorVar == null) {
            return 0L;
        }
        if (!bool_vector_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = bool_vector_vectorVar.swigCPtr;
        bool_vector_vectorVar.swigCMemOwn = false;
        bool_vector_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, bool_vector bool_vectorVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, bool_vectorVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(bool_vector bool_vectorVar) {
        ((AbstractList) this).modCount++;
        doAdd(bool_vectorVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.bool_vector_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_bool_vector_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public bool_vector get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.bool_vector_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public bool_vector remove(int i2) {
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
    public bool_vector set(int i2, bool_vector bool_vectorVar) {
        return doSet(i2, bool_vectorVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
