package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.InfoHash;
import com.frostwire.jlibtorrent.swig.torrent_deleted_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TorrentDeletedAlert extends TorrentAlert<torrent_deleted_alert> {
    public TorrentDeletedAlert(torrent_deleted_alert torrent_deleted_alertVar) {
        super(torrent_deleted_alertVar);
    }

    public InfoHash getInfoHashes() {
        return new InfoHash(((torrent_deleted_alert) this.alert).getInfo_hashes());
    }
}
