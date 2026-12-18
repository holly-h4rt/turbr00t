package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessInheritance;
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
public class SetAccessInheritanceArg {
    protected final AccessInheritance accessInheritance;
    protected final String sharedFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SetAccessInheritanceArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SetAccessInheritanceArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SetAccessInheritanceArg setAccessInheritanceArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessInheritance accessInheritance = AccessInheritance.INHERIT;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("shared_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("access_inheritance".equals(mo4081)) {
                        accessInheritance = AccessInheritance.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    setAccessInheritanceArg = new SetAccessInheritanceArg(str2, accessInheritance);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(setAccessInheritanceArg, setAccessInheritanceArg.toStringMultiline());
                    return setAccessInheritanceArg;
                }
                m5288 = "Required field \"shared_folder_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return setAccessInheritanceArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SetAccessInheritanceArg setAccessInheritanceArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("shared_folder_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) setAccessInheritanceArg.sharedFolderId, w51Var);
            w51Var.mo5803("access_inheritance");
            AccessInheritance.Serializer.INSTANCE.serialize(setAccessInheritanceArg.accessInheritance, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SetAccessInheritanceArg(String str) {
        this(str, AccessInheritance.INHERIT);
    }

    public SetAccessInheritanceArg(String str, AccessInheritance accessInheritance) {
        if (accessInheritance == null) {
            jk.m6316("Required value for 'accessInheritance' is null");
            throw null;
        }
        this.accessInheritance = accessInheritance;
        if (str == null) {
            jk.m6316("Required value for 'sharedFolderId' is null");
            throw null;
        }
        if (Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            this.sharedFolderId = str;
        } else {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SetAccessInheritanceArg setAccessInheritanceArg;
        String str;
        String str2;
        AccessInheritance accessInheritance;
        AccessInheritance accessInheritance2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sharedFolderId) == (str2 = (setAccessInheritanceArg = (SetAccessInheritanceArg) obj).sharedFolderId) || str.equals(str2)) && ((accessInheritance = this.accessInheritance) == (accessInheritance2 = setAccessInheritanceArg.accessInheritance) || accessInheritance.equals(accessInheritance2));
        }
        return true;
    }

    public AccessInheritance getAccessInheritance() {
        return this.accessInheritance;
    }

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accessInheritance, this.sharedFolderId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
