package com.frostwire.jlibtorrent.swig;

import i.jw0;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class create_torrent {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;
    public static final create_flags_t modification_time = new create_flags_t(libtorrent_jni.create_torrent_modification_time_get(), false);
    public static final create_flags_t symlinks = new create_flags_t(libtorrent_jni.create_torrent_symlinks_get(), false);
    public static final create_flags_t v2_only = new create_flags_t(libtorrent_jni.create_torrent_v2_only_get(), false);
    public static final create_flags_t v1_only = new create_flags_t(libtorrent_jni.create_torrent_v1_only_get(), false);
    public static final create_flags_t canonical_files = new create_flags_t(libtorrent_jni.create_torrent_canonical_files_get(), false);
    public static final create_flags_t no_attributes = new create_flags_t(libtorrent_jni.create_torrent_no_attributes_get(), false);
    public static final create_flags_t canonical_files_no_tail_padding = new create_flags_t(libtorrent_jni.create_torrent_canonical_files_no_tail_padding_get(), false);
    public static final create_flags_t allow_odd_piece_size = new create_flags_t(libtorrent_jni.create_torrent_allow_odd_piece_size_get(), false);

    public create_torrent(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public create_torrent(file_storage file_storageVar) {
        this(libtorrent_jni.new_create_torrent__SWIG_2(file_storage.getCPtr(file_storageVar), file_storageVar), true);
    }

    public create_torrent(file_storage file_storageVar, int i2) {
        this(libtorrent_jni.new_create_torrent__SWIG_1(file_storage.getCPtr(file_storageVar), file_storageVar, i2), true);
    }

    public create_torrent(file_storage file_storageVar, int i2, create_flags_t create_flags_tVar) {
        this(libtorrent_jni.new_create_torrent__SWIG_0(file_storage.getCPtr(file_storageVar), file_storageVar, i2, create_flags_t.getCPtr(create_flags_tVar), create_flags_tVar), true);
    }

    public create_torrent(torrent_info torrent_infoVar) {
        this(libtorrent_jni.new_create_torrent__SWIG_3(torrent_info.getCPtr(torrent_infoVar), torrent_infoVar), true);
    }

    public static long getCPtr(create_torrent create_torrentVar) {
        if (create_torrentVar == null) {
            return 0L;
        }
        return create_torrentVar.swigCPtr;
    }

    public static long swigRelease(create_torrent create_torrentVar) {
        if (create_torrentVar == null) {
            return 0L;
        }
        if (!create_torrentVar.swigCMemOwn) {
            jw0.m6363("Cannot release ownership as memory is not owned");
            return 0L;
        }
        long j = create_torrentVar.swigCPtr;
        create_torrentVar.swigCMemOwn = false;
        create_torrentVar.delete();
        return j;
    }

    public void add_collection(String str) {
        libtorrent_jni.create_torrent_add_collection(this.swigCPtr, this, str);
    }

    public void add_http_seed(String str) {
        libtorrent_jni.create_torrent_add_http_seed(this.swigCPtr, this, str);
    }

    public void add_node(string_int_pair string_int_pairVar) {
        libtorrent_jni.create_torrent_add_node(this.swigCPtr, this, string_int_pair.getCPtr(string_int_pairVar), string_int_pairVar);
    }

    public void add_similar_torrent(sha1_hash sha1_hashVar) {
        libtorrent_jni.create_torrent_add_similar_torrent(this.swigCPtr, this, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar);
    }

    public void add_tracker(String str) {
        libtorrent_jni.create_torrent_add_tracker__SWIG_0(this.swigCPtr, this, str);
    }

    public void add_tracker(String str, int i2) {
        libtorrent_jni.create_torrent_add_tracker__SWIG_1(this.swigCPtr, this, str, i2);
    }

    public void add_url_seed(String str) {
        libtorrent_jni.create_torrent_add_url_seed(this.swigCPtr, this, str);
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                libtorrent_jni.delete_create_torrent(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public int end_file() {
        return libtorrent_jni.create_torrent_end_file(this.swigCPtr, this);
    }

    public int end_piece() {
        return libtorrent_jni.create_torrent_end_piece(this.swigCPtr, this);
    }

    public file_storage files() {
        return new file_storage(libtorrent_jni.create_torrent_files(this.swigCPtr, this), false);
    }

    public entry generate() {
        return new entry(libtorrent_jni.create_torrent_generate(this.swigCPtr, this), true);
    }

    public boolean is_v1_only() {
        return libtorrent_jni.create_torrent_is_v1_only(this.swigCPtr, this);
    }

    public boolean is_v2_only() {
        return libtorrent_jni.create_torrent_is_v2_only(this.swigCPtr, this);
    }

    public int num_pieces() {
        return libtorrent_jni.create_torrent_num_pieces(this.swigCPtr, this);
    }

    public int piece_length() {
        return libtorrent_jni.create_torrent_piece_length(this.swigCPtr, this);
    }

    public int piece_size(int i2) {
        return libtorrent_jni.create_torrent_piece_size(this.swigCPtr, this, i2);
    }

    public boolean priv() {
        return libtorrent_jni.create_torrent_priv(this.swigCPtr, this);
    }

    public void set_comment(String str) {
        libtorrent_jni.create_torrent_set_comment(this.swigCPtr, this, str);
    }

    public void set_creation_date(long j) {
        libtorrent_jni.create_torrent_set_creation_date(this.swigCPtr, this, j);
    }

    public void set_creator(String str) {
        libtorrent_jni.create_torrent_set_creator(this.swigCPtr, this, str);
    }

    public void set_hash(int i2, sha1_hash sha1_hashVar) {
        libtorrent_jni.create_torrent_set_hash(this.swigCPtr, this, i2, sha1_hash.getCPtr(sha1_hashVar), sha1_hashVar);
    }

    public void set_hash2(int i2, int i3, sha256_hash sha256_hashVar) {
        libtorrent_jni.create_torrent_set_hash2(this.swigCPtr, this, i2, i3, sha256_hash.getCPtr(sha256_hashVar), sha256_hashVar);
    }

    public void set_priv(boolean z) {
        libtorrent_jni.create_torrent_set_priv(this.swigCPtr, this, z);
    }

    public void set_root_cert2(byte_vector byte_vectorVar) {
        libtorrent_jni.create_torrent_set_root_cert2(this.swigCPtr, this, byte_vector.getCPtr(byte_vectorVar), byte_vectorVar);
    }

    public long total_size() {
        return libtorrent_jni.create_torrent_total_size(this.swigCPtr, this);
    }
}
