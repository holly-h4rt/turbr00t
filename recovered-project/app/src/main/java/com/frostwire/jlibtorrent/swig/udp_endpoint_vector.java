package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class udp_endpoint_vector extends AbstractList<udp_endpoint> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public udp_endpoint_vector() {
        this(libtorrent_jni.new_udp_endpoint_vector__SWIG_0(), true);
    }

    public udp_endpoint_vector(int i2, udp_endpoint udp_endpointVar) {
        this(libtorrent_jni.new_udp_endpoint_vector__SWIG_2(i2, udp_endpoint.getCPtr(udp_endpointVar), udp_endpointVar), true);
    }

    public udp_endpoint_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public udp_endpoint_vector(udp_endpoint_vector udp_endpoint_vectorVar) {
        this(libtorrent_jni.new_udp_endpoint_vector__SWIG_1(getCPtr(udp_endpoint_vectorVar), udp_endpoint_vectorVar), true);
    }

    public udp_endpoint_vector(Iterable<udp_endpoint> iterable) {
        this();
        Iterator<udp_endpoint> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public udp_endpoint_vector(udp_endpoint[] udp_endpointVarArr) {
        this();
        reserve(udp_endpointVarArr.length);
        for (udp_endpoint udp_endpointVar : udp_endpointVarArr) {
            add(udp_endpointVar);
        }
    }

    private void doAdd(int i2, udp_endpoint udp_endpointVar) {
        libtorrent_jni.udp_endpoint_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, udp_endpoint.getCPtr(udp_endpointVar), udp_endpointVar);
    }

    private void doAdd(udp_endpoint udp_endpointVar) {
        libtorrent_jni.udp_endpoint_vector_doAdd__SWIG_0(this.swigCPtr, this, udp_endpoint.getCPtr(udp_endpointVar), udp_endpointVar);
    }

    private int doCapacity() {
        return libtorrent_jni.udp_endpoint_vector_doCapacity(this.swigCPtr, this);
    }

    private udp_endpoint doGet(int i2) {
        return new udp_endpoint(libtorrent_jni.udp_endpoint_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private udp_endpoint doRemove(int i2) {
        return new udp_endpoint(libtorrent_jni.udp_endpoint_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.udp_endpoint_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.udp_endpoint_vector_doReserve(this.swigCPtr, this, i2);
    }

    private udp_endpoint doSet(int i2, udp_endpoint udp_endpointVar) {
        return new udp_endpoint(libtorrent_jni.udp_endpoint_vector_doSet(this.swigCPtr, this, i2, udp_endpoint.getCPtr(udp_endpointVar), udp_endpointVar), true);
    }

    private int doSize() {
        return libtorrent_jni.udp_endpoint_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(udp_endpoint_vector udp_endpoint_vectorVar) {
        if (udp_endpoint_vectorVar == null) {
            return 0L;
        }
        return udp_endpoint_vectorVar.swigCPtr;
    }

    public static long swigRelease(udp_endpoint_vector udp_endpoint_vectorVar) {
        if (udp_endpoint_vectorVar == null) {
            return 0L;
        }
        if (!udp_endpoint_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = udp_endpoint_vectorVar.swigCPtr;
        udp_endpoint_vectorVar.swigCMemOwn = false;
        udp_endpoint_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, udp_endpoint udp_endpointVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, udp_endpointVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(udp_endpoint udp_endpointVar) {
        ((AbstractList) this).modCount++;
        doAdd(udp_endpointVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.udp_endpoint_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_udp_endpoint_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public udp_endpoint get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.udp_endpoint_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public udp_endpoint remove(int i2) {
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
    public udp_endpoint set(int i2, udp_endpoint udp_endpointVar) {
        return doSet(i2, udp_endpointVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
