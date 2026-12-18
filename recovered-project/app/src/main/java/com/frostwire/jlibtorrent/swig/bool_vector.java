package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class bool_vector extends AbstractList<Boolean> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public bool_vector() {
        this(libtorrent_jni.new_bool_vector__SWIG_0(), true);
    }

    public bool_vector(int i2, boolean z) {
        this(libtorrent_jni.new_bool_vector__SWIG_2(i2, z), true);
    }

    public bool_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public bool_vector(bool_vector bool_vectorVar) {
        this(libtorrent_jni.new_bool_vector__SWIG_1(getCPtr(bool_vectorVar), bool_vectorVar), true);
    }

    public bool_vector(Iterable<Boolean> iterable) {
        this();
        for (Boolean bool : iterable) {
            bool.getClass();
            add(bool);
        }
    }

    public bool_vector(boolean[] zArr) {
        this();
        reserve(zArr.length);
        for (boolean z : zArr) {
            add(Boolean.valueOf(z));
        }
    }

    private void doAdd(int i2, boolean z) {
        libtorrent_jni.bool_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, z);
    }

    private void doAdd(boolean z) {
        libtorrent_jni.bool_vector_doAdd__SWIG_0(this.swigCPtr, this, z);
    }

    private int doCapacity() {
        return libtorrent_jni.bool_vector_doCapacity(this.swigCPtr, this);
    }

    private boolean doGet(int i2) {
        return libtorrent_jni.bool_vector_doGet(this.swigCPtr, this, i2);
    }

    private boolean doRemove(int i2) {
        return libtorrent_jni.bool_vector_doRemove(this.swigCPtr, this, i2);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.bool_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.bool_vector_doReserve(this.swigCPtr, this, i2);
    }

    private boolean doSet(int i2, boolean z) {
        return libtorrent_jni.bool_vector_doSet(this.swigCPtr, this, i2, z);
    }

    private int doSize() {
        return libtorrent_jni.bool_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(bool_vector bool_vectorVar) {
        if (bool_vectorVar == null) {
            return 0L;
        }
        return bool_vectorVar.swigCPtr;
    }

    public static long swigRelease(bool_vector bool_vectorVar) {
        if (bool_vectorVar == null) {
            return 0L;
        }
        if (!bool_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = bool_vectorVar.swigCPtr;
        bool_vectorVar.swigCMemOwn = false;
        bool_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, Boolean bool) {
        ((AbstractList) this).modCount++;
        doAdd(i2, bool.booleanValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Boolean bool) {
        ((AbstractList) this).modCount++;
        doAdd(bool.booleanValue());
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.bool_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_bool_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i2) {
        return Boolean.valueOf(doGet(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.bool_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean remove(int i2) {
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(doRemove(i2));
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
    public Boolean set(int i2, Boolean bool) {
        return Boolean.valueOf(doSet(i2, bool.booleanValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
