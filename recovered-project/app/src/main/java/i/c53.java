package i;

import acr.browser.lightning.activity.VideoPlayerOverlay;
import acr.browser.lightning.activity.WebSiteSettingsActivity;
import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Insets;
import android.view.View;
import i.ab2;
import idm.internet.download.manager.WebsiteDownloadLimit;
import java.io.IOException;
import java.nio.file.StandardCopyOption;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class c53 implements hi1, li1, ki1, ge0 {

    /* renamed from: ۦۖۘ */
    public final /* synthetic */ int f3569;

    public /* synthetic */ c53(int i2) {
        this.f3569 = i2;
    }

    /* renamed from: ۦۖ۠ */
    public static /* synthetic */ void m3922(Object obj, String str) {
        throw new IOException(ab2.AnonymousClass0.m(str, obj));
    }

    /* renamed from: ۦۖۡ */
    public static /* synthetic */ void m3923(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    /* renamed from: ۦۖۢ */
    public static /* bridge */ /* synthetic */ StandardCopyOption m3924() {
        return StandardCopyOption.REPLACE_EXISTING;
    }

    /* renamed from: ۦۖۦ */
    public static /* bridge */ /* synthetic */ int m3925(Insets insets) {
        return insets.right;
    }

    /* renamed from: ۦۖۧ */
    public static /* synthetic */ void m3926(Object obj, String str) {
        throw new IllegalArgumentException(ab2.AnonymousClass0.m(str, obj).toString());
    }

    /* renamed from: ۦۖ۫ */
    public static /* bridge */ /* synthetic */ int m3928(Insets insets) {
        return insets.top;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f3569;
        if (i2 == 3) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 5) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 7) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 13) {
            mi1Var.dismiss();
            return;
        }
        if (i2 == 10) {
            mi1Var.dismiss();
        } else if (i2 == 11) {
            mi1Var.dismiss();
        } else {
            int i3 = WebsiteDownloadLimit.f18038;
            mi1Var.dismiss();
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
        int i2 = this.f3569;
        if (i2 == 2) {
            VideoPlayerOverlay.lambda$showJumpToTimeDialog$91(mi1Var, charSequence);
            return;
        }
        if (i2 == 4) {
            VideoPlayerOverlay.lambda$showCustomSpeedDialog$57(mi1Var, charSequence);
            return;
        }
        if (i2 == 6) {
            VideoPlayerOverlay.lambda$showSubtitleDelayDialog$52(mi1Var, charSequence);
            return;
        }
        if (i2 == 8) {
            WebSiteSettingsActivity.SettingAdapter.ViewHolder.lambda$new$2(mi1Var, charSequence);
        } else if (i2 != 12) {
            WebsiteSettingsListActivity.lambda$onCreate$1(mi1Var, charSequence);
        } else {
            WebSiteSettingsActivity.SettingAdapter.ViewHolder.lambda$new$6(mi1Var, charSequence);
        }
    }

    @Override // i.ge0
    /* renamed from: run */
    public void mo7149run() {
        SQLiteDatabase writableDatabase = ((cz) ((om2) t80.m9252().m9257().f9939).f10826).getWritableDatabase();
        writableDatabase.delete("website_download_limit", null, null);
        d43.m4685(true);
        try {
            writableDatabase.execSQL("delete from sqlite_sequence where name='website_download_limit'");
        } catch (Exception unused) {
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        boolean lambda$new$0;
        lambda$new$0 = WebSiteSettingsActivity.SettingAdapter.ViewHolder.lambda$new$0(mi1Var, view, i2, charSequence);
        return lambda$new$0;
    }
}
