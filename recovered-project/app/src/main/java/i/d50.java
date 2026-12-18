package i;

import android.app.Activity;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.turbr00t.idm.R;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d50 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ String f4224;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f4225;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f4226;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Activity f4227;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f4228;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ int f4229;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f4230;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d50(mi1 mi1Var, Activity activity, String str, int i2, int i3, String str2, AtomicReference atomicReference, mi1 mi1Var2) {
        super(mi1Var);
        this.f4227 = activity;
        this.f4228 = str;
        this.f4230 = i2;
        this.f4229 = i3;
        this.f4224 = str2;
        this.f4225 = atomicReference;
        this.f4226 = mi1Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        return rz0.m8995(this.f4227, this.f4228, this.f4230, this.f4229, this.f4224);
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        AtomicReference atomicReference = this.f4225;
        atomicReference.set((TileInfo) obj);
        Object obj2 = atomicReference.get();
        Activity activity = this.f4227;
        if (obj2 == null) {
            d43.m4315(activity, activity.getString(R.string.some_error_occurred), 1);
        } else {
            idm.internet.download.manager.a.m10866(activity, this.f4226, (TileInfo) atomicReference.get());
        }
    }
}
