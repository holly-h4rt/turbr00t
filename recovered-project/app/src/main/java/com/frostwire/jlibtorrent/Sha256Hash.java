package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.sha256_hash;
import com.frostwire.jlibtorrent.swig.sha256_hash_vector;
import i.jk;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Sha256Hash implements Comparable<Sha256Hash>, Cloneable {
    private final sha256_hash h;

    public Sha256Hash() {
        this(new sha256_hash());
    }

    public Sha256Hash(sha256_hash sha256_hashVar) {
        this.h = sha256_hashVar;
    }

    public Sha256Hash(String str) {
        this(Hex.decode(str));
    }

    public Sha256Hash(byte[] bArr) {
        if (bArr.length == 32) {
            this.h = new sha256_hash(Vectors.bytes2byte_vector(bArr));
        } else {
            jk.m6316("Sha256Hash(byte[]) bytes array must be of length 32");
            throw null;
        }
    }

    public static ArrayList<Sha256Hash> convert(sha256_hash_vector sha256_hash_vectorVar) {
        ArrayList<Sha256Hash> arrayList = new ArrayList<>(sha256_hash_vectorVar.size());
        Iterator<sha256_hash> it = sha256_hash_vectorVar.iterator();
        while (it.hasNext()) {
            arrayList.add(new Sha256Hash(it.next()));
        }
        return arrayList;
    }

    public static Sha256Hash max() {
        return new Sha256Hash(sha256_hash.max());
    }

    public static Sha256Hash min() {
        return new Sha256Hash(sha256_hash.min());
    }

    public void clear() {
        this.h.clear();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Sha256Hash m2731clone() {
        return new Sha256Hash(new sha256_hash(this.h));
    }

    @Override // java.lang.Comparable
    public int compareTo(Sha256Hash sha256Hash) {
        return sha256_hash.compare(this.h, sha256Hash.h);
    }

    public int countLeadingZeroes() {
        return this.h.count_leading_zeroes();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Sha256Hash) {
            return this.h.op_eq(((Sha256Hash) obj).h);
        }
        return false;
    }

    public int hashCode() {
        return this.h.hash_code();
    }

    public boolean isAllZeros() {
        return this.h.is_all_zeros();
    }

    public sha256_hash swig() {
        return this.h;
    }

    public String toHex() {
        return this.h.to_hex();
    }

    public String toString() {
        return toHex();
    }
}
