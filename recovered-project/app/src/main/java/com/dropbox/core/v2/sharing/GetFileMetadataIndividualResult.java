package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharedFileMetadata;
import com.dropbox.core.v2.sharing.SharingFileAccessError;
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
public final class GetFileMetadataIndividualResult {
    public static final GetFileMetadataIndividualResult OTHER = new GetFileMetadataIndividualResult().withTag(Tag.OTHER);
    private Tag _tag;
    private SharingFileAccessError accessErrorValue;
    private SharedFileMetadata metadataValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.GetFileMetadataIndividualResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$GetFileMetadataIndividualResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$GetFileMetadataIndividualResult$Tag = iArr;
            try {
                iArr[Tag.METADATA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$GetFileMetadataIndividualResult$Tag[Tag.ACCESS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$GetFileMetadataIndividualResult$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GetFileMetadataIndividualResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GetFileMetadataIndividualResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            GetFileMetadataIndividualResult getFileMetadataIndividualResult;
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
            if ("metadata".equals(readTag)) {
                getFileMetadataIndividualResult = GetFileMetadataIndividualResult.metadata(SharedFileMetadata.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("access_error".equals(readTag)) {
                StoneSerializer.expectField("access_error", f61Var);
                getFileMetadataIndividualResult = GetFileMetadataIndividualResult.accessError(SharingFileAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                getFileMetadataIndividualResult = GetFileMetadataIndividualResult.OTHER;
            }
            if (z) {
                return getFileMetadataIndividualResult;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return getFileMetadataIndividualResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GetFileMetadataIndividualResult getFileMetadataIndividualResult, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$GetFileMetadataIndividualResult$Tag[getFileMetadataIndividualResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("metadata", w51Var);
                SharedFileMetadata.Serializer.INSTANCE.serialize(getFileMetadataIndividualResult.metadataValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                SharingFileAccessError.Serializer.INSTANCE.serialize(getFileMetadataIndividualResult.accessErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        METADATA,
        ACCESS_ERROR,
        OTHER
    }

    private GetFileMetadataIndividualResult() {
    }

    public static GetFileMetadataIndividualResult accessError(SharingFileAccessError sharingFileAccessError) {
        if (sharingFileAccessError != null) {
            return new GetFileMetadataIndividualResult().withTagAndAccessError(Tag.ACCESS_ERROR, sharingFileAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static GetFileMetadataIndividualResult metadata(SharedFileMetadata sharedFileMetadata) {
        if (sharedFileMetadata != null) {
            return new GetFileMetadataIndividualResult().withTagAndMetadata(Tag.METADATA, sharedFileMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private GetFileMetadataIndividualResult withTag(Tag tag) {
        GetFileMetadataIndividualResult getFileMetadataIndividualResult = new GetFileMetadataIndividualResult();
        getFileMetadataIndividualResult._tag = tag;
        return getFileMetadataIndividualResult;
    }

    private GetFileMetadataIndividualResult withTagAndAccessError(Tag tag, SharingFileAccessError sharingFileAccessError) {
        GetFileMetadataIndividualResult getFileMetadataIndividualResult = new GetFileMetadataIndividualResult();
        getFileMetadataIndividualResult._tag = tag;
        getFileMetadataIndividualResult.accessErrorValue = sharingFileAccessError;
        return getFileMetadataIndividualResult;
    }

    private GetFileMetadataIndividualResult withTagAndMetadata(Tag tag, SharedFileMetadata sharedFileMetadata) {
        GetFileMetadataIndividualResult getFileMetadataIndividualResult = new GetFileMetadataIndividualResult();
        getFileMetadataIndividualResult._tag = tag;
        getFileMetadataIndividualResult.metadataValue = sharedFileMetadata;
        return getFileMetadataIndividualResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GetFileMetadataIndividualResult)) {
            GetFileMetadataIndividualResult getFileMetadataIndividualResult = (GetFileMetadataIndividualResult) obj;
            Tag tag = this._tag;
            if (tag == getFileMetadataIndividualResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$GetFileMetadataIndividualResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    SharedFileMetadata sharedFileMetadata = this.metadataValue;
                    SharedFileMetadata sharedFileMetadata2 = getFileMetadataIndividualResult.metadataValue;
                    if (sharedFileMetadata == sharedFileMetadata2 || sharedFileMetadata.equals(sharedFileMetadata2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SharingFileAccessError sharingFileAccessError = this.accessErrorValue;
                    SharingFileAccessError sharingFileAccessError2 = getFileMetadataIndividualResult.accessErrorValue;
                    if (sharingFileAccessError == sharingFileAccessError2 || sharingFileAccessError.equals(sharingFileAccessError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public SharingFileAccessError getAccessErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.ACCESS_ERROR) {
            return this.accessErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ACCESS_ERROR, but was Tag.");
        return null;
    }

    public SharedFileMetadata getMetadataValue() {
        Tag tag = this._tag;
        if (tag == Tag.METADATA) {
            return this.metadataValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.METADATA, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.metadataValue, this.accessErrorValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
    }

    public boolean isMetadata() {
        return this._tag == Tag.METADATA;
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
