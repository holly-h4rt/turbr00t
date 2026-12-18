package i;

import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.bottomsheets.TranslationBottomSheet;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import com.aspsine.multithreaddownload.DownloadInfo;
import idm.internet.download.manager.AppSettingInfo;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.UserScriptLog;
import idm.internet.download.manager.userscript.activities.UserScriptListActivity;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.ArrayList;
import java.util.Collections;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class nr2 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10349;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f10350;

    public /* synthetic */ nr2(Object obj, int i2) {
        this.f10349 = i2;
        this.f10350 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f10349;
        Object obj = this.f10350;
        switch (i2) {
            case 0:
                or2 or2Var = (or2) obj;
                ur2.m9535(or2Var.f10866, view, or2Var.getAdapterPosition());
                return;
            case 1:
                DownloadInfo downloadInfo = ((wr2) obj).m9834().f18019;
                if (downloadInfo != null) {
                    downloadInfo.getTorrent().setKeepUserFileSettings(true);
                    return;
                }
                return;
            case 2:
                yr2 yr2Var = (yr2) obj;
                Bundle bundle = new Bundle();
                AppSettingInfo appSettingInfo = new AppSettingInfo();
                appSettingInfo.f17542 = 8;
                bundle.putParcelable("ext_app_setting", appSettingInfo);
                yr2Var.startActivityForResult(new Intent(yr2Var.getActivity(), (Class<?>) IDMSettingsActivity.class).putExtra(":android:show_fragment", IDMSettingsActivity.f17845).putExtra(":android:show_fragment_args", bundle), R.styleable.AppCompatTheme_windowFixedWidthMajor);
                return;
            case 3:
                ((TranslationBottomSheet) obj).lambda$onSheetViewCreated$0(view);
                return;
            case 4:
                ((mi1) obj).dismiss();
                return;
            case 5:
                e03 e03Var = (e03) obj;
                UserScriptListActivity userScriptListActivity = e03Var.f4773;
                int adapterPosition = e03Var.getAdapterPosition();
                if (adapterPosition != -1) {
                    int i3 = UserScriptListActivity.f18279;
                    UserScript userScript = (UserScript) userScriptListActivity.getAdapter().getItemAtPosition(adapterPosition);
                    if (userScript.isUnreadable()) {
                        return;
                    }
                    userScript.setEnabled(!userScript.isEnabled());
                    userScriptListActivity.getAdapter().notifyItemChanged(adapterPosition);
                    p7.m8078().m8122(new j(userScriptListActivity, Collections.singletonList(userScript.getScriptId()), userScript.isEnabled(), 7));
                    return;
                }
                return;
            case 6:
                UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) obj;
                int i4 = UserScriptLogActivity.f18282;
                try {
                    userScriptLogActivity.finish();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                k03 k03Var = (k03) obj;
                l03 l03Var = k03Var.f8091;
                ArrayList arrayList = l03Var.f8738;
                int adapterPosition2 = k03Var.getAdapterPosition();
                if (adapterPosition2 < 0 || adapterPosition2 >= arrayList.size()) {
                    return;
                }
                UserScriptLog userScriptLog = (UserScriptLog) arrayList.get(adapterPosition2);
                UserScriptLogActivity userScriptLogActivity2 = l03Var.f8743;
                int i5 = UserScriptLogActivity.f18282;
                StringBuilder sb = new StringBuilder();
                sb.append(userScriptLogActivity2.getString(com.turbr00t.idm.R.string.script));
                sb.append(": ");
                sb.append(userScriptLog.getScriptName());
                sb.append("\n\n");
                sb.append(userScriptLogActivity2.getString(com.turbr00t.idm.R.string.level));
                sb.append(": ");
                sb.append(userScriptLog.getLevel());
                sb.append("\n\n");
                sb.append(userScriptLogActivity2.getString(com.turbr00t.idm.R.string.method));
                sb.append(": ");
                sb.append(userScriptLog.getMethod());
                sb.append("\n\n");
                sb.append(userScriptLogActivity2.getString(com.turbr00t.idm.R.string.time));
                sb.append(": ");
                sb.append(DateFormat.format("yyyy-MM-dd HH:mm", userScriptLog.getTimestamp()));
                sb.append("\n\n");
                if (!TextUtils.isEmpty(userScriptLog.getUrl())) {
                    sb.append(userScriptLogActivity2.getString(com.turbr00t.idm.R.string.hint_url));
                    sb.append(": ");
                    sb.append(userScriptLog.getUrl());
                    sb.append("\n\n");
                }
                sb.append(userScriptLogActivity2.getString(com.turbr00t.idm.R.string.feedback_message));
                sb.append(": ");
                sb.append(userScriptLog.getMessage());
                new ei1(userScriptLogActivity2).title(com.turbr00t.idm.R.string.details).content(sb.toString()).positiveText(android.R.string.ok).neutralText(com.turbr00t.idm.R.string.action_delete).onNeutral(new ma1(userScriptLogActivity2, k13.m6389(userScriptLogActivity2.getApplicationContext()), userScriptLog, 20)).show();
                return;
            case 8:
                ((View) obj).performClick();
                return;
            default:
                ((WebSiteSettingsActivity.SettingAdapter.ViewHolder) obj).lambda$new$12(view);
                return;
        }
    }
}
