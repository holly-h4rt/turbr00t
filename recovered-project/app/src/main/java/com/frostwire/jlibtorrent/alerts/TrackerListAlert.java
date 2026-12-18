package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.swig.announce_entry;
import com.frostwire.jlibtorrent.swig.announce_entry_vector;
import com.frostwire.jlibtorrent.swig.tracker_list_alert;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TrackerListAlert extends TorrentAlert<tracker_list_alert> {
    public TrackerListAlert(tracker_list_alert tracker_list_alertVar) {
        super(tracker_list_alertVar);
    }

    public ArrayList<AnnounceEntry> getTrackers() {
        announce_entry_vector trackers = ((tracker_list_alert) this.alert).getTrackers();
        ArrayList<AnnounceEntry> arrayList = new ArrayList<>(trackers.size());
        Iterator<announce_entry> it = trackers.iterator();
        while (it.hasNext()) {
            arrayList.add(new AnnounceEntry(it.next()));
        }
        return arrayList;
    }
}
