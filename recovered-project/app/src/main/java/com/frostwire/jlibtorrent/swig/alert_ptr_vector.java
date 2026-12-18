package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class alert_ptr_vector extends AbstractList<alert> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public alert_ptr_vector() {
        this(libtorrent_jni.new_alert_ptr_vector__SWIG_0(), true);
    }

    public alert_ptr_vector(int i2, alert alertVar) {
        this(libtorrent_jni.new_alert_ptr_vector__SWIG_2(i2, alert.getCPtr(alertVar), alertVar), true);
    }

    public alert_ptr_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public alert_ptr_vector(alert_ptr_vector alert_ptr_vectorVar) {
        this(libtorrent_jni.new_alert_ptr_vector__SWIG_1(getCPtr(alert_ptr_vectorVar), alert_ptr_vectorVar), true);
    }

    public alert_ptr_vector(Iterable<alert> iterable) {
        this();
        Iterator<alert> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public alert_ptr_vector(alert[] alertVarArr) {
        this();
        reserve(alertVarArr.length);
        for (alert alertVar : alertVarArr) {
            add(alertVar);
        }
    }

    private void doAdd(int i2, alert alertVar) {
        libtorrent_jni.alert_ptr_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, alert.getCPtr(alertVar), alertVar);
    }

    private void doAdd(alert alertVar) {
        libtorrent_jni.alert_ptr_vector_doAdd__SWIG_0(this.swigCPtr, this, alert.getCPtr(alertVar), alertVar);
    }

    private int doCapacity() {
        return libtorrent_jni.alert_ptr_vector_doCapacity(this.swigCPtr, this);
    }

    private alert doGet(int i2) {
        long alert_ptr_vector_doGet = libtorrent_jni.alert_ptr_vector_doGet(this.swigCPtr, this, i2);
        if (alert_ptr_vector_doGet == 0) {
            return null;
        }
        return new alert(alert_ptr_vector_doGet, false);
    }

    private alert doRemove(int i2) {
        long alert_ptr_vector_doRemove = libtorrent_jni.alert_ptr_vector_doRemove(this.swigCPtr, this, i2);
        if (alert_ptr_vector_doRemove == 0) {
            return null;
        }
        return new alert(alert_ptr_vector_doRemove, false);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.alert_ptr_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.alert_ptr_vector_doReserve(this.swigCPtr, this, i2);
    }

    private alert doSet(int i2, alert alertVar) {
        long alert_ptr_vector_doSet = libtorrent_jni.alert_ptr_vector_doSet(this.swigCPtr, this, i2, alert.getCPtr(alertVar), alertVar);
        if (alert_ptr_vector_doSet == 0) {
            return null;
        }
        return new alert(alert_ptr_vector_doSet, false);
    }

    private int doSize() {
        return libtorrent_jni.alert_ptr_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(alert_ptr_vector alert_ptr_vectorVar) {
        if (alert_ptr_vectorVar == null) {
            return 0L;
        }
        return alert_ptr_vectorVar.swigCPtr;
    }

    public static long swigRelease(alert_ptr_vector alert_ptr_vectorVar) {
        if (alert_ptr_vectorVar == null) {
            return 0L;
        }
        if (!alert_ptr_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = alert_ptr_vectorVar.swigCPtr;
        alert_ptr_vectorVar.swigCMemOwn = false;
        alert_ptr_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, alert alertVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, alertVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(alert alertVar) {
        ((AbstractList) this).modCount++;
        doAdd(alertVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.alert_ptr_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_alert_ptr_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public alert get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.alert_ptr_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public alert remove(int i2) {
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
    public alert set(int i2, alert alertVar) {
        return doSet(i2, alertVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
