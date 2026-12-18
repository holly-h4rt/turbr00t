package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.file_flags_t;
import com.frostwire.jlibtorrent.swig.file_slice_vector;
import com.frostwire.jlibtorrent.swig.file_storage;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.frostwire.jlibtorrent.swig.torrent_info;
import i.f30;
import i.jk;
import java.io.File;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class FileStorage {
    private final file_storage fs;
    private final torrent_info ti;
    public static final file_flags_t FLAG_PAD_FILE = file_storage.flag_pad_file;
    public static final file_flags_t FLAG_HIDDEN = file_storage.flag_hidden;
    public static final file_flags_t FLAG_EXECUTABLE = file_storage.flag_executable;
    public static final file_flags_t FLAG_SYMLINK = file_storage.flag_symlink;

    public FileStorage(file_storage file_storageVar) {
        this(file_storageVar, null);
    }

    public FileStorage(file_storage file_storageVar, torrent_info torrent_infoVar) {
        this.fs = file_storageVar;
        this.ti = torrent_infoVar;
    }

    public static ArrayList<FileSlice> mapBlock(file_slice_vector file_slice_vectorVar) {
        int size = file_slice_vectorVar.size();
        ArrayList<FileSlice> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new FileSlice(file_slice_vectorVar.get(i2)));
        }
        return arrayList;
    }

    public void addFile(String str, long j) {
        error_code error_codeVar = new error_code();
        this.fs.add_file_ex(error_codeVar, str, j);
        if (error_codeVar.value() != 0) {
            jk.m6316(error_codeVar.message());
        }
    }

    public void addFile(String str, long j, file_flags_t file_flags_tVar) {
        error_code error_codeVar = new error_code();
        this.fs.add_file_ex(error_codeVar, str, j, file_flags_tVar);
        if (error_codeVar.value() != 0) {
            jk.m6316(error_codeVar.message());
        }
    }

    public void addFile(String str, long j, file_flags_t file_flags_tVar, int i2) {
        error_code error_codeVar = new error_code();
        this.fs.add_file_ex(error_codeVar, str, j, file_flags_tVar, i2);
        if (error_codeVar.value() != 0) {
            jk.m6316(error_codeVar.message());
        }
    }

    public void addFile(String str, long j, file_flags_t file_flags_tVar, int i2, String str2) {
        error_code error_codeVar = new error_code();
        this.fs.add_file_ex(error_codeVar, str, j, file_flags_tVar, i2, str2);
        if (error_codeVar.value() != 0) {
            jk.m6316(error_codeVar.message());
        }
    }

    public boolean fileAbsolutePath(int i2) {
        return this.fs.file_absolute_path(i2);
    }

    public file_flags_t fileFlags(int i2) {
        return this.fs.file_flags(i2);
    }

    public int fileIndexAtOffset(long j) {
        return this.fs.file_index_at_offset(j);
    }

    public String fileName(int i2) {
        return this.fs.file_name_ex(i2);
    }

    public long fileOffset(int i2) {
        return this.fs.file_offset(i2);
    }

    public String filePath(int i2) {
        return this.fs.file_path(i2);
    }

    public String filePath(int i2, String str) {
        return f30.m5296(str, File.separator, this.fs.file_path(i2));
    }

    public long fileSize(int i2) {
        return this.fs.file_size(i2);
    }

    public Sha1Hash hash(int i2) {
        return new Sha1Hash(this.fs.hash(i2));
    }

    public boolean isValid() {
        return this.fs.is_valid();
    }

    public ArrayList<FileSlice> mapBlock(int i2, long j, int i3) {
        return mapBlock(this.fs.map_block(i2, j, i3));
    }

    public PeerRequest mapFile(int i2, long j, int i3) {
        return new PeerRequest(this.fs.map_file(i2, j, i3));
    }

    public String name() {
        return this.fs.name();
    }

    public void name(String str) {
        this.fs.set_name(str);
    }

    public int numFiles() {
        return this.fs.num_files();
    }

    public int numPieces() {
        return this.fs.num_pieces();
    }

    public void numPieces(int i2) {
        this.fs.set_num_pieces(i2);
    }

    public boolean padFileAt(int i2) {
        return this.fs.pad_file_at(i2);
    }

    public ArrayList<String> paths() {
        string_vector file_paths_ex = this.fs.file_paths_ex();
        int size = file_paths_ex.size();
        ArrayList<String> arrayList = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(file_paths_ex.get(i2));
        }
        return arrayList;
    }

    public int pieceLength() {
        return this.fs.piece_length();
    }

    public void pieceLength(int i2) {
        this.fs.set_piece_length(i2);
    }

    public int pieceSize(int i2) {
        return this.fs.piece_size(i2);
    }

    public void renameFile(int i2, String str) {
        this.fs.rename_file(i2, str);
    }

    public void reserve(int i2) {
        this.fs.reserve(i2);
    }

    public file_storage swig() {
        return this.fs;
    }

    public torrent_info ti() {
        return this.ti;
    }

    public long totalSize() {
        return this.fs.total_size();
    }
}
