package i;

import acr.browser.lightning.view.LightningWebClient;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ProgressView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class k91 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8286 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ float f8287;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f8288;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f8289;

    public /* synthetic */ k91(LightningWebClient lightningWebClient, float f, WebView webView) {
        this.f8289 = lightningWebClient;
        this.f8287 = f;
        this.f8288 = webView;
    }

    public /* synthetic */ k91(ct1 ct1Var, CharSequence charSequence, float f) {
        this.f8289 = ct1Var;
        this.f8288 = charSequence;
        this.f8287 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8286;
        Object obj = this.f8289;
        if (i2 == 0) {
            ((LightningWebClient) obj).lambda$onScaleChanged$9(this.f8287, (WebView) this.f8288);
            return;
        }
        ct1 ct1Var = (ct1) obj;
        CharSequence charSequence = (CharSequence) this.f8288;
        float f = this.f8287;
        try {
            WindowManager windowManager = (WindowManager) ct1Var.f3849.getSystemService("window");
            boolean m7979 = d43.m4567(ct1Var.f3849).m7979(ct1Var.f3849);
            LinkedHashMap linkedHashMap = ct1Var.f3847;
            if (!m7979) {
                synchronized (linkedHashMap) {
                    Iterator it = ct1Var.f3847.entrySet().iterator();
                    while (it.hasNext()) {
                        try {
                            windowManager.removeView((View) ((Map.Entry) it.next()).getValue());
                        } catch (Throwable unused) {
                        }
                    }
                    ct1Var.f3847.clear();
                }
                return;
            }
            synchronized (linkedHashMap) {
                try {
                    boolean z = ct1Var.f3850;
                    LinkedHashMap linkedHashMap2 = ct1Var.f3847;
                    if (!z) {
                        for (Map.Entry entry : linkedHashMap2.entrySet()) {
                            if (!((String) entry.getKey()).equals("COMBINED_NOTIFICATION_ID")) {
                                ct1Var.m4067((String) entry.getKey());
                            }
                        }
                        if (!ct1Var.f3847.containsKey("COMBINED_NOTIFICATION_ID")) {
                            int i3 = d43.m4567(ct1Var.f3849).f11130;
                            int i4 = i3 == d43.m4518(ct1Var.f3849).widthPixels ? 1 : 0;
                            int m7914 = d43.m4567(ct1Var.f3849).m7914();
                            int i5 = d43.m4567(ct1Var.f3849).f11261;
                            int i6 = d43.m4567(ct1Var.f3849).f11154;
                            int i7 = d43.m4567(ct1Var.f3849).f11125;
                            int i8 = d43.m4567(ct1Var.f3849).f11126;
                            int i9 = d43.m4567(ct1Var.f3849).f11120;
                            int i10 = d43.m4567(ct1Var.f3849).f11122;
                            View inflate = ((LayoutInflater) ct1Var.f3849.getSystemService("layout_inflater")).inflate(R.layout.overlay_notification, (ViewGroup) null);
                            TextView textView = (TextView) inflate.findViewById(R.id.filename);
                            TextView textView2 = (TextView) inflate.findViewById(R.id.information);
                            int i11 = i4;
                            ProgressView progressView = (ProgressView) inflate.findViewById(R.id.progressView);
                            progressView.setBackgroundColor(i7);
                            progressView.setProgressColor(i8);
                            textView.setTextColor(i9);
                            textView2.setTextColor(i9);
                            float f2 = i10;
                            textView.setTextSize(0, f2);
                            textView2.setTextSize(0, f2);
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(charSequence);
                            progressView.setNumPart(1);
                            progressView.setProgressPercent(f);
                            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams((-2) >> i11, -2, 2038, 56, -3);
                            layoutParams.x = i5;
                            layoutParams.y = i6;
                            if (i11 == 0) {
                                layoutParams.width = i3;
                            }
                            layoutParams.height = m7914;
                            layoutParams.gravity = d43.m4567(ct1Var.f3849).m7917();
                            windowManager.addView(inflate, layoutParams);
                            synchronized (ct1Var.f3847) {
                                ct1Var.f3847.put("COMBINED_NOTIFICATION_ID", inflate);
                            }
                            return;
                        }
                        View view = (View) ct1Var.f3847.get("COMBINED_NOTIFICATION_ID");
                        view.setVisibility(0);
                        TextView textView3 = (TextView) view.findViewById(R.id.filename);
                        TextView textView4 = (TextView) view.findViewById(R.id.information);
                        ProgressView progressView2 = (ProgressView) view.findViewById(R.id.progressView);
                        textView4.setVisibility(8);
                        textView3.setVisibility(0);
                        textView3.setText(charSequence);
                        progressView2.setProgressPercent(f);
                    } else if (linkedHashMap2.size() > 0) {
                        Iterator it2 = ct1Var.f3847.entrySet().iterator();
                        while (it2.hasNext()) {
                            try {
                                ((View) ((Map.Entry) it2.next()).getValue()).setVisibility(8);
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
