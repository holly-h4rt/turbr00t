package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class piece_block_vector extends AbstractList<piece_block> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public piece_block_vector() {
        this(libtorrent_jni.new_piece_block_vector__SWIG_0(), true);
    }

    public piece_block_vector(int i2, piece_block piece_blockVar) {
        this(libtorrent_jni.new_piece_block_vector__SWIG_2(i2, piece_block.getCPtr(piece_blockVar), piece_blockVar), true);
    }

    public piece_block_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public piece_block_vector(piece_block_vector piece_block_vectorVar) {
        this(libtorrent_jni.new_piece_block_vector__SWIG_1(getCPtr(piece_block_vectorVar), piece_block_vectorVar), true);
    }

    public piece_block_vector(Iterable<piece_block> iterable) {
        this();
        Iterator<piece_block> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public piece_block_vector(piece_block[] piece_blockVarArr) {
        this();
        reserve(piece_blockVarArr.length);
        for (piece_block piece_blockVar : piece_blockVarArr) {
            add(piece_blockVar);
        }
    }

    private void doAdd(int i2, piece_block piece_blockVar) {
        libtorrent_jni.piece_block_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, piece_block.getCPtr(piece_blockVar), piece_blockVar);
    }

    private void doAdd(piece_block piece_blockVar) {
        libtorrent_jni.piece_block_vector_doAdd__SWIG_0(this.swigCPtr, this, piece_block.getCPtr(piece_blockVar), piece_blockVar);
    }

    private int doCapacity() {
        return libtorrent_jni.piece_block_vector_doCapacity(this.swigCPtr, this);
    }

    private piece_block doGet(int i2) {
        return new piece_block(libtorrent_jni.piece_block_vector_doGet(this.swigCPtr, this, i2), false);
    }

    private piece_block doRemove(int i2) {
        return new piece_block(libtorrent_jni.piece_block_vector_doRemove(this.swigCPtr, this, i2), true);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.piece_block_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.piece_block_vector_doReserve(this.swigCPtr, this, i2);
    }

    private piece_block doSet(int i2, piece_block piece_blockVar) {
        return new piece_block(libtorrent_jni.piece_block_vector_doSet(this.swigCPtr, this, i2, piece_block.getCPtr(piece_blockVar), piece_blockVar), true);
    }

    private int doSize() {
        return libtorrent_jni.piece_block_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(piece_block_vector piece_block_vectorVar) {
        if (piece_block_vectorVar == null) {
            return 0L;
        }
        return piece_block_vectorVar.swigCPtr;
    }

    public static long swigRelease(piece_block_vector piece_block_vectorVar) {
        if (piece_block_vectorVar == null) {
            return 0L;
        }
        if (!piece_block_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = piece_block_vectorVar.swigCPtr;
        piece_block_vectorVar.swigCMemOwn = false;
        piece_block_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, piece_block piece_blockVar) {
        ((AbstractList) this).modCount++;
        doAdd(i2, piece_blockVar);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(piece_block piece_blockVar) {
        ((AbstractList) this).modCount++;
        doAdd(piece_blockVar);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.piece_block_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_piece_block_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public piece_block get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.piece_block_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public piece_block remove(int i2) {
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
    public piece_block set(int i2, piece_block piece_blockVar) {
        return doSet(i2, piece_blockVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
