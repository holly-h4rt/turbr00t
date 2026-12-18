package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class partial_piece_info_vector extends AbstractList<partial_piece_info> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public partial_piece_info_vector() {
        this(libtorrent_jni.new_partial_piece_info_vector__SWIG_0(), true);
    }

    public partial_piece_info_vector(int i2, partial_piece_info partial_piece_infoVar) {
        this(libtorrent_jni.new_partial_piece_info_vector__SWIG_2(i2, partial_piece_info.getCPtr(partial_piece_infoVar), partial_piece_infoVar), true);
    }

    public partial_piece_info_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public partial_piece_info_vector(partial_piece_info_vector partial_piece_info_vectorVar) {
        this(libtorrent_jni.new_partial_piece_info_vector__SWIG_1(getCPtr(partial_piece_info_vectorVar), partial_piece_info_vectorVar), true);
    }

    public partial_piece_info_vector(Iterable<partial_piece_info> iterable) {
        this();
        Iterator<partial_piece_info> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public partial_piece_info_vector(partial_piece_info[] partial_piece_infoVarArr) {
        this();
        reserve(partial_piece_infoVarArr.length);
        for (partial_piece_info partial_piece_infoVar : partial_piece_infoVarArr) {
            add(partial_piece_infoVar);
        }
    }

    private void doAdd(int i2, partial_piece_info partial_piece_infoVar) {
        libtorrent_jni.partial_piece_info_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, partial_piece_info.getCPtr(partial_piece_infoVar), partial_piece_infoVar);
    }

    private void doAdd(partial_piece_info partial_piece_infoVar) {
        libtorrent_jni.partial_piece_info_vector_doAdd__SWIG_0(this.swigCPtr, this, partial_piece_info.getCPtr(partial_piece_infoVar), partial_piece_infoVar);
    }

    private int doCapacity() {
        return libtorrent_jni.partial_piece_info_vector_doCapacity(this.swigCPtr, this);
    }

    private partial_piece_info doGet(int i2) {
        return new partial_piece_info(libtorrent_jni.partial_piece_info_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private partial_piece_info doRemove(int i2) {
        return new partial_piece_info(libtorrent_jni.partial_piece_info_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.partial_piece_info_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.partial_piece_info_vector_doReserve(this.swigCPtr, this, i2);
    }

    private partial_piece_info doSet(int i2, partial_piece_info partial_piece_infoVar) {
        return new partial_piece_info(libtorrent_jni.partial_piece_info_vector_doSet(this.swigCPtr, this, i2, partial_piece_info.getCPtr(partial_piece_infoVar), partial_piece_infoVar), true);
    }

    private int doSize() {
        return libtorrent_jni.partial_piece_info_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(partial_piece_info_vector partial_piece_info_vectorVar) {
        if (partial_piece_info_vectorVar == null) {
            return 0L;
        }
        return partial_piece_info_vectorVar.swigCPtr;
    }

    public static long swigRelease(partial_piece_info_vector partial_piece_info_vectorVar) {
        if (partial_piece_info_vectorVar == null) {
            return 0L;
        }
        if (!partial_piece_info_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = partial_piece_info_vectorVar.swigCPtr;
        partial_piece_info_vectorVar.swigCMemOwn = false;
        partial_piece_info_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, partial_piece_info partial_piece_infoVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, partial_piece_infoVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(partial_piece_info partial_piece_infoVar) {
        ((AbstractList) this).modCount++;
        doAdd(partial_piece_infoVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.partial_piece_info_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_partial_piece_info_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public partial_piece_info get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.partial_piece_info_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public partial_piece_info remove(int i2) {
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
    public partial_piece_info set(int i2, partial_piece_info partial_piece_infoVar) {
        return doSet(i2, partial_piece_infoVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
