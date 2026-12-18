package com.google.android.datatransport;

import com.google.android.datatransport.AutoValue_EventContext;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class EventContext {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract EventContext build();

        public abstract Builder setExperimentIdsClear(byte[] bArr);

        public abstract Builder setExperimentIdsEncrypted(byte[] bArr);

        public abstract Builder setExperimentIdsEncryptedList(List<byte[]> list);

        public abstract Builder setPseudonymousId(String str);

        public abstract Builder setPseudonymousIdUpdateReceiverClassName(String str);
    }

    public static Builder builder() {
        return new AutoValue_EventContext.Builder();
    }

    public abstract byte[] getExperimentIdsClear();

    public abstract byte[] getExperimentIdsEncrypted();

    public abstract List<byte[]> getExperimentIdsEncryptedList();

    public abstract String getPseudonymousId();

    public abstract String getPseudonymousIdUpdateReceiverClassName();
}
