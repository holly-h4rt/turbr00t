package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class stats_metric_vector extends AbstractList<stats_metric> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public stats_metric_vector() {
        this(libtorrent_jni.new_stats_metric_vector__SWIG_0(), true);
    }

    public stats_metric_vector(int i2, stats_metric stats_metricVar) {
        this(libtorrent_jni.new_stats_metric_vector__SWIG_2(i2, stats_metric.getCPtr(stats_metricVar), stats_metricVar), true);
    }

    public stats_metric_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public stats_metric_vector(stats_metric_vector stats_metric_vectorVar) {
        this(libtorrent_jni.new_stats_metric_vector__SWIG_1(getCPtr(stats_metric_vectorVar), stats_metric_vectorVar), true);
    }

    public stats_metric_vector(Iterable<stats_metric> iterable) {
        this();
        Iterator<stats_metric> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public stats_metric_vector(stats_metric[] stats_metricVarArr) {
        this();
        reserve(stats_metricVarArr.length);
        for (stats_metric stats_metricVar : stats_metricVarArr) {
            add(stats_metricVar);
        }
    }

    private void doAdd(int i2, stats_metric stats_metricVar) {
        libtorrent_jni.stats_metric_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, stats_metric.getCPtr(stats_metricVar), stats_metricVar);
    }

    private void doAdd(stats_metric stats_metricVar) {
        libtorrent_jni.stats_metric_vector_doAdd__SWIG_0(this.swigCPtr, this, stats_metric.getCPtr(stats_metricVar), stats_metricVar);
    }

    private int doCapacity() {
        return libtorrent_jni.stats_metric_vector_doCapacity(this.swigCPtr, this);
    }

    private stats_metric doGet(int i2) {
        return new stats_metric(libtorrent_jni.stats_metric_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private stats_metric doRemove(int i2) {
        return new stats_metric(libtorrent_jni.stats_metric_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.stats_metric_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.stats_metric_vector_doReserve(this.swigCPtr, this, i2);
    }

    private stats_metric doSet(int i2, stats_metric stats_metricVar) {
        return new stats_metric(libtorrent_jni.stats_metric_vector_doSet(this.swigCPtr, this, i2, stats_metric.getCPtr(stats_metricVar), stats_metricVar), true);
    }

    private int doSize() {
        return libtorrent_jni.stats_metric_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(stats_metric_vector stats_metric_vectorVar) {
        if (stats_metric_vectorVar == null) {
            return 0L;
        }
        return stats_metric_vectorVar.swigCPtr;
    }

    public static long swigRelease(stats_metric_vector stats_metric_vectorVar) {
        if (stats_metric_vectorVar == null) {
            return 0L;
        }
        if (!stats_metric_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = stats_metric_vectorVar.swigCPtr;
        stats_metric_vectorVar.swigCMemOwn = false;
        stats_metric_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, stats_metric stats_metricVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, stats_metricVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(stats_metric stats_metricVar) {
        ((AbstractList) this).modCount++;
        doAdd(stats_metricVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.stats_metric_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_stats_metric_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public stats_metric get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.stats_metric_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public stats_metric remove(int i2) {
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
    public stats_metric set(int i2, stats_metric stats_metricVar) {
        return doSet(i2, stats_metricVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
