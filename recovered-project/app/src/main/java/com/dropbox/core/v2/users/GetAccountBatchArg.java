package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetAccountBatchArg {
    protected final List<String> accountIds;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GetAccountBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetAccountBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetAccountBatchArg getAccountBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("account_ids", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    getAccountBatchArg = new GetAccountBatchArg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(getAccountBatchArg, getAccountBatchArg.toStringMultiline());
                    return getAccountBatchArg;
                }
                m5288 = "Required field \"account_ids\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getAccountBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetAccountBatchArg getAccountBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("account_ids", w51Var).serialize((StoneSerializer) getAccountBatchArg.accountIds, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetAccountBatchArg(List<String> list) {
        if (list == null) {
            jk.m6316("Required value for 'accountIds' is null");
            throw null;
        }
        if (list.size() < 1) {
            jk.m6316("List 'accountIds' has fewer than 1 items");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'accountIds' is null");
                throw null;
            }
            if (str.length() < 40) {
                jk.m6316("Stringan item in list 'accountIds' is shorter than 40");
                throw null;
            }
            if (str.length() > 40) {
                jk.m6316("Stringan item in list 'accountIds' is longer than 40");
                throw null;
            }
        }
        this.accountIds = list;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.accountIds) == (list2 = ((GetAccountBatchArg) obj).accountIds) || list.equals(list2));
        }
        return true;
    }

    public List<String> getAccountIds() {
        return this.accountIds;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accountIds});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
