package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.BlockInfo;
import com.frostwire.jlibtorrent.PartialPieceInfo;
import com.frostwire.jlibtorrent.swig.block_info;
import com.frostwire.jlibtorrent.swig.block_info_vector;
import com.frostwire.jlibtorrent.swig.partial_piece_info;
import com.frostwire.jlibtorrent.swig.partial_piece_info_vector;
import com.frostwire.jlibtorrent.swig.piece_info_alert;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PieceInfoAlert extends TorrentAlert<piece_info_alert> {
    public PieceInfoAlert(piece_info_alert piece_info_alertVar) {
        super(piece_info_alertVar);
    }

    public ArrayList<BlockInfo> getBlockData() {
        block_info_vector block_data = ((piece_info_alert) this.alert).getBlock_data();
        ArrayList<BlockInfo> arrayList = new ArrayList<>(block_data.size());
        Iterator<block_info> it = block_data.iterator();
        while (it.hasNext()) {
            arrayList.add(new BlockInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<PartialPieceInfo> getPieceInfo() {
        partial_piece_info_vector piece_info = ((piece_info_alert) this.alert).getPiece_info();
        ArrayList<PartialPieceInfo> arrayList = new ArrayList<>(piece_info.size());
        Iterator<partial_piece_info> it = piece_info.iterator();
        while (it.hasNext()) {
            arrayList.add(new PartialPieceInfo(it.next()));
        }
        return arrayList;
    }
}
