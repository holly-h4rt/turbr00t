package i;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jx1 extends p71 implements lq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f8035;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8036;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Context f8037;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jx1(Context context, Object obj, int i2) {
        super(0);
        this.f8035 = i2;
        this.f8037 = context;
        this.f8036 = obj;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f8035;
        Object obj = this.f8036;
        Context context = this.f8037;
        if (i2 == 0) {
            return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(((kx1) obj).f8701.concat(".preferences_pb")));
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences((String) obj, 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }
}
