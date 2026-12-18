package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ShowcaseEnabledPolicy;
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
public class ShowcaseChangeEnabledPolicyDetails {
    protected final ShowcaseEnabledPolicy newValue;
    protected final ShowcaseEnabledPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ShowcaseChangeEnabledPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ShowcaseChangeEnabledPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ShowcaseChangeEnabledPolicyDetails showcaseChangeEnabledPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ShowcaseEnabledPolicy showcaseEnabledPolicy = null;
                ShowcaseEnabledPolicy showcaseEnabledPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        showcaseEnabledPolicy = ShowcaseEnabledPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        showcaseEnabledPolicy2 = ShowcaseEnabledPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (showcaseEnabledPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (showcaseEnabledPolicy2 != null) {
                        showcaseChangeEnabledPolicyDetails = new ShowcaseChangeEnabledPolicyDetails(showcaseEnabledPolicy, showcaseEnabledPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(showcaseChangeEnabledPolicyDetails, showcaseChangeEnabledPolicyDetails.toStringMultiline());
                        return showcaseChangeEnabledPolicyDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return showcaseChangeEnabledPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ShowcaseChangeEnabledPolicyDetails showcaseChangeEnabledPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ShowcaseEnabledPolicy.Serializer serializer = ShowcaseEnabledPolicy.Serializer.INSTANCE;
            serializer.serialize(showcaseChangeEnabledPolicyDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(showcaseChangeEnabledPolicyDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ShowcaseChangeEnabledPolicyDetails(ShowcaseEnabledPolicy showcaseEnabledPolicy, ShowcaseEnabledPolicy showcaseEnabledPolicy2) {
        if (showcaseEnabledPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = showcaseEnabledPolicy;
        if (showcaseEnabledPolicy2 != null) {
            this.previousValue = showcaseEnabledPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ShowcaseChangeEnabledPolicyDetails showcaseChangeEnabledPolicyDetails;
        ShowcaseEnabledPolicy showcaseEnabledPolicy;
        ShowcaseEnabledPolicy showcaseEnabledPolicy2;
        ShowcaseEnabledPolicy showcaseEnabledPolicy3;
        ShowcaseEnabledPolicy showcaseEnabledPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((showcaseEnabledPolicy = this.newValue) == (showcaseEnabledPolicy2 = (showcaseChangeEnabledPolicyDetails = (ShowcaseChangeEnabledPolicyDetails) obj).newValue) || showcaseEnabledPolicy.equals(showcaseEnabledPolicy2)) && ((showcaseEnabledPolicy3 = this.previousValue) == (showcaseEnabledPolicy4 = showcaseChangeEnabledPolicyDetails.previousValue) || showcaseEnabledPolicy3.equals(showcaseEnabledPolicy4));
        }
        return true;
    }

    public ShowcaseEnabledPolicy getNewValue() {
        return this.newValue;
    }

    public ShowcaseEnabledPolicy getPreviousValue() {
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
