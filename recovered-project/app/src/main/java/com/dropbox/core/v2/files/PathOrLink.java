package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.SharedLinkFileInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PathOrLink {
    public static final PathOrLink OTHER = new PathOrLink().withTag(Tag.OTHER);
    private Tag _tag;
    private SharedLinkFileInfo linkValue;
    private String pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.PathOrLink$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$PathOrLink$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$PathOrLink$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PathOrLink$Tag[Tag.LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PathOrLink$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PathOrLink> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PathOrLink deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            PathOrLink path = "path".equals(readTag) ? PathOrLink.path((String) f30.m5273("path", f61Var, f61Var)) : "link".equals(readTag) ? PathOrLink.link(SharedLinkFileInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : PathOrLink.OTHER;
            if (z) {
                return path;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return path;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PathOrLink pathOrLink, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PathOrLink$Tag[pathOrLink.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path", w51Var);
                w51Var.mo5803("path");
                StoneSerializers.string().serialize((StoneSerializer<String>) pathOrLink.pathValue, w51Var);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("link", w51Var);
                SharedLinkFileInfo.Serializer.INSTANCE.serialize(pathOrLink.linkValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        LINK,
        OTHER
    }

    private PathOrLink() {
    }

    public static PathOrLink link(SharedLinkFileInfo sharedLinkFileInfo) {
        if (sharedLinkFileInfo != null) {
            return new PathOrLink().withTagAndLink(Tag.LINK, sharedLinkFileInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static PathOrLink path(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
                return new PathOrLink().withTagAndPath(Tag.PATH, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private PathOrLink withTag(Tag tag) {
        PathOrLink pathOrLink = new PathOrLink();
        pathOrLink._tag = tag;
        return pathOrLink;
    }

    private PathOrLink withTagAndLink(Tag tag, SharedLinkFileInfo sharedLinkFileInfo) {
        PathOrLink pathOrLink = new PathOrLink();
        pathOrLink._tag = tag;
        pathOrLink.linkValue = sharedLinkFileInfo;
        return pathOrLink;
    }

    private PathOrLink withTagAndPath(Tag tag, String str) {
        PathOrLink pathOrLink = new PathOrLink();
        pathOrLink._tag = tag;
        pathOrLink.pathValue = str;
        return pathOrLink;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PathOrLink)) {
            PathOrLink pathOrLink = (PathOrLink) obj;
            Tag tag = this._tag;
            if (tag == pathOrLink._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PathOrLink$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.pathValue;
                    String str2 = pathOrLink.pathValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SharedLinkFileInfo sharedLinkFileInfo = this.linkValue;
                    SharedLinkFileInfo sharedLinkFileInfo2 = pathOrLink.linkValue;
                    if (sharedLinkFileInfo == sharedLinkFileInfo2 || sharedLinkFileInfo.equals(sharedLinkFileInfo2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public SharedLinkFileInfo getLinkValue() {
        Tag tag = this._tag;
        if (tag == Tag.LINK) {
            return this.linkValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.LINK, but was Tag.");
        return null;
    }

    public String getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue, this.linkValue});
    }

    public boolean isLink() {
        return this._tag == Tag.LINK;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
