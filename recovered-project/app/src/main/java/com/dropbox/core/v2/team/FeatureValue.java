package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.HasTeamFileEventsValue;
import com.dropbox.core.v2.team.HasTeamSelectiveSyncValue;
import com.dropbox.core.v2.team.HasTeamSharedDropboxValue;
import com.dropbox.core.v2.team.UploadApiRateLimitValue;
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
public final class FeatureValue {
    public static final FeatureValue OTHER = new FeatureValue().withTag(Tag.OTHER);
    private Tag _tag;
    private HasTeamFileEventsValue hasTeamFileEventsValue;
    private HasTeamSelectiveSyncValue hasTeamSelectiveSyncValue;
    private HasTeamSharedDropboxValue hasTeamSharedDropboxValue;
    private UploadApiRateLimitValue uploadApiRateLimitValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.FeatureValue$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag = iArr;
            try {
                iArr[Tag.UPLOAD_API_RATE_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag[Tag.HAS_TEAM_SHARED_DROPBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag[Tag.HAS_TEAM_FILE_EVENTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag[Tag.HAS_TEAM_SELECTIVE_SYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FeatureValue> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FeatureValue deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            FeatureValue featureValue;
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
            if ("upload_api_rate_limit".equals(readTag)) {
                StoneSerializer.expectField("upload_api_rate_limit", f61Var);
                featureValue = FeatureValue.uploadApiRateLimit(UploadApiRateLimitValue.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("has_team_shared_dropbox".equals(readTag)) {
                StoneSerializer.expectField("has_team_shared_dropbox", f61Var);
                featureValue = FeatureValue.hasTeamSharedDropbox(HasTeamSharedDropboxValue.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("has_team_file_events".equals(readTag)) {
                StoneSerializer.expectField("has_team_file_events", f61Var);
                featureValue = FeatureValue.hasTeamFileEvents(HasTeamFileEventsValue.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("has_team_selective_sync".equals(readTag)) {
                StoneSerializer.expectField("has_team_selective_sync", f61Var);
                featureValue = FeatureValue.hasTeamSelectiveSync(HasTeamSelectiveSyncValue.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                featureValue = FeatureValue.OTHER;
            }
            if (z) {
                return featureValue;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return featureValue;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FeatureValue featureValue, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag[featureValue.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("upload_api_rate_limit", w51Var);
                w51Var.mo5803("upload_api_rate_limit");
                UploadApiRateLimitValue.Serializer.INSTANCE.serialize(featureValue.uploadApiRateLimitValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("has_team_shared_dropbox", w51Var);
                w51Var.mo5803("has_team_shared_dropbox");
                HasTeamSharedDropboxValue.Serializer.INSTANCE.serialize(featureValue.hasTeamSharedDropboxValue, w51Var);
            } else if (i2 == 3) {
                w51Var.mo5816();
                writeTag("has_team_file_events", w51Var);
                w51Var.mo5803("has_team_file_events");
                HasTeamFileEventsValue.Serializer.INSTANCE.serialize(featureValue.hasTeamFileEventsValue, w51Var);
            } else {
                if (i2 != 4) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("has_team_selective_sync", w51Var);
                w51Var.mo5803("has_team_selective_sync");
                HasTeamSelectiveSyncValue.Serializer.INSTANCE.serialize(featureValue.hasTeamSelectiveSyncValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        UPLOAD_API_RATE_LIMIT,
        HAS_TEAM_SHARED_DROPBOX,
        HAS_TEAM_FILE_EVENTS,
        HAS_TEAM_SELECTIVE_SYNC,
        OTHER
    }

    private FeatureValue() {
    }

    public static FeatureValue hasTeamFileEvents(HasTeamFileEventsValue hasTeamFileEventsValue) {
        if (hasTeamFileEventsValue != null) {
            return new FeatureValue().withTagAndHasTeamFileEvents(Tag.HAS_TEAM_FILE_EVENTS, hasTeamFileEventsValue);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FeatureValue hasTeamSelectiveSync(HasTeamSelectiveSyncValue hasTeamSelectiveSyncValue) {
        if (hasTeamSelectiveSyncValue != null) {
            return new FeatureValue().withTagAndHasTeamSelectiveSync(Tag.HAS_TEAM_SELECTIVE_SYNC, hasTeamSelectiveSyncValue);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FeatureValue hasTeamSharedDropbox(HasTeamSharedDropboxValue hasTeamSharedDropboxValue) {
        if (hasTeamSharedDropboxValue != null) {
            return new FeatureValue().withTagAndHasTeamSharedDropbox(Tag.HAS_TEAM_SHARED_DROPBOX, hasTeamSharedDropboxValue);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static FeatureValue uploadApiRateLimit(UploadApiRateLimitValue uploadApiRateLimitValue) {
        if (uploadApiRateLimitValue != null) {
            return new FeatureValue().withTagAndUploadApiRateLimit(Tag.UPLOAD_API_RATE_LIMIT, uploadApiRateLimitValue);
        }
        jk.m6316("Value is null");
        return null;
    }

    private FeatureValue withTag(Tag tag) {
        FeatureValue featureValue = new FeatureValue();
        featureValue._tag = tag;
        return featureValue;
    }

    private FeatureValue withTagAndHasTeamFileEvents(Tag tag, HasTeamFileEventsValue hasTeamFileEventsValue) {
        FeatureValue featureValue = new FeatureValue();
        featureValue._tag = tag;
        featureValue.hasTeamFileEventsValue = hasTeamFileEventsValue;
        return featureValue;
    }

    private FeatureValue withTagAndHasTeamSelectiveSync(Tag tag, HasTeamSelectiveSyncValue hasTeamSelectiveSyncValue) {
        FeatureValue featureValue = new FeatureValue();
        featureValue._tag = tag;
        featureValue.hasTeamSelectiveSyncValue = hasTeamSelectiveSyncValue;
        return featureValue;
    }

    private FeatureValue withTagAndHasTeamSharedDropbox(Tag tag, HasTeamSharedDropboxValue hasTeamSharedDropboxValue) {
        FeatureValue featureValue = new FeatureValue();
        featureValue._tag = tag;
        featureValue.hasTeamSharedDropboxValue = hasTeamSharedDropboxValue;
        return featureValue;
    }

    private FeatureValue withTagAndUploadApiRateLimit(Tag tag, UploadApiRateLimitValue uploadApiRateLimitValue) {
        FeatureValue featureValue = new FeatureValue();
        featureValue._tag = tag;
        featureValue.uploadApiRateLimitValue = uploadApiRateLimitValue;
        return featureValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof FeatureValue)) {
            FeatureValue featureValue = (FeatureValue) obj;
            Tag tag = this._tag;
            if (tag == featureValue._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$FeatureValue$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UploadApiRateLimitValue uploadApiRateLimitValue = this.uploadApiRateLimitValue;
                    UploadApiRateLimitValue uploadApiRateLimitValue2 = featureValue.uploadApiRateLimitValue;
                    if (uploadApiRateLimitValue == uploadApiRateLimitValue2 || uploadApiRateLimitValue.equals(uploadApiRateLimitValue2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    HasTeamSharedDropboxValue hasTeamSharedDropboxValue = this.hasTeamSharedDropboxValue;
                    HasTeamSharedDropboxValue hasTeamSharedDropboxValue2 = featureValue.hasTeamSharedDropboxValue;
                    if (hasTeamSharedDropboxValue == hasTeamSharedDropboxValue2 || hasTeamSharedDropboxValue.equals(hasTeamSharedDropboxValue2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    HasTeamFileEventsValue hasTeamFileEventsValue = this.hasTeamFileEventsValue;
                    HasTeamFileEventsValue hasTeamFileEventsValue2 = featureValue.hasTeamFileEventsValue;
                    if (hasTeamFileEventsValue == hasTeamFileEventsValue2 || hasTeamFileEventsValue.equals(hasTeamFileEventsValue2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    HasTeamSelectiveSyncValue hasTeamSelectiveSyncValue = this.hasTeamSelectiveSyncValue;
                    HasTeamSelectiveSyncValue hasTeamSelectiveSyncValue2 = featureValue.hasTeamSelectiveSyncValue;
                    if (hasTeamSelectiveSyncValue == hasTeamSelectiveSyncValue2 || hasTeamSelectiveSyncValue.equals(hasTeamSelectiveSyncValue2)) {
                        return true;
                    }
                } else if (i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public HasTeamFileEventsValue getHasTeamFileEventsValue() {
        Tag tag = this._tag;
        if (tag == Tag.HAS_TEAM_FILE_EVENTS) {
            return this.hasTeamFileEventsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.HAS_TEAM_FILE_EVENTS, but was Tag.");
        return null;
    }

    public HasTeamSelectiveSyncValue getHasTeamSelectiveSyncValue() {
        Tag tag = this._tag;
        if (tag == Tag.HAS_TEAM_SELECTIVE_SYNC) {
            return this.hasTeamSelectiveSyncValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.HAS_TEAM_SELECTIVE_SYNC, but was Tag.");
        return null;
    }

    public HasTeamSharedDropboxValue getHasTeamSharedDropboxValue() {
        Tag tag = this._tag;
        if (tag == Tag.HAS_TEAM_SHARED_DROPBOX) {
            return this.hasTeamSharedDropboxValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.HAS_TEAM_SHARED_DROPBOX, but was Tag.");
        return null;
    }

    public UploadApiRateLimitValue getUploadApiRateLimitValue() {
        Tag tag = this._tag;
        if (tag == Tag.UPLOAD_API_RATE_LIMIT) {
            return this.uploadApiRateLimitValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UPLOAD_API_RATE_LIMIT, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.uploadApiRateLimitValue, this.hasTeamSharedDropboxValue, this.hasTeamFileEventsValue, this.hasTeamSelectiveSyncValue});
    }

    public boolean isHasTeamFileEvents() {
        return this._tag == Tag.HAS_TEAM_FILE_EVENTS;
    }

    public boolean isHasTeamSelectiveSync() {
        return this._tag == Tag.HAS_TEAM_SELECTIVE_SYNC;
    }

    public boolean isHasTeamSharedDropbox() {
        return this._tag == Tag.HAS_TEAM_SHARED_DROPBOX;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUploadApiRateLimit() {
        return this._tag == Tag.UPLOAD_API_RATE_LIMIT;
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
