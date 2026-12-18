package com.dropbox.core.v2.common;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.common.RootInfo;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PathRootError {
    public static final PathRootError NO_PERMISSION = new PathRootError().withTag(Tag.NO_PERMISSION);
    public static final PathRootError OTHER = new PathRootError().withTag(Tag.OTHER);
    private Tag _tag;
    private RootInfo invalidRootValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.common.PathRootError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$common$PathRootError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$common$PathRootError$Tag = iArr;
            try {
                iArr[Tag.INVALID_ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$common$PathRootError$Tag[Tag.NO_PERMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$common$PathRootError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PathRootError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PathRootError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            PathRootError pathRootError;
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
            if ("invalid_root".equals(readTag)) {
                StoneSerializer.expectField("invalid_root", f61Var);
                pathRootError = PathRootError.invalidRoot(RootInfo.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                pathRootError = "no_permission".equals(readTag) ? PathRootError.NO_PERMISSION : PathRootError.OTHER;
            }
            if (z) {
                return pathRootError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return pathRootError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PathRootError pathRootError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$common$PathRootError$Tag[pathRootError.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? "other" : "no_permission");
                return;
            }
            w51Var.mo5816();
            writeTag("invalid_root", w51Var);
            w51Var.mo5803("invalid_root");
            RootInfo.Serializer.INSTANCE.serialize((RootInfo.Serializer) pathRootError.invalidRootValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        INVALID_ROOT,
        NO_PERMISSION,
        OTHER
    }

    private PathRootError() {
    }

    public static PathRootError invalidRoot(RootInfo rootInfo) {
        if (rootInfo != null) {
            return new PathRootError().withTagAndInvalidRoot(Tag.INVALID_ROOT, rootInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private PathRootError withTag(Tag tag) {
        PathRootError pathRootError = new PathRootError();
        pathRootError._tag = tag;
        return pathRootError;
    }

    private PathRootError withTagAndInvalidRoot(Tag tag, RootInfo rootInfo) {
        PathRootError pathRootError = new PathRootError();
        pathRootError._tag = tag;
        pathRootError.invalidRootValue = rootInfo;
        return pathRootError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PathRootError)) {
            PathRootError pathRootError = (PathRootError) obj;
            Tag tag = this._tag;
            if (tag == pathRootError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$common$PathRootError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    RootInfo rootInfo = this.invalidRootValue;
                    RootInfo rootInfo2 = pathRootError.invalidRootValue;
                    if (rootInfo == rootInfo2 || rootInfo.equals(rootInfo2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public RootInfo getInvalidRootValue() {
        Tag tag = this._tag;
        if (tag == Tag.INVALID_ROOT) {
            return this.invalidRootValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INVALID_ROOT, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.invalidRootValue});
    }

    public boolean isInvalidRoot() {
        return this._tag == Tag.INVALID_ROOT;
    }

    public boolean isNoPermission() {
        return this._tag == Tag.NO_PERMISSION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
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
