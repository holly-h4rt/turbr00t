package com.dropbox.core.v2.team;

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
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistAddArgs {
    protected final List<String> domains;
    protected final List<String> emails;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<String> domains = null;
        protected List<String> emails = null;

        public SharingAllowlistAddArgs build() {
            return new SharingAllowlistAddArgs(this.domains, this.emails);
        }

        public Builder withDomains(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'domains' is null");
                        return null;
                    }
                }
            }
            this.domains = list;
            return this;
        }

        public Builder withEmails(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'emails' is null");
                        return null;
                    }
                }
            }
            this.emails = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharingAllowlistAddArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingAllowlistAddArgs deserialize(f61 f61Var, boolean z) {
            String str;
            List list = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            List list2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("domains".equals(mo4081)) {
                    list = (List) zw1.m10452(f61Var);
                } else if ("emails".equals(mo4081)) {
                    list2 = (List) zw1.m10452(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            SharingAllowlistAddArgs sharingAllowlistAddArgs = new SharingAllowlistAddArgs(list, list2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sharingAllowlistAddArgs, sharingAllowlistAddArgs.toStringMultiline());
            return sharingAllowlistAddArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingAllowlistAddArgs sharingAllowlistAddArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (sharingAllowlistAddArgs.domains != null) {
                zw1.m10454("domains", w51Var).serialize((StoneSerializer) sharingAllowlistAddArgs.domains, w51Var);
            }
            if (sharingAllowlistAddArgs.emails != null) {
                zw1.m10454("emails", w51Var).serialize((StoneSerializer) sharingAllowlistAddArgs.emails, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingAllowlistAddArgs() {
        this(null, null);
    }

    public SharingAllowlistAddArgs(List<String> list, List<String> list2) {
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'domains' is null");
                    throw null;
                }
            }
        }
        this.domains = list;
        if (list2 != null) {
            Iterator<String> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'emails' is null");
                    throw null;
                }
            }
        }
        this.emails = list2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        SharingAllowlistAddArgs sharingAllowlistAddArgs;
        List<String> list;
        List<String> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((list = this.domains) == (list2 = (sharingAllowlistAddArgs = (SharingAllowlistAddArgs) obj).domains) || (list != null && list.equals(list2)))) {
            List<String> list3 = this.emails;
            List<String> list4 = sharingAllowlistAddArgs.emails;
            if (list3 == list4) {
                return true;
            }
            if (list3 != null && list3.equals(list4)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getDomains() {
        return this.domains;
    }

    public List<String> getEmails() {
        return this.emails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.domains, this.emails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
