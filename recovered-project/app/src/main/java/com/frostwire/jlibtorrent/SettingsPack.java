package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.settings_pack;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class SettingsPack {
    private final settings_pack sp;

    public SettingsPack() {
        this(new settings_pack());
    }

    public SettingsPack(settings_pack settings_packVar) {
        this.sp = settings_packVar;
    }

    public int activeChecking() {
        return this.sp.get_int(settings_pack.int_types.active_checking.swigValue());
    }

    public SettingsPack activeChecking(int i2) {
        this.sp.set_int(settings_pack.int_types.active_checking.swigValue(), i2);
        return this;
    }

    public int activeDhtLimit() {
        return this.sp.get_int(settings_pack.int_types.active_dht_limit.swigValue());
    }

    public SettingsPack activeDhtLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.active_dht_limit.swigValue(), i2);
        return this;
    }

    public int activeDownloads() {
        return this.sp.get_int(settings_pack.int_types.active_downloads.swigValue());
    }

    public SettingsPack activeDownloads(int i2) {
        this.sp.set_int(settings_pack.int_types.active_downloads.swigValue(), i2);
        return this;
    }

    public int activeLimit() {
        return this.sp.get_int(settings_pack.int_types.active_limit.swigValue());
    }

    public SettingsPack activeLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.active_limit.swigValue(), i2);
        return this;
    }

    public int activeLsdLimit() {
        return this.sp.get_int(settings_pack.int_types.active_lsd_limit.swigValue());
    }

    public SettingsPack activeLsdLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.active_lsd_limit.swigValue(), i2);
        return this;
    }

    public int activeSeeds() {
        return this.sp.get_int(settings_pack.int_types.active_seeds.swigValue());
    }

    public SettingsPack activeSeeds(int i2) {
        this.sp.set_int(settings_pack.int_types.active_seeds.swigValue(), i2);
        return this;
    }

    public int activeTrackerLimit() {
        return this.sp.get_int(settings_pack.int_types.active_tracker_limit.swigValue());
    }

    public SettingsPack activeTrackerLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.active_tracker_limit.swigValue(), i2);
        return this;
    }

    public int alertQueueSize() {
        return this.sp.get_int(settings_pack.int_types.alert_queue_size.swigValue());
    }

    public SettingsPack alertQueueSize(int i2) {
        this.sp.set_int(settings_pack.int_types.alert_queue_size.swigValue(), i2);
        return this;
    }

    public SettingsPack allowMultipleConnectionsPerPid(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.allow_multiple_connections_per_pid.swigValue(), z);
        return this;
    }

    public boolean allowMultipleConnectionsPerPid() {
        return this.sp.get_bool(settings_pack.bool_types.allow_multiple_connections_per_pid.swigValue());
    }

    public SettingsPack anonymousMode(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.anonymous_mode.swigValue(), z);
        return this;
    }

    public boolean anonymousMode() {
        return this.sp.get_bool(settings_pack.bool_types.anonymous_mode.swigValue());
    }

    public void clear() {
        this.sp.clear();
    }

    public void clear(int i2) {
        this.sp.clear(i2);
    }

    public int connectionsLimit() {
        return this.sp.get_int(settings_pack.int_types.connections_limit.swigValue());
    }

    public SettingsPack connectionsLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.connections_limit.swigValue(), i2);
        return this;
    }

    public int dhtUploadRate() {
        return this.sp.get_int(settings_pack.int_types.dht_upload_rate_limit.swigValue());
    }

    public SettingsPack dhtUploadRate(int i2) {
        this.sp.set_int(settings_pack.int_types.dht_upload_rate_limit.swigValue(), i2);
        return this;
    }

    public SettingsPack diskDisableCopyOnWrite(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.disk_disable_copy_on_write.swigValue(), z);
        return this;
    }

    public boolean diskDisableCopyOnWrite() {
        return this.sp.get_bool(settings_pack.bool_types.disk_disable_copy_on_write.swigValue());
    }

    public int downloadRateLimit() {
        return this.sp.get_int(settings_pack.int_types.download_rate_limit.swigValue());
    }

    public SettingsPack downloadRateLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.download_rate_limit.swigValue(), i2);
        return this;
    }

    public boolean getBoolean(int i2) {
        return this.sp.get_bool(i2);
    }

    public byte[] getBytes(int i2) {
        return Vectors.byte_vector2bytes(this.sp.get_bytes(i2));
    }

    public String getDhtBootstrapNodes() {
        return this.sp.get_str(settings_pack.string_types.dht_bootstrap_nodes.swigValue());
    }

    public int getInteger(int i2) {
        return this.sp.get_int(i2);
    }

    public int getMaxMetadataSize() {
        return this.sp.get_int(settings_pack.int_types.max_metadata_size.swigValue());
    }

    public byte[] getPeerFingerprint() {
        return getBytes(settings_pack.string_types.peer_fingerprint.swigValue());
    }

    public String getString(int i2) {
        return this.sp.get_str(i2);
    }

    public String getWebtorrentStunServer() {
        new RuntimeException("Uncomment code below when settings_pack.hpp from libtorrent master is merged to RC_2_0");
        return "sp.get_str(string_types.webtorrent_stun_server.swigValue());";
    }

    public boolean hasValue(int i2) {
        return this.sp.has_val(i2);
    }

    public int inactivityTimeout() {
        return this.sp.get_int(settings_pack.int_types.inactivity_timeout.swigValue());
    }

    public SettingsPack inactivityTimeout(int i2) {
        this.sp.set_int(settings_pack.int_types.inactivity_timeout.swigValue(), i2);
        return this;
    }

    public boolean isEnableDht() {
        return this.sp.get_bool(settings_pack.bool_types.enable_dht.swigValue());
    }

    public boolean isEnableLsd() {
        return this.sp.get_bool(settings_pack.bool_types.enable_lsd.swigValue());
    }

    public SettingsPack listenInterfaces(String str) {
        this.sp.set_str(settings_pack.string_types.listen_interfaces.swigValue(), str);
        return this;
    }

    public String listenInterfaces() {
        return this.sp.get_str(settings_pack.string_types.listen_interfaces.swigValue());
    }

    public int maxPeerlistSize() {
        return this.sp.get_int(settings_pack.int_types.max_peerlist_size.swigValue());
    }

    public SettingsPack maxPeerlistSize(int i2) {
        this.sp.set_int(settings_pack.int_types.max_peerlist_size.swigValue(), i2);
        return this;
    }

    public int maxQueuedDiskBytes() {
        return this.sp.get_int(settings_pack.int_types.max_queued_disk_bytes.swigValue());
    }

    public SettingsPack maxQueuedDiskBytes(int i2) {
        this.sp.set_int(settings_pack.int_types.max_queued_disk_bytes.swigValue(), i2);
        return this;
    }

    public SettingsPack natpmpGateway(String str) {
        this.sp.set_str(settings_pack.string_types.natpmp_gateway.swigValue(), str);
        return this;
    }

    public String natpmpGateway() {
        return this.sp.get_str(settings_pack.string_types.natpmp_gateway.swigValue());
    }

    public int natpmpLeaseDuration() {
        return this.sp.get_int(settings_pack.int_types.natpmp_lease_duration.swigValue());
    }

    public SettingsPack natpmpLeaseDuration(int i2) {
        this.sp.set_int(settings_pack.int_types.natpmp_lease_duration.swigValue(), i2);
        return this;
    }

    public SettingsPack seedingOutgoingConnections(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.seeding_outgoing_connections.swigValue(), z);
        return this;
    }

    public boolean seedingOutgoingConnections() {
        return this.sp.get_bool(settings_pack.bool_types.seeding_outgoing_connections.swigValue());
    }

    public int sendBufferWatermark() {
        return this.sp.get_int(settings_pack.int_types.send_buffer_watermark.swigValue());
    }

    public SettingsPack sendBufferWatermark(int i2) {
        this.sp.set_int(settings_pack.int_types.send_buffer_watermark.swigValue(), i2);
        return this;
    }

    public SettingsPack setBoolean(int i2, boolean z) {
        this.sp.set_bool(i2, z);
        return this;
    }

    public void setBytes(int i2, byte[] bArr) {
        this.sp.set_bytes(i2, Vectors.bytes2byte_vector(bArr));
    }

    public void setDhtBootstrapNodes(String str) {
        this.sp.set_str(settings_pack.string_types.dht_bootstrap_nodes.swigValue(), str);
    }

    public void setEnableDht(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.enable_dht.swigValue(), z);
    }

    public void setEnableLsd(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.enable_lsd.swigValue(), z);
    }

    public SettingsPack setInteger(int i2, int i3) {
        this.sp.set_int(i2, i3);
        return this;
    }

    public void setMaxMetadataSize(int i2) {
        this.sp.set_int(settings_pack.int_types.max_metadata_size.swigValue(), i2);
    }

    public void setPeerFingerprint(byte[] bArr) {
        setBytes(settings_pack.string_types.peer_fingerprint.swigValue(), bArr);
    }

    public SettingsPack setString(int i2, String str) {
        this.sp.set_str(i2, str);
        return this;
    }

    public void setWebtorrentStunServer(String str) {
        new RuntimeException("Uncomment code below when settings_pack.hpp from libtorrent master is merged to RC_2_0");
    }

    public int stopTrackerTimeout() {
        return this.sp.get_int(settings_pack.int_types.stop_tracker_timeout.swigValue());
    }

    public SettingsPack stopTrackerTimeout(int i2) {
        this.sp.set_int(settings_pack.int_types.stop_tracker_timeout.swigValue(), i2);
        return this;
    }

    public settings_pack swig() {
        return this.sp;
    }

    public int tickInterval() {
        return this.sp.get_int(settings_pack.int_types.tick_interval.swigValue());
    }

    public SettingsPack tickInterval(int i2) {
        this.sp.set_int(settings_pack.int_types.tick_interval.swigValue(), i2);
        return this;
    }

    public int uploadRateLimit() {
        return this.sp.get_int(settings_pack.int_types.upload_rate_limit.swigValue());
    }

    public SettingsPack uploadRateLimit(int i2) {
        this.sp.set_int(settings_pack.int_types.upload_rate_limit.swigValue(), i2);
        return this;
    }

    public SettingsPack validateHttpsTrackers(boolean z) {
        this.sp.set_bool(settings_pack.bool_types.validate_https_trackers.swigValue(), z);
        return this;
    }

    public boolean validateHttpsTrackers() {
        return this.sp.get_bool(settings_pack.bool_types.validate_https_trackers.swigValue());
    }
}
