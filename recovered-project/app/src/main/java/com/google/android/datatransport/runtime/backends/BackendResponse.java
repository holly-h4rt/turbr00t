package com.google.android.datatransport.runtime.backends;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public abstract class BackendResponse {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Status {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static BackendResponse fatalError() {
        return new AutoValue_BackendResponse(Status.FATAL_ERROR, -1L, null);
    }

    public static BackendResponse invalidPayload() {
        return new AutoValue_BackendResponse(Status.INVALID_PAYLOAD, -1L, null);
    }

    public static BackendResponse ok(long j, String str) {
        return new AutoValue_BackendResponse(Status.OK, j, str);
    }

    public static BackendResponse transientError() {
        return new AutoValue_BackendResponse(Status.TRANSIENT_ERROR, -1L, null);
    }

    public abstract long getNextRequestWaitMillis();

    public abstract Status getStatus();

    public abstract String getUpdatedPseudonymousId();
}
