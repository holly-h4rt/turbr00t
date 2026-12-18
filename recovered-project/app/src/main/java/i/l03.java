package i;

import android.R;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l03 extends androidx.recyclerview.widget.m {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final GradientDrawable f8736;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final GradientDrawable f8737;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f8742;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final /* synthetic */ UserScriptLogActivity f8743;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final int f8744;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final GradientDrawable f8745;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final int f8746;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f8738 = new ArrayList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f8739 = new ArrayList();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ArrayList f8740 = new ArrayList();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ArrayList f8735 = new ArrayList();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f8741 = new ArrayList();

    public l03(UserScriptLogActivity userScriptLogActivity) {
        this.f8743 = userScriptLogActivity;
        int color = ContextCompat.getColor(userScriptLogActivity, R.color.holo_red_dark);
        this.f8746 = color;
        int color2 = ContextCompat.getColor(userScriptLogActivity, R.color.holo_blue_dark);
        this.f8744 = color2;
        int color3 = ContextCompat.getColor(userScriptLogActivity, R.color.darker_gray);
        this.f8742 = color3;
        GradientDrawable gradientDrawable = (GradientDrawable) ContextCompat.getDrawable(userScriptLogActivity, com.turbr00t.idm.R.drawable.bg_log_level_badge);
        if (gradientDrawable == null) {
            this.f8736 = null;
            this.f8737 = null;
            this.f8745 = null;
            return;
        }
        GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.mutate();
        this.f8736 = gradientDrawable2;
        gradientDrawable2.setColor(color);
        GradientDrawable gradientDrawable3 = (GradientDrawable) gradientDrawable.getConstantState().newDrawable().mutate();
        this.f8737 = gradientDrawable3;
        gradientDrawable3.setColor(color2);
        GradientDrawable gradientDrawable4 = (GradientDrawable) gradientDrawable.getConstantState().newDrawable().mutate();
        this.f8745 = gradientDrawable4;
        gradientDrawable4.setColor(color3);
    }

    @Override // androidx.recyclerview.widget.m
    public final int getItemCount() {
        return this.f8738.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0096  */
    @Override // androidx.recyclerview.widget.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
        int i3;
        String scriptId;
        k03 k03Var = (k03) yVar;
        UserScriptLog userScriptLog = (UserScriptLog) this.f8738.get(i2);
        TextView textView = k03Var.f8092;
        TextView textView2 = k03Var.f8090;
        l03 l03Var = k03Var.f8091;
        k03Var.f8093.setText(userScriptLog.getMethod());
        k03Var.f8094.setText(DateFormat.format("yyyy-MM-dd HH:mm", userScriptLog.getTimestamp()));
        k03Var.f8095.setText(userScriptLog.getMessage());
        boolean isEmpty = TextUtils.isEmpty(userScriptLog.getUrl());
        TextView textView3 = k03Var.f8089;
        if (isEmpty) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(userScriptLog.getUrl());
            textView3.setVisibility(0);
        }
        if (l03Var.f8743.f18295 <= 0) {
            if (!TextUtils.isEmpty(userScriptLog.getScriptName())) {
                scriptId = userScriptLog.getScriptName();
            } else if (!TextUtils.isEmpty(userScriptLog.getScriptId())) {
                scriptId = userScriptLog.getScriptId();
            }
            textView2.setText(scriptId);
            textView2.setVisibility(0);
            textView.setText(userScriptLog.getLevel());
            if (!UserScriptLog.LEVEL_ERROR.equals(userScriptLog.getLevel())) {
                textView.setBackground(l03Var.f8736);
                i3 = l03Var.f8746;
            } else if (UserScriptLog.LEVEL_INFO.equals(userScriptLog.getLevel())) {
                textView.setBackground(l03Var.f8737);
                i3 = l03Var.f8744;
            } else {
                textView.setBackground(l03Var.f8745);
                i3 = l03Var.f8742;
            }
            textView.setTextColor(os.m7748(-1, i3) < os.m7748(-16777216, i3) ? -16777216 : -1);
        }
        textView2.setVisibility(8);
        textView.setText(userScriptLog.getLevel());
        if (!UserScriptLog.LEVEL_ERROR.equals(userScriptLog.getLevel())) {
        }
        textView.setTextColor(os.m7748(-1, i3) < os.m7748(-16777216, i3) ? -16777216 : -1);
    }

    @Override // androidx.recyclerview.widget.m
    public final androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new k03(this, zw1.m10442(viewGroup, com.turbr00t.idm.R.layout.item_userscript_log, viewGroup, false));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int m6661(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i2 = 1;
            while (true) {
                ArrayList arrayList = this.f8741;
                if (i2 >= arrayList.size()) {
                    break;
                }
                yx2 yx2Var = (yx2) arrayList.get(i2);
                if (yx2Var != null && str.equalsIgnoreCase(yx2Var.f17013)) {
                    return i2;
                }
                i2++;
            }
        }
        return 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m6662() {
        UserScriptLogActivity userScriptLogActivity = this.f8743;
        ht2 ht2Var = userScriptLogActivity.f18287;
        Handler handler = userScriptLogActivity.f18286;
        j03 j03Var = userScriptLogActivity.f18289;
        if (j03Var != null) {
            j03Var.f7493.cancel();
            userScriptLogActivity.f18289.cancel();
            userScriptLogActivity.f18289 = null;
        }
        userScriptLogActivity.f18285 = true;
        userScriptLogActivity.invalidateOptionsMenu();
        handler.removeCallbacks(ht2Var);
        handler.postDelayed(ht2Var, 200L);
    }
}
