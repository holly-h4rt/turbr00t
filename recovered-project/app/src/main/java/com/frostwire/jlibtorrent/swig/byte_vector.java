package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class byte_vector extends AbstractList<Byte> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public byte_vector() {
        this(libtorrent_jni.new_byte_vector__SWIG_0(), true);
    }

    public byte_vector(int i2, byte b) {
        this(libtorrent_jni.new_byte_vector__SWIG_2(i2, b), true);
    }

    public byte_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public byte_vector(byte_vector byte_vectorVar) {
        this(libtorrent_jni.new_byte_vector__SWIG_1(getCPtr(byte_vectorVar), byte_vectorVar), true);
    }

    public byte_vector(Iterable<Byte> iterable) {
        this();
        for (Byte b : iterable) {
            b.getClass();
            add(b);
        }
    }

    public byte_vector(byte[] bArr) {
        this();
        reserve(bArr.length);
        for (byte b : bArr) {
            add(Byte.valueOf(b));
        }
    }

    private void doAdd(byte b) {
        libtorrent_jni.byte_vector_doAdd__SWIG_0(this.swigCPtr, this, b);
    }

    private void doAdd(int i2, byte b) {
        libtorrent_jni.byte_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, b);
    }

    private int doCapacity() {
        return libtorrent_jni.byte_vector_doCapacity(this.swigCPtr, this);
    }

    private byte doGet(int i2) {
        return libtorrent_jni.byte_vector_doGet(this.swigCPtr, this, i2);
    }

    private byte doRemove(int i2) {
        return libtorrent_jni.byte_vector_doRemove(this.swigCPtr, this, i2);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.byte_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.byte_vector_doReserve(this.swigCPtr, this, i2);
    }

    private byte doSet(int i2, byte b) {
        return libtorrent_jni.byte_vector_doSet(this.swigCPtr, this, i2, b);
    }

    private int doSize() {
        return libtorrent_jni.byte_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(byte_vector byte_vectorVar) {
        if (byte_vectorVar == null) {
            return 0L;
        }
        return byte_vectorVar.swigCPtr;
    }

    public static long swigRelease(byte_vector byte_vectorVar) {
        if (byte_vectorVar == null) {
            return 0L;
        }
        if (!byte_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = byte_vectorVar.swigCPtr;
        byte_vectorVar.swigCMemOwn = false;
        byte_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, Byte b) {
        ((AbstractList) this).modCount++;
        doAdd(i2, b.byteValue());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Byte b) {
        ((AbstractList) this).modCount++;
        doAdd(b.byteValue());
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.byte_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_byte_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Byte get(int i2) {
        return Byte.valueOf(doGet(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.byte_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public Byte remove(int i2) {
        ((AbstractList) this).modCount++;
        return Byte.valueOf(doRemove(i2));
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
    public Byte set(int i2, Byte b) {
        return Byte.valueOf(doSet(i2, b.byteValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
