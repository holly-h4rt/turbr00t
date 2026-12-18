package com.dropbox.core.v2.teamlog;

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

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SfAddGroupDetails {
    protected final String originalFolderName;
    protected final String sharingPermission;
    protected final long targetAssetIndex;
    protected final String teamName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SfAddGroupDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SfAddGroupDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("target_asset_index".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("original_folder_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("team_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sharing_permission".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l == null) {
                    m5288 = "Required field \"target_asset_index\" missing.";
                } else if (str2 == null) {
                    m5288 = "Required field \"original_folder_name\" missing.";
                } else {
                    if (str3 != null) {
                        SfAddGroupDetails sfAddGroupDetails = new SfAddGroupDetails(l.longValue(), str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sfAddGroupDetails, sfAddGroupDetails.toStringMultiline());
                        return sfAddGroupDetails;
                    }
                    m5288 = "Required field \"team_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SfAddGroupDetails sfAddGroupDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("target_asset_index");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(sfAddGroupDetails.targetAssetIndex), w51Var);
            w51Var.mo5803("original_folder_name");
            zw1.m10459(StoneSerializers.string(), sfAddGroupDetails.originalFolderName, w51Var, "team_name").serialize((StoneSerializer) sfAddGroupDetails.teamName, w51Var);
            if (sfAddGroupDetails.sharingPermission != null) {
                zw1.m10447("sharing_permission", w51Var).serialize((StoneSerializer) sfAddGroupDetails.sharingPermission, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SfAddGroupDetails(long j, String str, String str2) {
        this(j, str, str2, null);
    }

    public SfAddGroupDetails(long j, String str, String str2, String str3) {
        this.targetAssetIndex = j;
        if (str == null) {
            jk.m6316("Required value for 'originalFolderName' is null");
            throw null;
        }
        this.originalFolderName = str;
        this.sharingPermission = str3;
        if (str2 != null) {
            this.teamName = str2;
        } else {
            jk.m6316("Required value for 'teamName' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            SfAddGroupDetails sfAddGroupDetails = (SfAddGroupDetails) obj;
            if (this.targetAssetIndex == sfAddGroupDetails.targetAssetIndex && (((str = this.originalFolderName) == (str2 = sfAddGroupDetails.originalFolderName) || str.equals(str2)) && ((str3 = this.teamName) == (str4 = sfAddGroupDetails.teamName) || str3.equals(str4)))) {
                String str5 = this.sharingPermission;
                String str6 = sfAddGroupDetails.sharingPermission;
                if (str5 == str6) {
                    return true;
                }
                if (str5 != null && str5.equals(str6)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getOriginalFolderName() {
        return this.originalFolderName;
    }

    public String getSharingPermission() {
        return this.sharingPermission;
    }

    public long getTargetAssetIndex() {
        return this.targetAssetIndex;
    }

    public String getTeamName() {
        return this.teamName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.targetAssetIndex), this.originalFolderName, this.sharingPermission, this.teamName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
