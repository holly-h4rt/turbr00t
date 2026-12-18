package com.frostwire.jlibtorrent.swig;

import i.ab2;
import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class block_info {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class block_state_t {
        public static final block_state_t finished;
        public static final block_state_t none;
        public static final block_state_t requested;
        private static int swigNext;
        private static block_state_t[] swigValues;
        public static final block_state_t writing;
        private final String swigName;
        private final int swigValue;

        static {
            block_state_t block_state_tVar = new block_state_t("none");
            none = block_state_tVar;
            block_state_t block_state_tVar2 = new block_state_t("requested");
            requested = block_state_tVar2;
            block_state_t block_state_tVar3 = new block_state_t("writing");
            writing = block_state_tVar3;
            block_state_t block_state_tVar4 = new block_state_t("finished");
            finished = block_state_tVar4;
            swigValues = new block_state_t[]{block_state_tVar, block_state_tVar2, block_state_tVar3, block_state_tVar4};
            swigNext = 0;
        }

        private block_state_t(String str) {
            this.swigName = str;
            int i2 = swigNext;
            swigNext = i2 + 1;
            this.swigValue = i2;
        }

        private block_state_t(String str, int i2) {
            this.swigName = str;
            this.swigValue = i2;
            swigNext = i2 + 1;
        }

        private block_state_t(String str, block_state_t block_state_tVar) {
            this.swigName = str;
            int i2 = block_state_tVar.swigValue;
            this.swigValue = i2;
            swigNext = i2 + 1;
        }

        public static block_state_t swigToEnum(int i2) {
            block_state_t[] block_state_tVarArr = swigValues;
            if (i2 < block_state_tVarArr.length && i2 >= 0) {
                block_state_t block_state_tVar = block_state_tVarArr[i2];
                if (block_state_tVar.swigValue == i2) {
                    return block_state_tVar;
                }
            }
            int i3 = 0;
            while (true) {
                block_state_t[] block_state_tVarArr2 = swigValues;
                if (i3 >= block_state_tVarArr2.length) {
                    ab2.AnonymousClass0.m(block_state_t.class, "No enum ", " with value ", i2);
                    return null;
                }
                block_state_t block_state_tVar2 = block_state_tVarArr2[i3];
                if (block_state_tVar2.swigValue == i2) {
                    return block_state_tVar2;
                }
                i3++;
            }
        }

        public final int swigValue() {
            return this.swigValue;
        }

        public String toString() {
            return this.swigName;
        }
    }

    public block_info() {
        this(libtorrent_jni.new_block_info(), true);
    }

    public block_info(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public static long getCPtr(block_info block_infoVar) {
        if (block_infoVar == null) {
            return 0L;
        }
        return block_infoVar.swigCPtr;
    }

    public static long swigRelease(block_info block_infoVar) {
        if (block_infoVar == null) {
            return 0L;
        }
        if (!block_infoVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = block_infoVar.swigCPtr;
        block_infoVar.swigCMemOwn = false;
        block_infoVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_block_info(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public long getBlock_size() {
        return libtorrent_jni.block_info_block_size_get(this.swigCPtr, this);
    }

    public long getBytes_progress() {
        return libtorrent_jni.block_info_bytes_progress_get(this.swigCPtr, this);
    }

    public long getNum_peers() {
        return libtorrent_jni.block_info_num_peers_get(this.swigCPtr, this);
    }

    public long getState() {
        return libtorrent_jni.block_info_state_get(this.swigCPtr, this);
    }

    public tcp_endpoint peer() {
        return new tcp_endpoint(libtorrent_jni.block_info_peer(this.swigCPtr, this), true);
    }

    public void setBlock_size(long j) {
        libtorrent_jni.block_info_block_size_set(this.swigCPtr, this, j);
    }

    public void setBytes_progress(long j) {
        libtorrent_jni.block_info_bytes_progress_set(this.swigCPtr, this, j);
    }

    public void setNum_peers(long j) {
        libtorrent_jni.block_info_num_peers_set(this.swigCPtr, this, j);
    }

    public void setState(long j) {
        libtorrent_jni.block_info_state_set(this.swigCPtr, this, j);
    }
}
