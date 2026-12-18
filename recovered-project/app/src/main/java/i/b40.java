package i;

import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.SettingsActivity;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.view.SettingsSearchAdapter;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.IDMSettingsActivity;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class b40 implements di1, li1, ki1, SettingsSearchAdapter.OnItemClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2976;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f2977;

    public /* synthetic */ b40(Activity activity, int i2) {
        this.f2976 = i2;
        this.f2977 = activity;
    }

    public /* synthetic */ b40(Activity activity, e5 e5Var) {
        this.f2976 = 2;
        this.f2977 = activity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d9, code lost:
    
        if (r5 != false) goto L20;
     */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f2976;
        Activity activity = this.f2977;
        String str = null;
        if (i2 != 1) {
            if (i2 != 2) {
                Bundle bundle = new Bundle();
                AppSettingInfo appSettingInfo = new AppSettingInfo();
                appSettingInfo.f17542 = 7;
                appSettingInfo.f17543 = 9;
                bundle.putParcelable("ext_app_setting", appSettingInfo);
                activity.startActivity(new Intent(activity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", SettingsActivity.TAB_ACCESSIBILITY_FRAGMENT_NAME).putExtra(":android:show_fragment_args", bundle));
                return;
            }
            d43.m4567(activity).m7980(3, null);
            d43.m4567(activity).m7980(4, null);
            d43.m4567(activity).m7980(5, null);
            d43.m4567(activity).m7980(96, null);
            d43.m4567(activity).m7980(97, null);
            d43.m4567(activity).m7980(98, null);
            d43.m4567(activity).m7980(99, null);
            mi1Var.dismiss();
            int i3 = IDMSettingsActivity.AdvancePreferenceFragment.f17856;
            return;
        }
        int m4499 = d43.m4499(0, mi1Var.f9660.getText());
        try {
            View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_webview_text_size_preview, (ViewGroup) null);
            WebView webView = (WebView) inflate.findViewById(R.id.normalText);
            WebView webView2 = (WebView) inflate.findViewById(R.id.zoomedText);
            boolean m4716 = d43.m4716(activity);
            ox0 m4567 = d43.m4567(activity);
            Integer m7864 = m4567.m7864(m4567.m7838(null));
            if (m7864 != null && m7864.intValue() != 0) {
                if (d43.m4712(m7864.intValue(), true)) {
                    str = "white";
                }
                try {
                    inflate.findViewById(R.id.previewLayout).setBackgroundColor(m7864.intValue());
                    webView.setBackgroundColor(m7864.intValue());
                    webView2.setBackgroundColor(m7864.intValue());
                } catch (Exception unused) {
                }
                int min = m4499 > 0 ? Math.min(m4499, 999) : 100;
                webView2.getSettings().setTextZoom(min);
                new ei1(activity).title(R.string.preview).disableAnimation(true).customView(inflate, false).positiveText(R.string.close).showListener(new dk(webView, webView2, str, activity, min)).dismissListener(new ek(4, webView, webView2)).show();
                return;
            }
            m7864 = Integer.valueOf(qk0.m8594(activity, R.attr.md_background_color, qk0.m8594(activity, R.attr.colorBackgroundFloating, 0)));
        } catch (Throwable th) {
            d43.m4315(activity, th.getMessage(), 1);
        }
        d43.m4315(activity, th.getMessage(), 1);
    }

    @Override // acr.browser.lightning.view.SettingsSearchAdapter.OnItemClickListener
    public void onItemClick(int i2, AppSettingInfo appSettingInfo) {
        Intent putExtra;
        int i3;
        Bundle bundle = new Bundle();
        bundle.putParcelable("ext_app_setting", appSettingInfo);
        Class cls = appSettingInfo.f17541;
        String str = appSettingInfo.f17546;
        Activity activity = this.f2977;
        if (cls != null) {
            activity.startActivity(new Intent(activity, (Class<?>) appSettingInfo.f17541));
            return;
        }
        if (appSettingInfo.f17544) {
            putExtra = new Intent(activity, (Class<?>) SettingsActivity.class).putExtra(":android:show_fragment", str).putExtra(":android:show_fragment_args", bundle);
            i3 = 148;
        } else {
            putExtra = new Intent(activity, (Class<?>) IDMSettingsActivity.class).putExtra(":android:show_fragment", str).putExtra(":android:show_fragment_args", bundle);
            i3 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor;
        }
        activity.startActivityForResult(putExtra, i3);
    }

    @Override // i.di1
    /* renamed from: ۦۖۧ */
    public void mo2112(mi1 mi1Var, View view) {
        int i2 = this.f2976;
        Activity activity = this.f2977;
        if (i2 == 0) {
            Bundle bundle = new Bundle();
            AppSettingInfo appSettingInfo = new AppSettingInfo();
            int i3 = IDMSettingsActivity.GeneralPreferenceFragment.f17858;
            appSettingInfo.f17542 = 15;
            bundle.putParcelable("ext_app_setting", appSettingInfo);
            activity.startActivityForResult(new Intent(activity, (Class<?>) IDMSettingsActivity.class).putExtra(":android:show_fragment", IDMSettingsActivity.f17843).putExtra(":android:show_fragment_args", bundle), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMajor);
            return;
        }
        if (i2 == 4) {
            String str = d43.f4092;
            idm.internet.download.manager.a.m10877(null, null, activity, null, null, u02.other, str, null, null, null, null, null, null, activity instanceof IncognitoActivity, false, false, false, d43.m4567(activity).f11258, false);
        } else if (i2 != 6) {
            PreviewBottomSheet.lambda$onReceivedSslError$16(activity, mi1Var, view);
        } else {
            LightningDialogBuilder.lambda$showLongPressImageDialog$16(activity, mi1Var, view);
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$openDrmProtectionHandlePicker$27;
        lambda$openDrmProtectionHandlePicker$27 = LightningDialogBuilder.lambda$openDrmProtectionHandlePicker$27(this.f2977, mi1Var, view, i2, charSequence);
        return lambda$openDrmProtectionHandlePicker$27;
    }
}
