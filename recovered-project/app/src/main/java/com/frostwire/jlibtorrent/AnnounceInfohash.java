package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.announce_infohash;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AnnounceInfohash {
    private final announce_infohash swig;

    public AnnounceInfohash(announce_infohash announce_infohashVar) {
        this.swig = announce_infohashVar;
    }

    public short fails() {
        return this.swig.getFails();
    }

    public boolean isWorking() {
        return this.swig.getFails() == 0;
    }

    public String message() {
        return this.swig.getMessage();
    }

    public boolean updating() {
        return this.swig.getUpdating();
    }
}
