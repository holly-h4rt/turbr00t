package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.announce_entry;
import com.frostwire.jlibtorrent.swig.announce_entry_vector;
import com.frostwire.jlibtorrent.swig.bdecode_node;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.create_torrent;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.info_hash_t;
import com.frostwire.jlibtorrent.swig.libtorrent;
import com.frostwire.jlibtorrent.swig.libtorrent_jni;
import com.frostwire.jlibtorrent.swig.sha1_hash;
import com.frostwire.jlibtorrent.swig.sha1_hash_vector;
import com.frostwire.jlibtorrent.swig.sha256_hash;
import com.frostwire.jlibtorrent.swig.string_int_pair;
import com.frostwire.jlibtorrent.swig.string_int_pair_vector;
import com.frostwire.jlibtorrent.swig.string_string_pair_vector;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.frostwire.jlibtorrent.swig.torrent_info;
import com.frostwire.jlibtorrent.swig.web_seed_entry_vector;
import i.f30;
import i.jk;
import java.io.File;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TorrentInfo {
    private static Logger LOG = Logger.getLogger(TorrentInfo.class);
    private final torrent_info ti;

    public TorrentInfo(torrent_info torrent_infoVar) {
        this.ti = torrent_infoVar;
    }

    public TorrentInfo(File file) {
        this(bdecode0(file));
    }

    public TorrentInfo(MappedByteBuffer mappedByteBuffer) {
        try {
            long directBufferAddress = libtorrent_jni.directBufferAddress(mappedByteBuffer);
            long directBufferCapacity = libtorrent_jni.directBufferCapacity(mappedByteBuffer);
            error_code error_codeVar = new error_code();
            this.ti = new torrent_info(directBufferAddress, (int) directBufferCapacity, error_codeVar);
            if (error_codeVar.value() == 0) {
                return;
            }
            throw new IllegalArgumentException("Can't decode data: " + error_codeVar.message());
        } catch (Throwable th) {
            throw new IllegalArgumentException(f30.m5292("Can't decode data mapped buffer: ", th.getMessage()), th);
        }
    }

    public TorrentInfo(byte[] bArr) {
        this(bdecode0(bArr));
    }

    public static TorrentInfo bdecode(byte[] bArr) {
        return new TorrentInfo(bdecode0(bArr));
    }

    private static torrent_info bdecode0(File file) {
        try {
            return bdecode0(Files.bytes(file));
        } catch (IOException e) {
            throw new IllegalArgumentException("Can't decode data from file: ".concat(String.valueOf(file)), e);
        }
    }

    private static torrent_info bdecode0(byte[] bArr) {
        byte_vector bytes2byte_vector = Vectors.bytes2byte_vector(bArr);
        bdecode_node bdecode_nodeVar = new bdecode_node();
        error_code error_codeVar = new error_code();
        if (bdecode_node.bdecode(bytes2byte_vector, bdecode_nodeVar, error_codeVar) == 0) {
            error_codeVar.clear();
            torrent_info torrent_infoVar = new torrent_info(bdecode_nodeVar, error_codeVar);
            bytes2byte_vector.clear();
            if (error_codeVar.value() == 0) {
                return torrent_infoVar;
            }
        }
        jk.m6316(f30.m5292("Can't decode data: ", error_codeVar.message()));
        return null;
    }

    public static ArrayList<AnnounceEntry> trackers(announce_entry_vector announce_entry_vectorVar) {
        ArrayList<AnnounceEntry> arrayList = new ArrayList<>(announce_entry_vectorVar.size());
        Iterator<announce_entry> it = announce_entry_vectorVar.iterator();
        while (it.hasNext()) {
            arrayList.add(new AnnounceEntry(it.next()));
        }
        return arrayList;
    }

    public void addHttpSeed(String str) {
        this.ti.add_url_seed(str);
    }

    public void addHttpSeed(String str, String str2) {
        this.ti.add_url_seed(str, str2);
    }

    public void addHttpSeed(String str, String str2, List<Pair<String, String>> list) {
        string_string_pair_vector string_string_pair_vectorVar = new string_string_pair_vector();
        Iterator<Pair<String, String>> it = list.iterator();
        while (it.hasNext()) {
            string_string_pair_vectorVar.add(it.next().to_string_string_pair());
        }
        this.ti.add_url_seed(str, str2, string_string_pair_vectorVar);
    }

    public void addNode(String str, int i2) {
        this.ti.add_node(new string_int_pair(str, i2));
    }

    public void addTracker(String str) {
        this.ti.add_tracker(str);
    }

    public void addTracker(String str, int i2) {
        this.ti.add_tracker(str, i2);
    }

    public void addUrlSeed(String str) {
        this.ti.add_url_seed(str);
    }

    public void addUrlSeed(String str, String str2) {
        this.ti.add_url_seed(str, str2);
    }

    public void addUrlSeed(String str, String str2, List<Pair<String, String>> list) {
        string_string_pair_vector string_string_pair_vectorVar = new string_string_pair_vector();
        Iterator<Pair<String, String>> it = list.iterator();
        while (it.hasNext()) {
            string_string_pair_vectorVar.add(it.next().to_string_string_pair());
        }
        this.ti.add_url_seed(str, str2, string_string_pair_vectorVar);
    }

    public byte[] bencode() {
        return toEntry().bencode();
    }

    public void clearTrackers() {
        this.ti.trackers().clear();
    }

    public ArrayList<String> collections() {
        string_vector collections = this.ti.collections();
        int size = collections.size();
        ArrayList<String> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(collections.get(i2));
        }
        return arrayList;
    }

    public String comment() {
        return this.ti.comment();
    }

    public long creationDate() {
        return this.ti.creation_date();
    }

    public String creator() {
        return this.ti.creator();
    }

    public FileStorage files() {
        return new FileStorage(this.ti.files(), this.ti);
    }

    public Sha1Hash hashForPiece(int i2) {
        return new Sha1Hash(this.ti.hash_for_piece(i2));
    }

    public bdecode_node info(String str) {
        return this.ti.info(str);
    }

    public info_hash_t infoHashType() {
        return this.ti.info_hashes();
    }

    public Sha1Hash infoHashV1() {
        String str;
        if (this.ti.info_hashes().has_v1()) {
            sha1_hash v1 = this.ti.info_hashes().getV1();
            if (!v1.is_all_zeros()) {
                return new Sha1Hash(v1);
            }
            str = "TorrentInfo.infoHashV1(): Torrent v1 info-hash is all zeros";
        } else {
            str = "TorrentInfo.infoHashV1(): Torrent does not have v1 info-hash";
        }
        LOG.error(str);
        return null;
    }

    public Sha256Hash infoHashV2() {
        String str;
        if (this.ti.info_hashes().has_v2()) {
            sha256_hash v2 = this.ti.info_hashes().getV2();
            if (!v2.is_all_zeros()) {
                return new Sha256Hash(v2);
            }
            str = "TorrentInfo.infoHashV2(): Torrent v2 info-hash is all zeros";
        } else {
            str = "TorrentInfo.infoHashV2(): Torrent does not have v2 info-hash";
        }
        LOG.error(str);
        return null;
    }

    public boolean isI2p() {
        return this.ti.is_i2p();
    }

    public boolean isLoaded() {
        return this.ti.is_loaded();
    }

    public boolean isPrivate() {
        return this.ti.priv();
    }

    public boolean isValid() {
        return this.ti.is_valid();
    }

    public String makeMagnetUri() {
        if (this.ti.is_valid()) {
            return libtorrent.make_magnet_uri(this.ti);
        }
        return null;
    }

    public ArrayList<FileSlice> mapBlock(int i2, long j, int i3) {
        return FileStorage.mapBlock(this.ti.map_block(i2, j, i3));
    }

    public PeerRequest mapFile(int i2, long j, int i3) {
        return new PeerRequest(this.ti.map_file(i2, j, i3));
    }

    public String name() {
        return this.ti.name();
    }

    public ArrayList<Pair<String, Integer>> nodes() {
        string_int_pair_vector nodes = this.ti.nodes();
        int size = nodes.size();
        ArrayList<Pair<String, Integer>> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            string_int_pair string_int_pairVar = nodes.get(i2);
            arrayList.add(new Pair<>(string_int_pairVar.getFirst(), Integer.valueOf(string_int_pairVar.getSecond())));
        }
        return arrayList;
    }

    public int numFiles() {
        return this.ti.num_files();
    }

    public int numPieces() {
        return this.ti.num_pieces();
    }

    public FileStorage origFiles() {
        return new FileStorage(this.ti.orig_files(), this.ti);
    }

    public int pieceLength() {
        return this.ti.piece_length();
    }

    public int pieceSize(int i2) {
        return this.ti.piece_size(i2);
    }

    public int pieceSizeForReq(int i2) {
        return this.ti.piece_size_for_req(i2);
    }

    public void remapFiles(FileStorage fileStorage) {
        this.ti.remap_files(fileStorage.swig());
    }

    public void renameFile(int i2, String str) {
        this.ti.rename_file(i2, str);
    }

    public void setWebSeeds(List<WebSeedEntry> list) {
        web_seed_entry_vector web_seed_entry_vectorVar = new web_seed_entry_vector();
        Iterator<WebSeedEntry> it = list.iterator();
        while (it.hasNext()) {
            web_seed_entry_vectorVar.add(it.next().swig());
        }
        this.ti.set_web_seeds(web_seed_entry_vectorVar);
    }

    public ArrayList<Sha1Hash> similarTorrents() {
        sha1_hash_vector similar_torrents = this.ti.similar_torrents();
        ArrayList<Sha1Hash> arrayList = new ArrayList<>(similar_torrents.size());
        for (int i2 = 0; i2 < similar_torrents.size(); i2++) {
            arrayList.add(new Sha1Hash(similar_torrents.get(i2)));
        }
        return arrayList;
    }

    public byte[] sslCert() {
        return Vectors.byte_vector2bytes(Vectors.ascii2byte_vector(this.ti.get_ssl_cert()));
    }

    public torrent_info swig() {
        return this.ti;
    }

    public Entry toEntry() {
        return new Entry(new create_torrent(this.ti).generate());
    }

    public long totalSize() {
        return this.ti.total_size();
    }

    public ArrayList<AnnounceEntry> trackers() {
        return trackers(this.ti.trackers());
    }

    public ArrayList<WebSeedEntry> webSeeds() {
        web_seed_entry_vector web_seeds = this.ti.web_seeds();
        int size = web_seeds.size();
        ArrayList<WebSeedEntry> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new WebSeedEntry(web_seeds.get(i2)));
        }
        return arrayList;
    }
}
