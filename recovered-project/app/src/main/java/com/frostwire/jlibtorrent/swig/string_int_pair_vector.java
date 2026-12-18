package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class string_int_pair_vector extends AbstractList<string_int_pair> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public string_int_pair_vector() {
        this(libtorrent_jni.new_string_int_pair_vector__SWIG_0(), true);
    }

    public string_int_pair_vector(int i2, string_int_pair string_int_pairVar) {
        this(libtorrent_jni.new_string_int_pair_vector__SWIG_2(i2, string_int_pair.getCPtr(string_int_pairVar), string_int_pairVar), true);
    }

    public string_int_pair_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public string_int_pair_vector(string_int_pair_vector string_int_pair_vectorVar) {
        this(libtorrent_jni.new_string_int_pair_vector__SWIG_1(getCPtr(string_int_pair_vectorVar), string_int_pair_vectorVar), true);
    }

    public string_int_pair_vector(Iterable<string_int_pair> iterable) {
        this();
        Iterator<string_int_pair> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public string_int_pair_vector(string_int_pair[] string_int_pairVarArr) {
        this();
        reserve(string_int_pairVarArr.length);
        for (string_int_pair string_int_pairVar : string_int_pairVarArr) {
            add(string_int_pairVar);
        }
    }

    private void doAdd(int i2, string_int_pair string_int_pairVar) {
        libtorrent_jni.string_int_pair_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, string_int_pair.getCPtr(string_int_pairVar), string_int_pairVar);
    }

    private void doAdd(string_int_pair string_int_pairVar) {
        libtorrent_jni.string_int_pair_vector_doAdd__SWIG_0(this.swigCPtr, this, string_int_pair.getCPtr(string_int_pairVar), string_int_pairVar);
    }

    private int doCapacity() {
        return libtorrent_jni.string_int_pair_vector_doCapacity(this.swigCPtr, this);
    }

    private string_int_pair doGet(int i2) {
        return new string_int_pair(libtorrent_jni.string_int_pair_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private string_int_pair doRemove(int i2) {
        return new string_int_pair(libtorrent_jni.string_int_pair_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.string_int_pair_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.string_int_pair_vector_doReserve(this.swigCPtr, this, i2);
    }

    private string_int_pair doSet(int i2, string_int_pair string_int_pairVar) {
        return new string_int_pair(libtorrent_jni.string_int_pair_vector_doSet(this.swigCPtr, this, i2, string_int_pair.getCPtr(string_int_pairVar), string_int_pairVar), true);
    }

    private int doSize() {
        return libtorrent_jni.string_int_pair_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(string_int_pair_vector string_int_pair_vectorVar) {
        if (string_int_pair_vectorVar == null) {
            return 0L;
        }
        return string_int_pair_vectorVar.swigCPtr;
    }

    public static long swigRelease(string_int_pair_vector string_int_pair_vectorVar) {
        if (string_int_pair_vectorVar == null) {
            return 0L;
        }
        if (!string_int_pair_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = string_int_pair_vectorVar.swigCPtr;
        string_int_pair_vectorVar.swigCMemOwn = false;
        string_int_pair_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, string_int_pair string_int_pairVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, string_int_pairVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(string_int_pair string_int_pairVar) {
        ((AbstractList) this).modCount++;
        doAdd(string_int_pairVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.string_int_pair_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_string_int_pair_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public string_int_pair get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.string_int_pair_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public string_int_pair remove(int i2) {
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
    public string_int_pair set(int i2, string_int_pair string_int_pairVar) {
        return doSet(i2, string_int_pairVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
