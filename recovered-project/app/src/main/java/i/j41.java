package i;

import android.content.Context;
import com.google.firebase.datastorage.JavaDataStorage;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class j41 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7556;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ JavaDataStorage f7557;

    public /* synthetic */ j41(JavaDataStorage javaDataStorage, int i2) {
        this.f7556 = i2;
        this.f7557 = javaDataStorage;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        int i2 = this.f7556;
        JavaDataStorage javaDataStorage = this.f7557;
        return i2 != 0 ? JavaDataStorage.m3156(javaDataStorage, (Context) obj) : JavaDataStorage.m3155(javaDataStorage, (ay) obj);
    }
}
