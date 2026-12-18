package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ShowcaseExternalSharingPolicy;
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
public class ShowcaseChangeExternalSharingPolicyDetails {
    protected final ShowcaseExternalSharingPolicy newValue;
    protected final ShowcaseExternalSharingPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ShowcaseChangeExternalSharingPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ShowcaseChangeExternalSharingPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ShowcaseChangeExternalSharingPolicyDetails showcaseChangeExternalSharingPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy = null;
                ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        showcaseExternalSharingPolicy = ShowcaseExternalSharingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        showcaseExternalSharingPolicy2 = ShowcaseExternalSharingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (showcaseExternalSharingPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (showcaseExternalSharingPolicy2 != null) {
                        showcaseChangeExternalSharingPolicyDetails = new ShowcaseChangeExternalSharingPolicyDetails(showcaseExternalSharingPolicy, showcaseExternalSharingPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(showcaseChangeExternalSharingPolicyDetails, showcaseChangeExternalSharingPolicyDetails.toStringMultiline());
                        return showcaseChangeExternalSharingPolicyDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return showcaseChangeExternalSharingPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ShowcaseChangeExternalSharingPolicyDetails showcaseChangeExternalSharingPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ShowcaseExternalSharingPolicy.Serializer serializer = ShowcaseExternalSharingPolicy.Serializer.INSTANCE;
            serializer.serialize(showcaseChangeExternalSharingPolicyDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(showcaseChangeExternalSharingPolicyDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ShowcaseChangeExternalSharingPolicyDetails(ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy, ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy2) {
        if (showcaseExternalSharingPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = showcaseExternalSharingPolicy;
        if (showcaseExternalSharingPolicy2 != null) {
            this.previousValue = showcaseExternalSharingPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ShowcaseChangeExternalSharingPolicyDetails showcaseChangeExternalSharingPolicyDetails;
        ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy;
        ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy2;
        ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy3;
        ShowcaseExternalSharingPolicy showcaseExternalSharingPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((showcaseExternalSharingPolicy = this.newValue) == (showcaseExternalSharingPolicy2 = (showcaseChangeExternalSharingPolicyDetails = (ShowcaseChangeExternalSharingPolicyDetails) obj).newValue) || showcaseExternalSharingPolicy.equals(showcaseExternalSharingPolicy2)) && ((showcaseExternalSharingPolicy3 = this.previousValue) == (showcaseExternalSharingPolicy4 = showcaseChangeExternalSharingPolicyDetails.previousValue) || showcaseExternalSharingPolicy3.equals(showcaseExternalSharingPolicy4));
        }
        return true;
    }

    public ShowcaseExternalSharingPolicy getNewValue() {
        return this.newValue;
    }

    public ShowcaseExternalSharingPolicy getPreviousValue() {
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
