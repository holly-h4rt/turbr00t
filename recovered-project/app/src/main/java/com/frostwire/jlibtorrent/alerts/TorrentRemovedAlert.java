package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.Sha1Hash;
import com.frostwire.jlibtorrent.swig.torrent_removed_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TorrentRemovedAlert extends TorrentAlert<torrent_removed_alert> {
    public TorrentRemovedAlert(torrent_removed_alert torrent_removed_alertVar) {
        super(torrent_removed_alertVar);
    }

    public Sha1Hash infoHash() {
        return new Sha1Hash(((torrent_removed_alert) this.alert).getInfo_hashes().get_best());
    }
}
