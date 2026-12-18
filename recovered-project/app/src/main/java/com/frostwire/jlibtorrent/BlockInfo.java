package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.block_info;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class BlockInfo {
    private final block_info b;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum BlockState {
        NONE(block_info.block_state_t.none.swigValue()),
        REQUESTED(block_info.block_state_t.requested.swigValue()),
        WRITING(block_info.block_state_t.writing.swigValue()),
        FINISHED(block_info.block_state_t.finished.swigValue()),
        UNKNOWN(-1);

        private final int swigValue;

        BlockState(int i2) {
            this.swigValue = i2;
        }

        public static BlockState fromSwig(int i2) {
            for (BlockState blockState : (BlockState[]) BlockState.class.getEnumConstants()) {
                if (blockState.swig() == i2) {
                    return blockState;
                }
            }
            return UNKNOWN;
        }

        public int swig() {
            return this.swigValue;
        }
    }

    public BlockInfo(block_info block_infoVar) {
        this.b = block_infoVar;
    }

    public int blockSize() {
        return (int) this.b.getBlock_size();
    }

    public int bytesProgress() {
        return (int) this.b.getBytes_progress();
    }

    public int numPeers() {
        return (int) this.b.getNum_peers();
    }

    public TcpEndpoint peer() {
        return new TcpEndpoint(this.b.peer());
    }

    public BlockState state() {
        return BlockState.fromSwig((int) this.b.getState());
    }

    public block_info swig() {
        return this.b;
    }
}
