package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.announce_endpoint;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AnnounceEndpoint {
    private final announce_endpoint h;

    public AnnounceEndpoint(announce_endpoint announce_endpointVar) {
        this.h = announce_endpointVar;
    }

    public boolean enabled() {
        return this.h.getEnabled();
    }

    public AnnounceInfohash infohashV1() {
        return new AnnounceInfohash(this.h.get_infohash_v1());
    }

    public AnnounceInfohash infohashV2() {
        return new AnnounceInfohash(this.h.get_infohash_v2());
    }

    public TcpEndpoint localEndpoint() {
        return new TcpEndpoint(this.h.getLocal_endpoint());
    }

    public announce_endpoint swig() {
        return this.h;
    }
}
