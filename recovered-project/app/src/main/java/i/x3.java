package i;

import acr.browser.lightning.activity.BrowserActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.MailTo;
import android.net.Uri;
import android.text.Spanned;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.Torrent;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x3 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16039;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16040 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16041;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16042;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f16043;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(c01 c01Var, DownloadInfo downloadInfo, boolean z, lr2 lr2Var, e40 e40Var) {
        super(c01Var);
        this.f16043 = downloadInfo;
        this.f16041 = z;
        this.f16042 = lr2Var;
        this.f16039 = e40Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(c01 c01Var, boolean z, Intent intent, Activity activity, Runnable runnable) {
        super(c01Var, false, false);
        this.f16041 = z;
        this.f16043 = intent;
        this.f16042 = activity;
        this.f16039 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(AdblockWhitelistActivity adblockWhitelistActivity, mi1 mi1Var, Collection collection, boolean z, mi1 mi1Var2) {
        super(mi1Var);
        this.f16039 = adblockWhitelistActivity;
        this.f16043 = collection;
        this.f16041 = z;
        this.f16042 = mi1Var2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        char c;
        Uri parse;
        Intent parseUri;
        int i2 = this.f16040;
        Object obj = this.f16042;
        boolean z = this.f16041;
        Object obj2 = this.f16043;
        if (i2 == 0) {
            Collection collection = (Collection) obj2;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((WebsiteSettingsInfo) it.next()).setAdblock(-1);
            }
            mz.m7342(((AdblockWhitelistActivity) this.f16039).getApplicationContext()).m7434(collection);
            if (z) {
                d43.m4216((WebsiteSettingsInfo) collection.iterator().next());
                return null;
            }
            d43.m4239(true);
            return null;
        }
        if (i2 == 1) {
            lr2 lr2Var = (lr2) obj;
            DownloadInfo downloadInfo = (DownloadInfo) obj2;
            if (!downloadInfo.isTorrent()) {
                return new ArrayList();
            }
            Torrent torrent = downloadInfo.getTorrent();
            return z ? torrent.getFilesListInitialFolderMode(lr2Var) : torrent.getFilesList(lr2Var);
        }
        Intent intent = (Intent) obj2;
        final Activity activity = (Activity) obj;
        String dataString = (z || "intent".equalsIgnoreCase(intent.getScheme()) || d43.m4277(intent.getDataString())) ? intent.getDataString() : null;
        String m4508 = (z || "intent".equalsIgnoreCase(intent.getScheme()) || d43.m4277(intent.getDataString())) ? d43.m4508(intent.getDataString()) : intent.getScheme();
        if (TextUtils.isEmpty(m4508)) {
            throw new Exception(activity.getString(R.string.invalid_url));
        }
        intent.addFlags(268435456);
        String m7408 = mz.m7342(activity.getApplicationContext()).m7408(activity.getApplicationContext(), dataString, m4508);
        if (!TextUtils.isEmpty(m7408)) {
            for (String str : m7408.split(",")) {
                try {
                    ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                    Intent intent2 = new Intent(intent);
                    if (unflattenFromString != null) {
                        intent2.setComponent(unflattenFromString);
                    } else {
                        intent2.setPackage(str);
                    }
                    activity.startActivity(intent2);
                    return null;
                } catch (Throwable unused) {
                }
            }
        }
        if (z) {
            if (TextUtils.isEmpty(m7408)) {
                throw new ig2(TextUtils.concat(d43.m4451(activity, R.string.err_open_app_mapping_not_found, m4508), ". ", d43.m4451(activity, R.string.use_x_option_in_browser_y, activity.getString(R.string.set_website_domain_to_app_mapping), activity.getString(R.string.settings_advanced))));
            }
            throw new ig2(TextUtils.concat(activity.getString(R.string.no_app_found_handle_request), ". ", d43.m4451(activity, R.string.use_x_option_in_browser_y, activity.getString(R.string.set_website_domain_to_app_mapping), activity.getString(R.string.settings_advanced))));
        }
        try {
            try {
                activity.startActivity(intent);
                return null;
            } catch (Throwable unused2) {
                c = 0;
                CharSequence[] charSequenceArr = new CharSequence[3];
                charSequenceArr[c] = activity.getString(R.string.no_app_found_handle_request);
                CharSequence[] charSequenceArr2 = new CharSequence[2];
                charSequenceArr2[c] = activity.getString(R.string.set_website_domain_to_app_mapping);
                charSequenceArr2[1] = activity.getString(R.string.settings_advanced);
                Spanned m4451 = d43.m4451(activity, R.string.use_x_option_in_browser_y, charSequenceArr2);
                charSequenceArr[1] = ". ";
                charSequenceArr[2] = m4451;
                throw new ig2(TextUtils.concat(charSequenceArr));
            }
        } catch (Throwable unused3) {
            final String stringExtra = intent.getStringExtra("browser_fallback_url");
            if (!TextUtils.isEmpty(stringExtra)) {
                String lowerCase = stringExtra.toLowerCase(Locale.ROOT);
                c = 0;
                try {
                    if (lowerCase.startsWith("mailto:")) {
                        MailTo parse2 = MailTo.parse(stringExtra);
                        parseUri = Utils.newEmailIntent(parse2.getTo(), parse2.getSubject(), parse2.getBody(), parse2.getCc());
                    } else {
                        parseUri = lowerCase.startsWith("intent:") ? Intent.parseUri(stringExtra, 1) : (lowerCase.startsWith("http://") || lowerCase.startsWith("cid:") || lowerCase.startsWith("https://") || lowerCase.startsWith("file://") || lowerCase.startsWith("folder://") || lowerCase.startsWith("about:") || d43.m4277(stringExtra) || (parse = Uri.parse(stringExtra)) == null) ? null : new Intent("android.intent.action.VIEW").setDataAndType(parse, null);
                    }
                } catch (Throwable unused4) {
                }
                if (parseUri != null) {
                    parseUri.addFlags(268435456);
                    d43.m4240(activity, parseUri);
                    return null;
                }
                if ((activity instanceof BrowserActivity) && (lowerCase.startsWith("http://") || lowerCase.startsWith("https://"))) {
                    return new m72() { // from class: i.fz0
                        @Override // i.m72
                        public final void run() {
                            ((BrowserActivity) activity).openNewTab(stringExtra);
                        }
                    };
                }
                CharSequence[] charSequenceArr3 = new CharSequence[3];
                charSequenceArr3[c] = activity.getString(R.string.no_app_found_handle_request);
                CharSequence[] charSequenceArr22 = new CharSequence[2];
                charSequenceArr22[c] = activity.getString(R.string.set_website_domain_to_app_mapping);
                charSequenceArr22[1] = activity.getString(R.string.settings_advanced);
                Spanned m44512 = d43.m4451(activity, R.string.use_x_option_in_browser_y, charSequenceArr22);
                charSequenceArr3[1] = ". ";
                charSequenceArr3[2] = m44512;
                throw new ig2(TextUtils.concat(charSequenceArr3));
            }
            c = 0;
            CharSequence[] charSequenceArr32 = new CharSequence[3];
            charSequenceArr32[c] = activity.getString(R.string.no_app_found_handle_request);
            CharSequence[] charSequenceArr222 = new CharSequence[2];
            charSequenceArr222[c] = activity.getString(R.string.set_website_domain_to_app_mapping);
            charSequenceArr222[1] = activity.getString(R.string.settings_advanced);
            Spanned m445122 = d43.m4451(activity, R.string.use_x_option_in_browser_y, charSequenceArr222);
            charSequenceArr32[1] = ". ";
            charSequenceArr32[2] = m445122;
            throw new ig2(TextUtils.concat(charSequenceArr32));
        }
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        int i2 = this.f16040;
        Object obj2 = this.f16039;
        if (i2 != 0) {
            if (i2 == 1) {
                ((e40) obj2).mo1159((List) obj);
                return;
            }
            m72 m72Var = (m72) obj;
            if (m72Var != null) {
                m72Var.run();
            }
            Runnable runnable = (Runnable) obj2;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj2;
        e4 e4Var = adblockWhitelistActivity.f17537;
        Collection collection = (Collection) this.f16043;
        AdblockWhitelistActivity adblockWhitelistActivity2 = (AdblockWhitelistActivity) e4Var.f4830;
        ArrayList arrayList = e4Var.f4832;
        if (collection != null && collection.size() != 0) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                int indexOf = arrayList.indexOf((WebsiteSettingsInfo) it.next());
                if (indexOf != -1) {
                    ((ArrayList) e4Var.f4834).remove((WebsiteSettingsInfo) arrayList.remove(indexOf));
                    e4Var.notifyItemRemoved(indexOf);
                }
            }
            MyAppCompatActivity.setVisibility(adblockWhitelistActivity2.f17539, arrayList.size() == 0 ? 0 : 8);
            if (!e4Var.clearSelection()) {
                AdblockWhitelistActivity.m10462(adblockWhitelistActivity2);
            }
        }
        d43.m4244(adblockWhitelistActivity, adblockWhitelistActivity.getString(R.string.success_action), 1);
        ((mi1) this.f16042).dismiss();
    }
}
