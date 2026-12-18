package i;

import android.content.Context;
import android.util.Log;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Peer;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.TorrentFile;
import com.aspsine.multithreaddownload.Tracker;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.FileStorage;
import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.TorrentFlags;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.TorrentStatus;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.alerts.SaveResumeDataAlert;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.announce_entry;
import com.frostwire.jlibtorrent.swig.announce_entry_vector;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.int64_vector;
import com.frostwire.jlibtorrent.swig.peer_info_vector;
import com.frostwire.jlibtorrent.swig.torrent_flags_t;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yq2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public volatile boolean f16927;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public volatile long f16928;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public volatile boolean f16929;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public volatile boolean f16930;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public volatile long f16931;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public volatile boolean f16932;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final DownloadInfo f16933;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public volatile boolean f16934;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public volatile boolean f16935;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public volatile boolean f16936;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public volatile boolean f16937;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final p01 f16938;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context f16939;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public TorrentHandle f16940;

    public yq2(Context context, kr2 kr2Var, TorrentHandle torrentHandle, DownloadInfo downloadInfo) {
        this.f16932 = false;
        this.f16936 = false;
        this.f16937 = false;
        this.f16934 = false;
        this.f16935 = false;
        this.f16929 = false;
        this.f16930 = false;
        this.f16927 = false;
        this.f16928 = 0L;
        this.f16939 = context;
        this.f16938 = kr2Var;
        this.f16940 = torrentHandle;
        this.f16933 = downloadInfo;
    }

    public yq2(Context context, p01 p01Var, DownloadInfo downloadInfo) {
        this.f16932 = false;
        this.f16936 = false;
        this.f16937 = false;
        this.f16934 = false;
        this.f16935 = false;
        this.f16929 = false;
        this.f16930 = false;
        this.f16927 = false;
        this.f16928 = 0L;
        this.f16939 = context;
        this.f16938 = p01Var;
        this.f16940 = null;
        this.f16933 = downloadInfo;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m10179(boolean z) {
        this.f16933.getTorrent().setDownloadingMetadata(z);
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m10180(Torrent torrent, long[] jArr) {
        if (torrent.getFiles() != null && torrent.getFiles().length == jArr.length) {
            for (int i2 = 0; i2 < torrent.getFiles().length; i2++) {
                torrent.getFiles()[i2].setDownloaded(jArr[i2]);
            }
            return;
        }
        TorrentHandle torrentHandle = this.f16940;
        TorrentFile[] torrentFileArr = null;
        if (torrentHandle != null && torrentHandle.isValid()) {
            TorrentInfo torrentInfo = this.f16940.torrentFile();
            FileStorage files = torrentInfo == null ? null : torrentInfo.files();
            int numFiles = files == null ? 0 : files.numFiles();
            if (numFiles > 0) {
                torrentFileArr = new TorrentFile[numFiles];
                int i3 = 0;
                while (i3 < numFiles) {
                    String fileName = files.fileName(i3);
                    String filePath = files.filePath(i3);
                    torrentFileArr[i3] = new TorrentFile(i3, fileName, filePath, i3 < jArr.length ? jArr[i3] : 0L, files.fileSize(i3), this.f16933.getTorrentFilePriority(filePath, Priority.NORMAL));
                    i3++;
                }
            }
        }
        torrent.setFiles(torrentFileArr);
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final double m10181(int i2) {
        double d;
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid() || !d43.m4567(this.f16939).f11127) {
            return i2;
        }
        peer_info_vector peer_info_vectorVar = new peer_info_vector();
        try {
            this.f16940.swig().get_peer_info(peer_info_vectorVar);
            int size = peer_info_vectorVar.size();
            if (size > 0) {
                Peer[] peerArr = new Peer[size];
                float f = 0.0f;
                d = 0.0d;
                for (int i3 = 0; i3 < size; i3++) {
                    try {
                        Peer peer = new Peer(peer_info_vectorVar.get(i3));
                        peerArr[i3] = peer;
                        if (peer.isSeed()) {
                            d += peer.getProgressFloat();
                        } else if (peer.getProgressFloat() > f) {
                            f = peer.getProgressFloat();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.f16933.getTorrent().setPeers(peerArr);
            } else {
                d = i2;
            }
            return d;
        } finally {
            peer_info_vectorVar.delete();
        }
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10182(boolean z) {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid()) {
            return;
        }
        boolean z2 = d43.m4567(this.f16939).f11113;
        d43.O(this.f16940, new torrent_flags_t[]{TorrentFlags.AUTO_MANAGED, TorrentFlags.UPLOAD_MODE, z2 ? TorrentFlags.DISABLE_PEX : null}, new torrent_flags_t[]{z2 ? null : TorrentFlags.DISABLE_PEX});
        this.f16940.resume();
        if (z) {
            TorrentStatus status = this.f16940.status(a43.f2511);
            try {
                if (status.hasMetadata()) {
                    m10183(true);
                }
            } finally {
                d43.m4462(status);
            }
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean m10183(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (z || currentTimeMillis - this.f16931 >= 10000) {
            this.f16931 = currentTimeMillis;
            try {
                TorrentHandle torrentHandle = this.f16940;
                if (torrentHandle != null && torrentHandle.isValid()) {
                    this.f16940.saveResumeData();
                    return true;
                }
            } catch (Exception e) {
                this.f16933.getHash();
                Log.getStackTraceString(e);
            }
        }
        return false;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final void m10184() {
        DownloadInfo downloadInfo = this.f16933;
        String[] newTrackers = downloadInfo.getTorrent().getNewTrackers();
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || newTrackers == null || !torrentHandle.isValid()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : newTrackers) {
            if (!d43.m4749(str) && !str.equalsIgnoreCase("REMOVE") && !str.equalsIgnoreCase("ADD") && !arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        downloadInfo.getTorrent().setNewTrackers(null);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new AnnounceEntry((String) it.next()));
        }
        try {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new Tracker(((AnnounceEntry) it2.next()).swig()));
            }
            downloadInfo.getTorrent().setTrackers((Tracker[]) arrayList3.toArray(new Tracker[0]));
            arrayList3.clear();
        } catch (Throwable unused) {
        }
        this.f16940.replaceTrackers(arrayList2);
        this.f16940.saveResumeData();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10185() {
        this.f16932 = false;
        this.f16936 = false;
        this.f16937 = false;
        this.f16934 = false;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m10186(int i2) {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid()) {
            return;
        }
        this.f16940.setDownloadLimit((i2 < 8 || i2 >= 10240) ? 0 : i2 << 10);
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m10187(SaveResumeDataAlert saveResumeDataAlert) {
        try {
            TorrentHandle torrentHandle = this.f16940;
            if (torrentHandle == null || !torrentHandle.isValid()) {
                return;
            }
            mz m9257 = t80.m9252().m9257();
            synchronized (m9257) {
                if (((om2) m9257.f9939).m7710(this.f16933.getUUID())) {
                    m9257.m7425(this.f16933);
                    byte_vector write_resume_data_buf = add_torrent_params.write_resume_data_buf(saveResumeDataAlert.params().swig());
                    try {
                        lx0 lx0Var = new lx0(this.f16933.getTorrent().getResumeFile());
                        byte[] byte_vector2bytes = Vectors.byte_vector2bytes(write_resume_data_buf);
                        if (lx0Var.m7041(byte_vector2bytes)) {
                            int length = byte_vector2bytes.length;
                        }
                        write_resume_data_buf.delete();
                    } catch (Throwable th) {
                        write_resume_data_buf.delete();
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final long m10188(TorrentStatus torrentStatus, boolean z) {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid() || z || m10191(torrentStatus) || (z && !m10191(torrentStatus))) {
            return 0L;
        }
        return torrentStatus.downloadPayloadRate();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final long m10189(long[] jArr, Priority[] priorityArr) {
        TorrentHandle torrentHandle = this.f16940;
        long j = 0;
        if (torrentHandle != null && torrentHandle.isValid() && jArr != null) {
            int length = jArr.length;
            int length2 = priorityArr.length;
            int i2 = 0;
            if (length == length2) {
                while (i2 < length) {
                    if (priorityArr[i2] != Priority.IGNORE) {
                        j += jArr[i2];
                    }
                    i2++;
                }
            } else {
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < length2; i3++) {
                    if (priorityArr[i3] == Priority.IGNORE) {
                        hashSet.add(Integer.valueOf(i3));
                    }
                }
                while (i2 < length) {
                    if (!hashSet.contains(Integer.valueOf(i2))) {
                        j += jArr[i2];
                    }
                    i2++;
                }
            }
        }
        return j;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final DownloadInfo m10190() {
        return this.f16933;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m10191(TorrentStatus torrentStatus) {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle != null && (!torrentHandle.isValid() || !d43.m4346(torrentStatus))) {
            kr2 kr2Var = (kr2) this.f16938;
            if (!kr2Var.isPaused() && kr2Var.swig() != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final boolean m10192() {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid()) {
            return false;
        }
        d43.O(this.f16940, new torrent_flags_t[]{TorrentFlags.AUTO_MANAGED}, new torrent_flags_t[0]);
        this.f16940.pause();
        TorrentStatus status = this.f16940.status(a43.f2511);
        try {
            if (status.hasMetadata()) {
                return m10183(true);
            }
            return false;
        } finally {
            d43.m4462(status);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean m10193(long[] jArr, Priority[] priorityArr) {
        TorrentHandle torrentHandle = this.f16940;
        return torrentHandle != null && torrentHandle.isValid() && d43.m4280(this.f16940, jArr, priorityArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (i.d43.m4346(r0) == false) goto L14;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m10194() {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle != null) {
            if (torrentHandle.isValid()) {
                TorrentStatus status = this.f16940.status(a43.f2511);
                try {
                } finally {
                    d43.m4462(status);
                }
            }
            kr2 kr2Var = (kr2) this.f16938;
            if (!kr2Var.isPaused() && kr2Var.swig() != null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m10195() {
        mz m9257 = t80.m9252().m9257();
        DownloadInfo downloadInfo = this.f16933;
        if (m9257.m7424(downloadInfo.getHash(), downloadInfo.getUUID())) {
            return;
        }
        d43.m4401(downloadInfo.getDir(), downloadInfo.getHash());
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10196(String[] strArr) {
        int length;
        announce_entry_vector announce_entry_vectorVar;
        HashMap hashMap;
        if (strArr == null || (length = strArr.length) == 0) {
            return;
        }
        announce_entry_vector trackers = this.f16940.swig().trackers();
        if (trackers == null) {
            trackers = this.f16940.torrentFile().swig().trackers();
        }
        if (trackers != null) {
            int size = trackers.size() + length;
            announce_entry_vectorVar = new announce_entry_vector();
            hashMap = new HashMap(size);
            for (int i2 = 0; i2 < trackers.size(); i2++) {
                announce_entry announce_entryVar = trackers.get(i2);
                hashMap.put(Vectors.byte_vector2ascii(announce_entryVar.get_url()), announce_entryVar);
                announce_entry_vectorVar.add(announce_entryVar);
            }
        } else {
            announce_entry_vectorVar = new announce_entry_vector();
            hashMap = new HashMap(length);
        }
        for (String str : strArr) {
            if (!hashMap.containsKey(str)) {
                announce_entry announce_entryVar2 = new announce_entry(Vectors.ascii2byte_vector(str));
                announce_entry_vectorVar.add(announce_entryVar2);
                hashMap.put(str, announce_entryVar2);
            }
        }
        hashMap.clear();
        try {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < announce_entry_vectorVar.size(); i3++) {
                arrayList.add(new Tracker(announce_entry_vectorVar.get(i3)));
            }
            this.f16933.getTorrent().setTrackers((Tracker[]) arrayList.toArray(new Tracker[0]));
            arrayList.clear();
        } catch (Throwable unused) {
        }
        this.f16940.swig().replace_trackers(announce_entry_vectorVar);
        this.f16940.saveResumeData();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m10197(boolean z) {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid()) {
            return;
        }
        m10185();
        if (z) {
            TorrentStatus status = this.f16940.status(a43.f2511);
            try {
                if (d43.m4346(status)) {
                    m10182(false);
                }
            } finally {
                d43.m4462(status);
            }
        }
        this.f16940.forceRecheck();
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0301, code lost:
    
        if (r8 == r16) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0405, code lost:
    
        if (r0.getTorrent() != null) goto L224;
     */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03d7  */
    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m10198(boolean z, Priority[] priorityArr) {
        TorrentStatus torrentStatus;
        DownloadInfo downloadInfo;
        TorrentHandle torrentHandle;
        int numSeeds;
        int numPeers;
        long[] int64_vector2longs;
        Priority[] priorityArr2;
        boolean m10193;
        boolean z2;
        long j;
        long j2;
        long j3;
        String name;
        TorrentStatus torrentStatus2;
        double d;
        long m10189;
        long finished;
        TorrentHandle torrentHandle2;
        long j4;
        long j5;
        TorrentInfo torrentInfo;
        try {
            downloadInfo = this.f16933;
        } catch (Throwable unused) {
            torrentStatus = null;
        }
        if (downloadInfo == null || downloadInfo.getTorrent() == null || (torrentHandle = this.f16940) == null || !torrentHandle.isValid() || this.f16933.isPausingOrDeletingOrDeleted()) {
            DownloadInfo downloadInfo2 = this.f16933;
            if (downloadInfo2 != null) {
            }
            HashMap hashMap = d43.O;
        } else if (z || !this.f16933.getTorrent().isDownloadingMetadata()) {
            TorrentHandle torrentHandle3 = this.f16940;
            HashMap hashMap2 = d43.O;
            TorrentStatus status = torrentHandle3.status(a43.f2511);
            try {
                TorrentHandle torrentHandle4 = this.f16940;
                numSeeds = (torrentHandle4 == null || !torrentHandle4.isValid()) ? 0 : status.numSeeds();
                TorrentHandle torrentHandle5 = this.f16940;
                numPeers = (torrentHandle5 == null || !torrentHandle5.isValid()) ? 0 : status.numPeers();
                TorrentHandle torrentHandle6 = this.f16940;
                int64_vector int64_vectorVar = new int64_vector();
                try {
                    try {
                        torrentHandle6.swig().file_progress(int64_vectorVar);
                        int64_vector2longs = Vectors.int64_vector2longs(int64_vectorVar);
                        if (priorityArr == null) {
                            try {
                                priorityArr2 = z41.m10300(this.f16940);
                            } catch (Throwable unused2) {
                                int numFiles = this.f16940.torrentFile().numFiles();
                                Priority[] priorityArr3 = new Priority[numFiles];
                                for (int i2 = 0; i2 < numFiles; i2++) {
                                    priorityArr3[i2] = this.f16940.filePriority(i2);
                                }
                                priorityArr2 = priorityArr3;
                            }
                        } else {
                            priorityArr2 = priorityArr;
                        }
                        m10193 = m10193(int64_vector2longs, priorityArr2);
                        z2 = m10193 && !m10191(status);
                        TorrentHandle torrentHandle7 = this.f16940;
                        if (torrentHandle7 == null || (torrentInfo = torrentHandle7.torrentFile()) == null) {
                            j = 0;
                            j2 = 0;
                        } else {
                            FileStorage files = torrentInfo.files();
                            if (priorityArr2.length == torrentInfo.numFiles()) {
                                j2 = 0;
                                for (int i3 = 0; i3 < priorityArr2.length; i3++) {
                                    if (priorityArr2[i3] != Priority.IGNORE) {
                                        j2 += files.fileSize(i3);
                                    }
                                }
                                j = 0;
                            } else {
                                j = 0;
                                j2 = torrentInfo.totalSize();
                            }
                        }
                    } finally {
                        int64_vectorVar.delete();
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
            }
            if (z) {
                this.f16933.getTorrent().setCheckingProgress(0.0f);
            } else {
                TorrentStatus.State state = status.state();
                TorrentStatus.State state2 = TorrentStatus.State.CHECKING_FILES;
                DownloadInfo downloadInfo3 = this.f16933;
                if (state == state2) {
                    downloadInfo3.getTorrent().setCheckingProgress(status.progress());
                } else {
                    downloadInfo3.resetRetries().getTorrent().setCheckingProgress(0.0f);
                    if (state == TorrentStatus.State.DOWNLOADING_METADATA) {
                        this.f16933.setState(134);
                        m10200(this.f16933.getTorrent());
                        m10181(numSeeds);
                        torrentStatus = status;
                        d43.m4462(torrentStatus);
                    } else if (z2) {
                        this.f16933.setState(135);
                    } else if (m10193) {
                        this.f16933.setState(105);
                    } else if (state != TorrentStatus.State.CHECKING_RESUME_DATA) {
                        if (state == TorrentStatus.State.DOWNLOADING) {
                            this.f16933.setState(104);
                        } else if (numPeers <= 0) {
                            this.f16933.setState(137);
                        }
                    }
                }
                this.f16933.setState(133);
            }
            this.f16933.setLength(j2);
            this.f16933.setSpeed(m10188(status, m10193));
            if (this.f16933.getAddedOn() <= j) {
                this.f16933.setAddedOn(System.currentTimeMillis());
            }
            if ((m10193 || z2) && this.f16933.getCompletedOn() <= j) {
                this.f16933.setCompletedOn(System.currentTimeMillis());
            }
            TorrentInfo torrentInfo2 = this.f16940.torrentFile();
            if (torrentInfo2 != null) {
                name = torrentInfo2.name();
                if (this.f16933.getTorrent().getComment() == null) {
                    this.f16933.getTorrent().setComment(torrentInfo2.comment());
                }
                if (this.f16933.getTorrent().getTorrentCreationDate() <= j) {
                    j3 = 1000;
                    this.f16933.getTorrent().setTorrentCreationDate(torrentInfo2.creationDate() * 1000);
                } else {
                    j3 = 1000;
                }
                this.f16933.getTorrent().setTotalPieces(torrentInfo2.numPieces());
                this.f16933.getTorrent().setPieceSize(torrentInfo2.pieceLength());
            } else {
                j3 = 1000;
                TorrentStatus status2 = this.f16940.status(torrent_handle.query_name);
                try {
                    name = status2.name();
                    d43.m4462(status2);
                } catch (Throwable th) {
                    d43.m4462(status2);
                    throw th;
                }
            }
            if (!d43.m4749(name) && !name.toLowerCase(Locale.ROOT).startsWith("magnet:?")) {
                this.f16933.setName(name);
            }
            this.f16933.getTorrent().setDownSpeed(m10188(status, m10193));
            Torrent torrent = this.f16933.getTorrent();
            TorrentHandle torrentHandle8 = this.f16940;
            torrent.setUpSpeed((torrentHandle8 == null || !torrentHandle8.isValid() || (m10193 && (!m10193 || m10191(status))) || m10191(status)) ? j : status.uploadPayloadRate());
            Torrent torrent2 = this.f16933.getTorrent();
            TorrentHandle torrentHandle9 = this.f16940;
            torrent2.setUploaded((torrentHandle9 == null || !torrentHandle9.isValid()) ? j : status.allTimeUpload());
            TorrentHandle torrentHandle10 = this.f16940;
            int listPeers = (torrentHandle10 == null || !torrentHandle10.isValid()) ? 0 : status.listPeers();
            TorrentHandle torrentHandle11 = this.f16940;
            int listSeeds = (torrentHandle11 == null || !torrentHandle11.isValid()) ? 0 : status.listSeeds();
            if (numSeeds > listSeeds) {
                listSeeds = numSeeds;
            }
            if (numPeers > listPeers) {
                listPeers = numPeers;
            }
            this.f16933.getTorrent().setLeechers(listPeers);
            this.f16933.getTorrent().setSeeders(listSeeds);
            this.f16933.getTorrent().setConnectedLeechers(numPeers);
            this.f16933.getTorrent().setConnectedSeeders(numSeeds);
            Torrent torrent3 = this.f16933.getTorrent();
            TorrentHandle torrentHandle12 = this.f16940;
            if (torrentHandle12 == null || !torrentHandle12.isValid()) {
                torrentStatus2 = status;
            } else {
                TorrentHandle torrentHandle13 = this.f16940;
                long allTimeUpload = (torrentHandle13 == null || !torrentHandle13.isValid()) ? j : status.allTimeUpload();
                long allTimeDownload = status.allTimeDownload();
                long j6 = status.totalDone();
                torrentStatus2 = status;
                if (allTimeDownload < j6 * 0.01d) {
                    allTimeDownload = j6;
                }
                d = 9999.0d;
                if (allTimeDownload != j) {
                    d = Math.min(allTimeUpload / allTimeDownload, 9999.0d);
                }
                torrent3.setShareRatio(d);
                Torrent torrent4 = this.f16933.getTorrent();
                TorrentHandle torrentHandle14 = this.f16940;
                torrent4.setActiveTime((torrentHandle14 == null && torrentHandle14.isValid()) ? torrentStatus2.activeDuration() / j3 : j);
                Torrent torrent5 = this.f16933.getTorrent();
                TorrentHandle torrentHandle15 = this.f16940;
                torrent5.setSeedingTime((torrentHandle15 == null && torrentHandle15.isValid()) ? torrentStatus2.seedingDuration() / j3 : j);
                Torrent torrent6 = this.f16933.getTorrent();
                TorrentHandle torrentHandle16 = this.f16940;
                torrent6.setDownloadedPieces((torrentHandle16 == null && torrentHandle16.isValid()) ? torrentStatus2.numPieces() : 0);
                m10200(this.f16933.getTorrent());
                this.f16933.getTorrent().setAvailability(m10181(numSeeds));
                m10189 = m10189(int64_vector2longs, priorityArr2);
                if (m10189 <= j || this.f16933.getFinished() == j) {
                    if (this.f16933.getState() != 133 && this.f16933.getState() != 136) {
                        this.f16933.setFinished(m10189);
                    }
                    m10180(this.f16933.getTorrent(), int64_vector2longs);
                    Torrent torrent7 = this.f16933.getTorrent();
                    finished = this.f16933.getFinished();
                    torrentHandle2 = this.f16940;
                    if (torrentHandle2 != null && torrentHandle2.isValid() && this.f16933.isDownloading()) {
                        j5 = j2 - finished;
                        long downloadPayloadRate = torrentStatus2.downloadPayloadRate();
                        if (j5 > j) {
                            j4 = downloadPayloadRate <= j ? -1L : j5 / downloadPayloadRate;
                            torrent7.setEta(j4);
                        }
                    }
                    j4 = j;
                    torrent7.setEta(j4);
                }
                d43.m4462(torrentStatus2);
            }
            d = 0.0d;
            torrent3.setShareRatio(d);
            Torrent torrent42 = this.f16933.getTorrent();
            TorrentHandle torrentHandle142 = this.f16940;
            torrent42.setActiveTime((torrentHandle142 == null && torrentHandle142.isValid()) ? torrentStatus2.activeDuration() / j3 : j);
            Torrent torrent52 = this.f16933.getTorrent();
            TorrentHandle torrentHandle152 = this.f16940;
            torrent52.setSeedingTime((torrentHandle152 == null && torrentHandle152.isValid()) ? torrentStatus2.seedingDuration() / j3 : j);
            Torrent torrent62 = this.f16933.getTorrent();
            TorrentHandle torrentHandle162 = this.f16940;
            torrent62.setDownloadedPieces((torrentHandle162 == null && torrentHandle162.isValid()) ? torrentStatus2.numPieces() : 0);
            m10200(this.f16933.getTorrent());
            this.f16933.getTorrent().setAvailability(m10181(numSeeds));
            m10189 = m10189(int64_vector2longs, priorityArr2);
            if (m10189 <= j) {
            }
            if (this.f16933.getState() != 133) {
                this.f16933.setFinished(m10189);
            }
            m10180(this.f16933.getTorrent(), int64_vector2longs);
            Torrent torrent72 = this.f16933.getTorrent();
            finished = this.f16933.getFinished();
            torrentHandle2 = this.f16940;
            if (torrentHandle2 != null) {
                j5 = j2 - finished;
                long downloadPayloadRate2 = torrentStatus2.downloadPayloadRate();
                if (j5 > j) {
                }
            }
            j4 = j;
            torrent72.setEta(j4);
            d43.m4462(torrentStatus2);
        }
        this.f16933.getTorrent().setCheckingProgress(0.0f);
        HashMap hashMap3 = d43.O;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final synchronized void m10199(boolean z) {
        m10198(z, null);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final void m10200(Torrent torrent) {
        announce_entry_vector trackers = this.f16940.swig().trackers();
        try {
            int i2 = 0;
            if (torrent.getTrackers() == null || torrent.getTrackers().length != trackers.size()) {
                int size = trackers.size();
                Tracker[] trackerArr = new Tracker[size];
                while (i2 < size) {
                    try {
                        trackerArr[i2] = new Tracker(trackers.get(i2));
                    } catch (Exception unused) {
                    }
                    i2++;
                }
                torrent.setTrackers(trackerArr);
            } else {
                while (i2 < torrent.getTrackers().length) {
                    torrent.getTrackers()[i2].setState(trackers.get(i2));
                    i2++;
                }
            }
        } finally {
            trackers.delete();
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final void m10201(int i2) {
        TorrentHandle torrentHandle = this.f16940;
        if (torrentHandle == null || !torrentHandle.isValid()) {
            return;
        }
        this.f16940.setUploadLimit((i2 < 1 || i2 >= 10240) ? 0 : i2 << 10);
    }
}
