package com.google.android.datatransport;

import com.google.android.datatransport.EventContext;
import i.vs1;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class AutoValue_EventContext extends EventContext {
    private final byte[] experimentIdsClear;
    private final byte[] experimentIdsEncrypted;
    private final List<byte[]> experimentIdsEncryptedList;
    private final String pseudonymousId;
    private final String pseudonymousIdUpdateReceiverClassName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class Builder extends EventContext.Builder {
        private byte[] experimentIdsClear;
        private byte[] experimentIdsEncrypted;
        private List<byte[]> experimentIdsEncryptedList;
        private String pseudonymousId;
        private String pseudonymousIdUpdateReceiverClassName;

        @Override // com.google.android.datatransport.EventContext.Builder
        public EventContext build() {
            return new AutoValue_EventContext(this.pseudonymousId, this.experimentIdsClear, this.experimentIdsEncrypted, this.experimentIdsEncryptedList, this.pseudonymousIdUpdateReceiverClassName);
        }

        @Override // com.google.android.datatransport.EventContext.Builder
        public EventContext.Builder setExperimentIdsClear(byte[] bArr) {
            this.experimentIdsClear = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.EventContext.Builder
        public EventContext.Builder setExperimentIdsEncrypted(byte[] bArr) {
            this.experimentIdsEncrypted = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.EventContext.Builder
        public EventContext.Builder setExperimentIdsEncryptedList(List<byte[]> list) {
            this.experimentIdsEncryptedList = list;
            return this;
        }

        @Override // com.google.android.datatransport.EventContext.Builder
        public EventContext.Builder setPseudonymousId(String str) {
            this.pseudonymousId = str;
            return this;
        }

        @Override // com.google.android.datatransport.EventContext.Builder
        public EventContext.Builder setPseudonymousIdUpdateReceiverClassName(String str) {
            this.pseudonymousIdUpdateReceiverClassName = str;
            return this;
        }
    }

    private AutoValue_EventContext(String str, byte[] bArr, byte[] bArr2, List<byte[]> list, String str2) {
        this.pseudonymousId = str;
        this.experimentIdsClear = bArr;
        this.experimentIdsEncrypted = bArr2;
        this.experimentIdsEncryptedList = list;
        this.pseudonymousIdUpdateReceiverClassName = str2;
    }

    public boolean equals(Object obj) {
        List<byte[]> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof EventContext) {
            EventContext eventContext = (EventContext) obj;
            String str = this.pseudonymousId;
            if (str != null ? str.equals(eventContext.getPseudonymousId()) : eventContext.getPseudonymousId() == null) {
                boolean z = eventContext instanceof AutoValue_EventContext;
                if (Arrays.equals(this.experimentIdsClear, z ? ((AutoValue_EventContext) eventContext).experimentIdsClear : eventContext.getExperimentIdsClear())) {
                    if (Arrays.equals(this.experimentIdsEncrypted, z ? ((AutoValue_EventContext) eventContext).experimentIdsEncrypted : eventContext.getExperimentIdsEncrypted()) && ((list = this.experimentIdsEncryptedList) != null ? list.equals(eventContext.getExperimentIdsEncryptedList()) : eventContext.getExperimentIdsEncryptedList() == null)) {
                        String str2 = this.pseudonymousIdUpdateReceiverClassName;
                        if (str2 == null) {
                            if (eventContext.getPseudonymousIdUpdateReceiverClassName() == null) {
                                return true;
                            }
                        } else if (str2.equals(eventContext.getPseudonymousIdUpdateReceiverClassName())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.EventContext
    public byte[] getExperimentIdsClear() {
        return this.experimentIdsClear;
    }

    @Override // com.google.android.datatransport.EventContext
    public byte[] getExperimentIdsEncrypted() {
        return this.experimentIdsEncrypted;
    }

    @Override // com.google.android.datatransport.EventContext
    public List<byte[]> getExperimentIdsEncryptedList() {
        return this.experimentIdsEncryptedList;
    }

    @Override // com.google.android.datatransport.EventContext
    public String getPseudonymousId() {
        return this.pseudonymousId;
    }

    @Override // com.google.android.datatransport.EventContext
    public String getPseudonymousIdUpdateReceiverClassName() {
        return this.pseudonymousIdUpdateReceiverClassName;
    }

    public int hashCode() {
        String str = this.pseudonymousId;
        int hashCode = ((((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.experimentIdsClear)) * 1000003) ^ Arrays.hashCode(this.experimentIdsEncrypted)) * 1000003;
        List<byte[]> list = this.experimentIdsEncryptedList;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        String str2 = this.pseudonymousIdUpdateReceiverClassName;
        return hashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EventContext{pseudonymousId=");
        sb.append(this.pseudonymousId);
        sb.append(", experimentIdsClear=");
        sb.append(Arrays.toString(this.experimentIdsClear));
        sb.append(", experimentIdsEncrypted=");
        sb.append(Arrays.toString(this.experimentIdsEncrypted));
        sb.append(", experimentIdsEncryptedList=");
        sb.append(this.experimentIdsEncryptedList);
        sb.append(", pseudonymousIdUpdateReceiverClassName=");
        return vs1.m9757(sb, this.pseudonymousIdUpdateReceiverClassName, "}");
    }
}
