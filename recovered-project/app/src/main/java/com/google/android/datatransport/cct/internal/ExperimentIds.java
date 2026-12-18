package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.AutoValue_ExperimentIds;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class ExperimentIds {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract ExperimentIds build();

        public abstract Builder setClearBlob(byte[] bArr);

        public abstract Builder setEncryptedBlob(List<String> list);
    }

    public static Builder builder() {
        return new AutoValue_ExperimentIds.Builder();
    }

    public abstract byte[] getClearBlob();

    public abstract List<String> getEncryptedBlob();
}
