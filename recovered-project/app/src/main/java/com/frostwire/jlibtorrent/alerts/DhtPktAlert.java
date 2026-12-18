package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.UdpEndpoint;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.dht_pkt_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DhtPktAlert extends AbstractAlert<dht_pkt_alert> {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Direction {
        INCOMING(dht_pkt_alert.direction_t.incoming.swigValue()),
        OUTGOING(dht_pkt_alert.direction_t.outgoing.swigValue()),
        UNKNOWN(-1);

        private final int swigValue;

        Direction(int i2) {
            this.swigValue = i2;
        }

        public static Direction fromSwig(int i2) {
            for (Direction direction : (Direction[]) Direction.class.getEnumConstants()) {
                if (direction.swig() == i2) {
                    return direction;
                }
            }
            return UNKNOWN;
        }

        public int swig() {
            return this.swigValue;
        }
    }

    public DhtPktAlert(dht_pkt_alert dht_pkt_alertVar) {
        super(dht_pkt_alertVar);
    }

    public Direction direction() {
        return Direction.fromSwig(((dht_pkt_alert) this.alert).getDirection().swigValue());
    }

    public UdpEndpoint node() {
        return new UdpEndpoint(((dht_pkt_alert) this.alert).get_node());
    }

    public byte[] pktBuf() {
        return Vectors.byte_vector2bytes(((dht_pkt_alert) this.alert).get_pkt_buf());
    }
}
