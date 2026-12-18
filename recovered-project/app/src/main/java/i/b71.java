package i;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.turbr00t.idm.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b71 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f3034;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public Object f3035;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Object f3037;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public Object f3038;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Object f3039;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Serializable f3040;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f3032 = new ArrayList();

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Object f3033 = new ArrayList();

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Object f3036 = new t62();

    public b71(Activity activity, CharSequence charSequence, String str, u62 u62Var) {
        this.f3039 = activity;
        this.f3037 = activity.getResources().getConfiguration().locale;
        this.f3038 = charSequence;
        this.f3040 = str;
        this.f3034 = u62Var;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static String m3685(Context context, String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str) || RingtoneManager.getDefaultType(Uri.parse(str)) != 2) {
                    Ringtone ringtone = RingtoneManager.getRingtone(context, Uri.parse(str));
                    if (ringtone != null) {
                        str2 = d43.m4429(ringtone.getTitle(context), str2);
                    }
                } else {
                    str2 = context != null ? context.getString(R.string.default_notification_sound) : d43.m4429(str2, str);
                }
            }
        } catch (Throwable unused) {
        }
        return str2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m3686() {
        Activity activity = (Activity) this.f3039;
        if (activity == null) {
            Context context = d43.f4112;
            d43.m4315(context, context.getString(R.string.some_error_occurred_try_again), 1);
            m3688();
            return;
        }
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_ringtone_selector, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.search);
        final View findViewById = inflate.findViewById(R.id.loading);
        final RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter((t62) this.f3036);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        new ei1((Activity) this.f3039).title((CharSequence) this.f3038).autoDismiss(false).customView(inflate, false).canceledOnTouchOutside(false).neutralText(R.string.external).negativeText(R.string.action_cancel).positiveText(R.string.action_ok).onNeutral(new ma1(this, atomicBoolean, editText, 18)).onNegative(new le1(this, 12)).onPositive(new x12(3, this, inflate)).showListener(new DialogInterface.OnShowListener() { // from class: i.r62
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ((mi1) dialogInterface).m7293(m30.f9337).setVisibility(8);
                b71 b71Var = b71.this;
                b71Var.f3035 = new g60(b71Var, findViewById, editText, atomicBoolean, dialogInterface, recyclerView).execute();
            }
        }).dismissListener(new k60(this, 9)).show();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m3687(boolean z, Editable editable) {
        t62 t62Var = (t62) this.f3036;
        Locale locale = (Locale) this.f3037;
        ArrayList<v62> arrayList = (ArrayList) (z ? this.f3032 : this.f3033);
        String lowerCase = editable == null ? "" : editable.toString().trim().toLowerCase(locale);
        if (lowerCase.length() <= 0) {
            t62.m9235(t62Var, arrayList, true);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (v62 v62Var : arrayList) {
            if (v62Var.f15028.toLowerCase(locale).startsWith(lowerCase)) {
                arrayList2.add(v62Var);
            }
        }
        t62.m9235(t62Var, arrayList2, true);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m3688() {
        xg0 xg0Var = (xg0) this.f3035;
        if (xg0Var != null) {
            xg0Var.cancel();
            this.f3035 = null;
        }
        ((ArrayList) this.f3032).clear();
        ((ArrayList) this.f3033).clear();
        t62 t62Var = (t62) this.f3036;
        t62Var.f13837.clear();
        t62Var.m9236();
        this.f3039 = null;
        this.f3034 = null;
    }
}
