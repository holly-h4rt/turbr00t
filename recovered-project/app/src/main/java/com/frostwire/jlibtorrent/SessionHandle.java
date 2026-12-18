package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.int_vector;
import com.frostwire.jlibtorrent.swig.portmap_protocol;
import com.frostwire.jlibtorrent.swig.remove_flags_t;
import com.frostwire.jlibtorrent.swig.reopen_network_flags_t;
import com.frostwire.jlibtorrent.swig.save_state_flags_t;
import com.frostwire.jlibtorrent.swig.session_flags_t;
import com.frostwire.jlibtorrent.swig.session_handle;
import com.frostwire.jlibtorrent.swig.status_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.frostwire.jlibtorrent.swig.torrent_handle_vector;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SessionHandle {
    public static final int DHT_ANNOUNCE_IMPLIED_PORT = 2;
    public static final int DHT_ANNOUNCE_SEED = 1;
    public static final int DHT_ANNOUNCE_SSL_TORRENT = 4;
    protected final session_handle s;
    private static final Logger LOG = Logger.getLogger(SessionHandle.class);
    public static final remove_flags_t DELETE_FILES = session_handle.delete_files;
    public static final remove_flags_t DELETE_PARTFILE = session_handle.delete_partfile;
    public static final save_state_flags_t SAVE_EXTENSION_STATE = session_handle.save_extension_state;
    public static final save_state_flags_t SAVE_IP_FILTER = session_handle.save_ip_filter;
    public static final save_state_flags_t SAVE_DHT_STATE = session_handle.save_dht_state;
    public static final save_state_flags_t SAVE_SETTINGS = session_handle.save_settings;
    public static final reopen_network_flags_t REOPEN_MAP_PORTS = session_handle.reopen_map_ports;
    public static final session_flags_t PAUSED = session_handle.paused;
    public static final portmap_protocol TCP = session_handle.tcp;
    public static final portmap_protocol UDP = session_handle.udp;

    public SessionHandle(session_handle session_handleVar) {
        this.s = session_handleVar;
    }

    public void addDhtNode(Pair<String, Integer> pair) {
        this.s.add_dht_node(pair.to_string_int_pair());
    }

    public int[] addPortMapping(PortmapProtocol portmapProtocol, int i2, int i3) {
        int_vector add_port_mapping_ex = this.s.add_port_mapping_ex(portmap_protocol.swigToEnum(portmapProtocol.swig()), i2, i3);
        int size = add_port_mapping_ex.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr[i4] = add_port_mapping_ex.get(i4).intValue();
        }
        return iArr;
    }

    public TorrentHandle addTorrent(AddTorrentParams addTorrentParams, ErrorCode errorCode) {
        error_code error_codeVar = new error_code();
        TorrentHandle torrentHandle = new TorrentHandle(this.s.add_torrent(addTorrentParams.swig(), error_codeVar));
        errorCode.assign(error_codeVar);
        return torrentHandle;
    }

    public void applySettings(SettingsPack settingsPack) {
        this.s.apply_settings(settingsPack.swig());
    }

    public void asyncAddTorrent(AddTorrentParams addTorrentParams) {
        this.s.async_add_torrent(addTorrentParams.swig());
    }

    public void deletePortMapping(int i2) {
        this.s.delete_port_mapping_ex(i2);
    }

    public void dhtAnnounce(Sha1Hash sha1Hash) {
        this.s.dht_announce_ex(sha1Hash.swig());
    }

    public void dhtAnnounce(Sha1Hash sha1Hash, int i2, byte b) {
        this.s.dht_announce_ex(sha1Hash.swig(), i2, b);
    }

    public void dhtDirectRequest(UdpEndpoint udpEndpoint, Entry entry) {
        this.s.dht_direct_request(udpEndpoint.swig(), entry.swig());
    }

    public void dhtDirectRequest(UdpEndpoint udpEndpoint, Entry entry, long j) {
        this.s.dht_direct_request(udpEndpoint.swig(), entry.swig(), j);
    }

    public void dhtGetItem(Sha1Hash sha1Hash) {
        this.s.dht_get_item(sha1Hash.swig());
    }

    public void dhtGetItem(byte[] bArr, byte[] bArr2) {
        this.s.dht_get_item(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2));
    }

    public void dhtGetPeers(Sha1Hash sha1Hash) {
        this.s.dht_get_peers(sha1Hash.swig());
    }

    public Sha1Hash dhtPutItem(Entry entry) {
        return new Sha1Hash(this.s.dht_put_item(entry.swig()));
    }

    public void dhtPutItem(byte[] bArr, byte[] bArr2, Entry entry, byte[] bArr3) {
        this.s.dht_put_item(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2), entry.swig(), Vectors.bytes2byte_vector(bArr3));
    }

    public TorrentHandle findTorrent(Sha1Hash sha1Hash) {
        torrent_handle find_torrent = this.s.find_torrent(sha1Hash.swig());
        if (find_torrent == null || !find_torrent.is_valid()) {
            return null;
        }
        return new TorrentHandle(find_torrent);
    }

    public int getListenPort() {
        return this.s.listen_port();
    }

    public int getSslListenPort() {
        return this.s.ssl_listen_port();
    }

    public boolean isDhtRunning() {
        return this.s.is_dht_running();
    }

    public boolean isListening() {
        return this.s.is_listening();
    }

    public boolean isPaused() {
        return this.s.is_paused();
    }

    public boolean isValid() {
        return this.s.is_valid();
    }

    public void pause() {
        this.s.pause();
    }

    public void postDhtStats() {
        this.s.post_dht_stats();
    }

    public void postSessionStats() {
        this.s.post_session_stats();
    }

    public void postTorrentUpdates() {
        this.s.post_torrent_updates();
    }

    public void postTorrentUpdates(status_flags_t status_flags_tVar) {
        this.s.post_torrent_updates(status_flags_tVar);
    }

    public void removeTorrent(TorrentHandle torrentHandle) {
        if (torrentHandle.isValid()) {
            this.s.remove_torrent(torrentHandle.swig());
        }
    }

    public void removeTorrent(TorrentHandle torrentHandle, remove_flags_t remove_flags_tVar) {
        if (torrentHandle.isValid()) {
            this.s.remove_torrent(torrentHandle.swig(), remove_flags_tVar);
        }
    }

    public void reopenNetworkSockets() {
        this.s.reopen_network_sockets();
    }

    public void reopenNetworkSockets(reopen_network_flags_t reopen_network_flags_tVar) {
        this.s.reopen_network_sockets(reopen_network_flags_tVar);
    }

    public void resume() {
        this.s.resume();
    }

    public SessionParams sessionState() {
        return new SessionParams(this.s.session_state());
    }

    public SessionParams sessionState(save_state_flags_t save_state_flags_tVar) {
        return new SessionParams(this.s.session_state(save_state_flags_tVar));
    }

    public SettingsPack settings() {
        return new SettingsPack(this.s.get_settings());
    }

    public session_handle swig() {
        return this.s;
    }

    public List<TorrentHandle> torrents() {
        torrent_handle_vector torrent_handle_vectorVar = this.s.get_torrents();
        int size = torrent_handle_vectorVar.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new TorrentHandle(torrent_handle_vectorVar.get(i2)));
        }
        return arrayList;
    }
}
