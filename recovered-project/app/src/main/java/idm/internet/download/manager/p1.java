package idm.internet.download.manager;

import android.content.Intent;
import android.net.Uri;
import com.turbr00t.idm.R;
import i.d43;
import i.fi1;
import i.mi1;
import idm.internet.download.manager.MainActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p1 extends fi1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18241;

    public p1(MainActivity.a aVar) {
        this.f18241 = aVar;
    }

    @Override // i.fi1
    /* renamed from: ۦۖۨ */
    public final void mo4014(mi1 mi1Var) {
        MainActivity.a aVar = this.f18241;
        try {
            try {
                aVar.getActivity().startActivityForResult(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + aVar.getActivity().getPackageName())), 154);
            } catch (Throwable th) {
                d43.m4315(aVar.getActivity(), th.getMessage(), 1);
            }
        } catch (Throwable unused) {
            aVar.getActivity().startActivityForResult(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM"), 154);
        }
    }

    @Override // i.fi1
    /* renamed from: ۦۖ۫ */
    public final void mo5392() {
        MainActivity.a aVar = this.f18241;
        d43.m4315(aVar.getActivity(), aVar.getString(R.string.permission_denied), 1);
    }
}
