package com.dropbox.core;

import com.dropbox.core.stone.StoneSerializer;
import com.google.firebase.messaging.Constants;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ApiErrorResponse<T> {
    private final T error;
    private LocalizedText userMessage;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Serializer<T> extends StoneSerializer<ApiErrorResponse<T>> {
        private StoneSerializer<T> errSerializer;

        public Serializer(StoneSerializer<T> stoneSerializer) {
            this.errSerializer = stoneSerializer;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public ApiErrorResponse<T> deserialize(f61 f61Var) {
            StoneSerializer.expectStartObject(f61Var);
            T t = null;
            LocalizedText localizedText = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if (Constants.IPC_BUNDLE_KEY_SEND_ERROR.equals(mo4081)) {
                    t = this.errSerializer.deserialize(f61Var);
                } else if ("user_message".equals(mo4081)) {
                    localizedText = LocalizedText.STONE_SERIALIZER.deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            if (t == null) {
                hb1.m5791("Required field \"error\" missing.", f61Var);
                return null;
            }
            ApiErrorResponse<T> apiErrorResponse = new ApiErrorResponse<>(t, localizedText);
            StoneSerializer.expectEndObject(f61Var);
            return apiErrorResponse;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ApiErrorResponse<T> apiErrorResponse, w51 w51Var) {
            throw new UnsupportedOperationException("Error wrapper serialization not supported.");
        }
    }

    public ApiErrorResponse(T t, LocalizedText localizedText) {
        if (t == null) {
            jk.m6313(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
            throw null;
        }
        this.error = t;
        this.userMessage = localizedText;
    }

    public T getError() {
        return this.error;
    }

    public LocalizedText getUserMessage() {
        return this.userMessage;
    }
}
