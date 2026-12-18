package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.ExperimentIds;
import java.util.Arrays;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
final class AutoValue_ExperimentIds extends ExperimentIds {
    private final byte[] clearBlob;
    private final List<String> encryptedBlob;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class Builder extends ExperimentIds.Builder {
        private byte[] clearBlob;
        private List<String> encryptedBlob;

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        public ExperimentIds build() {
            return new AutoValue_ExperimentIds(this.clearBlob, this.encryptedBlob);
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        public ExperimentIds.Builder setClearBlob(byte[] bArr) {
            this.clearBlob = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.Builder
        public ExperimentIds.Builder setEncryptedBlob(List<String> list) {
            this.encryptedBlob = list;
            return this;
        }
    }

    private AutoValue_ExperimentIds(byte[] bArr, List<String> list) {
        this.clearBlob = bArr;
        this.encryptedBlob = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ExperimentIds) {
            ExperimentIds experimentIds = (ExperimentIds) obj;
            if (Arrays.equals(this.clearBlob, experimentIds instanceof AutoValue_ExperimentIds ? ((AutoValue_ExperimentIds) experimentIds).clearBlob : experimentIds.getClearBlob())) {
                List<String> list = this.encryptedBlob;
                if (list == null) {
                    if (experimentIds.getEncryptedBlob() == null) {
                        return true;
                    }
                } else if (list.equals(experimentIds.getEncryptedBlob())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    public byte[] getClearBlob() {
        return this.clearBlob;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    public List<String> getEncryptedBlob() {
        return this.encryptedBlob;
    }

    public int hashCode() {
        int hashCode = (Arrays.hashCode(this.clearBlob) ^ 1000003) * 1000003;
        List<String> list = this.encryptedBlob;
        return (list == null ? 0 : list.hashCode()) ^ hashCode;
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.clearBlob) + ", encryptedBlob=" + this.encryptedBlob + "}";
    }
}
