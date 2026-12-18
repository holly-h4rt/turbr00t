package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class piece_index_int_pair_vector extends AbstractList<SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public piece_index_int_pair_vector() {
        this(libtorrent_jni.new_piece_index_int_pair_vector__SWIG_0(), true);
    }

    public piece_index_int_pair_vector(int i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        this(libtorrent_jni.new_piece_index_int_pair_vector__SWIG_2(i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t.getCPtr(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t)), true);
    }

    public piece_index_int_pair_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public piece_index_int_pair_vector(piece_index_int_pair_vector piece_index_int_pair_vectorVar) {
        this(libtorrent_jni.new_piece_index_int_pair_vector__SWIG_1(getCPtr(piece_index_int_pair_vectorVar), piece_index_int_pair_vectorVar), true);
    }

    public piece_index_int_pair_vector(Iterable<SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t> iterable) {
        this();
        Iterator<SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public piece_index_int_pair_vector(SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t[] sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_tArr) {
        this();
        reserve(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_tArr.length);
        for (SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t : sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_tArr) {
            add(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t);
        }
    }

    private void doAdd(int i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        libtorrent_jni.piece_index_int_pair_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t.getCPtr(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t));
    }

    private void doAdd(SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        libtorrent_jni.piece_index_int_pair_vector_doAdd__SWIG_0(this.swigCPtr, this, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t.getCPtr(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t));
    }

    private int doCapacity() {
        return libtorrent_jni.piece_index_int_pair_vector_doCapacity(this.swigCPtr, this);
    }

    private SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t doGet(int i2) {
        return new SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t(libtorrent_jni.piece_index_int_pair_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t doRemove(int i2) {
        return new SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t(libtorrent_jni.piece_index_int_pair_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.piece_index_int_pair_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.piece_index_int_pair_vector_doReserve(this.swigCPtr, this, i2);
    }

    private SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t doSet(int i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        return new SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t(libtorrent_jni.piece_index_int_pair_vector_doSet(this.swigCPtr, this, i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t.getCPtr(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t)), true);
    }

    private int doSize() {
        return libtorrent_jni.piece_index_int_pair_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(piece_index_int_pair_vector piece_index_int_pair_vectorVar) {
        if (piece_index_int_pair_vectorVar == null) {
            return 0L;
        }
        return piece_index_int_pair_vectorVar.swigCPtr;
    }

    public static long swigRelease(piece_index_int_pair_vector piece_index_int_pair_vectorVar) {
        if (piece_index_int_pair_vectorVar == null) {
            return 0L;
        }
        if (!piece_index_int_pair_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = piece_index_int_pair_vectorVar.swigCPtr;
        piece_index_int_pair_vectorVar.swigCMemOwn = false;
        piece_index_int_pair_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        ((AbstractList) this).modCount++;
        doAdd(i2, sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        ((AbstractList) this).modCount++;
        doAdd(sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.piece_index_int_pair_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_piece_index_int_pair_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.piece_index_int_pair_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t remove(int i2) {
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
    public SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t set(int i2, SWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t) {
        return doSet(i2, sWIGTYPE_p_std__pairT_libtorrent__piece_index_t_int_t);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
