package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.RevokeLinkedApiAppArg;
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
/* loaded from: classes.dex */
public class RevokeLinkedApiAppBatchArg {
    protected final List<RevokeLinkedApiAppArg> revokeLinkedApp;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RevokeLinkedApiAppBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RevokeLinkedApiAppBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RevokeLinkedApiAppBatchArg revokeLinkedApiAppBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("revoke_linked_app", f61Var)) {
                        list = (List) StoneSerializers.list(RevokeLinkedApiAppArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    revokeLinkedApiAppBatchArg = new RevokeLinkedApiAppBatchArg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(revokeLinkedApiAppBatchArg, revokeLinkedApiAppBatchArg.toStringMultiline());
                    return revokeLinkedApiAppBatchArg;
                }
                m5288 = "Required field \"revoke_linked_app\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return revokeLinkedApiAppBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RevokeLinkedApiAppBatchArg revokeLinkedApiAppBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("revoke_linked_app");
            StoneSerializers.list(RevokeLinkedApiAppArg.Serializer.INSTANCE).serialize((StoneSerializer) revokeLinkedApiAppBatchArg.revokeLinkedApp, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RevokeLinkedApiAppBatchArg(List<RevokeLinkedApiAppArg> list) {
        if (list == null) {
            jk.m6316("Required value for 'revokeLinkedApp' is null");
            throw null;
        }
        Iterator<RevokeLinkedApiAppArg> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'revokeLinkedApp' is null");
                throw null;
            }
        }
        this.revokeLinkedApp = list;
    }

    public boolean equals(Object obj) {
        List<RevokeLinkedApiAppArg> list;
        List<RevokeLinkedApiAppArg> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.revokeLinkedApp) == (list2 = ((RevokeLinkedApiAppBatchArg) obj).revokeLinkedApp) || list.equals(list2));
        }
        return true;
    }

    public List<RevokeLinkedApiAppArg> getRevokeLinkedApp() {
        return this.revokeLinkedApp;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.revokeLinkedApp});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
