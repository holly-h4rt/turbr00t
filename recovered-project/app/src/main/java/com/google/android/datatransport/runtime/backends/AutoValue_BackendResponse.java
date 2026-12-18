package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;
import i.jk;
import i.vs1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class AutoValue_BackendResponse extends BackendResponse {
    private final long nextRequestWaitMillis;
    private final BackendResponse.Status status;
    private final String updatedPseudonymousId;

    public AutoValue_BackendResponse(BackendResponse.Status status, long j, String str) {
        if (status == null) {
            jk.m6313("Null status");
            throw null;
        }
        this.status = status;
        this.nextRequestWaitMillis = j;
        this.updatedPseudonymousId = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BackendResponse) {
            BackendResponse backendResponse = (BackendResponse) obj;
            if (this.status.equals(backendResponse.getStatus()) && this.nextRequestWaitMillis == backendResponse.getNextRequestWaitMillis()) {
                String str = this.updatedPseudonymousId;
                if (str == null) {
                    if (backendResponse.getUpdatedPseudonymousId() == null) {
                        return true;
                    }
                } else if (str.equals(backendResponse.getUpdatedPseudonymousId())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public long getNextRequestWaitMillis() {
        return this.nextRequestWaitMillis;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public BackendResponse.Status getStatus() {
        return this.status;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public String getUpdatedPseudonymousId() {
        return this.updatedPseudonymousId;
    }

    public int hashCode() {
        int hashCode = (this.status.hashCode() ^ 1000003) * 1000003;
        long j = this.nextRequestWaitMillis;
        int i2 = (hashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        String str = this.updatedPseudonymousId;
        return (str == null ? 0 : str.hashCode()) ^ i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(this.status);
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.nextRequestWaitMillis);
        sb.append(", updatedPseudonymousId=");
        return vs1.m9757(sb, this.updatedPseudonymousId, "}");
    }
}
