package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.SharedLinkSettings;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateSharedLinkWithSettingsArg {
    protected final String path;
    protected final SharedLinkSettings settings;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CreateSharedLinkWithSettingsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CreateSharedLinkWithSettingsArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            CreateSharedLinkWithSettingsArg createSharedLinkWithSettingsArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                SharedLinkSettings sharedLinkSettings = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("settings".equals(mo4081)) {
                        sharedLinkSettings = (SharedLinkSettings) StoneSerializers.nullableStruct(SharedLinkSettings.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    createSharedLinkWithSettingsArg = new CreateSharedLinkWithSettingsArg(str2, sharedLinkSettings);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(createSharedLinkWithSettingsArg, createSharedLinkWithSettingsArg.toStringMultiline());
                    return createSharedLinkWithSettingsArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return createSharedLinkWithSettingsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CreateSharedLinkWithSettingsArg createSharedLinkWithSettingsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) createSharedLinkWithSettingsArg.path, w51Var);
            if (createSharedLinkWithSettingsArg.settings != null) {
                w51Var.mo5803("settings");
                StoneSerializers.nullableStruct(SharedLinkSettings.Serializer.INSTANCE).serialize((StructSerializer) createSharedLinkWithSettingsArg.settings, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CreateSharedLinkWithSettingsArg(String str) {
        this(str, null);
    }

    public CreateSharedLinkWithSettingsArg(String str, SharedLinkSettings sharedLinkSettings) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        this.settings = sharedLinkSettings;
    }

    public boolean equals(Object obj) {
        CreateSharedLinkWithSettingsArg createSharedLinkWithSettingsArg;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (createSharedLinkWithSettingsArg = (CreateSharedLinkWithSettingsArg) obj).path) || str.equals(str2))) {
            SharedLinkSettings sharedLinkSettings = this.settings;
            SharedLinkSettings sharedLinkSettings2 = createSharedLinkWithSettingsArg.settings;
            if (sharedLinkSettings == sharedLinkSettings2) {
                return true;
            }
            if (sharedLinkSettings != null && sharedLinkSettings.equals(sharedLinkSettings2)) {
                return true;
            }
        }
        return false;
    }

    public String getPath() {
        return this.path;
    }

    public SharedLinkSettings getSettings() {
        return this.settings;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.settings});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
