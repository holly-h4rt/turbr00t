package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.address;
import com.frostwire.jlibtorrent.swig.error_code;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Address implements Comparable<Address>, Cloneable {
    private final address addr;

    public Address() {
        this(new address());
    }

    public Address(address addressVar) {
        this.addr = addressVar;
    }

    public Address(String str) {
        error_code error_codeVar = new error_code();
        this.addr = address.from_string(str, error_codeVar);
        if (error_codeVar.value() == 0) {
            return;
        }
        jk.m6316(error_codeVar.message());
        throw null;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Address m2712clone() {
        return new Address(new address(this.addr));
    }

    @Override // java.lang.Comparable
    public int compareTo(Address address) {
        return address.compare(this.addr, address.addr);
    }

    public boolean isLoopback() {
        return this.addr.is_loopback();
    }

    public boolean isMulticast() {
        return this.addr.is_multicast();
    }

    public boolean isUnspecified() {
        return this.addr.is_unspecified();
    }

    public boolean isV4() {
        return this.addr.is_v4();
    }

    public boolean isV6() {
        return this.addr.is_v6();
    }

    public address swig() {
        return this.addr;
    }

    public String toString() {
        return this.addr.to_string();
    }
}
