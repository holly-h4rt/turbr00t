package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TransferFolderArg {
    protected final String sharedFolderId;
    protected final String toDropboxId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TransferFolderArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TransferFolderArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TransferFolderArg transferFolderArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("to_dropbox_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"shared_folder_id\" missing.";
                } else {
                    if (str3 != null) {
                        transferFolderArg = new TransferFolderArg(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(transferFolderArg, transferFolderArg.toStringMultiline());
                        return transferFolderArg;
                    }
                    m5288 = "Required field \"to_dropbox_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return transferFolderArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TransferFolderArg transferFolderArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            zw1.m10459(StoneSerializers.string(), transferFolderArg.sharedFolderId, w51Var, "to_dropbox_id").serialize((StoneSerializer) transferFolderArg.toDropboxId, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TransferFolderArg(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'toDropboxId' is null");
            throw null;
        }
        if (str2.length() >= 1) {
            this.toDropboxId = str2;
        } else {
            jk.m6316("String 'toDropboxId' is shorter than 1");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TransferFolderArg transferFolderArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sharedFolderId) == (str2 = (transferFolderArg = (TransferFolderArg) obj).sharedFolderId) || str.equals(str2)) && ((str3 = this.toDropboxId) == (str4 = transferFolderArg.toDropboxId) || str3.equals(str4));
        }
        return true;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public String getToDropboxId() {
        return this.toDropboxId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharedFolderId, this.toDropboxId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
