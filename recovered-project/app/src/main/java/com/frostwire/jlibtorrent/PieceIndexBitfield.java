package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.bitfield;
import com.frostwire.jlibtorrent.swig.torrent_status;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PieceIndexBitfield {
    private final bitfield f;
    private final torrent_status ts;

    public PieceIndexBitfield(bitfield bitfieldVar) {
        this(bitfieldVar, null);
    }

    public PieceIndexBitfield(bitfield bitfieldVar, torrent_status torrent_statusVar) {
        this.f = bitfieldVar;
        this.ts = torrent_statusVar;
    }

    public void clear() {
        this.f.clear();
    }

    public void clearAll() {
        this.f.clear_all();
    }

    public void clearBit(int i2) {
        this.f.clear_bit(i2);
    }

    public int count() {
        return this.f.count();
    }

    public int findFirstSet() {
        return this.f.find_first_set();
    }

    public int findLastClear() {
        return this.f.find_last_clear();
    }

    public boolean getBit(int i2) {
        return this.f.get_bit(i2);
    }

    public boolean isAllSet() {
        return this.f.all_set();
    }

    public boolean isEmpty() {
        return this.f.empty();
    }

    public boolean isNoneSet() {
        return this.f.none_set();
    }

    public void resize(int i2) {
        this.f.resize(i2);
    }

    public void resize(int i2, boolean z) {
        this.f.resize(i2, z);
    }

    public void setAll() {
        this.f.set_all();
    }

    public void setBit(int i2) {
        this.f.set_bit(i2);
    }

    public int size() {
        return this.f.size();
    }

    public bitfield swig() {
        return this.f;
    }

    public torrent_status ts() {
        return this.ts;
    }
}
