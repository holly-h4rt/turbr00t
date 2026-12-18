package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.Visibility;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CollectionLinkMetadata extends LinkMetadata {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CollectionLinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("collection".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public CollectionLinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            CollectionLinkMetadata collectionLinkMetadata = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                Visibility visibility = null;
                Date date = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("url".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("visibility".equals(mo4081)) {
                        visibility = Visibility.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("expires".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"url\" missing.";
                } else {
                    if (visibility != null) {
                        collectionLinkMetadata = new CollectionLinkMetadata(str2, visibility, date);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(collectionLinkMetadata, collectionLinkMetadata.toStringMultiline());
                        return collectionLinkMetadata;
                    }
                    m5288 = "Required field \"visibility\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return collectionLinkMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CollectionLinkMetadata collectionLinkMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("collection", w51Var);
            w51Var.mo5803("url");
            StoneSerializers.string().serialize((StoneSerializer<String>) collectionLinkMetadata.url, w51Var);
            w51Var.mo5803("visibility");
            Visibility.Serializer.INSTANCE.serialize(collectionLinkMetadata.visibility, w51Var);
            if (collectionLinkMetadata.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) collectionLinkMetadata.expires, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CollectionLinkMetadata(String str, Visibility visibility) {
        this(str, visibility, null);
    }

    public CollectionLinkMetadata(String str, Visibility visibility, Date date) {
        super(str, visibility, date);
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public boolean equals(Object obj) {
        CollectionLinkMetadata collectionLinkMetadata;
        String str;
        String str2;
        Visibility visibility;
        Visibility visibility2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (collectionLinkMetadata = (CollectionLinkMetadata) obj).url) || str.equals(str2)) && ((visibility = this.visibility) == (visibility2 = collectionLinkMetadata.visibility) || visibility.equals(visibility2)))) {
            Date date = this.expires;
            Date date2 = collectionLinkMetadata.expires;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public Date getExpires() {
        return this.expires;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public String getUrl() {
        return this.url;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public Visibility getVisibility() {
        return this.visibility;
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.LinkMetadata
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
