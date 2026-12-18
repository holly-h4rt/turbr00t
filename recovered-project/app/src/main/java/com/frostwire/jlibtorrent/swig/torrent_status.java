package com.frostwire.jlibtorrent.swig;

import i.ab2;
import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class torrent_status {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class state_t {
        public static final state_t checking_files;
        public static final state_t checking_resume_data;
        public static final state_t downloading;
        public static final state_t downloading_metadata;
        public static final state_t finished;
        public static final state_t seeding;
        private static int swigNext;
        private static state_t[] swigValues;
        private final String swigName;
        private final int swigValue;

        static {
            state_t state_tVar = new state_t("checking_files", libtorrent_jni.torrent_status_checking_files_get());
            checking_files = state_tVar;
            state_t state_tVar2 = new state_t("downloading_metadata", libtorrent_jni.torrent_status_downloading_metadata_get());
            downloading_metadata = state_tVar2;
            state_t state_tVar3 = new state_t("downloading", libtorrent_jni.torrent_status_downloading_get());
            downloading = state_tVar3;
            state_t state_tVar4 = new state_t("finished", libtorrent_jni.torrent_status_finished_get());
            finished = state_tVar4;
            state_t state_tVar5 = new state_t("seeding", libtorrent_jni.torrent_status_seeding_get());
            seeding = state_tVar5;
            state_t state_tVar6 = new state_t("checking_resume_data", libtorrent_jni.torrent_status_checking_resume_data_get());
            checking_resume_data = state_tVar6;
            swigValues = new state_t[]{state_tVar, state_tVar2, state_tVar3, state_tVar4, state_tVar5, state_tVar6};
            swigNext = 0;
        }

        private state_t(String str) {
            this.swigName = str;
            int i2 = swigNext;
            swigNext = i2 + 1;
            this.swigValue = i2;
        }

        private state_t(String str, int i2) {
            this.swigName = str;
            this.swigValue = i2;
            swigNext = i2 + 1;
        }

        private state_t(String str, state_t state_tVar) {
            this.swigName = str;
            int i2 = state_tVar.swigValue;
            this.swigValue = i2;
            swigNext = i2 + 1;
        }

        public static state_t swigToEnum(int i2) {
            state_t[] state_tVarArr = swigValues;
            if (i2 < state_tVarArr.length && i2 >= 0) {
                state_t state_tVar = state_tVarArr[i2];
                if (state_tVar.swigValue == i2) {
                    return state_tVar;
                }
            }
            int i3 = 0;
            while (true) {
                state_t[] state_tVarArr2 = swigValues;
                if (i3 >= state_tVarArr2.length) {
                    ab2.AnonymousClass0.m(state_t.class, "No enum ", " with value ", i2);
                    return null;
                }
                state_t state_tVar2 = state_tVarArr2[i3];
                if (state_tVar2.swigValue == i2) {
                    return state_tVar2;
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

    public torrent_status() {
        this(libtorrent_jni.new_torrent_status__SWIG_0(), true);
    }

    public torrent_status(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public torrent_status(torrent_status torrent_statusVar) {
        this(libtorrent_jni.new_torrent_status__SWIG_1(getCPtr(torrent_statusVar), torrent_statusVar), true);
    }

    public static long getCPtr(torrent_status torrent_statusVar) {
        if (torrent_statusVar == null) {
            return 0L;
        }
        return torrent_statusVar.swigCPtr;
    }

    public static int getError_file_exception() {
        return libtorrent_jni.torrent_status_error_file_exception_get();
    }

    public static int getError_file_metadata() {
        return libtorrent_jni.torrent_status_error_file_metadata_get();
    }

    public static int getError_file_none() {
        return libtorrent_jni.torrent_status_error_file_none_get();
    }

    public static int getError_file_partfile() {
        return libtorrent_jni.torrent_status_error_file_partfile_get();
    }

    public static int getError_file_ssl_ctx() {
        return libtorrent_jni.torrent_status_error_file_ssl_ctx_get();
    }

    public static long swigRelease(torrent_status torrent_statusVar) {
        if (torrent_statusVar == null) {
            return 0L;
        }
        if (!torrent_statusVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = torrent_statusVar.swigCPtr;
        torrent_statusVar.swigCMemOwn = false;
        torrent_statusVar.delete();
        return j;
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_torrent_status(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public long getAdded_time() {
        return libtorrent_jni.torrent_status_added_time_get(this.swigCPtr, this);
    }

    public long getAll_time_download() {
        return libtorrent_jni.torrent_status_all_time_download_get(this.swigCPtr, this);
    }

    public long getAll_time_upload() {
        return libtorrent_jni.torrent_status_all_time_upload_get(this.swigCPtr, this);
    }

    public boolean getAnnouncing_to_dht() {
        return libtorrent_jni.torrent_status_announcing_to_dht_get(this.swigCPtr, this);
    }

    public boolean getAnnouncing_to_lsd() {
        return libtorrent_jni.torrent_status_announcing_to_lsd_get(this.swigCPtr, this);
    }

    public boolean getAnnouncing_to_trackers() {
        return libtorrent_jni.torrent_status_announcing_to_trackers_get(this.swigCPtr, this);
    }

    public int getBlock_size() {
        return libtorrent_jni.torrent_status_block_size_get(this.swigCPtr, this);
    }

    public long getCompleted_time() {
        return libtorrent_jni.torrent_status_completed_time_get(this.swigCPtr, this);
    }

    public int getConnect_candidates() {
        return libtorrent_jni.torrent_status_connect_candidates_get(this.swigCPtr, this);
    }

    public int getConnections_limit() {
        return libtorrent_jni.torrent_status_connections_limit_get(this.swigCPtr, this);
    }

    public String getCurrent_tracker() {
        return libtorrent_jni.torrent_status_current_tracker_get(this.swigCPtr, this);
    }

    public float getDistributed_copies() {
        return libtorrent_jni.torrent_status_distributed_copies_get(this.swigCPtr, this);
    }

    public int getDistributed_fraction() {
        return libtorrent_jni.torrent_status_distributed_fraction_get(this.swigCPtr, this);
    }

    public int getDistributed_full_copies() {
        return libtorrent_jni.torrent_status_distributed_full_copies_get(this.swigCPtr, this);
    }

    public int getDown_bandwidth_queue() {
        return libtorrent_jni.torrent_status_down_bandwidth_queue_get(this.swigCPtr, this);
    }

    public int getDownload_payload_rate() {
        return libtorrent_jni.torrent_status_download_payload_rate_get(this.swigCPtr, this);
    }

    public int getDownload_rate() {
        return libtorrent_jni.torrent_status_download_rate_get(this.swigCPtr, this);
    }

    public error_code getErrc() {
        long j = libtorrent_jni.torrent_status_errc_get(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new error_code(j, false);
    }

    public int getError_file() {
        return libtorrent_jni.torrent_status_error_file_get(this.swigCPtr, this);
    }

    public torrent_flags_t getFlags() {
        long j = libtorrent_jni.torrent_status_flags_get(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new torrent_flags_t(j, false);
    }

    public torrent_handle getHandle() {
        long j = libtorrent_jni.torrent_status_handle_get(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new torrent_handle(j, false);
    }

    public boolean getHas_incoming() {
        return libtorrent_jni.torrent_status_has_incoming_get(this.swigCPtr, this);
    }

    public boolean getHas_metadata() {
        return libtorrent_jni.torrent_status_has_metadata_get(this.swigCPtr, this);
    }

    public info_hash_t getInfo_hashes() {
        long j = libtorrent_jni.torrent_status_info_hashes_get(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new info_hash_t(j, false);
    }

    public boolean getIs_finished() {
        return libtorrent_jni.torrent_status_is_finished_get(this.swigCPtr, this);
    }

    public boolean getIs_seeding() {
        return libtorrent_jni.torrent_status_is_seeding_get(this.swigCPtr, this);
    }

    public long getLast_seen_complete() {
        return libtorrent_jni.torrent_status_last_seen_complete_get(this.swigCPtr, this);
    }

    public int getList_peers() {
        return libtorrent_jni.torrent_status_list_peers_get(this.swigCPtr, this);
    }

    public int getList_seeds() {
        return libtorrent_jni.torrent_status_list_seeds_get(this.swigCPtr, this);
    }

    public boolean getMoving_storage() {
        return libtorrent_jni.torrent_status_moving_storage_get(this.swigCPtr, this);
    }

    public String getName() {
        return libtorrent_jni.torrent_status_name_get(this.swigCPtr, this);
    }

    public boolean getNeed_save_resume() {
        return libtorrent_jni.torrent_status_need_save_resume_get(this.swigCPtr, this);
    }

    public int getNum_complete() {
        return libtorrent_jni.torrent_status_num_complete_get(this.swigCPtr, this);
    }

    public int getNum_connections() {
        return libtorrent_jni.torrent_status_num_connections_get(this.swigCPtr, this);
    }

    public int getNum_incomplete() {
        return libtorrent_jni.torrent_status_num_incomplete_get(this.swigCPtr, this);
    }

    public int getNum_peers() {
        return libtorrent_jni.torrent_status_num_peers_get(this.swigCPtr, this);
    }

    public int getNum_pieces() {
        return libtorrent_jni.torrent_status_num_pieces_get(this.swigCPtr, this);
    }

    public int getNum_seeds() {
        return libtorrent_jni.torrent_status_num_seeds_get(this.swigCPtr, this);
    }

    public int getNum_uploads() {
        return libtorrent_jni.torrent_status_num_uploads_get(this.swigCPtr, this);
    }

    public float getProgress() {
        return libtorrent_jni.torrent_status_progress_get(this.swigCPtr, this);
    }

    public int getProgress_ppm() {
        return libtorrent_jni.torrent_status_progress_ppm_get(this.swigCPtr, this);
    }

    public String getSave_path() {
        return libtorrent_jni.torrent_status_save_path_get(this.swigCPtr, this);
    }

    public int getSeed_rank() {
        return libtorrent_jni.torrent_status_seed_rank_get(this.swigCPtr, this);
    }

    public state_t getState() {
        return state_t.swigToEnum(libtorrent_jni.torrent_status_state_get(this.swigCPtr, this));
    }

    public storage_mode_t getStorage_mode() {
        return storage_mode_t.swigToEnum(libtorrent_jni.torrent_status_storage_mode_get(this.swigCPtr, this));
    }

    public long getTotal() {
        return libtorrent_jni.torrent_status_total_get(this.swigCPtr, this);
    }

    public long getTotal_done() {
        return libtorrent_jni.torrent_status_total_done_get(this.swigCPtr, this);
    }

    public long getTotal_download() {
        return libtorrent_jni.torrent_status_total_download_get(this.swigCPtr, this);
    }

    public long getTotal_failed_bytes() {
        return libtorrent_jni.torrent_status_total_failed_bytes_get(this.swigCPtr, this);
    }

    public long getTotal_payload_download() {
        return libtorrent_jni.torrent_status_total_payload_download_get(this.swigCPtr, this);
    }

    public long getTotal_payload_upload() {
        return libtorrent_jni.torrent_status_total_payload_upload_get(this.swigCPtr, this);
    }

    public long getTotal_redundant_bytes() {
        return libtorrent_jni.torrent_status_total_redundant_bytes_get(this.swigCPtr, this);
    }

    public long getTotal_upload() {
        return libtorrent_jni.torrent_status_total_upload_get(this.swigCPtr, this);
    }

    public long getTotal_wanted() {
        return libtorrent_jni.torrent_status_total_wanted_get(this.swigCPtr, this);
    }

    public long getTotal_wanted_done() {
        return libtorrent_jni.torrent_status_total_wanted_done_get(this.swigCPtr, this);
    }

    public int getUp_bandwidth_queue() {
        return libtorrent_jni.torrent_status_up_bandwidth_queue_get(this.swigCPtr, this);
    }

    public int getUpload_payload_rate() {
        return libtorrent_jni.torrent_status_upload_payload_rate_get(this.swigCPtr, this);
    }

    public int getUpload_rate() {
        return libtorrent_jni.torrent_status_upload_rate_get(this.swigCPtr, this);
    }

    public int getUploads_limit() {
        return libtorrent_jni.torrent_status_uploads_limit_get(this.swigCPtr, this);
    }

    public long get_active_duration() {
        return libtorrent_jni.torrent_status_get_active_duration(this.swigCPtr, this);
    }

    public long get_finished_duration() {
        return libtorrent_jni.torrent_status_get_finished_duration(this.swigCPtr, this);
    }

    public long get_last_download() {
        return libtorrent_jni.torrent_status_get_last_download(this.swigCPtr, this);
    }

    public long get_last_upload() {
        return libtorrent_jni.torrent_status_get_last_upload(this.swigCPtr, this);
    }

    public long get_next_announce() {
        return libtorrent_jni.torrent_status_get_next_announce(this.swigCPtr, this);
    }

    public bitfield get_pieces() {
        return new bitfield(libtorrent_jni.torrent_status_get_pieces(this.swigCPtr, this), true);
    }

    public int get_queue_position() {
        return libtorrent_jni.torrent_status_get_queue_position(this.swigCPtr, this);
    }

    public long get_seeding_duration() {
        return libtorrent_jni.torrent_status_get_seeding_duration(this.swigCPtr, this);
    }

    public bitfield get_verified_pieces() {
        return new bitfield(libtorrent_jni.torrent_status_get_verified_pieces(this.swigCPtr, this), true);
    }

    public boolean op_eq(torrent_status torrent_statusVar) {
        return libtorrent_jni.torrent_status_op_eq(this.swigCPtr, this, getCPtr(torrent_statusVar), torrent_statusVar);
    }

    public void setAdded_time(long j) {
        libtorrent_jni.torrent_status_added_time_set(this.swigCPtr, this, j);
    }

    public void setAll_time_download(long j) {
        libtorrent_jni.torrent_status_all_time_download_set(this.swigCPtr, this, j);
    }

    public void setAll_time_upload(long j) {
        libtorrent_jni.torrent_status_all_time_upload_set(this.swigCPtr, this, j);
    }

    public void setAnnouncing_to_dht(boolean z) {
        libtorrent_jni.torrent_status_announcing_to_dht_set(this.swigCPtr, this, z);
    }

    public void setAnnouncing_to_lsd(boolean z) {
        libtorrent_jni.torrent_status_announcing_to_lsd_set(this.swigCPtr, this, z);
    }

    public void setAnnouncing_to_trackers(boolean z) {
        libtorrent_jni.torrent_status_announcing_to_trackers_set(this.swigCPtr, this, z);
    }

    public void setBlock_size(int i2) {
        libtorrent_jni.torrent_status_block_size_set(this.swigCPtr, this, i2);
    }

    public void setCompleted_time(long j) {
        libtorrent_jni.torrent_status_completed_time_set(this.swigCPtr, this, j);
    }

    public void setConnect_candidates(int i2) {
        libtorrent_jni.torrent_status_connect_candidates_set(this.swigCPtr, this, i2);
    }

    public void setConnections_limit(int i2) {
        libtorrent_jni.torrent_status_connections_limit_set(this.swigCPtr, this, i2);
    }

    public void setCurrent_tracker(String str) {
        libtorrent_jni.torrent_status_current_tracker_set(this.swigCPtr, this, str);
    }

    public void setDistributed_copies(float f) {
        libtorrent_jni.torrent_status_distributed_copies_set(this.swigCPtr, this, f);
    }

    public void setDistributed_fraction(int i2) {
        libtorrent_jni.torrent_status_distributed_fraction_set(this.swigCPtr, this, i2);
    }

    public void setDistributed_full_copies(int i2) {
        libtorrent_jni.torrent_status_distributed_full_copies_set(this.swigCPtr, this, i2);
    }

    public void setDown_bandwidth_queue(int i2) {
        libtorrent_jni.torrent_status_down_bandwidth_queue_set(this.swigCPtr, this, i2);
    }

    public void setDownload_payload_rate(int i2) {
        libtorrent_jni.torrent_status_download_payload_rate_set(this.swigCPtr, this, i2);
    }

    public void setDownload_rate(int i2) {
        libtorrent_jni.torrent_status_download_rate_set(this.swigCPtr, this, i2);
    }

    public void setErrc(error_code error_codeVar) {
        libtorrent_jni.torrent_status_errc_set(this.swigCPtr, this, error_code.getCPtr(error_codeVar), error_codeVar);
    }

    public void setError_file(int i2) {
        libtorrent_jni.torrent_status_error_file_set(this.swigCPtr, this, i2);
    }

    public void setFlags(torrent_flags_t torrent_flags_tVar) {
        libtorrent_jni.torrent_status_flags_set(this.swigCPtr, this, torrent_flags_t.getCPtr(torrent_flags_tVar), torrent_flags_tVar);
    }

    public void setHandle(torrent_handle torrent_handleVar) {
        libtorrent_jni.torrent_status_handle_set(this.swigCPtr, this, torrent_handle.getCPtr(torrent_handleVar), torrent_handleVar);
    }

    public void setHas_incoming(boolean z) {
        libtorrent_jni.torrent_status_has_incoming_set(this.swigCPtr, this, z);
    }

    public void setHas_metadata(boolean z) {
        libtorrent_jni.torrent_status_has_metadata_set(this.swigCPtr, this, z);
    }

    public void setInfo_hashes(info_hash_t info_hash_tVar) {
        libtorrent_jni.torrent_status_info_hashes_set(this.swigCPtr, this, info_hash_t.getCPtr(info_hash_tVar), info_hash_tVar);
    }

    public void setIs_finished(boolean z) {
        libtorrent_jni.torrent_status_is_finished_set(this.swigCPtr, this, z);
    }

    public void setIs_seeding(boolean z) {
        libtorrent_jni.torrent_status_is_seeding_set(this.swigCPtr, this, z);
    }

    public void setLast_seen_complete(long j) {
        libtorrent_jni.torrent_status_last_seen_complete_set(this.swigCPtr, this, j);
    }

    public void setList_peers(int i2) {
        libtorrent_jni.torrent_status_list_peers_set(this.swigCPtr, this, i2);
    }

    public void setList_seeds(int i2) {
        libtorrent_jni.torrent_status_list_seeds_set(this.swigCPtr, this, i2);
    }

    public void setMoving_storage(boolean z) {
        libtorrent_jni.torrent_status_moving_storage_set(this.swigCPtr, this, z);
    }

    public void setName(String str) {
        libtorrent_jni.torrent_status_name_set(this.swigCPtr, this, str);
    }

    public void setNeed_save_resume(boolean z) {
        libtorrent_jni.torrent_status_need_save_resume_set(this.swigCPtr, this, z);
    }

    public void setNum_complete(int i2) {
        libtorrent_jni.torrent_status_num_complete_set(this.swigCPtr, this, i2);
    }

    public void setNum_connections(int i2) {
        libtorrent_jni.torrent_status_num_connections_set(this.swigCPtr, this, i2);
    }

    public void setNum_incomplete(int i2) {
        libtorrent_jni.torrent_status_num_incomplete_set(this.swigCPtr, this, i2);
    }

    public void setNum_peers(int i2) {
        libtorrent_jni.torrent_status_num_peers_set(this.swigCPtr, this, i2);
    }

    public void setNum_pieces(int i2) {
        libtorrent_jni.torrent_status_num_pieces_set(this.swigCPtr, this, i2);
    }

    public void setNum_seeds(int i2) {
        libtorrent_jni.torrent_status_num_seeds_set(this.swigCPtr, this, i2);
    }

    public void setNum_uploads(int i2) {
        libtorrent_jni.torrent_status_num_uploads_set(this.swigCPtr, this, i2);
    }

    public void setProgress(float f) {
        libtorrent_jni.torrent_status_progress_set(this.swigCPtr, this, f);
    }

    public void setProgress_ppm(int i2) {
        libtorrent_jni.torrent_status_progress_ppm_set(this.swigCPtr, this, i2);
    }

    public void setSave_path(String str) {
        libtorrent_jni.torrent_status_save_path_set(this.swigCPtr, this, str);
    }

    public void setSeed_rank(int i2) {
        libtorrent_jni.torrent_status_seed_rank_set(this.swigCPtr, this, i2);
    }

    public void setState(state_t state_tVar) {
        libtorrent_jni.torrent_status_state_set(this.swigCPtr, this, state_tVar.swigValue());
    }

    public void setStorage_mode(storage_mode_t storage_mode_tVar) {
        libtorrent_jni.torrent_status_storage_mode_set(this.swigCPtr, this, storage_mode_tVar.swigValue());
    }

    public void setTotal(long j) {
        libtorrent_jni.torrent_status_total_set(this.swigCPtr, this, j);
    }

    public void setTotal_done(long j) {
        libtorrent_jni.torrent_status_total_done_set(this.swigCPtr, this, j);
    }

    public void setTotal_download(long j) {
        libtorrent_jni.torrent_status_total_download_set(this.swigCPtr, this, j);
    }

    public void setTotal_failed_bytes(long j) {
        libtorrent_jni.torrent_status_total_failed_bytes_set(this.swigCPtr, this, j);
    }

    public void setTotal_payload_download(long j) {
        libtorrent_jni.torrent_status_total_payload_download_set(this.swigCPtr, this, j);
    }

    public void setTotal_payload_upload(long j) {
        libtorrent_jni.torrent_status_total_payload_upload_set(this.swigCPtr, this, j);
    }

    public void setTotal_redundant_bytes(long j) {
        libtorrent_jni.torrent_status_total_redundant_bytes_set(this.swigCPtr, this, j);
    }

    public void setTotal_upload(long j) {
        libtorrent_jni.torrent_status_total_upload_set(this.swigCPtr, this, j);
    }

    public void setTotal_wanted(long j) {
        libtorrent_jni.torrent_status_total_wanted_set(this.swigCPtr, this, j);
    }

    public void setTotal_wanted_done(long j) {
        libtorrent_jni.torrent_status_total_wanted_done_set(this.swigCPtr, this, j);
    }

    public void setUp_bandwidth_queue(int i2) {
        libtorrent_jni.torrent_status_up_bandwidth_queue_set(this.swigCPtr, this, i2);
    }

    public void setUpload_payload_rate(int i2) {
        libtorrent_jni.torrent_status_upload_payload_rate_set(this.swigCPtr, this, i2);
    }

    public void setUpload_rate(int i2) {
        libtorrent_jni.torrent_status_upload_rate_set(this.swigCPtr, this, i2);
    }

    public void setUploads_limit(int i2) {
        libtorrent_jni.torrent_status_uploads_limit_set(this.swigCPtr, this, i2);
    }

    public torrent_info torrent_file_ptr() {
        long j = libtorrent_jni.torrent_status_torrent_file_ptr(this.swigCPtr, this);
        if (j == 0) {
            return null;
        }
        return new torrent_info(j, false);
    }
}
