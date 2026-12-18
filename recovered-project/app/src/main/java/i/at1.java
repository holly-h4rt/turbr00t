package i;

import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ProgressView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class at1 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2844;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ct1 f2845;

    public /* synthetic */ at1(ct1 ct1Var, int i2) {
        this.f2844 = i2;
        this.f2845 = ct1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f2844;
        ct1 ct1Var = this.f2845;
        if (i2 == 0) {
            ct1Var.m4073();
            return;
        }
        try {
            synchronized (ct1Var.f3847) {
                if (ct1Var.f3848 != d43.m4567(ct1Var.f3849).f11148) {
                    ct1Var.f3848 = d43.m4567(ct1Var.f3849).f11148;
                    ct1Var.m4073();
                } else if (ct1Var.f3847.size() > 0) {
                    WindowManager windowManager = (WindowManager) ct1Var.f3849.getSystemService("window");
                    Iterator it = ct1Var.f3847.entrySet().iterator();
                    while (it.hasNext()) {
                        try {
                            windowManager.removeView((View) ((Map.Entry) it.next()).getValue());
                        } catch (Throwable unused) {
                        }
                    }
                    int i3 = d43.m4567(ct1Var.f3849).f11130;
                    int i4 = i3 == d43.m4518(ct1Var.f3849).widthPixels ? 1 : 0;
                    int m7914 = d43.m4567(ct1Var.f3849).m7914();
                    int i5 = d43.m4567(ct1Var.f3849).f11261;
                    int i6 = d43.m4567(ct1Var.f3849).f11154;
                    int i7 = d43.m4567(ct1Var.f3849).f11125;
                    int i8 = d43.m4567(ct1Var.f3849).f11126;
                    int i9 = d43.m4567(ct1Var.f3849).f11120;
                    int i10 = d43.m4567(ct1Var.f3849).f11122;
                    ArrayList arrayList = d43.m4567(ct1Var.f3849).f11129;
                    Iterator it2 = ct1Var.f3847.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        TextView textView = (TextView) ((View) entry.getValue()).findViewById(R.id.filename);
                        int i11 = i4;
                        TextView textView2 = (TextView) ((View) entry.getValue()).findViewById(R.id.information);
                        Iterator it3 = it2;
                        ProgressView progressView = (ProgressView) ((View) entry.getValue()).findViewById(R.id.progressView);
                        progressView.setBackgroundColor(i7);
                        progressView.setProgressColor(i8);
                        textView.setTextColor(i9);
                        textView2.setTextColor(i9);
                        float f = i10;
                        textView.setTextSize(0, f);
                        textView2.setTextSize(0, f);
                        if (arrayList.contains(0)) {
                            textView.setVisibility(0);
                        } else {
                            textView.setVisibility(8);
                        }
                        if (arrayList.contains(1) || arrayList.contains(2) || arrayList.contains(3)) {
                            textView2.setVisibility(0);
                        } else {
                            textView2.setVisibility(8);
                        }
                        windowManager.removeView((View) entry.getValue());
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((-2) >> i11, -2, 2038, 56, -3);
                        layoutParams.x = i5;
                        layoutParams.y = i6;
                        if (i11 == 0) {
                            layoutParams.width = i3;
                        }
                        layoutParams.height = m7914;
                        layoutParams.gravity = d43.m4567(ct1Var.f3849).m7917();
                        windowManager.addView((View) entry.getValue(), layoutParams);
                        i6 = ((View) entry.getValue()).getHeight() > m7914 ? i6 + ((View) entry.getValue()).getHeight() : i6 + m7914;
                        i4 = i11;
                        it2 = it3;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
