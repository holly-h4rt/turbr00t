package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class ip_interface_vector extends AbstractList<ip_interface> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public ip_interface_vector() {
        this(libtorrent_jni.new_ip_interface_vector__SWIG_0(), true);
    }

    public ip_interface_vector(int i2, ip_interface ip_interfaceVar) {
        this(libtorrent_jni.new_ip_interface_vector__SWIG_2(i2, ip_interface.getCPtr(ip_interfaceVar), ip_interfaceVar), true);
    }

    public ip_interface_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public ip_interface_vector(ip_interface_vector ip_interface_vectorVar) {
        this(libtorrent_jni.new_ip_interface_vector__SWIG_1(getCPtr(ip_interface_vectorVar), ip_interface_vectorVar), true);
    }

    public ip_interface_vector(Iterable<ip_interface> iterable) {
        this();
        Iterator<ip_interface> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public ip_interface_vector(ip_interface[] ip_interfaceVarArr) {
        this();
        reserve(ip_interfaceVarArr.length);
        for (ip_interface ip_interfaceVar : ip_interfaceVarArr) {
            add(ip_interfaceVar);
        }
    }

    private void doAdd(int i2, ip_interface ip_interfaceVar) {
        libtorrent_jni.ip_interface_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, ip_interface.getCPtr(ip_interfaceVar), ip_interfaceVar);
    }

    private void doAdd(ip_interface ip_interfaceVar) {
        libtorrent_jni.ip_interface_vector_doAdd__SWIG_0(this.swigCPtr, this, ip_interface.getCPtr(ip_interfaceVar), ip_interfaceVar);
    }

    private int doCapacity() {
        return libtorrent_jni.ip_interface_vector_doCapacity(this.swigCPtr, this);
    }

    private ip_interface doGet(int i2) {
        return new ip_interface(libtorrent_jni.ip_interface_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private ip_interface doRemove(int i2) {
        return new ip_interface(libtorrent_jni.ip_interface_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.ip_interface_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.ip_interface_vector_doReserve(this.swigCPtr, this, i2);
    }

    private ip_interface doSet(int i2, ip_interface ip_interfaceVar) {
        return new ip_interface(libtorrent_jni.ip_interface_vector_doSet(this.swigCPtr, this, i2, ip_interface.getCPtr(ip_interfaceVar), ip_interfaceVar), true);
    }

    private int doSize() {
        return libtorrent_jni.ip_interface_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(ip_interface_vector ip_interface_vectorVar) {
        if (ip_interface_vectorVar == null) {
            return 0L;
        }
        return ip_interface_vectorVar.swigCPtr;
    }

    public static long swigRelease(ip_interface_vector ip_interface_vectorVar) {
        if (ip_interface_vectorVar == null) {
            return 0L;
        }
        if (!ip_interface_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = ip_interface_vectorVar.swigCPtr;
        ip_interface_vectorVar.swigCMemOwn = false;
        ip_interface_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, ip_interface ip_interfaceVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, ip_interfaceVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(ip_interface ip_interfaceVar) {
        ((AbstractList) this).modCount++;
        doAdd(ip_interfaceVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.ip_interface_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_ip_interface_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public ip_interface get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.ip_interface_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ip_interface remove(int i2) {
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
    public ip_interface set(int i2, ip_interface ip_interfaceVar) {
        return doSet(i2, ip_interfaceVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
