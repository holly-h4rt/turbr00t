package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class sha1_hash_vector extends AbstractList<sha1_hash> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public sha1_hash_vector() {
        this(libtorrent_jni.new_sha1_hash_vector__SWIG_0(), true);
    }

    public sha1_hash_vector(int i2, sha1_hash sha1_hashVar) {
        this(libtorrent_jni.new_sha1_hash_vector__SWIG_2(i2, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar), true);
    }

    public sha1_hash_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public sha1_hash_vector(sha1_hash_vector sha1_hash_vectorVar) {
        this(libtorrent_jni.new_sha1_hash_vector__SWIG_1(getCPtr(sha1_hash_vectorVar), sha1_hash_vectorVar), true);
    }

    public sha1_hash_vector(Iterable<sha1_hash> iterable) {
        this();
        Iterator<sha1_hash> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public sha1_hash_vector(sha1_hash[] sha1_hashVarArr) {
        this();
        reserve(sha1_hashVarArr.length);
        for (sha1_hash sha1_hashVar : sha1_hashVarArr) {
            add(sha1_hashVar);
        }
    }

    private void doAdd(int i2, sha1_hash sha1_hashVar) {
        libtorrent_jni.sha1_hash_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar);
    }

    private void doAdd(sha1_hash sha1_hashVar) {
        libtorrent_jni.sha1_hash_vector_doAdd__SWIG_0(this.swigCPtr, this, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar);
    }

    private int doCapacity() {
        return libtorrent_jni.sha1_hash_vector_doCapacity(this.swigCPtr, this);
    }

    private sha1_hash doGet(int i2) {
        return new sha1_hash(libtorrent_jni.sha1_hash_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private sha1_hash doRemove(int i2) {
        return new sha1_hash(libtorrent_jni.sha1_hash_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.sha1_hash_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.sha1_hash_vector_doReserve(this.swigCPtr, this, i2);
    }

    private sha1_hash doSet(int i2, sha1_hash sha1_hashVar) {
        return new sha1_hash(libtorrent_jni.sha1_hash_vector_doSet(this.swigCPtr, this, i2, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar), true);
    }

    private int doSize() {
        return libtorrent_jni.sha1_hash_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(sha1_hash_vector sha1_hash_vectorVar) {
        if (sha1_hash_vectorVar == null) {
            return 0L;
        }
        return sha1_hash_vectorVar.swigCPtr;
    }

    public static long swigRelease(sha1_hash_vector sha1_hash_vectorVar) {
        if (sha1_hash_vectorVar == null) {
            return 0L;
        }
        if (!sha1_hash_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = sha1_hash_vectorVar.swigCPtr;
        sha1_hash_vectorVar.swigCMemOwn = false;
        sha1_hash_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, sha1_hash sha1_hashVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, sha1_hashVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(sha1_hash sha1_hashVar) {
        ((AbstractList) this).modCount++;
        doAdd(sha1_hashVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.sha1_hash_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_sha1_hash_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public sha1_hash get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.sha1_hash_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public sha1_hash remove(int i2) {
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
    public sha1_hash set(int i2, sha1_hash sha1_hashVar) {
        return doSet(i2, sha1_hashVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
