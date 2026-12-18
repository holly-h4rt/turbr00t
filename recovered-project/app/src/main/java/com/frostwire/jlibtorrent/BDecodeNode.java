package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.bdecode_node;
import com.frostwire.jlibtorrent.swig.byte_vector;
import com.frostwire.jlibtorrent.swig.error_code;
import i.f30;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class BDecodeNode {
    private final byte_vector buffer;
    private final bdecode_node n;

    public BDecodeNode(bdecode_node bdecode_nodeVar) {
        this(bdecode_nodeVar, null);
    }

    public BDecodeNode(bdecode_node bdecode_nodeVar, byte_vector byte_vectorVar) {
        this.n = bdecode_nodeVar;
        this.buffer = byte_vectorVar;
    }

    public static BDecodeNode bdecode(byte[] bArr) {
        byte_vector bytes2byte_vector = Vectors.bytes2byte_vector(bArr);
        bdecode_node bdecode_nodeVar = new bdecode_node();
        error_code error_codeVar = new error_code();
        if (bdecode_node.bdecode(bytes2byte_vector, bdecode_nodeVar, error_codeVar) == 0) {
            return new BDecodeNode(bdecode_nodeVar, bytes2byte_vector);
        }
        jk.m6316(f30.m5292("Can't decode data: ", error_codeVar.message()));
        return null;
    }

    public byte_vector buffer() {
        return this.buffer;
    }

    public BDecodeNode getDict(String str) {
        if (hasDict(str)) {
            return new BDecodeNode(this.n.dict_find_dict_s(str));
        }
        return null;
    }

    public long getInt(String str) {
        if (this.n.type() == bdecode_node.type_t.int_t) {
            return this.n.dict_find_int_value_s(str, 0L);
        }
        return 0L;
    }

    public BDecodeNode getList(String str) {
        if (hasList(str)) {
            return new BDecodeNode(this.n.dict_find_list_s(str));
        }
        return null;
    }

    public String getString(String str) {
        if (this.n.type() == bdecode_node.type_t.none_t) {
            return null;
        }
        return this.n.dict_find_string_value_s(str);
    }

    public boolean hasDict(String str) {
        bdecode_node.type_t type = this.n.type();
        bdecode_node.type_t type_tVar = bdecode_node.type_t.none_t;
        return (type == type_tVar || this.n.dict_find_dict_s(str).type() == type_tVar) ? false : true;
    }

    public boolean hasInt(String str) {
        return this.n.type() == bdecode_node.type_t.int_t && this.n.dict_find_int_value_s(str, 0L) != 0;
    }

    public boolean hasList(String str) {
        bdecode_node.type_t type = this.n.type();
        bdecode_node.type_t type_tVar = bdecode_node.type_t.none_t;
        return (type == type_tVar || this.n.dict_find_list_s(str).type() == type_tVar) ? false : true;
    }

    public boolean hasString(String str) {
        return (this.n.type() == bdecode_node.type_t.none_t || this.n.dict_find_string_value_s(str) == null) ? false : true;
    }

    public bdecode_node swig() {
        return this.n;
    }

    public String toString() {
        return bdecode_node.to_string(this.n, false, 2);
    }
}
