package com.google.firebase.datastorage;

import i.mx1;
import i.ox1;
import i.sn1;
import java.util.Arrays;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Li/ox1;", "Li/mx1;", "key", "defaultValue", "getOrDefault", "(Li/ox1;Li/mx1;Ljava/lang/Object;)Ljava/lang/Object;", "com.google.firebase-firebase-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class JavaDataStorageKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T getOrDefault(ox1 ox1Var, mx1 mx1Var, T t) {
        ox1Var.getClass();
        mx1Var.getClass();
        Object obj = ((sn1) ox1Var).f13552.get(mx1Var);
        boolean z = obj instanceof byte[];
        Object obj2 = obj;
        if (z) {
            byte[] bArr = (byte[]) obj;
            obj2 = Arrays.copyOf(bArr, bArr.length);
        }
        return obj2 != null ? obj2 : t;
    }
}
