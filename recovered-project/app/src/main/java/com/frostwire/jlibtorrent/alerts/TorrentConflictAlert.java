package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.swig.torrent_conflict_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TorrentConflictAlert extends TorrentAlert<torrent_conflict_alert> {
    public TorrentConflictAlert(torrent_conflict_alert torrent_conflict_alertVar) {
        super(torrent_conflict_alertVar);
    }

    public TorrentHandle getConflictingTorrent() {
        return new TorrentHandle(((torrent_conflict_alert) this.alert).getConflicting_torrent());
    }

    public TorrentInfo getMetadata() {
        return new TorrentInfo(((torrent_conflict_alert) this.alert).get_metadata());
    }
}
