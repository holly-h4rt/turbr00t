package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PlacementRestriction;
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
public class DataPlacementRestrictionSatisfyPolicyDetails {
    protected final PlacementRestriction placementRestriction;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DataPlacementRestrictionSatisfyPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DataPlacementRestrictionSatisfyPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DataPlacementRestrictionSatisfyPolicyDetails dataPlacementRestrictionSatisfyPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PlacementRestriction placementRestriction = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("placement_restriction", f61Var)) {
                        placementRestriction = PlacementRestriction.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (placementRestriction != null) {
                    dataPlacementRestrictionSatisfyPolicyDetails = new DataPlacementRestrictionSatisfyPolicyDetails(placementRestriction);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(dataPlacementRestrictionSatisfyPolicyDetails, dataPlacementRestrictionSatisfyPolicyDetails.toStringMultiline());
                    return dataPlacementRestrictionSatisfyPolicyDetails;
                }
                m5288 = "Required field \"placement_restriction\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return dataPlacementRestrictionSatisfyPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DataPlacementRestrictionSatisfyPolicyDetails dataPlacementRestrictionSatisfyPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("placement_restriction");
            PlacementRestriction.Serializer.INSTANCE.serialize(dataPlacementRestrictionSatisfyPolicyDetails.placementRestriction, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DataPlacementRestrictionSatisfyPolicyDetails(PlacementRestriction placementRestriction) {
        if (placementRestriction != null) {
            this.placementRestriction = placementRestriction;
        } else {
            jk.m6316("Required value for 'placementRestriction' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PlacementRestriction placementRestriction;
        PlacementRestriction placementRestriction2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((placementRestriction = this.placementRestriction) == (placementRestriction2 = ((DataPlacementRestrictionSatisfyPolicyDetails) obj).placementRestriction) || placementRestriction.equals(placementRestriction2));
        }
        return true;
    }

    public PlacementRestriction getPlacementRestriction() {
        return this.placementRestriction;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.placementRestriction});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
