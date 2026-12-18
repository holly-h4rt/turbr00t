package com.frostwire.jlibtorrent.alerts;

import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.file_progress_alert;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileProgressAlert extends TorrentAlert<file_progress_alert> {
    public FileProgressAlert(file_progress_alert file_progress_alertVar) {
        super(file_progress_alertVar);
    }

    public long[] getFiles() {
        return Vectors.int64_vector2longs(((file_progress_alert) this.alert).get_files());
    }
}
