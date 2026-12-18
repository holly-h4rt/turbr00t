package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.piece_availability_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PieceAvailabilityAlert extends TorrentAlert<piece_availability_alert> {
    public PieceAvailabilityAlert(piece_availability_alert piece_availability_alertVar) {
        super(piece_availability_alertVar);
    }

    public int[] getPieceAvailability() {
        return Vectors.int_vector2ints(((piece_availability_alert) this.alert).getPiece_availability());
    }
}
