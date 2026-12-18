package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.sha1_hash;
import com.frostwire.jlibtorrent.swig.sha1_hash_vector;
import i.jk;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Sha1Hash implements Comparable<Sha1Hash>, Cloneable {
    private final sha1_hash h;

    public Sha1Hash() {
        this(new sha1_hash());
    }

    public Sha1Hash(sha1_hash sha1_hashVar) {
        this.h = sha1_hashVar;
    }

    public Sha1Hash(String str) {
        this(Hex.decode(str));
    }

    public Sha1Hash(byte[] bArr) {
        if (bArr.length == 20) {
            this.h = new sha1_hash(Vectors.bytes2byte_vector(bArr));
        } else {
            jk.m6316("Sha1Hash0byte[]() bytes array must be of length 20");
            throw null;
        }
    }

    public static ArrayList<Sha1Hash> convert(sha1_hash_vector sha1_hash_vectorVar) {
        int size = sha1_hash_vectorVar.size();
        ArrayList<Sha1Hash> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new Sha1Hash(sha1_hash_vectorVar.get(i2)));
        }
        return arrayList;
    }

    public static Sha1Hash max() {
        return new Sha1Hash(sha1_hash.max());
    }

    public static Sha1Hash min() {
        return new Sha1Hash(sha1_hash.min());
    }

    public void clear() {
        this.h.clear();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Sha1Hash m2730clone() {
        return new Sha1Hash(new sha1_hash(this.h));
    }

    @Override // java.lang.Comparable
    public int compareTo(Sha1Hash sha1Hash) {
        return sha1_hash.compare(this.h, sha1Hash.h);
    }

    public int countLeadingZeroes() {
        return this.h.count_leading_zeroes();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Sha1Hash) {
            return this.h.op_eq(((Sha1Hash) obj).h);
        }
        return false;
    }

    public int hashCode() {
        return this.h.hash_code();
    }

    public boolean isAllZeros() {
        return this.h.is_all_zeros();
    }

    public sha1_hash swig() {
        return this.h;
    }

    public String toHex() {
        return this.h.to_hex();
    }

    public String toString() {
        return toHex();
    }
}
