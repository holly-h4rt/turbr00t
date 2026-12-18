package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.sharing.CollectionLinkMetadata;
import com.dropbox.core.v2.sharing.PathLinkMetadata;
import com.dropbox.core.v2.sharing.Visibility;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LinkMetadata {
    protected final Date expires;
    protected final String url;
    protected final Visibility visibility;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<LinkMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public LinkMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            LinkMetadata deserialize;
            LinkMetadata linkMetadata = null;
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
                } else if (visibility != null) {
                    linkMetadata = new LinkMetadata(str2, visibility, date);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(linkMetadata, linkMetadata.toStringMultiline());
                } else {
                    m5288 = "Required field \"visibility\" missing.";
                }
                hb1.m5791(m5288, f61Var);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("path".equals(str)) {
                    deserialize = PathLinkMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("collection".equals(str)) {
                    deserialize = CollectionLinkMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
                    hb1.m5791(m5288, f61Var);
                }
                linkMetadata = deserialize;
                if (!z) {
                }
                StoneDeserializerLogger.log(linkMetadata, linkMetadata.toStringMultiline());
            }
            return linkMetadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LinkMetadata linkMetadata, w51 w51Var, boolean z) {
            if (linkMetadata instanceof PathLinkMetadata) {
                PathLinkMetadata.Serializer.INSTANCE.serialize((PathLinkMetadata) linkMetadata, w51Var, z);
                return;
            }
            if (linkMetadata instanceof CollectionLinkMetadata) {
                CollectionLinkMetadata.Serializer.INSTANCE.serialize((CollectionLinkMetadata) linkMetadata, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("url");
            StoneSerializers.string().serialize((StoneSerializer<String>) linkMetadata.url, w51Var);
            w51Var.mo5803("visibility");
            Visibility.Serializer.INSTANCE.serialize(linkMetadata.visibility, w51Var);
            if (linkMetadata.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) linkMetadata.expires, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LinkMetadata(String str, Visibility visibility) {
        this(str, visibility, null);
    }

    public LinkMetadata(String str, Visibility visibility, Date date) {
        if (str == null) {
            jk.m6316("Required value for 'url' is null");
            throw null;
        }
        this.url = str;
        if (visibility == null) {
            jk.m6316("Required value for 'visibility' is null");
            throw null;
        }
        this.visibility = visibility;
        this.expires = LangUtil.truncateMillis(date);
    }

    public boolean equals(Object obj) {
        LinkMetadata linkMetadata;
        String str;
        String str2;
        Visibility visibility;
        Visibility visibility2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.url) == (str2 = (linkMetadata = (LinkMetadata) obj).url) || str.equals(str2)) && ((visibility = this.visibility) == (visibility2 = linkMetadata.visibility) || visibility.equals(visibility2)))) {
            Date date = this.expires;
            Date date2 = linkMetadata.expires;
            if (date == date2) {
                return true;
            }
            if (date != null && date.equals(date2)) {
                return true;
            }
        }
        return false;
    }

    public Date getExpires() {
        return this.expires;
    }

    public String getUrl() {
        return this.url;
    }

    public Visibility getVisibility() {
        return this.visibility;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.url, this.visibility, this.expires});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
