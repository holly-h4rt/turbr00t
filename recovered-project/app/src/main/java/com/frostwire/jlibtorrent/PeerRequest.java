package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.peer_request;
import i.vs1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PeerRequest {
    private final peer_request r;

    public PeerRequest(peer_request peer_requestVar) {
        this.r = peer_requestVar;
    }

    public int length() {
        return this.r.getLength();
    }

    public int piece() {
        return this.r.getPiece();
    }

    public int start() {
        return this.r.getStart();
    }

    public peer_request swig() {
        return this.r;
    }

    public String toString() {
        int piece = piece();
        int start = start();
        int length = length();
        StringBuilder sb = new StringBuilder("PeerRequest(piece: ");
        sb.append(piece);
        sb.append(", start: ");
        sb.append(start);
        sb.append(", length: ");
        return vs1.m9731(sb, length, ")");
    }
}
