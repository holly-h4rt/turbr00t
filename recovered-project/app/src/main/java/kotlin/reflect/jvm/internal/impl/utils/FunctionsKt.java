package kotlin.reflect.jvm.internal.impl.utils;

import i.mq0;
import i.oq0;
import i.pq0;
import i.zw2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class FunctionsKt {
    private static final mq0 IDENTITY = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$3
        @Override // i.mq0
        public Object invoke(Object obj) {
            Object IDENTITY$lambda$0;
            IDENTITY$lambda$0 = FunctionsKt.IDENTITY$lambda$0(obj);
            return IDENTITY$lambda$0;
        }
    };
    private static final mq0 ALWAYS_TRUE = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$4
        @Override // i.mq0
        public Object invoke(Object obj) {
            boolean ALWAYS_TRUE$lambda$0;
            ALWAYS_TRUE$lambda$0 = FunctionsKt.ALWAYS_TRUE$lambda$0(obj);
            return Boolean.valueOf(ALWAYS_TRUE$lambda$0);
        }
    };
    private static final mq0 ALWAYS_NULL = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$ALWAYS_NULL$1
        @Override // i.mq0
        public final Void invoke(Object obj) {
            return null;
        }
    };
    private static final mq0 DO_NOTHING = new mq0() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$5
        @Override // i.mq0
        public Object invoke(Object obj) {
            zw2 DO_NOTHING$lambda$0;
            DO_NOTHING$lambda$0 = FunctionsKt.DO_NOTHING$lambda$0(obj);
            return DO_NOTHING$lambda$0;
        }
    };
    private static final oq0 DO_NOTHING_2 = new oq0() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$6
        @Override // i.oq0
        public Object invoke(Object obj, Object obj2) {
            zw2 DO_NOTHING_2$lambda$0;
            DO_NOTHING_2$lambda$0 = FunctionsKt.DO_NOTHING_2$lambda$0(obj, obj2);
            return DO_NOTHING_2$lambda$0;
        }
    };
    private static final pq0 DO_NOTHING_3 = new pq0() { // from class: kotlin.reflect.jvm.internal.impl.utils.FunctionsKt$$Lambda$7
        @Override // i.pq0
        public Object invoke(Object obj, Object obj2, Object obj3) {
            zw2 DO_NOTHING_3$lambda$0;
            DO_NOTHING_3$lambda$0 = FunctionsKt.DO_NOTHING_3$lambda$0(obj, obj2, obj3);
            return DO_NOTHING_3$lambda$0;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ALWAYS_TRUE$lambda$0(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zw2 DO_NOTHING$lambda$0(Object obj) {
        return zw2.f17509;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zw2 DO_NOTHING_2$lambda$0(Object obj, Object obj2) {
        return zw2.f17509;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zw2 DO_NOTHING_3$lambda$0(Object obj, Object obj2, Object obj3) {
        return zw2.f17509;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object IDENTITY$lambda$0(Object obj) {
        return obj;
    }

    public static final <T> mq0 alwaysTrue() {
        return ALWAYS_TRUE;
    }

    public static final pq0 getDO_NOTHING_3() {
        return DO_NOTHING_3;
    }
}
