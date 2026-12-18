package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.bdecode_node;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.error_code;
import com.frostwire.jlibtorrent.swig.session_params;
import i.f30;
import i.jk;
import java.io.File;
import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SessionParams {
    private final session_params s_p;

    public SessionParams() {
        this(new session_params());
    }

    public SessionParams(SettingsPack settingsPack) {
        this(new session_params(settingsPack.swig()));
    }

    public SessionParams(session_params session_paramsVar) {
        this.s_p = session_paramsVar;
    }

    public SessionParams(File file) {
        this(bdecode0(file));
    }

    public SessionParams(byte[] bArr) {
        this(bdecode0(bArr));
    }

    private static session_params bdecode0(File file) {
        try {
            return bdecode0(Files.bytes(file));
        } catch (IOException e) {
            throw new IllegalArgumentException("Can't decode data from file: ".concat(String.valueOf(file)), e);
        }
    }

    private static session_params bdecode0(byte[] bArr) {
        byte_vector bytes2byte_vector = Vectors.bytes2byte_vector(bArr);
        bdecode_node bdecode_nodeVar = new bdecode_node();
        error_code error_codeVar = new error_code();
        if (bdecode_node.bdecode(bytes2byte_vector, bdecode_nodeVar, error_codeVar) != 0) {
            jk.m6316(f30.m5292("Can't decode data: ", error_codeVar.message()));
            return null;
        }
        session_params read_session_params = session_params.read_session_params(bdecode_nodeVar);
        bytes2byte_vector.clear();
        return read_session_params;
    }

    public SettingsPack getSettings() {
        return new SettingsPack(this.s_p.getSettings());
    }

    public void setDefaultDiskIO() {
        this.s_p.set_default_disk_io_constructor();
    }

    public void setPosixDiskIO() {
        this.s_p.set_posix_disk_io_constructor();
    }

    public void setSettings(SettingsPack settingsPack) {
        this.s_p.setSettings(settingsPack.swig());
    }

    public session_params swig() {
        return this.s_p;
    }
}
