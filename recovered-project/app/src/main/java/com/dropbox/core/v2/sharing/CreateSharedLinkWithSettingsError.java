package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
import com.dropbox.core.v2.sharing.SharedLinkAlreadyExistsMetadata;
import com.dropbox.core.v2.sharing.SharedLinkSettingsError;
import i.ab2;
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
public final class CreateSharedLinkWithSettingsError {
    private Tag _tag;
    private LookupError pathValue;
    private SharedLinkSettingsError settingsErrorValue;
    private SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsValue;
    public static final CreateSharedLinkWithSettingsError EMAIL_NOT_VERIFIED = new CreateSharedLinkWithSettingsError().withTag(Tag.EMAIL_NOT_VERIFIED);
    public static final CreateSharedLinkWithSettingsError ACCESS_DENIED = new CreateSharedLinkWithSettingsError().withTag(Tag.ACCESS_DENIED);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.CreateSharedLinkWithSettingsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag[Tag.EMAIL_NOT_VERIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag[Tag.SHARED_LINK_ALREADY_EXISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag[Tag.SETTINGS_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag[Tag.ACCESS_DENIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CreateSharedLinkWithSettingsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CreateSharedLinkWithSettingsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError;
            cu1 cu1Var = (cu1) f61Var;
            if (cu1Var.f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError2 = null;
            SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata = null;
            if (readTag != null) {
                if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    createSharedLinkWithSettingsError = CreateSharedLinkWithSettingsError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("email_not_verified".equals(readTag)) {
                    createSharedLinkWithSettingsError = CreateSharedLinkWithSettingsError.EMAIL_NOT_VERIFIED;
                } else if ("shared_link_already_exists".equals(readTag)) {
                    if (cu1Var.f3865 != o61.f10575) {
                        StoneSerializer.expectField("shared_link_already_exists", f61Var);
                        sharedLinkAlreadyExistsMetadata = (SharedLinkAlreadyExistsMetadata) StoneSerializers.nullable(SharedLinkAlreadyExistsMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    }
                    createSharedLinkWithSettingsError = sharedLinkAlreadyExistsMetadata == null ? CreateSharedLinkWithSettingsError.sharedLinkAlreadyExists() : CreateSharedLinkWithSettingsError.sharedLinkAlreadyExists(sharedLinkAlreadyExistsMetadata);
                } else if ("settings_error".equals(readTag)) {
                    StoneSerializer.expectField("settings_error", f61Var);
                    createSharedLinkWithSettingsError = CreateSharedLinkWithSettingsError.settingsError(SharedLinkSettingsError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("access_denied".equals(readTag)) {
                    createSharedLinkWithSettingsError = CreateSharedLinkWithSettingsError.ACCESS_DENIED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                createSharedLinkWithSettingsError2 = createSharedLinkWithSettingsError;
                if (!z) {
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                }
                return createSharedLinkWithSettingsError2;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return createSharedLinkWithSettingsError2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag[createSharedLinkWithSettingsError.tag().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    str = "email_not_verified";
                } else if (i2 == 3) {
                    w51Var.mo5816();
                    writeTag("shared_link_already_exists", w51Var);
                    w51Var.mo5803("shared_link_already_exists");
                    StoneSerializers.nullable(SharedLinkAlreadyExistsMetadata.Serializer.INSTANCE).serialize((StoneSerializer) createSharedLinkWithSettingsError.sharedLinkAlreadyExistsValue, w51Var);
                } else if (i2 == 4) {
                    w51Var.mo5816();
                    writeTag("settings_error", w51Var);
                    w51Var.mo5803("settings_error");
                    SharedLinkSettingsError.Serializer.INSTANCE.serialize(createSharedLinkWithSettingsError.settingsErrorValue, w51Var);
                } else {
                    if (i2 != 5) {
                        ab2.m3406(createSharedLinkWithSettingsError.tag(), "Unrecognized tag: ");
                        return;
                    }
                    str = "access_denied";
                }
                w51Var.mo5811(str);
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            LookupError.Serializer.INSTANCE.serialize(createSharedLinkWithSettingsError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        EMAIL_NOT_VERIFIED,
        SHARED_LINK_ALREADY_EXISTS,
        SETTINGS_ERROR,
        ACCESS_DENIED
    }

    private CreateSharedLinkWithSettingsError() {
    }

    public static CreateSharedLinkWithSettingsError path(LookupError lookupError) {
        if (lookupError != null) {
            return new CreateSharedLinkWithSettingsError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static CreateSharedLinkWithSettingsError settingsError(SharedLinkSettingsError sharedLinkSettingsError) {
        if (sharedLinkSettingsError != null) {
            return new CreateSharedLinkWithSettingsError().withTagAndSettingsError(Tag.SETTINGS_ERROR, sharedLinkSettingsError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static CreateSharedLinkWithSettingsError sharedLinkAlreadyExists() {
        return sharedLinkAlreadyExists(null);
    }

    public static CreateSharedLinkWithSettingsError sharedLinkAlreadyExists(SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata) {
        return new CreateSharedLinkWithSettingsError().withTagAndSharedLinkAlreadyExists(Tag.SHARED_LINK_ALREADY_EXISTS, sharedLinkAlreadyExistsMetadata);
    }

    private CreateSharedLinkWithSettingsError withTag(Tag tag) {
        CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError = new CreateSharedLinkWithSettingsError();
        createSharedLinkWithSettingsError._tag = tag;
        return createSharedLinkWithSettingsError;
    }

    private CreateSharedLinkWithSettingsError withTagAndPath(Tag tag, LookupError lookupError) {
        CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError = new CreateSharedLinkWithSettingsError();
        createSharedLinkWithSettingsError._tag = tag;
        createSharedLinkWithSettingsError.pathValue = lookupError;
        return createSharedLinkWithSettingsError;
    }

    private CreateSharedLinkWithSettingsError withTagAndSettingsError(Tag tag, SharedLinkSettingsError sharedLinkSettingsError) {
        CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError = new CreateSharedLinkWithSettingsError();
        createSharedLinkWithSettingsError._tag = tag;
        createSharedLinkWithSettingsError.settingsErrorValue = sharedLinkSettingsError;
        return createSharedLinkWithSettingsError;
    }

    private CreateSharedLinkWithSettingsError withTagAndSharedLinkAlreadyExists(Tag tag, SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata) {
        CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError = new CreateSharedLinkWithSettingsError();
        createSharedLinkWithSettingsError._tag = tag;
        createSharedLinkWithSettingsError.sharedLinkAlreadyExistsValue = sharedLinkAlreadyExistsMetadata;
        return createSharedLinkWithSettingsError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof CreateSharedLinkWithSettingsError)) {
            CreateSharedLinkWithSettingsError createSharedLinkWithSettingsError = (CreateSharedLinkWithSettingsError) obj;
            Tag tag = this._tag;
            if (tag == createSharedLinkWithSettingsError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$CreateSharedLinkWithSettingsError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = createSharedLinkWithSettingsError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else {
                    if (i2 == 2) {
                        return true;
                    }
                    if (i2 == 3) {
                        SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata = this.sharedLinkAlreadyExistsValue;
                        SharedLinkAlreadyExistsMetadata sharedLinkAlreadyExistsMetadata2 = createSharedLinkWithSettingsError.sharedLinkAlreadyExistsValue;
                        if (sharedLinkAlreadyExistsMetadata == sharedLinkAlreadyExistsMetadata2) {
                            return true;
                        }
                        if (sharedLinkAlreadyExistsMetadata != null && sharedLinkAlreadyExistsMetadata.equals(sharedLinkAlreadyExistsMetadata2)) {
                            return true;
                        }
                    } else if (i2 == 4) {
                        SharedLinkSettingsError sharedLinkSettingsError = this.settingsErrorValue;
                        SharedLinkSettingsError sharedLinkSettingsError2 = createSharedLinkWithSettingsError.settingsErrorValue;
                        if (sharedLinkSettingsError == sharedLinkSettingsError2 || sharedLinkSettingsError.equals(sharedLinkSettingsError2)) {
                            return true;
                        }
                    } else if (i2 == 5) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public LookupError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public SharedLinkSettingsError getSettingsErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.SETTINGS_ERROR) {
            return this.settingsErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SETTINGS_ERROR, but was Tag.");
        return null;
    }

    public SharedLinkAlreadyExistsMetadata getSharedLinkAlreadyExistsValue() {
        Tag tag = this._tag;
        if (tag == Tag.SHARED_LINK_ALREADY_EXISTS) {
            return this.sharedLinkAlreadyExistsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SHARED_LINK_ALREADY_EXISTS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue, this.sharedLinkAlreadyExistsValue, this.settingsErrorValue});
    }

    public boolean isAccessDenied() {
        return this._tag == Tag.ACCESS_DENIED;
    }

    public boolean isEmailNotVerified() {
        return this._tag == Tag.EMAIL_NOT_VERIFIED;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isSettingsError() {
        return this._tag == Tag.SETTINGS_ERROR;
    }

    public boolean isSharedLinkAlreadyExists() {
        return this._tag == Tag.SHARED_LINK_ALREADY_EXISTS;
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
