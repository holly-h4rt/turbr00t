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
public final class SharingAllowlistAddError {
    private Tag _tag;
    private String entriesAlreadyExistValue;
    private String malformedEntryValue;
    public static final SharingAllowlistAddError NO_ENTRIES_PROVIDED = new SharingAllowlistAddError().withTag(Tag.NO_ENTRIES_PROVIDED);
    public static final SharingAllowlistAddError TOO_MANY_ENTRIES_PROVIDED = new SharingAllowlistAddError().withTag(Tag.TOO_MANY_ENTRIES_PROVIDED);
    public static final SharingAllowlistAddError TEAM_LIMIT_REACHED = new SharingAllowlistAddError().withTag(Tag.TEAM_LIMIT_REACHED);
    public static final SharingAllowlistAddError UNKNOWN_ERROR = new SharingAllowlistAddError().withTag(Tag.UNKNOWN_ERROR);
    public static final SharingAllowlistAddError OTHER = new SharingAllowlistAddError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.SharingAllowlistAddError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag = iArr;
            try {
                iArr[Tag.MALFORMED_ENTRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[Tag.NO_ENTRIES_PROVIDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[Tag.TOO_MANY_ENTRIES_PROVIDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[Tag.TEAM_LIMIT_REACHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[Tag.UNKNOWN_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[Tag.ENTRIES_ALREADY_EXIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharingAllowlistAddError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharingAllowlistAddError deserialize(f61 f61Var) {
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
            SharingAllowlistAddError malformedEntry = "malformed_entry".equals(readTag) ? SharingAllowlistAddError.malformedEntry((String) f30.m5273("malformed_entry", f61Var, f61Var)) : "no_entries_provided".equals(readTag) ? SharingAllowlistAddError.NO_ENTRIES_PROVIDED : "too_many_entries_provided".equals(readTag) ? SharingAllowlistAddError.TOO_MANY_ENTRIES_PROVIDED : "team_limit_reached".equals(readTag) ? SharingAllowlistAddError.TEAM_LIMIT_REACHED : "unknown_error".equals(readTag) ? SharingAllowlistAddError.UNKNOWN_ERROR : "entries_already_exist".equals(readTag) ? SharingAllowlistAddError.entriesAlreadyExist((String) f30.m5273("entries_already_exist", f61Var, f61Var)) : SharingAllowlistAddError.OTHER;
            if (z) {
                return malformedEntry;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return malformedEntry;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharingAllowlistAddError sharingAllowlistAddError, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            String str2;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[sharingAllowlistAddError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("malformed_entry", w51Var);
                    w51Var.mo5803("malformed_entry");
                    string = StoneSerializers.string();
                    str = sharingAllowlistAddError.malformedEntryValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str2 = "no_entries_provided";
                    break;
                case 3:
                    str2 = "too_many_entries_provided";
                    break;
                case 4:
                    str2 = "team_limit_reached";
                    break;
                case 5:
                    str2 = "unknown_error";
                    break;
                case 6:
                    w51Var.mo5816();
                    writeTag("entries_already_exist", w51Var);
                    w51Var.mo5803("entries_already_exist");
                    string = StoneSerializers.string();
                    str = sharingAllowlistAddError.entriesAlreadyExistValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                default:
                    str2 = "other";
                    break;
            }
            w51Var.mo5811(str2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        MALFORMED_ENTRY,
        NO_ENTRIES_PROVIDED,
        TOO_MANY_ENTRIES_PROVIDED,
        TEAM_LIMIT_REACHED,
        UNKNOWN_ERROR,
        ENTRIES_ALREADY_EXIST,
        OTHER
    }

    private SharingAllowlistAddError() {
    }

    public static SharingAllowlistAddError entriesAlreadyExist(String str) {
        if (str != null) {
            return new SharingAllowlistAddError().withTagAndEntriesAlreadyExist(Tag.ENTRIES_ALREADY_EXIST, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static SharingAllowlistAddError malformedEntry(String str) {
        if (str != null) {
            return new SharingAllowlistAddError().withTagAndMalformedEntry(Tag.MALFORMED_ENTRY, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SharingAllowlistAddError withTag(Tag tag) {
        SharingAllowlistAddError sharingAllowlistAddError = new SharingAllowlistAddError();
        sharingAllowlistAddError._tag = tag;
        return sharingAllowlistAddError;
    }

    private SharingAllowlistAddError withTagAndEntriesAlreadyExist(Tag tag, String str) {
        SharingAllowlistAddError sharingAllowlistAddError = new SharingAllowlistAddError();
        sharingAllowlistAddError._tag = tag;
        sharingAllowlistAddError.entriesAlreadyExistValue = str;
        return sharingAllowlistAddError;
    }

    private SharingAllowlistAddError withTagAndMalformedEntry(Tag tag, String str) {
        SharingAllowlistAddError sharingAllowlistAddError = new SharingAllowlistAddError();
        sharingAllowlistAddError._tag = tag;
        sharingAllowlistAddError.malformedEntryValue = str;
        return sharingAllowlistAddError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SharingAllowlistAddError)) {
            SharingAllowlistAddError sharingAllowlistAddError = (SharingAllowlistAddError) obj;
            Tag tag = this._tag;
            if (tag == sharingAllowlistAddError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$SharingAllowlistAddError$Tag[tag.ordinal()]) {
                    case 1:
                        String str = this.malformedEntryValue;
                        String str2 = sharingAllowlistAddError.malformedEntryValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                        return true;
                    case 6:
                        String str3 = this.entriesAlreadyExistValue;
                        String str4 = sharingAllowlistAddError.entriesAlreadyExistValue;
                        if (str3 == str4 || str3.equals(str4)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public String getEntriesAlreadyExistValue() {
        Tag tag = this._tag;
        if (tag == Tag.ENTRIES_ALREADY_EXIST) {
            return this.entriesAlreadyExistValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ENTRIES_ALREADY_EXIST, but was Tag.");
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
        return Arrays.hashCode(new Object[]{this._tag, this.malformedEntryValue, this.entriesAlreadyExistValue});
    }

    public boolean isEntriesAlreadyExist() {
        return this._tag == Tag.ENTRIES_ALREADY_EXIST;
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

    public boolean isTeamLimitReached() {
        return this._tag == Tag.TEAM_LIMIT_REACHED;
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
