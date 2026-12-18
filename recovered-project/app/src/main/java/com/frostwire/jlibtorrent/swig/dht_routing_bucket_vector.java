package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class dht_routing_bucket_vector extends AbstractList<dht_routing_bucket> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public dht_routing_bucket_vector() {
        this(libtorrent_jni.new_dht_routing_bucket_vector__SWIG_0(), true);
    }

    public dht_routing_bucket_vector(int i2, dht_routing_bucket dht_routing_bucketVar) {
        this(libtorrent_jni.new_dht_routing_bucket_vector__SWIG_2(i2, dht_routing_bucket.getCPtr(dht_routing_bucketVar), dht_routing_bucketVar), true);
    }

    public dht_routing_bucket_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public dht_routing_bucket_vector(dht_routing_bucket_vector dht_routing_bucket_vectorVar) {
        this(libtorrent_jni.new_dht_routing_bucket_vector__SWIG_1(getCPtr(dht_routing_bucket_vectorVar), dht_routing_bucket_vectorVar), true);
    }

    public dht_routing_bucket_vector(Iterable<dht_routing_bucket> iterable) {
        this();
        Iterator<dht_routing_bucket> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public dht_routing_bucket_vector(dht_routing_bucket[] dht_routing_bucketVarArr) {
        this();
        reserve(dht_routing_bucketVarArr.length);
        for (dht_routing_bucket dht_routing_bucketVar : dht_routing_bucketVarArr) {
            add(dht_routing_bucketVar);
        }
    }

    private void doAdd(int i2, dht_routing_bucket dht_routing_bucketVar) {
        libtorrent_jni.dht_routing_bucket_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, dht_routing_bucket.getCPtr(dht_routing_bucketVar), dht_routing_bucketVar);
    }

    private void doAdd(dht_routing_bucket dht_routing_bucketVar) {
        libtorrent_jni.dht_routing_bucket_vector_doAdd__SWIG_0(this.swigCPtr, this, dht_routing_bucket.getCPtr(dht_routing_bucketVar), dht_routing_bucketVar);
    }

    private int doCapacity() {
        return libtorrent_jni.dht_routing_bucket_vector_doCapacity(this.swigCPtr, this);
    }

    private dht_routing_bucket doGet(int i2) {
        return new dht_routing_bucket(libtorrent_jni.dht_routing_bucket_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private dht_routing_bucket doRemove(int i2) {
        return new dht_routing_bucket(libtorrent_jni.dht_routing_bucket_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.dht_routing_bucket_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.dht_routing_bucket_vector_doReserve(this.swigCPtr, this, i2);
    }

    private dht_routing_bucket doSet(int i2, dht_routing_bucket dht_routing_bucketVar) {
        return new dht_routing_bucket(libtorrent_jni.dht_routing_bucket_vector_doSet(this.swigCPtr, this, i2, dht_routing_bucket.getCPtr(dht_routing_bucketVar), dht_routing_bucketVar), true);
    }

    private int doSize() {
        return libtorrent_jni.dht_routing_bucket_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(dht_routing_bucket_vector dht_routing_bucket_vectorVar) {
        if (dht_routing_bucket_vectorVar == null) {
            return 0L;
        }
        return dht_routing_bucket_vectorVar.swigCPtr;
    }

    public static long swigRelease(dht_routing_bucket_vector dht_routing_bucket_vectorVar) {
        if (dht_routing_bucket_vectorVar == null) {
            return 0L;
        }
        if (!dht_routing_bucket_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = dht_routing_bucket_vectorVar.swigCPtr;
        dht_routing_bucket_vectorVar.swigCMemOwn = false;
        dht_routing_bucket_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, dht_routing_bucket dht_routing_bucketVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, dht_routing_bucketVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(dht_routing_bucket dht_routing_bucketVar) {
        ((AbstractList) this).modCount++;
        doAdd(dht_routing_bucketVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.dht_routing_bucket_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_dht_routing_bucket_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public dht_routing_bucket get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.dht_routing_bucket_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public dht_routing_bucket remove(int i2) {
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
    public dht_routing_bucket set(int i2, dht_routing_bucket dht_routing_bucketVar) {
        return doSet(i2, dht_routing_bucketVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
