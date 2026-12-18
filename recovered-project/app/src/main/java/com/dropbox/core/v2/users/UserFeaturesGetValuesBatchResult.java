package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.users.UserFeatureValue;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class UserFeaturesGetValuesBatchResult {
    protected final List<UserFeatureValue> values;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<UserFeaturesGetValuesBatchResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserFeaturesGetValuesBatchResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserFeaturesGetValuesBatchResult userFeaturesGetValuesBatchResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("values", f61Var)) {
                        list = (List) StoneSerializers.list(UserFeatureValue.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    userFeaturesGetValuesBatchResult = new UserFeaturesGetValuesBatchResult(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(userFeaturesGetValuesBatchResult, userFeaturesGetValuesBatchResult.toStringMultiline());
                    return userFeaturesGetValuesBatchResult;
                }
                m5288 = "Required field \"values\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userFeaturesGetValuesBatchResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserFeaturesGetValuesBatchResult userFeaturesGetValuesBatchResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("values");
            StoneSerializers.list(UserFeatureValue.Serializer.INSTANCE).serialize((StoneSerializer) userFeaturesGetValuesBatchResult.values, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserFeaturesGetValuesBatchResult(List<UserFeatureValue> list) {
        if (list == null) {
            jk.m6316("Required value for 'values' is null");
            throw null;
        }
        Iterator<UserFeatureValue> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'values' is null");
                throw null;
            }
        }
        this.values = list;
    }

    public boolean equals(Object obj) {
        List<UserFeatureValue> list;
        List<UserFeatureValue> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.values) == (list2 = ((UserFeaturesGetValuesBatchResult) obj).values) || list.equals(list2));
        }
        return true;
    }

    public List<UserFeatureValue> getValues() {
        return this.values;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.values});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
