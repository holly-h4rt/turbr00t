package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.add_piece_flags_t;
import com.frostwire.jlibtorrent.swig.announce_entry_vector;
import com.frostwire.jlibtorrent.swig.deadline_flags_t;
import com.frostwire.jlibtorrent.swig.file_progress_flags_t;
import com.frostwire.jlibtorrent.swig.int64_vector;
import com.frostwire.jlibtorrent.swig.int_vector;
import com.frostwire.jlibtorrent.swig.libtorrent;
import com.frostwire.jlibtorrent.swig.partial_piece_info_vector;
import com.frostwire.jlibtorrent.swig.peer_info_vector;
import com.frostwire.jlibtorrent.swig.reannounce_flags_t;
import com.frostwire.jlibtorrent.swig.resume_data_flags_t;
import com.frostwire.jlibtorrent.swig.status_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.frostwire.jlibtorrent.swig.torrent_info;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TorrentHandle {
    private static final long REQUEST_STATUS_RESOLUTION_MILLIS = 500;
    private TorrentStatus lastStatus;
    private long lastStatusRequestTime;
    private final torrent_handle th;
    private static final status_flags_t STATUS_FLAGS_ZERO = new status_flags_t();
    public static final add_piece_flags_t OVERWRITE_EXISTING = torrent_handle.overwrite_existing;
    public static final status_flags_t QUERY_DISTRIBUTED_COPIES = torrent_handle.query_distributed_copies;
    public static final status_flags_t QUERY_ACCURATE_DOWNLOAD_COUNTERS = torrent_handle.query_accurate_download_counters;
    public static final status_flags_t QUERY_LAST_SEEN_COMPLETE = torrent_handle.query_last_seen_complete;
    public static final status_flags_t QUERY_PIECES = torrent_handle.query_pieces;
    public static final status_flags_t QUERY_VERIFIED_PIECES = torrent_handle.query_verified_pieces;
    public static final status_flags_t QUERY_TORRENT_FILE = torrent_handle.query_torrent_file;
    public static final status_flags_t QUERY_NAME = torrent_handle.query_name;
    public static final status_flags_t QUERY_SAVE_PATH = torrent_handle.query_save_path;
    public static final resume_data_flags_t FLUSH_DISK_CACHE = torrent_handle.flush_disk_cache;
    public static final resume_data_flags_t SAVE_INFO_DICT = torrent_handle.save_info_dict;
    public static final resume_data_flags_t ONLY_IF_MODIFIED = torrent_handle.only_if_modified;
    public static final reannounce_flags_t IGNORE_MIN_INTERVAL = torrent_handle.ignore_min_interval;
    public static final reannounce_flags_t HIGH_PRIORITY = torrent_handle.high_priority;
    public static final deadline_flags_t ALERT_WHEN_AVAILABLE = torrent_handle.alert_when_available;
    public static final file_progress_flags_t PIECE_GRANULARITY = torrent_handle.piece_granularity;

    public TorrentHandle(torrent_handle torrent_handleVar) {
        this.th = torrent_handleVar;
    }

    public void addHttpSeed(String str) {
        this.th.add_url_seed(str);
    }

    public void addPiece(int i2, byte[] bArr) {
        this.th.add_piece_bytes(i2, Vectors.bytes2byte_vector(bArr));
    }

    public void addPiece(int i2, byte[] bArr, add_piece_flags_t add_piece_flags_tVar) {
        this.th.add_piece_bytes(i2, Vectors.bytes2byte_vector(bArr), add_piece_flags_tVar);
    }

    public void addTracker(AnnounceEntry announceEntry) {
        this.th.add_tracker(announceEntry.swig());
    }

    public void addUrlSeed(String str) {
        this.th.add_url_seed(str);
    }

    public void clearPieceDeadlines() {
        this.th.clear_piece_deadlines();
    }

    public Priority[] filePriorities() {
        int_vector int_vectorVar = this.th.get_file_priorities2();
        int size = int_vectorVar.size();
        Priority[] priorityArr = new Priority[size];
        for (int i2 = 0; i2 < size; i2++) {
            priorityArr[i2] = Priority.fromSwig(int_vectorVar.get(i2).intValue());
        }
        return priorityArr;
    }

    public Priority filePriority(int i2) {
        return Priority.fromSwig(this.th.file_priority2(i2));
    }

    public void filePriority(int i2, Priority priority) {
        this.th.file_priority2(i2, priority.swig());
    }

    public long[] fileProgress() {
        int64_vector int64_vectorVar = new int64_vector();
        this.th.file_progress(int64_vectorVar);
        return Vectors.int64_vector2longs(int64_vectorVar);
    }

    public long[] fileProgress(file_progress_flags_t file_progress_flags_tVar) {
        int64_vector int64_vectorVar = new int64_vector();
        this.th.file_progress(int64_vectorVar, file_progress_flags_tVar);
        return Vectors.int64_vector2longs(int64_vectorVar);
    }

    public torrent_flags_t flags() {
        return this.th.flags();
    }

    public void flushCache() {
        this.th.flush_cache();
    }

    public void forceDHTAnnounce() {
        this.th.force_dht_announce();
    }

    public void forceReannounce() {
        this.th.force_reannounce();
    }

    public void forceReannounce(int i2) {
        this.th.force_reannounce(i2);
    }

    public void forceReannounce(int i2, int i3) {
        this.th.force_reannounce(i2, i3);
    }

    public void forceReannounce(int i2, int i3, reannounce_flags_t reannounce_flags_tVar) {
        this.th.force_reannounce(i2, i3, reannounce_flags_tVar);
    }

    public void forceRecheck() {
        this.th.force_recheck();
    }

    public int getDownloadLimit() {
        return this.th.download_limit();
    }

    public ArrayList<PartialPieceInfo> getDownloadQueue() {
        partial_piece_info_vector partial_piece_info_vectorVar = new partial_piece_info_vector();
        this.th.get_download_queue(partial_piece_info_vectorVar);
        int size = partial_piece_info_vectorVar.size();
        ArrayList<PartialPieceInfo> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new PartialPieceInfo(partial_piece_info_vectorVar.get(i2)));
        }
        return arrayList;
    }

    public int getUploadLimit() {
        return this.th.upload_limit();
    }

    public boolean havePiece(int i2) {
        return this.th.have_piece(i2);
    }

    public List<String> httpSeeds() {
        return Vectors.string_vector2list(this.th.get_http_seeds());
    }

    public boolean inSession() {
        return this.th.in_session();
    }

    public Sha1Hash infoHash() {
        return new Sha1Hash(this.th.info_hash());
    }

    public boolean isValid() {
        return this.th.is_valid();
    }

    public String makeMagnetUri() {
        if (this.th.is_valid()) {
            return libtorrent.make_magnet_uri(this.th);
        }
        return null;
    }

    public void moveStorage(String str) {
        this.th.move_storage(str);
    }

    public void moveStorage(String str, MoveFlags moveFlags) {
        this.th.move_storage(str, moveFlags.swig());
    }

    public String name() {
        return this.th.status(torrent_handle.query_name).getName();
    }

    public boolean needSaveResumeData() {
        return this.th.need_save_resume_data();
    }

    public void pause() {
        this.th.pause();
    }

    public List<PeerInfo> peerInfo() {
        if (!this.th.is_valid()) {
            return new ArrayList();
        }
        peer_info_vector peer_info_vectorVar = new peer_info_vector();
        this.th.get_peer_info(peer_info_vectorVar);
        int size = peer_info_vectorVar.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new PeerInfo(peer_info_vectorVar.get(i2)));
        }
        return arrayList;
    }

    public int[] pieceAvailability() {
        int_vector int_vectorVar = new int_vector();
        this.th.piece_availability(int_vectorVar);
        return Vectors.int_vector2ints(int_vectorVar);
    }

    public Priority[] piecePriorities() {
        int_vector int_vectorVar = this.th.get_piece_priorities2();
        int size = int_vectorVar.size();
        Priority[] priorityArr = new Priority[size];
        for (int i2 = 0; i2 < size; i2++) {
            priorityArr[i2] = Priority.fromSwig(int_vectorVar.get(i2).intValue());
        }
        return priorityArr;
    }

    public Priority piecePriority(int i2) {
        return Priority.fromSwig(this.th.piece_priority2(i2));
    }

    public void piecePriority(int i2, Priority priority) {
        this.th.piece_priority2(i2, priority.swig());
    }

    public void prioritizeFiles(Priority[] priorityArr) {
        this.th.prioritize_files2(Priority.array2vector(priorityArr));
    }

    public void prioritizePieces(Priority[] priorityArr) {
        this.th.prioritize_pieces2(Priority.array2vector(priorityArr));
    }

    public int queuePosition() {
        return this.th.queue_position2();
    }

    public void queuePositionBottom() {
        this.th.queue_position_bottom();
    }

    public void queuePositionDown() {
        this.th.queue_position_down();
    }

    public void queuePositionSet(int i2) {
        this.th.queue_position_set2(i2);
    }

    public void queuePositionTop() {
        this.th.queue_position_top();
    }

    public void queuePositionUp() {
        this.th.queue_position_up();
    }

    public void readPiece(int i2) {
        this.th.read_piece(i2);
    }

    public void removeHttpSeed(String str) {
        this.th.remove_http_seed(str);
    }

    public void removeUrlSeed(String str) {
        this.th.remove_url_seed(str);
    }

    public void renameFile(int i2, String str) {
        this.th.rename_file(i2, str);
    }

    public void replaceTrackers(List<AnnounceEntry> list) {
        announce_entry_vector announce_entry_vectorVar = new announce_entry_vector();
        Iterator<AnnounceEntry> it = list.iterator();
        while (it.hasNext()) {
            announce_entry_vectorVar.add(it.next().swig());
        }
        this.th.replace_trackers(announce_entry_vectorVar);
    }

    public void resetPieceDeadline(int i2) {
        this.th.reset_piece_deadline(i2);
    }

    public void resume() {
        this.th.resume();
    }

    public String savePath() {
        return this.th.status(torrent_handle.query_save_path).getSave_path();
    }

    public void saveResumeData() {
        this.th.save_resume_data();
    }

    public void saveResumeData(resume_data_flags_t resume_data_flags_tVar) {
        this.th.save_resume_data(resume_data_flags_tVar);
    }

    public void scrapeTracker() {
        this.th.scrape_tracker();
    }

    public void setDownloadLimit(int i2) {
        this.th.set_download_limit(i2);
    }

    public void setFlags(torrent_flags_t torrent_flags_tVar) {
        this.th.set_flags(torrent_flags_tVar);
    }

    public void setFlags(torrent_flags_t torrent_flags_tVar, torrent_flags_t torrent_flags_tVar2) {
        this.th.set_flags(torrent_flags_tVar, torrent_flags_tVar2);
    }

    public void setPieceDeadline(int i2, int i3) {
        this.th.set_piece_deadline(i2, i3);
    }

    public void setPieceDeadline(int i2, int i3, deadline_flags_t deadline_flags_tVar) {
        this.th.set_piece_deadline(i2, i3, deadline_flags_tVar);
    }

    public void setSslCertificate(String str, String str2, String str3) {
        this.th.set_ssl_certificate(str, str2, str3);
    }

    public void setSslCertificate(String str, String str2, String str3, String str4) {
        this.th.set_ssl_certificate(str, str2, str3, str4);
    }

    public void setSslCertificateBuffer(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.th.set_ssl_certificate_buffer2(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2), Vectors.bytes2byte_vector(bArr3));
    }

    public void setUploadLimit(int i2) {
        this.th.set_upload_limit(i2);
    }

    public TorrentStatus status() {
        return status(false);
    }

    public TorrentStatus status(status_flags_t status_flags_tVar) {
        return new TorrentStatus(this.th.status(status_flags_tVar));
    }

    public TorrentStatus status(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - this.lastStatusRequestTime >= REQUEST_STATUS_RESOLUTION_MILLIS) {
            this.lastStatusRequestTime = currentTimeMillis;
            this.lastStatus = new TorrentStatus(this.th.status(STATUS_FLAGS_ZERO));
        }
        return this.lastStatus;
    }

    public torrent_handle swig() {
        return this.th;
    }

    public TorrentInfo torrentFile() {
        torrent_info torrent_infoVar;
        if (!this.th.is_valid() || (torrent_infoVar = this.th.torrent_file_ptr()) == null) {
            return null;
        }
        return new TorrentInfo(torrent_infoVar);
    }

    public List<AnnounceEntry> trackers() {
        return !this.th.is_valid() ? Collections.EMPTY_LIST : TorrentInfo.trackers(this.th.trackers());
    }

    public void unsetFlags(torrent_flags_t torrent_flags_tVar) {
        this.th.unset_flags(torrent_flags_tVar);
    }

    public List<String> urlSeeds() {
        return Vectors.string_vector2list(this.th.get_url_seeds());
    }
}
