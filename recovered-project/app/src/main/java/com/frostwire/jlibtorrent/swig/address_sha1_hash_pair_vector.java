package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class address_sha1_hash_pair_vector extends AbstractList<address_sha1_hash_pair> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public address_sha1_hash_pair_vector() {
        this(libtorrent_jni.new_address_sha1_hash_pair_vector__SWIG_0(), true);
    }

    public address_sha1_hash_pair_vector(int i2, address_sha1_hash_pair address_sha1_hash_pairVar) {
        this(libtorrent_jni.new_address_sha1_hash_pair_vector__SWIG_2(i2, address_sha1_hash_pair.getCPtr(address_sha1_hash_pairVar), address_sha1_hash_pairVar), true);
    }

    public address_sha1_hash_pair_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public address_sha1_hash_pair_vector(address_sha1_hash_pair_vector address_sha1_hash_pair_vectorVar) {
        this(libtorrent_jni.new_address_sha1_hash_pair_vector__SWIG_1(getCPtr(address_sha1_hash_pair_vectorVar), address_sha1_hash_pair_vectorVar), true);
    }

    public address_sha1_hash_pair_vector(Iterable<address_sha1_hash_pair> iterable) {
        this();
        Iterator<address_sha1_hash_pair> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public address_sha1_hash_pair_vector(address_sha1_hash_pair[] address_sha1_hash_pairVarArr) {
        this();
        reserve(address_sha1_hash_pairVarArr.length);
        for (address_sha1_hash_pair address_sha1_hash_pairVar : address_sha1_hash_pairVarArr) {
            add(address_sha1_hash_pairVar);
        }
    }

    private void doAdd(int i2, address_sha1_hash_pair address_sha1_hash_pairVar) {
        libtorrent_jni.address_sha1_hash_pair_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, address_sha1_hash_pair.getCPtr(address_sha1_hash_pairVar), address_sha1_hash_pairVar);
    }

    private void doAdd(address_sha1_hash_pair address_sha1_hash_pairVar) {
        libtorrent_jni.address_sha1_hash_pair_vector_doAdd__SWIG_0(this.swigCPtr, this, address_sha1_hash_pair.getCPtr(address_sha1_hash_pairVar), address_sha1_hash_pairVar);
    }

    private int doCapacity() {
        return libtorrent_jni.address_sha1_hash_pair_vector_doCapacity(this.swigCPtr, this);
    }

    private address_sha1_hash_pair doGet(int i2) {
        return new address_sha1_hash_pair(libtorrent_jni.address_sha1_hash_pair_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private address_sha1_hash_pair doRemove(int i2) {
        return new address_sha1_hash_pair(libtorrent_jni.address_sha1_hash_pair_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.address_sha1_hash_pair_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.address_sha1_hash_pair_vector_doReserve(this.swigCPtr, this, i2);
    }

    private address_sha1_hash_pair doSet(int i2, address_sha1_hash_pair address_sha1_hash_pairVar) {
        return new address_sha1_hash_pair(libtorrent_jni.address_sha1_hash_pair_vector_doSet(this.swigCPtr, this, i2, address_sha1_hash_pair.getCPtr(address_sha1_hash_pairVar), address_sha1_hash_pairVar), true);
    }

    private int doSize() {
        return libtorrent_jni.address_sha1_hash_pair_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(address_sha1_hash_pair_vector address_sha1_hash_pair_vectorVar) {
        if (address_sha1_hash_pair_vectorVar == null) {
            return 0L;
        }
        return address_sha1_hash_pair_vectorVar.swigCPtr;
    }

    public static long swigRelease(address_sha1_hash_pair_vector address_sha1_hash_pair_vectorVar) {
        if (address_sha1_hash_pair_vectorVar == null) {
            return 0L;
        }
        if (!address_sha1_hash_pair_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = address_sha1_hash_pair_vectorVar.swigCPtr;
        address_sha1_hash_pair_vectorVar.swigCMemOwn = false;
        address_sha1_hash_pair_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, address_sha1_hash_pair address_sha1_hash_pairVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, address_sha1_hash_pairVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(address_sha1_hash_pair address_sha1_hash_pairVar) {
        ((AbstractList) this).modCount++;
        doAdd(address_sha1_hash_pairVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.address_sha1_hash_pair_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_address_sha1_hash_pair_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public address_sha1_hash_pair get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.address_sha1_hash_pair_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public address_sha1_hash_pair remove(int i2) {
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
    public address_sha1_hash_pair set(int i2, address_sha1_hash_pair address_sha1_hash_pairVar) {
        return doSet(i2, address_sha1_hash_pairVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
