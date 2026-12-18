package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import com.google.android.vending.licensing.util.Base64;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.backup.BackupRestoreActivity;
import java.io.Serializable;
import java.util.Locale;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class oc1 implements li1, ii1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10655;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f10656;

    public /* synthetic */ oc1(MainActivity mainActivity, int i2) {
        this.f10655 = i2;
        this.f10656 = mainActivity;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0015. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Integer[], java.io.Serializable] */
    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        Intent intent;
        xg0 vt0Var;
        int i2;
        String trim;
        String m7905;
        sc1 sc1Var;
        boolean m7973;
        int i3 = this.f10655;
        MainActivity mainActivity = this.f10656;
        if (i3 == 0) {
            int i4 = MainActivity.f17890;
            rz0.m9008(mainActivity, "https://www.apps2sd.info/scoped?app=" + "1DMP".toLowerCase(Locale.ROOT) + "&providerok=0");
            return;
        }
        int i5 = 1;
        if (i3 == 5) {
            int i6 = MainActivity.f17890;
            new ei1(mainActivity).cancelable(false).title(mainActivity.getString(R.string.confirm)).content(TextUtils.concat(Html.fromHtml(mainActivity.getString(R.string.q_clear_data, mainActivity.getString(R.string.my_app_name))), "\n\n", mainActivity.getString(R.string.note_app_will_close_reopen))).negativeText(R.string.action_cancel).positiveText(mainActivity.getString(R.string.yes)).onPositive(new oc1(mainActivity, 8)).show();
            return;
        }
        if (i3 == 2) {
            int i7 = MainActivity.f17890;
            intent = new Intent(mainActivity, (Class<?>) BackupRestoreActivity.class);
        } else {
            if (i3 != 3) {
                switch (i3) {
                    case 7:
                        int i8 = MainActivity.f17890;
                        ?? m7287 = mi1Var.m7287();
                        if (m7287 == 0 || m7287.length <= 0) {
                            return;
                        }
                        mainActivity.startActivityForResult(new Intent(mainActivity, (Class<?>) FolderPicker.class).putExtra("type", 140).putExtra("extra_return_object", (Serializable) m7287), 144);
                        return;
                    case 8:
                        int i9 = MainActivity.f17890;
                        vt0Var = new vt0(mainActivity, mainActivity);
                        vt0Var.execute();
                        return;
                    case 9:
                        int i10 = MainActivity.f17890;
                        try {
                            trim = mi1Var.f9660.getText().toString().trim();
                            ox0 m4567 = d43.m4567(mainActivity.getApplicationContext());
                            m4567.getClass();
                            m7905 = m4567.m7905(d43.f4112, m4567.m7935(false, false));
                            sc1Var = new sc1(mainActivity, i5);
                            m7973 = d43.m4567(mainActivity.getApplicationContext()).m7973();
                            Set set = idm.internet.download.manager.a.f18045;
                            i2 = 1;
                        } catch (Exception e) {
                            e = e;
                            i2 = 1;
                        }
                        try {
                            idm.internet.download.manager.a.m10877(null, null, mainActivity, sc1Var, null, u02.media, trim, null, null, m7905, null, null, null, false, false, false, false, m7973, false);
                            mi1Var.dismiss();
                            return;
                        } catch (Exception e2) {
                            e = e2;
                            d43.m4315(mainActivity.getApplicationContext(), e.getMessage(), i2);
                            return;
                        }
                    case 10:
                        int i11 = MainActivity.f17890;
                        d43.m4370(mainActivity.getApplicationContext(), d43.m4249(d43.m4341(Base64.parse(new String(MyAppCompatActivity.b1())))), true);
                        mi1Var.dismiss();
                        return;
                    case 11:
                        int i12 = MainActivity.f17890;
                        rz0.m9039(mainActivity, null, me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowNoTitle);
                        return;
                    case 12:
                        int i13 = MainActivity.f17890;
                        try {
                            d43.m4240(mainActivity, new Intent("android.intent.action.VIEW", Uri.parse(d43.f4090)));
                            return;
                        } catch (Throwable th) {
                            d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
                            return;
                        }
                    default:
                        int i14 = MainActivity.f17890;
                        vt0Var = new id1(mainActivity, mainActivity);
                        vt0Var.execute();
                        return;
                }
            }
            int i15 = MainActivity.f17890;
            intent = new Intent(mainActivity, (Class<?>) BackupRestoreActivity.class);
        }
        mainActivity.startActivityForResult(intent, 166);
    }

    @Override // i.ii1
    /* renamed from: ۦۖ۬ */
    public void mo5475(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        int i3 = MainActivity.f17890;
        MainActivity mainActivity = this.f10656;
        if (i2 == 0) {
            rz0.m9045(mainActivity, "https://mega.nz/login/aff=D7g6AhD2zOA", null);
        } else if (i2 == 1) {
            idm.internet.download.manager.a.m10872(mainActivity, mainActivity.isDarkTheme(), "https://www.googleapis.com/auth/drive.readonly", null, null);
        }
    }
}
