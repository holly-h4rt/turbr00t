package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class SharingAllowlistRemoveError {
    private Tag _tag;
    private String entriesDoNotExistValue;
    private String malformedEntryValue;
    public static final SharingAllowlistRemoveError NO_ENTRIES_PROVIDED = new SharingAllowlistRemoveError().withTag(Tag.NO_ENTRIES_PROVIDED);
    public static final SharingAllowlistRemoveError TOO_MANY_ENTRIES_PROVIDED = new SharingAllowlistRemoveError().withTag(Tag.TOO_MANY_ENTRIES_PROVIDED);
    public static final SharingAllowlistRemoveError UNKNOWN_ERROR = new SharingAllowlistRemoveError().withTag(Tag.UNKNOWN_ERROR);
    public static final SharingAllowlistRemoveError OTHER = new SharingAllowlistRemoveError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.SharingAllowlistRemoveError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag = iArr;
            try {
                iArr[Tag.MALFORMED_ENTRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[Tag.ENTRIES_DO_NOT_EXIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[Tag.NO_ENTRIES_PROVIDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[Tag.TOO_MANY_ENTRIES_PROVIDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[Tag.UNKNOWN_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[Tag.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharingAllowlistRemoveError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharingAllowlistRemoveError deserialize(f61 f61Var) {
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
            SharingAllowlistRemoveError malformedEntry = "malformed_entry".equals(readTag) ? SharingAllowlistRemoveError.malformedEntry((String) f30.m5273("malformed_entry", f61Var, f61Var)) : "entries_do_not_exist".equals(readTag) ? SharingAllowlistRemoveError.entriesDoNotExist((String) f30.m5273("entries_do_not_exist", f61Var, f61Var)) : "no_entries_provided".equals(readTag) ? SharingAllowlistRemoveError.NO_ENTRIES_PROVIDED : "too_many_entries_provided".equals(readTag) ? SharingAllowlistRemoveError.TOO_MANY_ENTRIES_PROVIDED : "unknown_error".equals(readTag) ? SharingAllowlistRemoveError.UNKNOWN_ERROR : SharingAllowlistRemoveError.OTHER;
            if (z) {
                return malformedEntry;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return malformedEntry;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharingAllowlistRemoveError sharingAllowlistRemoveError, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[sharingAllowlistRemoveError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("malformed_entry", w51Var);
                w51Var.mo5803("malformed_entry");
                string = StoneSerializers.string();
                str = sharingAllowlistRemoveError.malformedEntryValue;
            } else {
                if (i2 != 2) {
                    w51Var.mo5811(i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "unknown_error" : "too_many_entries_provided" : "no_entries_provided");
                    return;
                }
                w51Var.mo5816();
                writeTag("entries_do_not_exist", w51Var);
                w51Var.mo5803("entries_do_not_exist");
                string = StoneSerializers.string();
                str = sharingAllowlistRemoveError.entriesDoNotExistValue;
            }
            string.serialize((StoneSerializer<String>) str, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        MALFORMED_ENTRY,
        ENTRIES_DO_NOT_EXIST,
        NO_ENTRIES_PROVIDED,
        TOO_MANY_ENTRIES_PROVIDED,
        UNKNOWN_ERROR,
        OTHER
    }

    private SharingAllowlistRemoveError() {
    }

    public static SharingAllowlistRemoveError entriesDoNotExist(String str) {
        if (str != null) {
            return new SharingAllowlistRemoveError().withTagAndEntriesDoNotExist(Tag.ENTRIES_DO_NOT_EXIST, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static SharingAllowlistRemoveError malformedEntry(String str) {
        if (str != null) {
            return new SharingAllowlistRemoveError().withTagAndMalformedEntry(Tag.MALFORMED_ENTRY, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SharingAllowlistRemoveError withTag(Tag tag) {
        SharingAllowlistRemoveError sharingAllowlistRemoveError = new SharingAllowlistRemoveError();
        sharingAllowlistRemoveError._tag = tag;
        return sharingAllowlistRemoveError;
    }

    private SharingAllowlistRemoveError withTagAndEntriesDoNotExist(Tag tag, String str) {
        SharingAllowlistRemoveError sharingAllowlistRemoveError = new SharingAllowlistRemoveError();
        sharingAllowlistRemoveError._tag = tag;
        sharingAllowlistRemoveError.entriesDoNotExistValue = str;
        return sharingAllowlistRemoveError;
    }

    private SharingAllowlistRemoveError withTagAndMalformedEntry(Tag tag, String str) {
        SharingAllowlistRemoveError sharingAllowlistRemoveError = new SharingAllowlistRemoveError();
        sharingAllowlistRemoveError._tag = tag;
        sharingAllowlistRemoveError.malformedEntryValue = str;
        return sharingAllowlistRemoveError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SharingAllowlistRemoveError)) {
            SharingAllowlistRemoveError sharingAllowlistRemoveError = (SharingAllowlistRemoveError) obj;
            Tag tag = this._tag;
            if (tag == sharingAllowlistRemoveError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$SharingAllowlistRemoveError$Tag[tag.ordinal()]) {
                    case 1:
                        String str = this.malformedEntryValue;
                        String str2 = sharingAllowlistRemoveError.malformedEntryValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 2:
                        String str3 = this.entriesDoNotExistValue;
                        String str4 = sharingAllowlistRemoveError.entriesDoNotExistValue;
                        if (str3 == str4 || str3.equals(str4)) {
                            return true;
                        }
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                }
            }
        }
        return false;
    }

    public String getEntriesDoNotExistValue() {
        Tag tag = this._tag;
        if (tag == Tag.ENTRIES_DO_NOT_EXIST) {
            return this.entriesDoNotExistValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ENTRIES_DO_NOT_EXIST, but was Tag.");
        return null;
    }

    public String getMalformedEntryValue() {
        Tag tag = this._tag;
        if (tag == Tag.MALFORMED_ENTRY) {
            return this.malformedEntryValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MALFORMED_ENTRY, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.malformedEntryValue, this.entriesDoNotExistValue});
    }

    public boolean isEntriesDoNotExist() {
        return this._tag == Tag.ENTRIES_DO_NOT_EXIST;
    }

    public boolean isMalformedEntry() {
        return this._tag == Tag.MALFORMED_ENTRY;
    }

    public boolean isNoEntriesProvided() {
        return this._tag == Tag.NO_ENTRIES_PROVIDED;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTooManyEntriesProvided() {
        return this._tag == Tag.TOO_MANY_ENTRIES_PROVIDED;
    }

    public boolean isUnknownError() {
        return this._tag == Tag.UNKNOWN_ERROR;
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
