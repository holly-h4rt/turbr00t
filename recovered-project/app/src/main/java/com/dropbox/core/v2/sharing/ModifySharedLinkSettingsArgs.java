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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ModifySharedLinkSettingsArgs {
    protected final boolean removeExpiration;
    protected final SharedLinkSettings settings;
    protected final String url;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ModifySharedLinkSettingsArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ModifySharedLinkSettingsArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ModifySharedLinkSettingsArgs modifySharedLinkSettingsArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                SharedLinkSettings sharedLinkSettings = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("settings".equals(mo4081)) {
                        sharedLinkSettings = SharedLinkSettings.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("remove_expiration".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else {
                    if (sharedLinkSettings != null) {
                        modifySharedLinkSettingsArgs = new ModifySharedLinkSettingsArgs(str2, sharedLinkSettings, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(modifySharedLinkSettingsArgs, modifySharedLinkSettingsArgs.toStringMultiline());
                        return modifySharedLinkSettingsArgs;
                    }
                    m5288 = "Required field \"settings\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return modifySharedLinkSettingsArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ModifySharedLinkSettingsArgs modifySharedLinkSettingsArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            StoneSerializers.string().serialize((StoneSerializer<String>) modifySharedLinkSettingsArgs.url, w51Var);
            w51Var.mo5803("settings");
            SharedLinkSettings.Serializer.INSTANCE.serialize((SharedLinkSettings.Serializer) modifySharedLinkSettingsArgs.settings, w51Var);
            w51Var.mo5803("remove_expiration");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(modifySharedLinkSettingsArgs.removeExpiration), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ModifySharedLinkSettingsArgs(String str, SharedLinkSettings sharedLinkSettings) {
        this(str, sharedLinkSettings, false);
    }

    public ModifySharedLinkSettingsArgs(String str, SharedLinkSettings sharedLinkSettings, boolean z) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        if (sharedLinkSettings == null) {
            jk.m6316("Required value for 'settings' is null");
            throw null;
        }
        this.settings = sharedLinkSettings;
        this.removeExpiration = z;
    }

    public boolean equals(Object obj) {
        ModifySharedLinkSettingsArgs modifySharedLinkSettingsArgs;
        String str;
        String str2;
        SharedLinkSettings sharedLinkSettings;
        SharedLinkSettings sharedLinkSettings2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.url) == (str2 = (modifySharedLinkSettingsArgs = (ModifySharedLinkSettingsArgs) obj).url) || str.equals(str2)) && (((sharedLinkSettings = this.settings) == (sharedLinkSettings2 = modifySharedLinkSettingsArgs.settings) || sharedLinkSettings.equals(sharedLinkSettings2)) && this.removeExpiration == modifySharedLinkSettingsArgs.removeExpiration);
        }
        return true;
    }

    public boolean getRemoveExpiration() {
        return this.removeExpiration;
    }

    public SharedLinkSettings getSettings() {
        return this.settings;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.settings, Boolean.valueOf(this.removeExpiration)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
