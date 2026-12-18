package com.frostwire.jlibtorrent;

import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class PiecesTracker {
    private final boolean[] complete;
    private final int[][] files;
    private final int numFiles;
    private final int numPieces;
    private final long[][] sizes;

    public PiecesTracker(TorrentInfo torrentInfo) {
        int numFiles = torrentInfo.numFiles();
        this.numFiles = numFiles;
        int numPieces = torrentInfo.numPieces();
        this.numPieces = numPieces;
        this.files = new int[numFiles];
        this.sizes = new long[numFiles];
        this.complete = new boolean[numPieces];
        FileStorage files = torrentInfo.files();
        for (int i2 = 0; i2 < this.numFiles; i2++) {
            long fileSize = files.fileSize(i2);
            int piece = torrentInfo.mapFile(i2, 0L, 1).piece();
            int piece2 = torrentInfo.mapFile(i2, fileSize - 1, 1).piece();
            int i3 = (piece2 - piece) + 1;
            this.files[i2] = new int[i3];
            this.sizes[i2] = new long[i3];
            for (int i4 = piece; i4 <= piece2; i4++) {
                int i5 = i4 - piece;
                this.files[i2][i5] = i4;
                Iterator<FileSlice> it = torrentInfo.mapBlock(i4, 0L, torrentInfo.pieceSize(i4)).iterator();
                while (it.hasNext()) {
                    FileSlice next = it.next();
                    if (next.fileIndex() == i2) {
                        this.sizes[i2][i5] = next.size();
                    }
                }
            }
        }
    }

    public long getSequentialDownloadedBytes(int i2) {
        int[] iArr = this.files[i2];
        long j = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (!this.complete[iArr[i3]]) {
                break;
            }
            j += this.sizes[i2][i3];
        }
        return j;
    }

    public int getSequentialDownloadedPieces(int i2) {
        int i3 = 0;
        for (int i4 : this.files[i2]) {
            if (!this.complete[i4]) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public boolean isComplete(int i2) {
        return this.complete[i2];
    }

    public int numFiles() {
        return this.numFiles;
    }

    public int numPieces() {
        return this.numPieces;
    }

    public void setComplete(int i2, boolean z) {
        this.complete[i2] = z;
    }
}
