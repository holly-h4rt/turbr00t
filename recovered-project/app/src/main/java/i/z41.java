package i;

import com.frostwire.jlibtorrent.Priority;
import com.frostwire.jlibtorrent.SessionManager;
import com.frostwire.jlibtorrent.TorrentHandle;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.frostwire.jlibtorrent.Vectors;
import com.frostwire.jlibtorrent.swig.add_torrent_params;
import com.frostwire.jlibtorrent.swig.announce_endpoint;
import com.frostwire.jlibtorrent.swig.announce_entry;
import com.frostwire.jlibtorrent.swig.announce_entry_vector;
import com.frostwire.jlibtorrent.swig.announce_infohash;
import com.frostwire.jlibtorrent.swig.bdecode_node;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.create_torrent;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.info_hash_t;
import com.frostwire.jlibtorrent.swig.int_vector;
import com.frostwire.jlibtorrent.swig.session;
import com.frostwire.jlibtorrent.swig.settings_pack;
import com.frostwire.jlibtorrent.swig.sha1_hash;
import com.frostwire.jlibtorrent.swig.sha256_hash;
import com.frostwire.jlibtorrent.swig.string_vector;
import com.frostwire.jlibtorrent.swig.torrent_handle;
import com.frostwire.jlibtorrent.swig.torrent_info;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class z41 {
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TorrentInfo m10288(File file) {
        byte_vector byte_vectorVar;
        error_code error_codeVar;
        byte_vector byte_vectorVar2;
        bdecode_node bdecode_nodeVar;
        byte_vector byte_vectorVar3;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] m10290 = m10290(fileInputStream, file.length());
                fileInputStream.close();
                torrent_info torrent_infoVar = null;
                try {
                    byte_vectorVar3 = new byte_vector();
                } catch (Throwable th) {
                    th = th;
                    byte_vectorVar = null;
                }
                try {
                    byte_vectorVar3.reserve(m10290.length);
                    for (byte b : m10290) {
                        byte_vectorVar3.add(Byte.valueOf(b));
                    }
                    bdecode_nodeVar = new bdecode_node();
                    try {
                        error_codeVar = new error_code();
                        try {
                            if (bdecode_node.bdecode(byte_vectorVar3, bdecode_nodeVar, error_codeVar) != 0) {
                                throw new IllegalArgumentException("Can't decode data: " + error_codeVar.message());
                            }
                            error_codeVar.clear();
                            torrent_info torrent_infoVar2 = new torrent_info(bdecode_nodeVar, error_codeVar);
                            try {
                                if (error_codeVar.value() != 0) {
                                    throw new IllegalArgumentException("Can't decode data: " + error_codeVar.message());
                                }
                                TorrentInfo torrentInfo = new TorrentInfo(torrent_infoVar2);
                                error_codeVar.delete();
                                bdecode_nodeVar.delete();
                                byte_vectorVar3.delete();
                                return torrentInfo;
                            } catch (Throwable th2) {
                                th = th2;
                                torrent_infoVar = torrent_infoVar2;
                                byte_vectorVar2 = byte_vectorVar3;
                                if (torrent_infoVar != null) {
                                    torrent_infoVar.delete();
                                }
                                if (error_codeVar != null) {
                                    error_codeVar.delete();
                                }
                                if (bdecode_nodeVar != null) {
                                    bdecode_nodeVar.delete();
                                }
                                if (byte_vectorVar2 != null) {
                                    throw th;
                                }
                                byte_vectorVar2.delete();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            byte_vectorVar2 = byte_vectorVar3;
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        byte_vectorVar2 = byte_vectorVar3;
                        th = th4;
                        error_codeVar = null;
                    }
                } catch (Throwable th5) {
                    byte_vectorVar = byte_vectorVar3;
                    th = th5;
                    error_codeVar = null;
                    byte_vectorVar2 = byte_vectorVar;
                    bdecode_nodeVar = null;
                    if (torrent_infoVar != null) {
                    }
                    if (error_codeVar != null) {
                    }
                    if (bdecode_nodeVar != null) {
                    }
                    if (byte_vectorVar2 != null) {
                    }
                }
            } finally {
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Can't decode data from file: " + file, e);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m10289(session sessionVar, String str, boolean z) {
        settings_pack settings_packVar = new settings_pack();
        if (z) {
            try {
                settings_pack.bool_types bool_typesVar = settings_pack.bool_types.enable_natpmp;
                settings_packVar.set_bool(bool_typesVar.swigValue(), false);
                sessionVar.apply_settings(settings_packVar);
                settings_packVar.set_bool(bool_typesVar.swigValue(), true);
            } finally {
                settings_packVar.delete();
            }
        }
        settings_packVar.set_str(settings_pack.string_types.natpmp_gateway.swigValue(), str);
        sessionVar.apply_settings(settings_packVar);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static byte[] m10290(FileInputStream fileInputStream, long j) {
        if (j > 2147483647L) {
            jk.m6316(f30.m5270(j, "Size cannot be greater than Integer max value: "));
            return null;
        }
        int i2 = (int) j;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = fileInputStream.read(bArr, i3, i2 - i3);
            if (read == -1) {
                break;
            }
            i3 += read;
        }
        if (i3 == i2) {
            return bArr;
        }
        throw new IOException("Unexpected readed size. current: " + i3 + ", excepted: " + j);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static torrent_handle m10291(session sessionVar, String str) {
        torrent_handle find_torrent;
        if (sessionVar == null || str == null || str.length() == 0) {
            return null;
        }
        int i2 = 0;
        boolean z = str.length() == 64;
        if (!z && str.length() != 40) {
            return null;
        }
        byte_vector byte_vectorVar = new byte_vector();
        while (i2 < str.length()) {
            int digit = Character.digit(str.charAt(i2), 16);
            int i3 = i2 + 1;
            int digit2 = Character.digit(str.charAt(i3), 16);
            if (digit < 0 || digit2 < 0) {
                byte_vectorVar.delete();
                StringBuilder sb = new StringBuilder("Illegal hexadecimal character at index ");
                if (digit >= 0) {
                    i2 = i3;
                }
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
            byte_vectorVar.add(Byte.valueOf((byte) ((digit << 4) | digit2)));
            i2 += 2;
        }
        try {
            if (!z) {
                sha1_hash sha1_hashVar = new sha1_hash(byte_vectorVar);
                try {
                    find_torrent = sessionVar.find_torrent(sha1_hashVar);
                    byte_vectorVar.delete();
                    return find_torrent;
                } finally {
                    sha1_hashVar.delete();
                }
            }
            sha256_hash sha256_hashVar = new sha256_hash(byte_vectorVar);
            try {
                find_torrent = sessionVar.find_torrent(sha256_hashVar);
                sha256_hashVar.delete();
                byte_vectorVar.delete();
                return find_torrent;
            } catch (Throwable th) {
                sha256_hashVar.delete();
                throw th;
            }
        } catch (Throwable th2) {
            byte_vectorVar.delete();
            throw th2;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m10292(add_torrent_params add_torrent_paramsVar) {
        if (add_torrent_paramsVar.get_have_pieces() != null) {
            return add_torrent_paramsVar.get_have_pieces().count();
        }
        return 0;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static TorrentHandle m10293(SessionManager sessionManager, String str) {
        torrent_handle m10291;
        if (sessionManager == null || str == null || str.length() == 0 || (m10291 = m10291(sessionManager.swig(), str)) == null) {
            return null;
        }
        if (m10291.is_valid()) {
            return new TorrentHandle(m10291);
        }
        m10291.delete();
        return null;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static String m10294(info_hash_t info_hash_tVar) {
        sha256_hash v2;
        if (info_hash_tVar == null) {
            return "";
        }
        if (!info_hash_tVar.has_v1()) {
            return (!info_hash_tVar.has_v2() || (v2 = info_hash_tVar.getV2()) == null) ? "" : v2.to_hex();
        }
        sha1_hash v1 = info_hash_tVar.getV1();
        return v1 != null ? v1.to_hex() : "";
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String m10295(torrent_handle torrent_handleVar) {
        if (torrent_handleVar == null || !torrent_handleVar.is_valid()) {
            return "";
        }
        info_hash_t info_hashes = torrent_handleVar.info_hashes();
        try {
            return m10294(info_hashes);
        } finally {
            info_hashes.delete();
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static String m10296(add_torrent_params add_torrent_paramsVar) {
        return add_torrent_paramsVar != null ? m10294(add_torrent_paramsVar.getInfo_hashes()) : "";
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static String m10297(TorrentInfo torrentInfo) {
        return torrentInfo == null ? "" : m10294(torrentInfo.infoHashType());
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m10298(announce_endpoint announce_endpointVar) {
        announce_infohash announce_infohashVar;
        if (announce_endpointVar == null) {
            announce_infohashVar = null;
        } else {
            announce_infohash announce_infohashVar2 = announce_endpointVar.get_infohash_v1();
            announce_infohashVar = announce_infohashVar2 == null ? announce_endpointVar.get_infohash_v2() : announce_infohashVar2;
        }
        if (announce_infohashVar == null) {
            return 0;
        }
        try {
            return announce_infohashVar.getFails();
        } finally {
            announce_infohashVar.delete();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m10299(create_torrent create_torrentVar, torrent_handle torrent_handleVar) {
        string_vector string_vectorVar = torrent_handleVar.get_url_seeds();
        int size = string_vectorVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            create_torrentVar.add_url_seed(string_vectorVar.get(i2));
        }
        string_vector string_vectorVar2 = torrent_handleVar.get_http_seeds();
        int size2 = string_vectorVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            create_torrentVar.add_http_seed(string_vectorVar2.get(i3));
        }
        announce_entry_vector trackers = torrent_handleVar.trackers();
        int size3 = trackers.size();
        for (int i4 = 0; i4 < size3; i4++) {
            announce_entry announce_entryVar = trackers.get(i4);
            create_torrentVar.add_tracker(Vectors.byte_vector2ascii(announce_entryVar.get_url()), announce_entryVar.getTier());
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static Priority[] m10300(TorrentHandle torrentHandle) {
        int_vector int_vectorVar = torrentHandle.swig().get_file_priorities2();
        try {
            int size = int_vectorVar.size();
            Priority[] priorityArr = new Priority[size];
            for (int i2 = 0; i2 < size; i2++) {
                priorityArr[i2] = Priority.fromSwig(int_vectorVar.get(i2).intValue());
            }
            return priorityArr;
        } finally {
            int_vectorVar.delete();
        }
    }
}
