package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class sha256_hash_vector_vector extends AbstractList<sha256_hash_vector> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public sha256_hash_vector_vector() {
        this(libtorrent_jni.new_sha256_hash_vector_vector__SWIG_0(), true);
    }

    public sha256_hash_vector_vector(int i2, sha256_hash_vector sha256_hash_vectorVar) {
        this(libtorrent_jni.new_sha256_hash_vector_vector__SWIG_2(i2, sha256_hash_vector.getCPtr(sha256_hash_vectorVar), sha256_hash_vectorVar), true);
    }

    public sha256_hash_vector_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public sha256_hash_vector_vector(sha256_hash_vector_vector sha256_hash_vector_vectorVar) {
        this(libtorrent_jni.new_sha256_hash_vector_vector__SWIG_1(getCPtr(sha256_hash_vector_vectorVar), sha256_hash_vector_vectorVar), true);
    }

    public sha256_hash_vector_vector(Iterable<sha256_hash_vector> iterable) {
        this();
        Iterator<sha256_hash_vector> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public sha256_hash_vector_vector(sha256_hash_vector[] sha256_hash_vectorVarArr) {
        this();
        reserve(sha256_hash_vectorVarArr.length);
        for (sha256_hash_vector sha256_hash_vectorVar : sha256_hash_vectorVarArr) {
            add(sha256_hash_vectorVar);
        }
    }

    private void doAdd(int i2, sha256_hash_vector sha256_hash_vectorVar) {
        libtorrent_jni.sha256_hash_vector_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, sha256_hash_vector.getCPtr(sha256_hash_vectorVar), sha256_hash_vectorVar);
    }

    private void doAdd(sha256_hash_vector sha256_hash_vectorVar) {
        libtorrent_jni.sha256_hash_vector_vector_doAdd__SWIG_0(this.swigCPtr, this, sha256_hash_vector.getCPtr(sha256_hash_vectorVar), sha256_hash_vectorVar);
    }

    private int doCapacity() {
        return libtorrent_jni.sha256_hash_vector_vector_doCapacity(this.swigCPtr, this);
    }

    private sha256_hash_vector doGet(int i2) {
        return new sha256_hash_vector(libtorrent_jni.sha256_hash_vector_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private sha256_hash_vector doRemove(int i2) {
        return new sha256_hash_vector(libtorrent_jni.sha256_hash_vector_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.sha256_hash_vector_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.sha256_hash_vector_vector_doReserve(this.swigCPtr, this, i2);
    }

    private sha256_hash_vector doSet(int i2, sha256_hash_vector sha256_hash_vectorVar) {
        return new sha256_hash_vector(libtorrent_jni.sha256_hash_vector_vector_doSet(this.swigCPtr, this, i2, sha256_hash_vector.getCPtr(sha256_hash_vectorVar), sha256_hash_vectorVar), true);
    }

    private int doSize() {
        return libtorrent_jni.sha256_hash_vector_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(sha256_hash_vector_vector sha256_hash_vector_vectorVar) {
        if (sha256_hash_vector_vectorVar == null) {
            return 0L;
        }
        return sha256_hash_vector_vectorVar.swigCPtr;
    }

    public static long swigRelease(sha256_hash_vector_vector sha256_hash_vector_vectorVar) {
        if (sha256_hash_vector_vectorVar == null) {
            return 0L;
        }
        if (!sha256_hash_vector_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = sha256_hash_vector_vectorVar.swigCPtr;
        sha256_hash_vector_vectorVar.swigCMemOwn = false;
        sha256_hash_vector_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, sha256_hash_vector sha256_hash_vectorVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, sha256_hash_vectorVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(sha256_hash_vector sha256_hash_vectorVar) {
        ((AbstractList) this).modCount++;
        doAdd(sha256_hash_vectorVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.sha256_hash_vector_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_sha256_hash_vector_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public sha256_hash_vector get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.sha256_hash_vector_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public sha256_hash_vector remove(int i2) {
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
    public sha256_hash_vector set(int i2, sha256_hash_vector sha256_hash_vectorVar) {
        return doSet(i2, sha256_hash_vectorVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
