package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.DhtLookup;
import com.frostwire.jlibtorrent.DhtRoutingBucket;
import com.frostwire.jlibtorrent.swig.dht_lookup_vector;
import com.frostwire.jlibtorrent.swig.dht_routing_bucket_vector;
import com.frostwire.jlibtorrent.swig.dht_stats_alert;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DhtStatsAlert extends AbstractAlert<dht_stats_alert> {
    public DhtStatsAlert(dht_stats_alert dht_stats_alertVar) {
        super(dht_stats_alertVar);
    }

    public ArrayList<DhtLookup> activeRequests() {
        dht_lookup_vector active_requests = ((dht_stats_alert) this.alert).getActive_requests();
        int size = active_requests.size();
        ArrayList<DhtLookup> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new DhtLookup(active_requests.get(i2)));
        }
        return arrayList;
    }

    public ArrayList<DhtRoutingBucket> routingTable() {
        dht_routing_bucket_vector routing_table = ((dht_stats_alert) this.alert).getRouting_table();
        int size = routing_table.size();
        ArrayList<DhtRoutingBucket> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new DhtRoutingBucket(routing_table.get(i2)));
        }
        return arrayList;
    }
}
