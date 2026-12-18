package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.info_hash_t;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class InfoHash {
    private final info_hash_t ih_t;

    public InfoHash() {
        this.ih_t = new info_hash_t();
    }

    public InfoHash(info_hash_t info_hash_tVar) {
        this.ih_t = info_hash_tVar;
    }

    public Sha1Hash getBest() {
        return new Sha1Hash(this.ih_t.get_best());
    }

    public Sha1Hash getV1() {
        return new Sha1Hash(this.ih_t.getV1());
    }

    public Sha256Hash getV2() {
        return new Sha256Hash(this.ih_t.getV2());
    }

    public boolean hasV1() {
        return this.ih_t.has_v1();
    }

    public boolean hasV2() {
        return this.ih_t.has_v2();
    }

    public info_hash_t swig() {
        return this.ih_t;
    }
}
