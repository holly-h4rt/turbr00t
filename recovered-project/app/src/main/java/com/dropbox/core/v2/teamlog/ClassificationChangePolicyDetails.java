package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ClassificationPolicyEnumWrapper;
import com.dropbox.core.v2.teamlog.ClassificationType;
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
public class ClassificationChangePolicyDetails {
    protected final ClassificationType classificationType;
    protected final ClassificationPolicyEnumWrapper newValue;
    protected final ClassificationPolicyEnumWrapper previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ClassificationChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ClassificationChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ClassificationChangePolicyDetails classificationChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper = null;
                ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper2 = null;
                ClassificationType classificationType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        classificationPolicyEnumWrapper = ClassificationPolicyEnumWrapper.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        classificationPolicyEnumWrapper2 = ClassificationPolicyEnumWrapper.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("classification_type".equals(mo4081)) {
                        classificationType = ClassificationType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (classificationPolicyEnumWrapper == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else if (classificationPolicyEnumWrapper2 == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (classificationType != null) {
                        classificationChangePolicyDetails = new ClassificationChangePolicyDetails(classificationPolicyEnumWrapper, classificationPolicyEnumWrapper2, classificationType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(classificationChangePolicyDetails, classificationChangePolicyDetails.toStringMultiline());
                        return classificationChangePolicyDetails;
                    }
                    m5288 = "Required field \"classification_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return classificationChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ClassificationChangePolicyDetails classificationChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            ClassificationPolicyEnumWrapper.Serializer serializer = ClassificationPolicyEnumWrapper.Serializer.INSTANCE;
            serializer.serialize(classificationChangePolicyDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(classificationChangePolicyDetails.newValue, w51Var);
            w51Var.mo5803("classification_type");
            ClassificationType.Serializer.INSTANCE.serialize(classificationChangePolicyDetails.classificationType, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ClassificationChangePolicyDetails(ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper, ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper2, ClassificationType classificationType) {
        if (classificationPolicyEnumWrapper == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = classificationPolicyEnumWrapper;
        if (classificationPolicyEnumWrapper2 == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = classificationPolicyEnumWrapper2;
        if (classificationType != null) {
            this.classificationType = classificationType;
        } else {
            jk.m6316("Required value for 'classificationType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ClassificationChangePolicyDetails classificationChangePolicyDetails;
        ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper;
        ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper2;
        ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper3;
        ClassificationPolicyEnumWrapper classificationPolicyEnumWrapper4;
        ClassificationType classificationType;
        ClassificationType classificationType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((classificationPolicyEnumWrapper = this.previousValue) == (classificationPolicyEnumWrapper2 = (classificationChangePolicyDetails = (ClassificationChangePolicyDetails) obj).previousValue) || classificationPolicyEnumWrapper.equals(classificationPolicyEnumWrapper2)) && (((classificationPolicyEnumWrapper3 = this.newValue) == (classificationPolicyEnumWrapper4 = classificationChangePolicyDetails.newValue) || classificationPolicyEnumWrapper3.equals(classificationPolicyEnumWrapper4)) && ((classificationType = this.classificationType) == (classificationType2 = classificationChangePolicyDetails.classificationType) || classificationType.equals(classificationType2)));
        }
        return true;
    }

    public ClassificationType getClassificationType() {
        return this.classificationType;
    }

    public ClassificationPolicyEnumWrapper getNewValue() {
        return this.newValue;
    }

    public ClassificationPolicyEnumWrapper getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue, this.classificationType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
