package com.frostwire.jlibtorrent.swig;

import com.frostwire.jlibtorrent.swig.announce_entry;
import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class torrent_info {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public torrent_info(long j, int i2, error_code error_codeVar) {
        this(libtorrent_jni.new_torrent_info__SWIG_4(j, i2, error_code.getCPtr(error_codeVar), error_codeVar), true);
    }

    public torrent_info(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public torrent_info(bdecode_node bdecode_nodeVar, error_code error_codeVar) {
        this(libtorrent_jni.new_torrent_info__SWIG_2(bdecode_node.getCPtr(bdecode_nodeVar), bdecode_nodeVar, error_code.getCPtr(error_codeVar), error_codeVar), true);
    }

    public torrent_info(info_hash_t info_hash_tVar) {
        this(libtorrent_jni.new_torrent_info__SWIG_1(info_hash_t.getCPtr(info_hash_tVar), info_hash_tVar), true);
    }

    public torrent_info(torrent_info torrent_infoVar) {
        this(libtorrent_jni.new_torrent_info__SWIG_0(getCPtr(torrent_infoVar), torrent_infoVar), true);
    }

    public torrent_info(String str, error_code error_codeVar) {
        this(libtorrent_jni.new_torrent_info__SWIG_3(str, error_code.getCPtr(error_codeVar), error_codeVar), true);
    }

    public static long getCPtr(torrent_info torrent_infoVar) {
        if (torrent_infoVar == null) {
            return 0L;
        }
        return torrent_infoVar.swigCPtr;
    }

    public static long swigRelease(torrent_info torrent_infoVar) {
        if (torrent_infoVar == null) {
            return 0L;
        }
        if (!torrent_infoVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = torrent_infoVar.swigCPtr;
        torrent_infoVar.swigCMemOwn = false;
        torrent_infoVar.delete();
        return j;
    }

    public void add_http_seed(String str) {
        libtorrent_jni.torrent_info_add_http_seed__SWIG_2(this.swigCPtr, this, str);
    }

    public void add_http_seed(String str, String str2) {
        libtorrent_jni.torrent_info_add_http_seed__SWIG_1(this.swigCPtr, this, str, str2);
    }

    public void add_http_seed(String str, String str2, string_string_pair_vector string_string_pair_vectorVar) {
        libtorrent_jni.torrent_info_add_http_seed__SWIG_0(this.swigCPtr, this, str, str2, string_string_pair_vector.getCPtr(string_string_pair_vectorVar), string_string_pair_vectorVar);
    }

    public void add_node(string_int_pair string_int_pairVar) {
        libtorrent_jni.torrent_info_add_node(this.swigCPtr, this, string_int_pair.getCPtr(string_int_pairVar), string_int_pairVar);
    }

    public void add_tracker(String str) {
        libtorrent_jni.torrent_info_add_tracker__SWIG_1(this.swigCPtr, this, str);
    }

    public void add_tracker(String str, int i2) {
        libtorrent_jni.torrent_info_add_tracker__SWIG_0(this.swigCPtr, this, str, i2);
    }

    public void add_tracker(String str, int i2, announce_entry.tracker_source tracker_sourceVar) {
        libtorrent_jni.torrent_info_add_tracker__SWIG_2(this.swigCPtr, this, str, i2, tracker_sourceVar.swigValue());
    }

    public void add_url_seed(String str) {
        libtorrent_jni.torrent_info_add_url_seed__SWIG_2(this.swigCPtr, this, str);
    }

    public void add_url_seed(String str, String str2) {
        libtorrent_jni.torrent_info_add_url_seed__SWIG_1(this.swigCPtr, this, str, str2);
    }

    public void add_url_seed(String str, String str2, string_string_pair_vector string_string_pair_vectorVar) {
        libtorrent_jni.torrent_info_add_url_seed__SWIG_0(this.swigCPtr, this, str, str2, string_string_pair_vector.getCPtr(string_string_pair_vectorVar), string_string_pair_vectorVar);
    }

    public int blocks_per_piece() {
        return libtorrent_jni.torrent_info_blocks_per_piece(this.swigCPtr, this);
    }

    public void clear_trackers() {
        libtorrent_jni.torrent_info_clear_trackers(this.swigCPtr, this);
    }

    public string_vector collections() {
        return new string_vector(libtorrent_jni.torrent_info_collections(this.swigCPtr, this), true);
    }

    public String comment() {
        return libtorrent_jni.torrent_info_comment(this.swigCPtr, this);
    }

    public long creation_date() {
        return libtorrent_jni.torrent_info_creation_date(this.swigCPtr, this);
    }

    public String creator() {
        return libtorrent_jni.torrent_info_creator(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_torrent_info(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int end_piece() {
        return libtorrent_jni.torrent_info_end_piece(this.swigCPtr, this);
    }

    public file_storage files() {
        return new file_storage(libtorrent_jni.torrent_info_files(this.swigCPtr, this), false);
    }

    public void free_piece_layers() {
        libtorrent_jni.torrent_info_free_piece_layers(this.swigCPtr, this);
    }

    public SWIGTYPE_p_libtorrent__spanT_signed_char_const_t get_info_section() {
        return new SWIGTYPE_p_libtorrent__spanT_signed_char_const_t(libtorrent_jni.torrent_info_get_info_section(this.swigCPtr, this), true);
    }

    public String get_ssl_cert() {
        return libtorrent_jni.torrent_info_get_ssl_cert(this.swigCPtr, this);
    }

    public sha1_hash hash_for_piece(int i2) {
        return new sha1_hash(libtorrent_jni.torrent_info_hash_for_piece(this.swigCPtr, this, i2), true);
    }

    public bdecode_node info(String str) {
        return new bdecode_node(libtorrent_jni.torrent_info_info(this.swigCPtr, this, str), true);
    }

    public sha1_hash info_hash() {
        return new sha1_hash(libtorrent_jni.torrent_info_info_hash(this.swigCPtr, this), true);
    }

    public info_hash_t info_hashes() {
        return new info_hash_t(libtorrent_jni.torrent_info_info_hashes(this.swigCPtr, this), false);
    }

    public boolean is_i2p() {
        return libtorrent_jni.torrent_info_is_i2p(this.swigCPtr, this);
    }

    public boolean is_loaded() {
        return libtorrent_jni.torrent_info_is_loaded(this.swigCPtr, this);
    }

    public boolean is_valid() {
        return libtorrent_jni.torrent_info_is_valid(this.swigCPtr, this);
    }

    public int last_piece() {
        return libtorrent_jni.torrent_info_last_piece(this.swigCPtr, this);
    }

    public file_slice_vector map_block(int i2, long j, int i3) {
        return new file_slice_vector(libtorrent_jni.torrent_info_map_block(this.swigCPtr, this, i2, j, i3), true);
    }

    public peer_request map_file(int i2, long j, int i3) {
        return new peer_request(libtorrent_jni.torrent_info_map_file(this.swigCPtr, this, i2, j, i3), true);
    }

    public String name() {
        return libtorrent_jni.torrent_info_name(this.swigCPtr, this);
    }

    public string_int_pair_vector nodes() {
        return new string_int_pair_vector(libtorrent_jni.torrent_info_nodes(this.swigCPtr, this), false);
    }

    public int num_files() {
        return libtorrent_jni.torrent_info_num_files(this.swigCPtr, this);
    }

    public int num_pieces() {
        return libtorrent_jni.torrent_info_num_pieces(this.swigCPtr, this);
    }

    public file_storage orig_files() {
        return new file_storage(libtorrent_jni.torrent_info_orig_files(this.swigCPtr, this), false);
    }

    public int piece_length() {
        return libtorrent_jni.torrent_info_piece_length(this.swigCPtr, this);
    }

    public int piece_size(int i2) {
        return libtorrent_jni.torrent_info_piece_size(this.swigCPtr, this, i2);
    }

    public int piece_size_for_req(int i2) {
        return libtorrent_jni.torrent_info_piece_size_for_req(this.swigCPtr, this, i2);
    }

    public boolean priv() {
        return libtorrent_jni.torrent_info_priv(this.swigCPtr, this);
    }

    public void remap_files(file_storage file_storageVar) {
        libtorrent_jni.torrent_info_remap_files(this.swigCPtr, this, file_storage.getCPtr(file_storageVar), file_storageVar);
    }

    public void rename_file(int i2, String str) {
        libtorrent_jni.torrent_info_rename_file(this.swigCPtr, this, i2, str);
    }

    public void set_web_seeds(web_seed_entry_vector web_seed_entry_vectorVar) {
        libtorrent_jni.torrent_info_set_web_seeds(this.swigCPtr, this, web_seed_entry_vector.getCPtr(web_seed_entry_vectorVar), web_seed_entry_vectorVar);
    }

    public sha1_hash_vector similar_torrents() {
        return new sha1_hash_vector(libtorrent_jni.torrent_info_similar_torrents__SWIG_0(this.swigCPtr, this), true);
    }

    public long total_size() {
        return libtorrent_jni.torrent_info_total_size(this.swigCPtr, this);
    }

    public announce_entry_vector trackers() {
        return new announce_entry_vector(libtorrent_jni.torrent_info_trackers(this.swigCPtr, this), false);
    }

    public boolean v1() {
        return libtorrent_jni.torrent_info_v1(this.swigCPtr, this);
    }

    public boolean v2() {
        return libtorrent_jni.torrent_info_v2(this.swigCPtr, this);
    }

    public web_seed_entry_vector web_seeds() {
        return new web_seed_entry_vector(libtorrent_jni.torrent_info_web_seeds(this.swigCPtr, this), false);
    }
}
