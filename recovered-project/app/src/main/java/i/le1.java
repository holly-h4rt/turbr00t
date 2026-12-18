package i;

import acr.browser.lightning.activity.ReadingActivity;
import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import acr.browser.lightning.database.passwords.PasswordAutofillManager;
import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.fragment.MediaSettingsFragment;
import acr.browser.lightning.fragment.WebsitePermissionsFragment;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.material.animation.AnimatableView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.google.android.material.internal.StaticLayoutBuilderConfigurer;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.textfield.TextInputLayout;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class le1 implements li1, u62, CanvasCompat.CanvasOperation, MaterialShapeDrawable.OnCornerSizeChangeListener, ca3, AnimatableView.Listener, rn, rg2, tr1, StaticLayoutBuilderConfigurer, SynchronizationGuard.CriticalSection, hi1, ki1, mk2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8963;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f8964;

    public /* synthetic */ le1(Object obj, int i2) {
        this.f8963 = i2;
        this.f8964 = obj;
    }

    @Override // com.google.android.material.internal.StaticLayoutBuilderConfigurer
    public void configure(StaticLayout.Builder builder) {
        ((TextInputLayout) this.f8964).lambda$updateEditTextHeight$2(builder);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        Object lambda$ensureContextsScheduled$0;
        int i2 = this.f8963;
        Object obj = this.f8964;
        switch (i2) {
            case 18:
                return ((ClientHealthMetricsStore) obj).loadClientMetrics();
            case 19:
                return Integer.valueOf(((EventStore) obj).cleanUp());
            case 20:
                return Uploader.m2782((Uploader) obj);
            default:
                lambda$ensureContextsScheduled$0 = ((WorkInitializer) obj).lambda$ensureContextsScheduled$0();
                return lambda$ensureContextsScheduled$0;
        }
    }

    @Override // com.google.android.material.animation.AnimatableView.Listener
    public void onAnimationEnd() {
        ((Animator) this.f8964).start();
    }

    @Override // i.tr1
    public ac3 onApplyWindowInsets(View view, ac3 ac3Var) {
        dl2 dl2Var = (dl2) this.f8964;
        ArrayList arrayList = dl2Var.f4520;
        xb3 xb3Var = ac3Var.f2670;
        j21 m6187 = j21.m6187(xb3Var.mo8815(519), xb3Var.mo8815(64));
        j21 m61872 = j21.m6187(xb3Var.mo8817(519), xb3Var.mo8817(64));
        if (!m6187.equals(dl2Var.f4522) || !m61872.equals(dl2Var.f4519)) {
            dl2Var.f4522 = m6187;
            dl2Var.f4519 = m61872;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                nz1 nz1Var = (nz1) arrayList.get(size);
                nz1Var.f10467 = m6187;
                nz1Var.f10464 = m61872;
                nz1Var.m7621();
            }
        }
        return ac3Var;
    }

    @Override // i.rn
    public void onCancel() {
        ((androidx.fragment.app.z) this.f8964).m2347();
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f8963;
        Object obj = this.f8964;
        if (i2 == 0) {
            me1 me1Var = (me1) obj;
            MainActivity mainActivity = me1Var.f9572;
            try {
                d43.m4236(mainActivity, mainActivity.getString(R.string.action_share), null, me1Var.f9574.f3579.toString());
                return;
            } catch (Throwable th) {
                d43.m4315(mainActivity.getApplicationContext(), th.getMessage(), 1);
                return;
            }
        }
        if (i2 == 23) {
            ((WebSiteSettingsActivity) obj).lambda$onCreate$2(mi1Var, m30Var);
            return;
        }
        if (i2 == 2) {
            ((idm.internet.download.manager.y) obj).f18359.m10806(false, true);
        } else if (i2 == 3) {
            og1 og1Var = (og1) obj;
            og1Var.cancel();
            try {
                xm xmVar = (xm) og1Var.f10718.get();
                if (xmVar != null) {
                    xmVar.cancel();
                }
            } catch (Throwable unused) {
            }
        } else {
            if (i2 == 6) {
                ((MediaSettingsFragment) obj).lambda$showPersistSettingsDialog$1(mi1Var, m30Var);
                return;
            }
            if (i2 == 7) {
                ((MultiPostSocialMediaDownloadDialog) obj).lambda$showDialog$4(mi1Var, m30Var);
                return;
            }
            switch (i2) {
                case 10:
                    ((ReadingActivity) obj).lambda$onOptionsItemSelected$5(mi1Var, m30Var);
                    return;
                case 11:
                    ReorderableSelectableDialog.m1530((ReorderableSelectableDialog) obj, mi1Var, m30Var);
                    return;
                case 12:
                    xg0 xg0Var = (xg0) ((b71) obj).f3035;
                    if (xg0Var != null) {
                        xg0Var.cancel();
                        break;
                    }
                    break;
                default:
                    ((WebsiteSettingsListActivity) obj).lambda$onCreate$2(mi1Var, m30Var);
                    return;
            }
        }
        mi1Var.dismiss();
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable.OnCornerSizeChangeListener
    public void onCornerSizeChange(float f) {
        ((MaterialButton) this.f8964).lambda$setOpticalCenterEnabled$4(f);
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) this.f8964;
        int i2 = UserScriptLogActivity.f18282;
        try {
            int parseInt = Integer.parseInt(charSequence.toString().trim());
            if (parseInt <= 0) {
                throw new NumberFormatException();
            }
            k13 m6389 = k13.m6389(userScriptLogActivity.getApplicationContext());
            mi1Var.dismiss();
            userScriptLogActivity.m10988(new h3(parseInt, 10, m6389));
        } catch (NumberFormatException unused) {
            mi1Var.f9660.setError(userScriptLogActivity.getString(R.string.userscript_log_limit_invalid));
        }
    }

    @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
    public void run(Canvas canvas) {
        int i2 = this.f8963;
        Object obj = this.f8964;
        if (i2 != 4) {
            NavigationView.m3032((NavigationView) obj, canvas);
        } else {
            MaskableFrameLayout.m2845((MaskableFrameLayout) obj, canvas);
        }
    }

    @Override // i.mk2
    /* renamed from: ۦۖ۠ */
    public nk2 mo5882(kh0 kh0Var) {
        Context context = (Context) this.f8964;
        String str = (String) kh0Var.f8430;
        gb gbVar = (gb) kh0Var.f8429;
        gbVar.getClass();
        if (str != null && str.length() != 0) {
            return new gq0(context, str, gbVar, true, true);
        }
        jk.m6316("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    @Override // i.u62
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void mo6760(String str, String str2) {
        TextView textView = (TextView) this.f8964;
        textView.setText(str2);
        textView.setTag(str);
    }

    @Override // i.ca3
    /* renamed from: ۦۖۨ */
    public void mo3952(WebView webView, x93 x93Var, Uri uri, boolean z, s41 s41Var) {
        az2 az2Var;
        az2 az2Var2;
        dz2 dz2Var;
        int i2 = this.f8963;
        Object obj = this.f8964;
        if (i2 == 9) {
            ((PasswordAutofillManager) obj).onBridgeMessage(webView, x93Var, uri, z, s41Var);
            return;
        }
        lz2 lz2Var = (lz2) obj;
        if (lz2Var.f9236 && webView == lz2Var.f9245 && x93Var.f16155 == 0) {
            x93Var.m9906(0);
            String str = x93Var.f16154;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Object opt = jSONObject.opt("type");
                Object opt2 = jSONObject.opt("capability");
                Object opt3 = jSONObject.opt("sessionId");
                Object opt4 = jSONObject.opt("documentGeneration");
                if ((opt instanceof String) && (opt2 instanceof String) && (opt3 instanceof String) && (opt4 instanceof Number)) {
                    double doubleValue = ((Number) opt4).doubleValue();
                    int intValue = ((Number) opt4).intValue();
                    if (doubleValue == intValue) {
                        String str2 = (String) opt;
                        String str3 = (String) opt3;
                        if (lz2Var.m7127((String) opt2, str3) && intValue == lz2Var.f9260.get()) {
                            if (!"register".equals(str2)) {
                                if ("unregister".equals(str2) && (az2Var = (az2) lz2Var.f9237.get(str3)) != null && az2.m3572(az2Var, s41Var) && lz2Var.f9237.remove(str3, az2Var)) {
                                    rz0.m8947(az2Var);
                                    k13.m6389(lz2Var.f9252).m6418(az2Var);
                                    lz2Var.f9254.unregisterUserscriptMenuItemsForFrame(str3);
                                    lz2Var.m7092(str3);
                                    return;
                                }
                                return;
                            }
                            String optString = jSONObject.optString("documentUrl", "");
                            if (lz2.m7082(uri, optString) && lz2Var.m7105(str3, intValue, optString, z) && (az2Var2 = (az2) lz2Var.f9237.get(str3)) != null) {
                                synchronized (az2Var2) {
                                    try {
                                        if (az2Var2.f2925 != null) {
                                            return;
                                        }
                                        az2Var2.f2925 = s41Var;
                                        az2Var2.f2928 = uri == null || TextUtils.isEmpty(uri.getScheme()) || TextUtils.isEmpty(uri.getHost());
                                        if (az2Var2.f2931) {
                                            synchronized (lz2Var.f9238) {
                                                try {
                                                    dz2Var = lz2Var.f9267;
                                                } finally {
                                                }
                                            }
                                            lz2Var.m7137(dz2Var, az2Var2.f2929, str3);
                                        }
                                        if (!az2Var2.f2931 || rz0.f13226) {
                                            lz2Var.m7143(az2Var2, s41Var, uri);
                                        } else {
                                            p7.m8078().m8117(new ja0(13, az2Var2, new oy2(lz2Var, az2Var2, s41Var, uri, 0)));
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    @Override // i.rg2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Iterator mo6761(ct ctVar, CharSequence charSequence) {
        return new pg2(ctVar, charSequence, (qp) this.f8964, 0);
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return WebsitePermissionsFragment.m1647((WebsitePermissionsFragment) this.f8964, mi1Var, view, i2, charSequence);
    }
}
