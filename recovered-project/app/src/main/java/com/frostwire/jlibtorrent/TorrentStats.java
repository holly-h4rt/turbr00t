package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.TorrentStatus;
import com.frostwire.jlibtorrent.swig.torrent_status;
import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TorrentStats {
    private long allTimeDownload;
    private long allTimeUpload;
    private int downloadPayloadRate;
    private int downloadRate;
    private final IntSeries downloadRateSeries;
    private final Sha1Hash ih;
    private boolean isFinished;
    private boolean isPaused;
    private boolean isSeeding;
    private boolean isSequentialDownload;
    private int listPeers;
    private int listSeeds;
    private final int maxSamples;
    private boolean needSaveResume;
    private int numConnections;
    private int numPeers;
    private int numPieces;
    private int numSeeds;
    private float progress;
    private int progressPpm;
    private TorrentStatus.State state;
    private final IntSeries time;
    private long totalDone;
    private long totalDownload;
    private long totalPayloadDownload;
    private long totalPayloadUpload;
    private long totalUpload;
    private long totalWanted;
    private long totalWantedDone;
    private int uploadPayloadRate;
    private int uploadRate;
    private final IntSeries uploadRateSeries;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum SeriesMetric {
        TIME,
        DOWNLOAD_RATE,
        UPLOAD_RATE
    }

    public TorrentStats(Sha1Hash sha1Hash, int i2) {
        this.ih = sha1Hash.m2730clone();
        this.maxSamples = i2;
        this.time = new IntSeries(i2);
        this.downloadRateSeries = new IntSeries(i2);
        this.uploadRateSeries = new IntSeries(i2);
    }

    public long allTimeDownload() {
        return this.allTimeDownload;
    }

    public long allTimeUpload() {
        return this.allTimeUpload;
    }

    public int downloadPayloadRate() {
        return this.downloadPayloadRate;
    }

    public int downloadRate() {
        return this.downloadRate;
    }

    public boolean isFinished() {
        return this.isFinished;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public boolean isSeeding() {
        return this.isSeeding;
    }

    public boolean isSequentialDownload() {
        return this.isSequentialDownload;
    }

    public long last(SeriesMetric seriesMetric) {
        return series(seriesMetric).last();
    }

    public int listPeers() {
        return this.listPeers;
    }

    public int listSeeds() {
        return this.listSeeds;
    }

    public int maxSamples() {
        return this.maxSamples;
    }

    public boolean needSaveResume() {
        return this.needSaveResume;
    }

    public int numConnections() {
        return this.numConnections;
    }

    public int numPeers() {
        return this.numPeers;
    }

    public int numPieces() {
        return this.numPieces;
    }

    public int numSeeds() {
        return this.numSeeds;
    }

    public float progress() {
        return this.progress;
    }

    public int progressPpm() {
        return this.progressPpm;
    }

    public IntSeries series(SeriesMetric seriesMetric) {
        int ordinal = seriesMetric.ordinal();
        if (ordinal == 0) {
            return this.time;
        }
        if (ordinal == 1) {
            return this.downloadRateSeries;
        }
        if (ordinal == 2) {
            return this.uploadRateSeries;
        }
        jw0.m6358("metric type not supported");
        return null;
    }

    public TorrentStatus.State state() {
        return this.state;
    }

    public long totalDone() {
        return this.totalDone;
    }

    public long totalDownload() {
        return this.totalDownload;
    }

    public long totalPayloadDownload() {
        return this.totalPayloadDownload;
    }

    public long totalPayloadUpload() {
        return this.totalPayloadUpload;
    }

    public long totalUpload() {
        return this.totalUpload;
    }

    public long totalWanted() {
        return this.totalWanted;
    }

    public long totalWantedDone() {
        return this.totalWantedDone;
    }

    public void update(TorrentStatus torrentStatus) {
        if (this.ih.equals(torrentStatus.infoHash())) {
            this.time.add(System.currentTimeMillis());
            torrent_status swig = torrentStatus.swig();
            this.downloadRateSeries.add(swig.getDownload_rate());
            this.uploadRateSeries.add(swig.getUpload_rate());
            this.totalDownload = swig.getTotal_download();
            this.totalUpload = swig.getTotal_upload();
            this.totalPayloadDownload = swig.getTotal_payload_download();
            this.totalPayloadUpload = swig.getTotal_payload_upload();
            this.totalDone = swig.getTotal_done();
            this.totalWantedDone = swig.getTotal_wanted_done();
            this.totalWanted = swig.getTotal_wanted();
            this.allTimeUpload = swig.getAll_time_upload();
            this.allTimeDownload = swig.getAll_time_download();
            this.progress = swig.getProgress();
            this.progressPpm = swig.getProgress_ppm();
            this.downloadRate = swig.getDownload_rate();
            this.uploadRate = swig.getUpload_rate();
            this.downloadPayloadRate = swig.getDownload_payload_rate();
            this.uploadPayloadRate = swig.getUpload_payload_rate();
            this.numSeeds = swig.getNum_seeds();
            this.numPeers = swig.getNum_peers();
            this.listSeeds = swig.getList_seeds();
            this.listPeers = swig.getList_peers();
            this.numPieces = swig.getNum_pieces();
            this.numConnections = swig.getNum_connections();
            this.state = torrentStatus.state();
            this.needSaveResume = swig.getNeed_save_resume();
            this.isPaused = swig.getFlags().and_(TorrentFlags.PAUSED).nonZero();
            this.isSequentialDownload = swig.getFlags().and_(TorrentFlags.SEQUENTIAL_DOWNLOAD).nonZero();
            this.isSeeding = swig.getIs_seeding();
            this.isFinished = swig.getIs_finished();
        }
    }

    public int uploadPayloadRate() {
        return this.uploadPayloadRate;
    }

    public int uploadRate() {
        return this.uploadRate;
    }
}
