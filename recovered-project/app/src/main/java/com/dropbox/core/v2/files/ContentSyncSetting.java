package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SyncSetting;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ContentSyncSetting {
    protected final String id;
    protected final SyncSetting syncSetting;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ContentSyncSetting> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ContentSyncSetting deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ContentSyncSetting contentSyncSetting = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                SyncSetting syncSetting = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sync_setting".equals(mo4081)) {
                        syncSetting = SyncSetting.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else {
                    if (syncSetting != null) {
                        contentSyncSetting = new ContentSyncSetting(str2, syncSetting);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(contentSyncSetting, contentSyncSetting.toStringMultiline());
                        return contentSyncSetting;
                    }
                    m5288 = "Required field \"sync_setting\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return contentSyncSetting;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ContentSyncSetting contentSyncSetting, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            StoneSerializers.string().serialize((StoneSerializer<String>) contentSyncSetting.id, w51Var);
            w51Var.mo5803("sync_setting");
            SyncSetting.Serializer.INSTANCE.serialize(contentSyncSetting.syncSetting, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ContentSyncSetting(String str, SyncSetting syncSetting) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str.length() < 4) {
            jk.m6316("String 'id' is shorter than 4");
            throw null;
        }
        if (!Pattern.matches("id:.+", str)) {
            jk.m6316("String 'id' does not match pattern");
            throw null;
        }
        this.id = str;
        if (syncSetting != null) {
            this.syncSetting = syncSetting;
        } else {
            jk.m6316("Required value for 'syncSetting' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ContentSyncSetting contentSyncSetting;
        String str;
        String str2;
        SyncSetting syncSetting;
        SyncSetting syncSetting2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.id) == (str2 = (contentSyncSetting = (ContentSyncSetting) obj).id) || str.equals(str2)) && ((syncSetting = this.syncSetting) == (syncSetting2 = contentSyncSetting.syncSetting) || syncSetting.equals(syncSetting2));
        }
        return true;
    }

    public String getId() {
        return this.id;
    }

    public SyncSetting getSyncSetting() {
        return this.syncSetting;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.syncSetting});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
