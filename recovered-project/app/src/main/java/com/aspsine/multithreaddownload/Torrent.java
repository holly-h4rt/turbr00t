package com.aspsine.multithreaddownload;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.util.LongPair;
import com.frostwire.jlibtorrent.AnnounceEntry;
import com.frostwire.jlibtorrent.FileStorage;
import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.TorrentInfo;
import i.d43;
import i.t2;
import i.vs1;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Torrent implements Parcelable {
    private volatile long activeTime;
    private volatile double availability;
    private Map<String, Map<String, FolderSelection>> cacheFolderView;
    private volatile float checkingProgress;
    private String comment;
    private volatile long connectedLeechers;
    private volatile long connectedSeeders;
    private volatile long downSpeed;
    private volatile long downloadedPieces;
    private volatile boolean downloadingMetadata;
    private volatile long eta;
    private String filePriorities;
    private Priority[] filePriorityArray;
    private String fileProgress;
    private volatile transient long fileSettingsRevision;
    private TorrentFile[] files;
    private TorrentFile[] filesFolderView;
    private Map<String, TorrentFile> filesMap;
    private String hash;
    private boolean ignoreResumeFile;
    private volatile transient boolean keepUserFileSettings;
    private volatile long leechers;
    private boolean newTorrent;
    private String[] newTrackers;
    private Peer[] peers;
    private volatile long pieceSize;
    private String resumeFile;
    private volatile long seeders;
    private volatile long seedingTime;
    private volatile boolean sequential;
    private volatile double shareRatio;
    private long torrentCreationDate;
    private String torrentFile;
    private volatile long totalPieces;
    private Tracker[] trackers;
    private Tracker[] trackersWithDefaultCache;
    private volatile long upSpeed;
    private volatile long uploaded;
    private static final AtomicLong FILE_EDIT_IDS = new AtomicLong(System.nanoTime());
    public static final Parcelable.Creator<Torrent> CREATOR = new t2(16);

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class FolderSelection {
        private boolean dir;
        private List<TorrentFile> files;
        private Priority priority;
        private boolean selected;

        public FolderSelection(boolean z, boolean z2, Priority priority, List<TorrentFile> list) {
            this.selected = z;
            this.dir = z2;
            this.files = list;
            this.priority = priority;
        }

        public void add(TorrentFile torrentFile) {
            List<TorrentFile> list = this.files;
            if (list != null) {
                list.add(torrentFile);
            }
        }

        public void clear() {
            List<TorrentFile> list = this.files;
            if (list != null) {
                list.clear();
            }
        }

        public long getDownloaded() {
            List<TorrentFile> list = this.files;
            long j = 0;
            if (list != null) {
                for (TorrentFile torrentFile : list) {
                    if (torrentFile.isSelected()) {
                        j = torrentFile.getDownloaded() + j;
                    }
                }
            }
            return j;
        }

        public List<TorrentFile> getFiles() {
            List<TorrentFile> list = this.files;
            return list == null ? new ArrayList() : list;
        }

        public TorrentFile getFirst() {
            List<TorrentFile> list = this.files;
            if (list == null || list.size() == 0) {
                return null;
            }
            return this.files.get(0);
        }

        public Priority getPriority() {
            return this.priority;
        }

        public long getSize() {
            List<TorrentFile> list = this.files;
            long j = 0;
            if (list != null) {
                for (TorrentFile torrentFile : list) {
                    if (torrentFile.isSelected()) {
                        j = torrentFile.getSize() + j;
                    }
                }
            }
            return j;
        }

        public boolean isDir() {
            return this.dir;
        }

        public boolean isEmpty() {
            List<TorrentFile> list = this.files;
            return list == null || list.size() == 0;
        }

        public boolean isSelected() {
            return this.selected;
        }

        public void setDir(boolean z) {
            this.dir = z;
        }

        public void setFiles(List<TorrentFile> list) {
            this.files = list;
        }

        public void setPriority(Priority priority) {
            this.priority = priority;
            if (this.files != null) {
                for (int i2 = 0; i2 < this.files.size(); i2++) {
                    this.files.get(i2).setPriority(priority);
                }
            }
        }

        public void setSelected(boolean z) {
            this.selected = z;
            if (this.files != null) {
                for (int i2 = 0; i2 < this.files.size(); i2++) {
                    this.files.get(i2).setSelected(z);
                }
            }
        }

        public void setSelectedOnly(boolean z) {
            this.selected = z;
        }
    }

    public Torrent() {
        this.checkingProgress = 0.0f;
        this.downloadingMetadata = false;
        this.newTorrent = true;
    }

    public Torrent(Parcel parcel) {
        this.checkingProgress = 0.0f;
        this.downloadingMetadata = false;
        this.newTorrent = true;
        this.newTorrent = parcel.readByte() != 0;
        this.hash = parcel.readString();
        this.torrentFile = parcel.readString();
        this.resumeFile = parcel.readString();
        this.ignoreResumeFile = parcel.readByte() != 0;
        this.comment = parcel.readString();
        this.sequential = parcel.readByte() != 0;
        this.torrentCreationDate = parcel.readLong();
        this.downSpeed = parcel.readLong();
        this.upSpeed = parcel.readLong();
        this.uploaded = parcel.readLong();
        this.eta = parcel.readLong();
        this.leechers = parcel.readLong();
        this.seeders = parcel.readLong();
        this.connectedLeechers = parcel.readLong();
        this.connectedSeeders = parcel.readLong();
        this.shareRatio = parcel.readDouble();
        this.activeTime = parcel.readLong();
        this.checkingProgress = parcel.readFloat();
        this.seedingTime = parcel.readLong();
        this.availability = parcel.readDouble();
        this.totalPieces = parcel.readLong();
        this.pieceSize = parcel.readLong();
        this.downloadedPieces = parcel.readLong();
        this.downloadingMetadata = parcel.readByte() != 0;
        this.filePriorities = parcel.readString();
        this.fileProgress = parcel.readString();
        this.files = (TorrentFile[]) parcel.createTypedArray(TorrentFile.CREATOR);
        this.trackers = (Tracker[]) parcel.createTypedArray(Tracker.CREATOR);
        this.newTrackers = parcel.createStringArray();
        this.peers = (Peer[]) parcel.createTypedArray(Peer.CREATOR);
    }

    private void cacheFile(Map<String, FolderSelection> map, TorrentFile torrentFile) {
        int length;
        FolderSelection folderSelection;
        String[] split = d43.m4251(torrentFile.getFullpath(), "/").split("/");
        int i2 = 0;
        while (true) {
            length = split.length;
            if (i2 >= length - 1) {
                break;
            }
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 <= i2; i3++) {
                if (i3 != 0) {
                    sb.append("/");
                }
                sb.append(split[i3]);
            }
            String sb2 = sb.toString();
            int i4 = i2 + 1;
            String str = split[i4];
            Map<String, FolderSelection> map2 = this.cacheFolderView.get(sb2);
            if (map2 != null) {
                FolderSelection folderSelection2 = map2.get(str);
                if (folderSelection2 != null) {
                    folderSelection2.add(torrentFile);
                    if (torrentFile.isSelected()) {
                        folderSelection2.setSelectedOnly(true);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(torrentFile);
                    map2.put(str, new FolderSelection(torrentFile.isSelected(), i2 != length + (-2), torrentFile.getPriority(), arrayList));
                }
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(torrentFile);
                linkedHashMap.put(str, new FolderSelection(torrentFile.isSelected(), i2 != length + (-2), torrentFile.getPriority(), arrayList2));
                this.cacheFolderView.put(sb2, linkedHashMap);
            }
            i2 = i4;
        }
        String str2 = split[0];
        if (d43.m4749(str2)) {
            return;
        }
        if (length > 1) {
            FolderSelection folderSelection3 = map.get(str2);
            if (folderSelection3 != null) {
                folderSelection3.add(torrentFile);
                if (torrentFile.isSelected()) {
                    folderSelection3.setSelectedOnly(true);
                    return;
                }
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(torrentFile);
            folderSelection = new FolderSelection(torrentFile.isSelected(), true, torrentFile.getPriority(), arrayList3);
        } else {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(torrentFile);
            folderSelection = new FolderSelection(torrentFile.isSelected(), false, torrentFile.getPriority(), arrayList4);
        }
        map.put(str2, folderSelection);
    }

    private void reinitCahceFolderView(int i2) {
        Map<String, Map<String, FolderSelection>> map = this.cacheFolderView;
        if (map == null) {
            this.cacheFolderView = new LinkedHashMap(i2);
            return;
        }
        try {
            for (Map<String, FolderSelection> map2 : map.values()) {
                try {
                    Iterator<FolderSelection> it = map2.values().iterator();
                    while (it.hasNext()) {
                        it.next().clear();
                    }
                    map2.clear();
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
        this.cacheFolderView.clear();
    }

    private void selectParents(String str) {
        Map<String, FolderSelection> map;
        FolderSelection folderSelection;
        if (d43.m4749(str)) {
            return;
        }
        boolean z = false;
        String substring = str.contains("/") ? str.substring(0, str.lastIndexOf(47)) : "";
        if (d43.m4749(substring)) {
            return;
        }
        String substring2 = substring.contains("/") ? substring.substring(0, substring.lastIndexOf(47)) : "@@null@@";
        String substring3 = substring.contains("/") ? substring.substring(substring.lastIndexOf(47) + 1) : substring;
        Map<String, FolderSelection> map2 = this.cacheFolderView.get(substring);
        if (map2 == null || map2.size() <= 0 || (map = this.cacheFolderView.get(substring2)) == null || (folderSelection = map.get(substring3)) == null) {
            return;
        }
        for (FolderSelection folderSelection2 : map2.values()) {
            if (folderSelection2.isSelected()) {
                z = true;
            }
            if (z) {
                break;
            }
            Iterator<TorrentFile> it = folderSelection2.getFiles().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().isSelected()) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        folderSelection.setSelectedOnly(z);
        if (substring.equals("@@null@@")) {
            return;
        }
        selectParents(substring);
    }

    public boolean applyFilePriorities(String str) {
        return applyFilePriorities(str, true);
    }

    public boolean applyFilePriorities(String str, boolean z) {
        Priority[] m4594 = d43.m4594(str);
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null || m4594 == null || (m4594.length) != torrentFileArr.length) {
            return false;
        }
        if (!z) {
            for (Priority priority : m4594) {
                if (priority == Priority.IGNORE) {
                }
            }
            return false;
        }
        int i2 = 0;
        while (true) {
            TorrentFile[] torrentFileArr2 = this.files;
            boolean z2 = true;
            if (i2 >= torrentFileArr2.length) {
                this.filePriorityArray = null;
                return true;
            }
            torrentFileArr2[i2].setPriority(m4594[i2]);
            TorrentFile torrentFile = this.files[i2];
            if (m4594[i2] == Priority.IGNORE) {
                z2 = false;
            }
            torrentFile.setSelected(z2);
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0174 A[Catch: all -> 0x019a, LOOP:3: B:83:0x016f->B:85:0x0174, LOOP_END, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x001d, B:6:0x0021, B:8:0x0076, B:10:0x007a, B:11:0x0086, B:13:0x008a, B:14:0x0096, B:16:0x009a, B:18:0x009e, B:21:0x00a3, B:23:0x00a8, B:25:0x00b9, B:28:0x00c7, B:30:0x00ca, B:34:0x00cd, B:35:0x008d, B:36:0x007d, B:38:0x00e2, B:40:0x0186, B:42:0x018a, B:46:0x018d, B:47:0x00e6, B:49:0x00f6, B:51:0x00fc, B:53:0x0107, B:55:0x010b, B:57:0x010f, B:60:0x0116, B:62:0x011b, B:66:0x0133, B:70:0x0139, B:81:0x0166, B:83:0x016f, B:85:0x0174, B:89:0x00ff), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0186 A[EDGE_INSN: B:86:0x0186->B:40:0x0186 BREAK  A[LOOP:3: B:83:0x016f->B:85:0x0174], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Torrent copy(Torrent torrent, boolean z) {
        ArrayList arrayList;
        TorrentFile[] torrentFileArr;
        Priority[] priorityArr;
        this.newTorrent = torrent.newTorrent;
        this.hash = torrent.hash;
        this.torrentFile = torrent.torrentFile;
        this.resumeFile = torrent.resumeFile;
        this.ignoreResumeFile = torrent.ignoreResumeFile;
        this.comment = torrent.comment;
        if (!this.keepUserFileSettings) {
            this.sequential = torrent.sequential;
        }
        this.torrentCreationDate = torrent.torrentCreationDate;
        this.downSpeed = torrent.downSpeed;
        this.upSpeed = torrent.upSpeed;
        this.uploaded = torrent.uploaded;
        this.eta = torrent.eta;
        this.leechers = torrent.leechers;
        this.seeders = torrent.seeders;
        this.connectedLeechers = torrent.connectedLeechers;
        this.connectedSeeders = torrent.connectedSeeders;
        this.shareRatio = torrent.shareRatio;
        this.activeTime = torrent.activeTime;
        this.checkingProgress = torrent.checkingProgress;
        this.seedingTime = torrent.seedingTime;
        this.availability = torrent.availability;
        this.totalPieces = torrent.totalPieces;
        this.pieceSize = torrent.pieceSize;
        this.downloadedPieces = torrent.downloadedPieces;
        this.downloadingMetadata = torrent.downloadingMetadata;
        this.filePriorities = torrent.filePriorities;
        this.fileProgress = torrent.fileProgress;
        int i2 = 0;
        if (!z) {
            Tracker[] trackerArr = torrent.trackers;
            if (trackerArr == null) {
                this.trackers = null;
            } else {
                this.trackers = (Tracker[]) Arrays.copyOf(trackerArr, trackerArr.length);
            }
            Peer[] peerArr = torrent.peers;
            if (peerArr == null) {
                this.peers = null;
            } else {
                this.peers = (Peer[]) Arrays.copyOf(peerArr, peerArr.length);
            }
            TorrentFile[] torrentFileArr2 = torrent.files;
            if (torrentFileArr2 != null) {
                TorrentFile[] torrentFileArr3 = this.files;
                if (torrentFileArr3 != null && torrentFileArr2.length == torrentFileArr3.length) {
                    int i3 = 0;
                    while (true) {
                        TorrentFile[] torrentFileArr4 = this.files;
                        if (i3 >= torrentFileArr4.length) {
                            break;
                        }
                        TorrentFile torrentFile = torrentFileArr4[i3];
                        TorrentFile torrentFile2 = torrent.files[i3];
                        torrentFile.setDownloaded(torrentFile2.getDownloaded());
                        if (!this.keepUserFileSettings) {
                            Priority priority = torrentFile2.getPriority();
                            torrentFile.setPriority(priority);
                            torrentFile.setSelected(priority != Priority.IGNORE);
                        }
                        i3++;
                    }
                } else {
                    this.files = (TorrentFile[]) Arrays.copyOf(torrentFileArr2, torrentFileArr2.length);
                    this.filePriorityArray = torrent.filePriorityArray;
                    this.cacheFolderView = null;
                    this.filesFolderView = null;
                    this.filesMap = null;
                }
            }
        }
        if (z || torrent.files == null) {
            this.filePriorities = torrent.getFilePrioritiesText();
            this.fileProgress = torrent.getFileProgressText();
            if (this.files != null) {
                Priority[] priorityArr2 = torrent.filePriorityArray;
                this.filePriorityArray = priorityArr2;
                if (priorityArr2 == null || priorityArr2.length == 0) {
                    this.filePriorityArray = d43.m4594(this.filePriorities);
                }
                if (!this.keepUserFileSettings && (priorityArr = this.filePriorityArray) != null && priorityArr.length == this.files.length) {
                    int i4 = 0;
                    while (true) {
                        TorrentFile[] torrentFileArr5 = this.files;
                        if (i4 >= torrentFileArr5.length) {
                            break;
                        }
                        torrentFileArr5[i4].setPriority(this.filePriorityArray[i4]);
                        this.files[i4].setSelected(this.filePriorityArray[i4] != Priority.IGNORE);
                        i4++;
                    }
                }
                String str = this.fileProgress;
                if (!d43.m4749(str)) {
                    String[] split = str.split(",", -1);
                    arrayList = new ArrayList();
                    for (String str2 : split) {
                        arrayList.add(Long.valueOf(d43.m4247(str2, 0L)));
                    }
                    if (arrayList != null && arrayList.size() == this.files.length) {
                        while (true) {
                            torrentFileArr = this.files;
                            if (i2 < torrentFileArr.length) {
                                break;
                            }
                            torrentFileArr[i2].setDownloaded(((Long) arrayList.get(i2)).longValue());
                            i2++;
                        }
                    }
                }
                arrayList = null;
                if (arrayList != null) {
                    while (true) {
                        torrentFileArr = this.files;
                        if (i2 < torrentFileArr.length) {
                        }
                        torrentFileArr[i2].setDownloaded(((Long) arrayList.get(i2)).longValue());
                        i2++;
                    }
                }
            }
        }
        String[] strArr = torrent.newTrackers;
        if (strArr == null) {
            this.newTrackers = null;
        } else {
            this.newTrackers = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getActiveTime() {
        return this.activeTime;
    }

    public double getAvailability() {
        return this.availability;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [com.aspsine.multithreaddownload.util.LongPair, java.lang.Object] */
    public LongPair getCachedFileData(String str, String str2) {
        FolderSelection folderSelection;
        try {
            if (d43.m4749(str)) {
                str = "@@null@@";
            }
            Map<String, FolderSelection> map = this.cacheFolderView.get(str);
            if (map != null && (folderSelection = map.get(str2)) != null) {
                long size = folderSelection.getSize();
                long downloaded = folderSelection.getDownloaded();
                ?? obj = new Object();
                obj.f1804 = size;
                obj.f1805 = downloaded;
                return obj;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public float getCheckingProgress() {
        return this.checkingProgress;
    }

    public String getComment() {
        return this.comment;
    }

    public long getConnectedLeechers() {
        return this.connectedLeechers;
    }

    public long getConnectedSeeders() {
        return this.connectedSeeders;
    }

    public long getDownSpeed() {
        return this.downSpeed;
    }

    public long getDownloadedPieces() {
        return this.downloadedPieces;
    }

    public long getEta() {
        return this.eta;
    }

    public Map<String, TorrentFile> getFileMap() {
        TorrentFile[] torrentFileArr = this.files;
        int i2 = 0;
        if (torrentFileArr == null || torrentFileArr.length == 0) {
            return new HashMap(0);
        }
        HashMap hashMap = new HashMap(this.files.length);
        while (true) {
            TorrentFile[] torrentFileArr2 = this.files;
            if (i2 >= torrentFileArr2.length) {
                return hashMap;
            }
            TorrentFile torrentFile = torrentFileArr2[i2];
            hashMap.put(torrentFile.getFullpath(), torrentFile);
            i2++;
        }
    }

    public List<Priority> getFilePriorities() {
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null || torrentFileArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.files.length);
        for (TorrentFile torrentFile : this.files) {
            arrayList.add(torrentFile.getPriority());
        }
        return arrayList;
    }

    public String getFilePrioritiesText() {
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null || torrentFileArr.length == 0) {
            String str = this.filePriorities;
            return str == null ? "" : str;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            TorrentFile[] torrentFileArr2 = this.files;
            if (i2 >= torrentFileArr2.length) {
                return sb.toString();
            }
            sb.append(torrentFileArr2[i2].getPriority().swig());
            if (i2 < this.files.length - 1) {
                sb.append(",");
            }
            i2++;
        }
    }

    public Priority[] getFilePriorityArray() {
        int length;
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null || (length = torrentFileArr.length) == 0) {
            return null;
        }
        if (this.filePriorityArray == null) {
            this.filePriorityArray = new Priority[length];
            int i2 = 0;
            while (true) {
                TorrentFile[] torrentFileArr2 = this.files;
                if (i2 >= torrentFileArr2.length) {
                    break;
                }
                this.filePriorityArray[i2] = torrentFileArr2[i2].getPriority();
                i2++;
            }
        }
        return this.filePriorityArray;
    }

    public String getFileProgress() {
        return this.fileProgress;
    }

    public String getFileProgressText() {
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null || torrentFileArr.length == 0) {
            String str = this.fileProgress;
            return str == null ? "" : str;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            TorrentFile[] torrentFileArr2 = this.files;
            if (i2 >= torrentFileArr2.length) {
                return sb.toString();
            }
            sb.append(torrentFileArr2[i2].getDownloaded());
            if (i2 < this.files.length - 1) {
                sb.append(",");
            }
            i2++;
        }
    }

    public long getFileSettingsRevision() {
        return this.fileSettingsRevision;
    }

    public TorrentFile getFileUsingMap(String str) {
        if (this.files == null) {
            return null;
        }
        Map<String, TorrentFile> map = this.filesMap;
        if (map == null || map.size() != this.files.length) {
            Map<String, TorrentFile> map2 = this.filesMap;
            if (map2 == null) {
                this.filesMap = new HashMap(this.files.length);
            } else {
                map2.clear();
            }
            int i2 = 0;
            while (true) {
                TorrentFile[] torrentFileArr = this.files;
                if (i2 >= torrentFileArr.length) {
                    break;
                }
                TorrentFile torrentFile = torrentFileArr[i2];
                this.filesMap.put(torrentFile.getFullpath(), torrentFile);
                i2++;
            }
        }
        return this.filesMap.get(str);
    }

    public TorrentFile[] getFiles() {
        return this.files;
    }

    public Collection<TorrentFile> getFilesForFolderView(Comparator<TorrentFile> comparator) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Map<String, Map<String, FolderSelection>> map = this.cacheFolderView;
            if (map != null) {
                Iterator<Map<String, FolderSelection>> it = map.values().iterator();
                while (it.hasNext()) {
                    Iterator<FolderSelection> it2 = it.next().values().iterator();
                    while (it2.hasNext()) {
                        for (TorrentFile torrentFile : it2.next().getFiles()) {
                            linkedHashMap.put(torrentFile.getFullpath(), torrentFile);
                        }
                    }
                }
            }
            if (linkedHashMap.size() == 0) {
                return getFilesList(comparator);
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            arrayList.addAll(linkedHashMap.values());
            try {
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList, comparator);
                }
            } catch (Throwable unused) {
            }
            return arrayList;
        } catch (Throwable unused2) {
            return getFilesList(comparator);
        }
    }

    public List<TorrentFile> getFilesList(Comparator<TorrentFile> comparator) {
        if (this.files == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(this.files.length);
        Collections.addAll(arrayList, this.files);
        try {
            if (arrayList.size() > 0) {
                Collections.sort(arrayList, comparator);
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public List<TorrentFile> getFilesListForPath(String str, Comparator<TorrentFile> comparator) {
        int length;
        TorrentFile[] torrentFileArr;
        int i2;
        int i3;
        TorrentFile[] torrentFileArr2 = this.files;
        if (torrentFileArr2 == null || torrentFileArr2.length == 0) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(this.files.length);
        if (this.filesFolderView == null) {
            TorrentFile[] torrentFileArr3 = this.files;
            this.filesFolderView = (TorrentFile[]) Arrays.copyOf(torrentFileArr3, torrentFileArr3.length);
        }
        if (this.cacheFolderView == null) {
            this.cacheFolderView = new LinkedHashMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TorrentFile[] torrentFileArr4 = this.filesFolderView;
            int length2 = torrentFileArr4.length;
            int i4 = 0;
            while (i4 < length2) {
                TorrentFile torrentFile = torrentFileArr4[i4];
                String[] split = d43.m4251(torrentFile.getFullpath(), "/").split("/");
                int i5 = 0;
                while (true) {
                    length = split.length;
                    if (i5 >= length - 1) {
                        break;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i6 = 0; i6 <= i5; i6++) {
                        if (i6 != 0) {
                            sb.append("/");
                        }
                        sb.append(split[i6]);
                    }
                    String sb2 = sb.toString();
                    int i7 = i5 + 1;
                    String str2 = split[i7];
                    Map<String, FolderSelection> map = this.cacheFolderView.get(sb2);
                    if (map != null) {
                        FolderSelection folderSelection = map.get(str2);
                        if (folderSelection != null) {
                            folderSelection.add(torrentFile);
                            if (torrentFile.isSelected()) {
                                folderSelection.setSelectedOnly(true);
                            }
                            torrentFileArr = torrentFileArr4;
                            i2 = length2;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(torrentFile);
                            torrentFileArr = torrentFileArr4;
                            i2 = length2;
                            map.put(str2, new FolderSelection(torrentFile.isSelected(), i5 != length + (-2), torrentFile.getPriority(), arrayList2));
                        }
                        i3 = i4;
                    } else {
                        torrentFileArr = torrentFileArr4;
                        i2 = length2;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(torrentFile);
                        i3 = i4;
                        linkedHashMap2.put(str2, new FolderSelection(torrentFile.isSelected(), i5 != length + (-2), torrentFile.getPriority(), arrayList3));
                        this.cacheFolderView.put(sb2, linkedHashMap2);
                    }
                    i5 = i7;
                    torrentFileArr4 = torrentFileArr;
                    length2 = i2;
                    i4 = i3;
                }
                TorrentFile[] torrentFileArr5 = torrentFileArr4;
                int i8 = length2;
                int i9 = i4;
                String str3 = split[0];
                if (!d43.m4749(str3)) {
                    if (length > 1) {
                        FolderSelection folderSelection2 = (FolderSelection) linkedHashMap.get(str3);
                        if (folderSelection2 != null) {
                            folderSelection2.add(torrentFile);
                            if (torrentFile.isSelected()) {
                                folderSelection2.setSelectedOnly(true);
                            }
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(torrentFile);
                            linkedHashMap.put(str3, new FolderSelection(torrentFile.isSelected(), true, torrentFile.getPriority(), arrayList4));
                        }
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(torrentFile);
                        linkedHashMap.put(str3, new FolderSelection(torrentFile.isSelected(), false, torrentFile.getPriority(), arrayList5));
                    }
                }
                i4 = i9 + 1;
                torrentFileArr4 = torrentFileArr5;
                length2 = i8;
            }
            this.cacheFolderView.put("@@null@@", linkedHashMap);
        }
        Map<String, FolderSelection> map2 = this.cacheFolderView.get(d43.m4749(str) ? "@@null@@" : str);
        if (map2 != null) {
            for (Map.Entry<String, FolderSelection> entry : map2.entrySet()) {
                try {
                    if (!entry.getValue().isEmpty()) {
                        if (entry.getValue().isDir()) {
                            TorrentFile dir = new TorrentFile(-1, entry.getKey(), entry.getKey(), 0L, 0L, entry.getValue().getPriority()).setSelected(entry.getValue().isSelected()).setDir(true);
                            for (TorrentFile torrentFile2 : entry.getValue().getFiles()) {
                                if (torrentFile2.isSelected()) {
                                    dir.addDownloaded(torrentFile2.getDownloaded()).addSize(torrentFile2.getSize());
                                }
                            }
                            arrayList.add(dir);
                        } else {
                            arrayList.add(entry.getValue().getFirst().setDir(false));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        try {
            if (arrayList.size() <= 0) {
                return arrayList;
            }
            Collections.sort(arrayList, comparator);
            return arrayList;
        } catch (Throwable unused2) {
            return arrayList;
        }
    }

    public List<TorrentFile> getFilesListInitialFolderMode(Comparator<TorrentFile> comparator) {
        resetFolderView(getFilesList(comparator));
        return getFilesListForPath("", comparator);
    }

    public String getHash() {
        String str = this.hash;
        return str == null ? "" : str;
    }

    public long getLeechers() {
        return this.leechers;
    }

    public String[] getNewTrackers() {
        return this.newTrackers;
    }

    public String getNewTrackersText() {
        String[] strArr = this.newTrackers;
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            String[] strArr2 = this.newTrackers;
            if (i2 >= strArr2.length) {
                return sb.toString();
            }
            sb.append(strArr2[i2]);
            if (i2 < this.newTrackers.length - 1) {
                sb.append("~~~");
            }
            i2++;
        }
    }

    public int getNumberOfFiles() {
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null) {
            return 0;
        }
        return torrentFileArr.length;
    }

    public String getNumberOfFilesText() {
        TorrentFile[] torrentFileArr = this.files;
        if (torrentFileArr == null || torrentFileArr.length == 0) {
            return "0 (0)";
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            TorrentFile[] torrentFileArr2 = this.files;
            if (i2 >= torrentFileArr2.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(i3);
                sb.append(" (");
                return vs1.m9731(sb, this.files.length, ")");
            }
            if (torrentFileArr2[i2].getPriority() != Priority.IGNORE) {
                i3++;
            }
            i2++;
        }
    }

    public Peer[] getPeers() {
        return this.peers;
    }

    public List<Peer> getPeersList() {
        if (this.peers == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(this.peers.length);
        Collections.addAll(arrayList, this.peers);
        return arrayList;
    }

    public String getPieceInfo() {
        return this.downloadedPieces + "/" + this.totalPieces + " (" + d43.m4674(this.pieceSize, false) + ")";
    }

    public long getPieceSize() {
        return this.pieceSize;
    }

    public String getResumeFile() {
        return this.resumeFile;
    }

    public long getSeeders() {
        return this.seeders;
    }

    public long getSeedingTime() {
        return this.seedingTime;
    }

    public double getShareRatio() {
        return this.shareRatio;
    }

    public CharSequence getSpeedText(boolean z) {
        String str;
        if (z) {
            str = d43.m4673(this.upSpeed, null, 1, true, false).concat("/s<big>↑</big>");
        } else {
            str = d43.m4673(this.downSpeed, null, 1, true, false) + "/s<big>↓</big> " + d43.m4673(this.upSpeed, null, 1, true, false) + "/s<big>↑</big>";
        }
        return Html.fromHtml(str);
    }

    public long getTorrentCreationDate() {
        return this.torrentCreationDate;
    }

    public String getTorrentFile() {
        return this.torrentFile;
    }

    public long getTotalPieces() {
        return this.totalPieces;
    }

    public Tracker[] getTrackers() {
        return this.trackers;
    }

    public ArrayList<Tracker> getTrackersList() {
        if (this.trackers == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Tracker> arrayList = new ArrayList<>(this.trackers.length);
        Collections.addAll(arrayList, this.trackers);
        return arrayList;
    }

    public Tracker[] getTrackersWithDefaultTrackersIfRequiredCached(Context context) {
        if (!this.newTorrent || this.newTrackers != null || d43.m4567(context).m7902() == null) {
            this.trackersWithDefaultCache = null;
            return this.trackers;
        }
        Tracker[] trackerArr = this.trackersWithDefaultCache;
        if (trackerArr != null) {
            return trackerArr;
        }
        String[] m7902 = d43.m4567(context).m7902();
        Tracker[] trackerArr2 = this.trackers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(trackerArr2 == null ? m7902.length : trackerArr2.length + m7902.length);
        Tracker[] trackerArr3 = this.trackers;
        if (trackerArr3 != null) {
            for (Tracker tracker : trackerArr3) {
                linkedHashMap.put(tracker.getAnnounceUrl(), tracker);
            }
        }
        for (String str : m7902) {
            linkedHashMap.put(str, new Tracker(new AnnounceEntry(str)));
        }
        Tracker[] trackerArr4 = (Tracker[]) linkedHashMap.values().toArray(new Tracker[0]);
        this.trackersWithDefaultCache = trackerArr4;
        return trackerArr4;
    }

    public long getUpSpeed() {
        return this.upSpeed;
    }

    public long getUploaded() {
        return this.uploaded;
    }

    public boolean hasFiles() {
        TorrentFile[] torrentFileArr = this.files;
        return torrentFileArr != null && torrentFileArr.length > 0;
    }

    public boolean hasFolderCache() {
        Map<String, Map<String, FolderSelection>> map = this.cacheFolderView;
        return map != null && map.size() > 0;
    }

    public boolean isDirIsFolder() {
        try {
            TorrentFile[] torrentFileArr = this.files;
            if (torrentFileArr == null || torrentFileArr.length == 0) {
                return false;
            }
            for (TorrentFile torrentFile : torrentFileArr) {
                if (torrentFile.getFullpath() != null && torrentFile.getFullpath().contains("/")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean isDownloadingMetadata() {
        return this.downloadingMetadata;
    }

    public synchronized boolean isIgnoreResumeFile() {
        return this.ignoreResumeFile;
    }

    public boolean isKeepUserFileSettings() {
        return this.keepUserFileSettings;
    }

    public boolean isNewTorrent() {
        return this.newTorrent;
    }

    public boolean isSequential() {
        return this.sequential;
    }

    public synchronized boolean reconcileFileSettings(long j, String str, boolean z) {
        if (j != 0) {
            if (j == this.fileSettingsRevision && applyFilePriorities(str)) {
                this.sequential = z;
                this.keepUserFileSettings = false;
                resetFolderView();
                return true;
            }
        }
        return false;
    }

    public void resetFolderView() {
        try {
            Map<String, Map<String, FolderSelection>> map = this.cacheFolderView;
            if (map != null) {
                for (Map<String, FolderSelection> map2 : map.values()) {
                    try {
                        Iterator<FolderSelection> it = map2.values().iterator();
                        while (it.hasNext()) {
                            it.next().clear();
                        }
                        map2.clear();
                    } catch (Throwable unused) {
                    }
                }
                this.cacheFolderView.clear();
            }
            this.filesFolderView = null;
            this.cacheFolderView = null;
        } catch (Exception unused2) {
        }
    }

    public void resetFolderView(Collection<TorrentFile> collection) {
        try {
            reinitCahceFolderView(collection.size());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<TorrentFile> it = collection.iterator();
            while (it.hasNext()) {
                cacheFile(linkedHashMap, it.next());
            }
            this.cacheFolderView.put("@@null@@", linkedHashMap);
        } catch (Exception unused) {
        }
    }

    public void resetFolderView(TorrentFile[] torrentFileArr) {
        try {
            reinitCahceFolderView(torrentFileArr.length);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (TorrentFile torrentFile : torrentFileArr) {
                cacheFile(linkedHashMap, torrentFile);
            }
            this.cacheFolderView.put("@@null@@", linkedHashMap);
        } catch (Exception unused) {
        }
    }

    public void resetTrackerState() {
        Tracker[] trackerArr = this.trackers;
        if (trackerArr == null || trackerArr.length <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            Tracker[] trackerArr2 = this.trackers;
            if (i2 >= trackerArr2.length) {
                return;
            }
            Tracker tracker = trackerArr2[i2];
            tracker.setState(3 >>> (tracker.isNonTracker() ? 1 : 0));
            i2++;
        }
    }

    public void selectAllFiles(boolean z) {
        try {
            Iterator<Map<String, FolderSelection>> it = this.cacheFolderView.values().iterator();
            while (it.hasNext()) {
                try {
                    Iterator<FolderSelection> it2 = it.next().values().iterator();
                    while (it2.hasNext()) {
                        it2.next().setSelected(z);
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public void selectFiles(String str, TorrentFile torrentFile, boolean z) {
        FolderSelection folderSelection;
        try {
            Map<String, Map<String, FolderSelection>> map = this.cacheFolderView;
            if (map == null || map.size() == 0) {
                return;
            }
            if (torrentFile.isDir()) {
                torrentFile.setDownloaded(0L);
                torrentFile.setSize(0L);
            }
            String name = torrentFile.getName();
            String name2 = TextUtils.isEmpty(str) ? torrentFile.getName() : str + "/" + torrentFile.getName();
            String m4251 = d43.m4749(name2) ? "" : d43.m4251(name2, "/");
            String substring = m4251.contains("/") ? m4251.substring(0, m4251.lastIndexOf(47)) : "@@null@@";
            for (Map.Entry<String, Map<String, FolderSelection>> entry : this.cacheFolderView.entrySet()) {
                if (!entry.getKey().equals(name2)) {
                    if (!entry.getKey().startsWith(name2 + "/")) {
                        if (!d43.m4749(substring) && entry.getKey().equals(substring) && (folderSelection = entry.getValue().get(name)) != null) {
                            folderSelection.setSelected(z);
                            if (torrentFile.isDir() && folderSelection.isSelected()) {
                                torrentFile.addDownloaded(folderSelection.getDownloaded()).addSize(folderSelection.getSize());
                            }
                        }
                    }
                }
                Iterator<FolderSelection> it = entry.getValue().values().iterator();
                while (it.hasNext()) {
                    it.next().setSelected(z);
                }
            }
            if (substring.equals("@@null@@")) {
                return;
            }
            selectParents(m4251);
        } catch (Exception unused) {
        }
    }

    public void setActiveTime(long j) {
        this.activeTime = j;
    }

    public void setAvailability(double d) {
        this.availability = d;
    }

    public void setCheckingProgress(float f) {
        this.checkingProgress = f;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setConnectedLeechers(long j) {
        if (j < 0) {
            j = 0;
        }
        this.connectedLeechers = j;
    }

    public void setConnectedSeeders(long j) {
        this.connectedSeeders = j;
    }

    public void setDownSpeed(long j) {
        this.downSpeed = j;
    }

    public void setDownloadedPieces(long j) {
        this.downloadedPieces = j;
    }

    public void setDownloadingMetadata(boolean z) {
        this.downloadingMetadata = z;
    }

    public void setEta(long j) {
        this.eta = j;
    }

    public void setFilePriorities(String str) {
        this.filePriorities = str;
    }

    public void setFileProgress(String str) {
        this.fileProgress = str;
    }

    public void setFiles(TorrentFile[] torrentFileArr) {
        this.files = torrentFileArr;
        this.filePriorityArray = null;
    }

    public void setFilesFromTorrentInfo(TorrentInfo torrentInfo) {
        try {
            FileStorage files = torrentInfo.files();
            ArrayList arrayList = new ArrayList(files.numFiles());
            for (int i2 = 0; i2 < files.numFiles(); i2++) {
                arrayList.add(new TorrentFile(i2, files.fileName(i2), files.filePath(i2), 0L, files.fileSize(i2), Priority.NORMAL));
            }
            this.files = (TorrentFile[]) arrayList.toArray(new TorrentFile[0]);
            this.filePriorityArray = null;
        } catch (Throwable unused) {
        }
    }

    public void setHash(String str) {
        String absolutePath;
        this.hash = str == null ? str : str.toUpperCase(Locale.ROOT);
        this.torrentFile = d43.m4643(d43.f4112, str);
        Context context = d43.f4112;
        if (d43.m4749(str)) {
            absolutePath = "";
        } else {
            absolutePath = new File(context.getDir("resumes", 0), str.toUpperCase(Locale.ROOT) + ".fastresume").getAbsolutePath();
        }
        this.resumeFile = absolutePath;
    }

    public synchronized void setIgnoreResumeFile(boolean z) {
        this.ignoreResumeFile = z;
    }

    public synchronized void setKeepUserFileSettings(boolean z) {
        this.keepUserFileSettings = z;
        if (z) {
            this.fileSettingsRevision = FILE_EDIT_IDS.incrementAndGet();
        }
    }

    public void setLeechers(long j) {
        if (j < 0) {
            j = 0;
        }
        this.leechers = j;
    }

    public void setNewTorrent(boolean z) {
        this.newTorrent = z;
    }

    public void setNewTrackers(String[] strArr) {
        this.newTrackers = strArr;
    }

    public void setPeers(Peer[] peerArr) {
        this.peers = peerArr;
    }

    public void setPieceSize(long j) {
        this.pieceSize = j;
    }

    public void setPriorities(TorrentFile[] torrentFileArr) {
        this.filePriorityArray = null;
        if (torrentFileArr != null) {
            if (this.files == null) {
                this.files = (TorrentFile[]) Arrays.copyOf(torrentFileArr, torrentFileArr.length);
                return;
            }
            Map<String, TorrentFile> fileMap = getFileMap();
            for (TorrentFile torrentFile : torrentFileArr) {
                TorrentFile torrentFile2 = fileMap.get(torrentFile.getFullpath());
                if (torrentFile2 != null) {
                    torrentFile2.setPriority(torrentFile.getPriority());
                }
            }
            fileMap.clear();
        }
    }

    public void setPriority(String str, String str2, Priority priority) {
        FolderSelection folderSelection;
        try {
            Map<String, Map<String, FolderSelection>> map = this.cacheFolderView;
            if (map == null || map.size() == 0) {
                return;
            }
            String m4251 = d43.m4749(str) ? "" : d43.m4251(str, "/");
            String substring = m4251.contains("/") ? m4251.substring(0, m4251.lastIndexOf(47)) : "@@null@@";
            for (Map.Entry<String, Map<String, FolderSelection>> entry : this.cacheFolderView.entrySet()) {
                if (!entry.getKey().equals(str)) {
                    if (!entry.getKey().startsWith(str + "/")) {
                        if (!d43.m4749(substring) && entry.getKey().equals(substring) && (folderSelection = entry.getValue().get(str2)) != null) {
                            folderSelection.setPriority(priority);
                        }
                    }
                }
                Iterator<FolderSelection> it = entry.getValue().values().iterator();
                while (it.hasNext()) {
                    it.next().setPriority(priority);
                }
            }
        } catch (Exception unused) {
        }
    }

    public void setResumeFile(String str) {
        this.resumeFile = str;
    }

    public void setSeeders(long j) {
        this.seeders = j;
    }

    public void setSeedingTime(long j) {
        this.seedingTime = j;
    }

    public void setSequential(boolean z) {
        this.sequential = z;
    }

    public void setShareRatio(double d) {
        this.shareRatio = d;
    }

    public void setTorrentCreationDate(long j) {
        this.torrentCreationDate = j;
    }

    public void setTorrentFile(String str) {
        this.torrentFile = str;
    }

    public void setTotalPieces(long j) {
        this.totalPieces = j;
    }

    public void setTrackers(List<AnnounceEntry> list) {
        if (list == null) {
            this.trackers = null;
            return;
        }
        this.trackers = new Tracker[list.size()];
        int i2 = 0;
        while (true) {
            Tracker[] trackerArr = this.trackers;
            if (i2 >= trackerArr.length) {
                return;
            }
            trackerArr[i2] = new Tracker(list.get(i2).url(), 3, "");
            i2++;
        }
    }

    public void setTrackers(Tracker[] trackerArr) {
        this.trackers = trackerArr;
    }

    public void setUpSpeed(long j) {
        this.upSpeed = j;
    }

    public void setUploaded(long j) {
        this.uploaded = j;
    }

    public synchronized boolean takeIgnoreResumeFile() {
        boolean z;
        z = this.ignoreResumeFile;
        this.ignoreResumeFile = false;
        return z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.newTorrent ? (byte) 1 : (byte) 0);
        parcel.writeString(this.hash);
        parcel.writeString(this.torrentFile);
        parcel.writeString(this.resumeFile);
        parcel.writeByte(this.ignoreResumeFile ? (byte) 1 : (byte) 0);
        parcel.writeString(this.comment);
        parcel.writeByte(this.sequential ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.torrentCreationDate);
        parcel.writeLong(this.downSpeed);
        parcel.writeLong(this.upSpeed);
        parcel.writeLong(this.uploaded);
        parcel.writeLong(this.eta);
        parcel.writeLong(this.leechers);
        parcel.writeLong(this.seeders);
        parcel.writeLong(this.connectedLeechers);
        parcel.writeLong(this.connectedSeeders);
        parcel.writeDouble(this.shareRatio);
        parcel.writeLong(this.activeTime);
        parcel.writeFloat(this.checkingProgress);
        parcel.writeLong(this.seedingTime);
        parcel.writeDouble(this.availability);
        parcel.writeLong(this.totalPieces);
        parcel.writeLong(this.pieceSize);
        parcel.writeLong(this.downloadedPieces);
        parcel.writeByte(this.downloadingMetadata ? (byte) 1 : (byte) 0);
        parcel.writeString(this.filePriorities);
        parcel.writeString(this.fileProgress);
        parcel.writeTypedArray(this.files, i2);
        parcel.writeTypedArray(this.trackers, i2);
        parcel.writeStringArray(this.newTrackers);
        parcel.writeTypedArray(this.peers, i2);
    }
}
