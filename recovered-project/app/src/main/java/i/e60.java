package i;

import android.app.Activity;
import android.content.Context;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.turbr00t.idm.R;
import idm.internet.download.manager.CheckAppVersion;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class e60 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f4869;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Activity f4870;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final an1 f4871;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicBoolean f4872;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ AdblockerListSource f4873;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Context f4874;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e60(Activity activity, CharSequence charSequence, Context context, AdblockerListSource adblockerListSource, boolean z, Activity activity2) {
        super(activity, true, -1, charSequence);
        this.f4874 = context;
        this.f4873 = adblockerListSource;
        this.f4869 = z;
        this.f4870 = activity2;
        this.f4871 = new an1();
        this.f4872 = new AtomicBoolean();
    }

    @Override // i.xg0
    public final Object doInBackground() {
        String m3515;
        Context context = this.f4874;
        int numberOfPartsForDownload = d43.m4460(context).getNumberOfPartsForDownload();
        LinkedHashMap linkedHashMap = rz0.O;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AdblockerListSource adblockerListSource = this.f4873;
        an1 an1Var = this.f4871;
        boolean m8936 = rz0.m8936(context, adblockerListSource, true, numberOfPartsForDownload, an1Var, atomicBoolean);
        AtomicBoolean atomicBoolean2 = an1Var.f2793;
        if (!m8936 || isCancelled() || atomicBoolean2.get()) {
            d43.m4406(adblockerListSource.getLocalPath(true));
            if (isCancelled() || atomicBoolean2.get()) {
                return null;
            }
            throw new Exception(d43.m4429(adblockerListSource.getLastStatusText(), context.getString(R.string.some_error_occurred)));
        }
        if (this.f4869 && (m3515 = ak0.m3515(adblockerListSource.getLocalPath(true))) != null) {
            adblockerListSource.setName(m3515);
        }
        if (isCancelled() || atomicBoolean2.get() || !this.f4872.compareAndSet(false, true)) {
            d43.m4406(adblockerListSource.getLocalPath(true));
            return null;
        }
        adblockerListSource.setLocalFileExists(true);
        if (mz.m7342(context).m7355(adblockerListSource)) {
            p7.m8078().m8117(new j3(CheckAppVersion.m10483(context), this.f4870, adblockerListSource));
            return null;
        }
        d43.m4406(adblockerListSource.getLocalPath(true));
        throw new Exception(context.getString(R.string.filter_source_already_exists));
    }

    @Override // i.kr0
    public final void onCancelled2() {
        this.f4872.compareAndSet(false, true);
        try {
            this.f4871.m3522();
        } catch (Throwable unused) {
        }
        super.onCancelled2();
    }

    @Override // i.kr0, i.xg0
    public final void onCleanup() {
        try {
            this.f4871.f2794.m5446();
        } catch (Throwable unused) {
        }
        super.onCleanup();
    }
}
