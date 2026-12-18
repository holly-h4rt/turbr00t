package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.users.UserFeature;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class UserFeaturesGetValuesBatchArg {
    protected final List<UserFeature> features;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<UserFeaturesGetValuesBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserFeaturesGetValuesBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserFeaturesGetValuesBatchArg userFeaturesGetValuesBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("features", f61Var)) {
                        list = (List) StoneSerializers.list(UserFeature.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    userFeaturesGetValuesBatchArg = new UserFeaturesGetValuesBatchArg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(userFeaturesGetValuesBatchArg, userFeaturesGetValuesBatchArg.toStringMultiline());
                    return userFeaturesGetValuesBatchArg;
                }
                m5288 = "Required field \"features\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userFeaturesGetValuesBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserFeaturesGetValuesBatchArg userFeaturesGetValuesBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("features");
            StoneSerializers.list(UserFeature.Serializer.INSTANCE).serialize((StoneSerializer) userFeaturesGetValuesBatchArg.features, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserFeaturesGetValuesBatchArg(List<UserFeature> list) {
        if (list == null) {
            jk.m6316("Required value for 'features' is null");
            throw null;
        }
        Iterator<UserFeature> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'features' is null");
                throw null;
            }
        }
        this.features = list;
    }

    public boolean equals(Object obj) {
        List<UserFeature> list;
        List<UserFeature> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.features) == (list2 = ((UserFeaturesGetValuesBatchArg) obj).features) || list.equals(list2));
        }
        return true;
    }

    public List<UserFeature> getFeatures() {
        return this.features;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.features});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
