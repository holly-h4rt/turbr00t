package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.FileProviderMigrationPolicyState;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileProviderMigrationPolicyChangedDetails {
    protected final FileProviderMigrationPolicyState newValue;
    protected final FileProviderMigrationPolicyState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileProviderMigrationPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileProviderMigrationPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileProviderMigrationPolicyChangedDetails fileProviderMigrationPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileProviderMigrationPolicyState fileProviderMigrationPolicyState = null;
                FileProviderMigrationPolicyState fileProviderMigrationPolicyState2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        fileProviderMigrationPolicyState = FileProviderMigrationPolicyState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        fileProviderMigrationPolicyState2 = FileProviderMigrationPolicyState.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileProviderMigrationPolicyState == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (fileProviderMigrationPolicyState2 != null) {
                        fileProviderMigrationPolicyChangedDetails = new FileProviderMigrationPolicyChangedDetails(fileProviderMigrationPolicyState, fileProviderMigrationPolicyState2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileProviderMigrationPolicyChangedDetails, fileProviderMigrationPolicyChangedDetails.toStringMultiline());
                        return fileProviderMigrationPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileProviderMigrationPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileProviderMigrationPolicyChangedDetails fileProviderMigrationPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            FileProviderMigrationPolicyState.Serializer serializer = FileProviderMigrationPolicyState.Serializer.INSTANCE;
            serializer.serialize(fileProviderMigrationPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(fileProviderMigrationPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileProviderMigrationPolicyChangedDetails(FileProviderMigrationPolicyState fileProviderMigrationPolicyState, FileProviderMigrationPolicyState fileProviderMigrationPolicyState2) {
        if (fileProviderMigrationPolicyState == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = fileProviderMigrationPolicyState;
        if (fileProviderMigrationPolicyState2 != null) {
            this.previousValue = fileProviderMigrationPolicyState2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FileProviderMigrationPolicyChangedDetails fileProviderMigrationPolicyChangedDetails;
        FileProviderMigrationPolicyState fileProviderMigrationPolicyState;
        FileProviderMigrationPolicyState fileProviderMigrationPolicyState2;
        FileProviderMigrationPolicyState fileProviderMigrationPolicyState3;
        FileProviderMigrationPolicyState fileProviderMigrationPolicyState4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileProviderMigrationPolicyState = this.newValue) == (fileProviderMigrationPolicyState2 = (fileProviderMigrationPolicyChangedDetails = (FileProviderMigrationPolicyChangedDetails) obj).newValue) || fileProviderMigrationPolicyState.equals(fileProviderMigrationPolicyState2)) && ((fileProviderMigrationPolicyState3 = this.previousValue) == (fileProviderMigrationPolicyState4 = fileProviderMigrationPolicyChangedDetails.previousValue) || fileProviderMigrationPolicyState3.equals(fileProviderMigrationPolicyState4));
        }
        return true;
    }

    public FileProviderMigrationPolicyState getNewValue() {
        return this.newValue;
    }

    public FileProviderMigrationPolicyState getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
