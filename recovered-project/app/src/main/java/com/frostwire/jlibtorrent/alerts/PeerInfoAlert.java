package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.PeerInfo;
import com.frostwire.jlibtorrent.swig.peer_info;
import com.frostwire.jlibtorrent.swig.peer_info_alert;
import com.frostwire.jlibtorrent.swig.peer_info_vector;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PeerInfoAlert extends TorrentAlert<peer_info_alert> {
    public PeerInfoAlert(peer_info_alert peer_info_alertVar) {
        super(peer_info_alertVar);
    }

    public ArrayList<PeerInfo> getPeerInfo() {
        peer_info_vector peer_info = ((peer_info_alert) this.alert).getPeer_info();
        ArrayList<PeerInfo> arrayList = new ArrayList<>(peer_info.size());
        Iterator<peer_info> it = peer_info.iterator();
        while (it.hasNext()) {
            arrayList.add(new PeerInfo(it.next()));
        }
        return arrayList;
    }
}
