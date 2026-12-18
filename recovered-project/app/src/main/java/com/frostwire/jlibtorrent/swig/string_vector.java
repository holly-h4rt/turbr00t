package com.frostwire.jlibtorrent.swig;

import i.jw0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class string_vector extends AbstractList<String> implements RandomAccess {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public string_vector() {
        this(libtorrent_jni.new_string_vector__SWIG_0(), true);
    }

    public string_vector(int i2, String str) {
        this(libtorrent_jni.new_string_vector__SWIG_2(i2, str), true);
    }

    public string_vector(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public string_vector(string_vector string_vectorVar) {
        this(libtorrent_jni.new_string_vector__SWIG_1(getCPtr(string_vectorVar), string_vectorVar), true);
    }

    public string_vector(Iterable<String> iterable) {
        this();
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public string_vector(String[] strArr) {
        this();
        reserve(strArr.length);
        for (String str : strArr) {
            add(str);
        }
    }

    private void doAdd(int i2, String str) {
        libtorrent_jni.string_vector_doAdd__SWIG_1(this.swigCPtr, this, i2, str);
    }

    private void doAdd(String str) {
        libtorrent_jni.string_vector_doAdd__SWIG_0(this.swigCPtr, this, str);
    }

    private int doCapacity() {
        return libtorrent_jni.string_vector_doCapacity(this.swigCPtr, this);
    }

    private String doGet(int i2) {
        return libtorrent_jni.string_vector_doGet(this.swigCPtr, this, i2);
    }

    private String doRemove(int i2) {
        return libtorrent_jni.string_vector_doRemove(this.swigCPtr, this, i2);
    }

    private void doRemoveRange(int i2, int i3) {
        libtorrent_jni.string_vector_doRemoveRange(this.swigCPtr, this, i2, i3);
    }

    private void doReserve(int i2) {
        libtorrent_jni.string_vector_doReserve(this.swigCPtr, this, i2);
    }

    private String doSet(int i2, String str) {
        return libtorrent_jni.string_vector_doSet(this.swigCPtr, this, i2, str);
    }

    private int doSize() {
        return libtorrent_jni.string_vector_doSize(this.swigCPtr, this);
    }

    public static long getCPtr(string_vector string_vectorVar) {
        if (string_vectorVar == null) {
            return 0L;
        }
        return string_vectorVar.swigCPtr;
    }

    public static long swigRelease(string_vector string_vectorVar) {
        if (string_vectorVar == null) {
            return 0L;
        }
        if (!string_vectorVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = string_vectorVar.swigCPtr;
        string_vectorVar.swigCMemOwn = false;
        string_vectorVar.delete();
        return j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i2, String str) {
        ((AbstractList) this).modCount++;
        doAdd(i2, str);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(String str) {
        ((AbstractList) this).modCount++;
        doAdd(str);
        return true;
    }

    public int capacity() {
        return doCapacity();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        libtorrent_jni.string_vector_clear(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_string_vector(j);
            }
            this.swigCPtr = 0L;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i2) {
        return doGet(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return libtorrent_jni.string_vector_isEmpty(this.swigCPtr, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public String remove(int i2) {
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
    public String set(int i2, String str) {
        return doSet(i2, str);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return doSize();
    }
}
