package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.Pair;
import com.frostwire.jlibtorrent.Sha1Hash;
import com.frostwire.jlibtorrent.UdpEndpoint;
import com.frostwire.jlibtorrent.swig.dht_sample_infohashes_alert;
import com.frostwire.jlibtorrent.swig.sha1_hash_udp_endpoint_pair;
import com.frostwire.jlibtorrent.swig.sha1_hash_udp_endpoint_pair_vector;
import com.frostwire.jlibtorrent.swig.sha1_hash_vector;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DhtSampleInfohashesAlert extends AbstractAlert<dht_sample_infohashes_alert> {
    public DhtSampleInfohashesAlert(dht_sample_infohashes_alert dht_sample_infohashes_alertVar) {
        super(dht_sample_infohashes_alertVar);
    }

    public UdpEndpoint endpoint() {
        return new UdpEndpoint(((dht_sample_infohashes_alert) this.alert).get_endpoint());
    }

    public long interval() {
        return ((dht_sample_infohashes_alert) this.alert).get_interval();
    }

    public List<Pair<Sha1Hash, UdpEndpoint>> nodes() {
        sha1_hash_udp_endpoint_pair_vector nodes = ((dht_sample_infohashes_alert) this.alert).nodes();
        int size = nodes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            sha1_hash_udp_endpoint_pair sha1_hash_udp_endpoint_pairVar = nodes.get(i2);
            arrayList.add(new Pair(new Sha1Hash(sha1_hash_udp_endpoint_pairVar.getFirst()).m2730clone(), new UdpEndpoint(sha1_hash_udp_endpoint_pairVar.getSecond()).m2735clone()));
        }
        return arrayList;
    }

    public int numInfohashes() {
        return ((dht_sample_infohashes_alert) this.alert).getNum_infohashes();
    }

    public int numNodes() {
        return ((dht_sample_infohashes_alert) this.alert).num_nodes();
    }

    public int numSamples() {
        return ((dht_sample_infohashes_alert) this.alert).num_samples();
    }

    public List<Sha1Hash> samples() {
        sha1_hash_vector samples = ((dht_sample_infohashes_alert) this.alert).samples();
        int size = samples.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new Sha1Hash(samples.get(i2)).m2730clone());
        }
        return arrayList;
    }
}
