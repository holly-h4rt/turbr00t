package i;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.rengwuxian.materialedittext.ETextView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.IDMSettingsActivity;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class t3 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13780;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13781;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f13782;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13783;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f13784;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3(c01 c01Var, Context context, Object obj, Object obj2, Runnable runnable, int i2) {
        super(c01Var);
        this.f13781 = i2;
        this.f13782 = context;
        this.f13784 = obj;
        this.f13783 = obj2;
        this.f13780 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t3(li1 li1Var, c01 c01Var, Object obj, mi1 mi1Var, Object obj2, int i2) {
        super(c01Var);
        this.f13781 = i2;
        this.f13780 = li1Var;
        this.f13782 = obj;
        this.f13783 = mi1Var;
        this.f13784 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(AdblockWhitelistActivity adblockWhitelistActivity, mi1 mi1Var, HashSet hashSet, mi1 mi1Var2) {
        super(mi1Var);
        this.f13781 = 0;
        this.f13780 = adblockWhitelistActivity;
        this.f13784 = hashSet;
        this.f13783 = mi1Var2;
        this.f13782 = null;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f13781;
        Object obj = this.f13780;
        Object obj2 = this.f13784;
        if (i2 == 0) {
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj;
            HashSet hashSet = (HashSet) obj2;
            try {
                ArrayList arrayList = new ArrayList(hashSet.size());
                HashMap m7395 = t80.m9252().m9257().m7395();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    String m4514 = d43.m4514((String) it.next());
                    if (!TextUtils.isEmpty(m4514)) {
                        WebsiteSettingsInfo websiteSettingsInfo = (WebsiteSettingsInfo) m7395.get(m4514);
                        if (websiteSettingsInfo == null) {
                            websiteSettingsInfo = new WebsiteSettingsInfo();
                            websiteSettingsInfo.setDomain(m4514);
                        }
                        websiteSettingsInfo.setAdblock(0);
                        arrayList.add(websiteSettingsInfo);
                    }
                }
                m7395.clear();
                if (arrayList.size() > 0) {
                    mz.m7342(adblockWhitelistActivity.getApplicationContext()).m7434(arrayList);
                    d43.m4239(true);
                    arrayList.clear();
                } else {
                    this.f13782 = new Exception(adblockWhitelistActivity.getString(R.string.please_enter_valid_x, adblockWhitelistActivity.getString(R.string.website_address)));
                }
            } catch (Throwable th) {
                this.f13782 = th;
            }
        } else if (i2 == 1) {
            HashMap hashMap = (HashMap) obj2;
            Activity activity = (Activity) this.f13782;
            du2 m7842 = d43.m4567(activity).m7842(activity, 3);
            if (m7842 != null) {
                Object obj3 = m7842.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj3)) {
                    hashMap.put((String) obj3, m7842);
                }
            }
            du2 m78422 = d43.m4567(activity).m7842(activity, 4);
            if (m78422 != null) {
                Object obj4 = m78422.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj4)) {
                    hashMap.put((String) obj4, m78422);
                }
            }
            du2 m78423 = d43.m4567(activity).m7842(activity, 5);
            if (m78423 != null) {
                Object obj5 = m78423.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj5)) {
                    hashMap.put((String) obj5, m78423);
                }
            }
            du2 m78424 = d43.m4567(activity).m7842(activity, 96);
            if (m78424 != null) {
                Object obj6 = m78424.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj6)) {
                    hashMap.put((String) obj6, m78424);
                }
            }
            du2 m78425 = d43.m4567(activity).m7842(activity, 97);
            if (m78425 != null) {
                Object obj7 = m78425.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj7)) {
                    hashMap.put((String) obj7, m78425);
                }
            }
            du2 m78426 = d43.m4567(activity).m7842(activity, 98);
            if (m78426 != null) {
                Object obj8 = m78426.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj8)) {
                    hashMap.put((String) obj8, m78426);
                }
            }
            du2 m78427 = d43.m4567(activity).m7842(activity, 99);
            if (m78427 != null) {
                Object obj9 = m78427.f4617;
                if (!TextUtils.isEmpty((CharSequence) obj9)) {
                    hashMap.put((String) obj9, m78427);
                    return null;
                }
            }
        } else {
            if (i2 == 2) {
                String dir = ((DownloadInfo) ((ma) obj).f9496).getDir();
                String str = (String) this.f13782;
                HashMap hashMap2 = d43.O;
                DownloadInfo downloadInfo = new DownloadInfo();
                downloadInfo.setDir(dir);
                downloadInfo.setName(str);
                return Boolean.valueOf(downloadInfo.fileExists(new zi2(), 0L));
            }
            Object obj10 = this.f13782;
            if (i2 != 3) {
                y13 y13Var = (y13) obj2;
                UserScript userScript = (UserScript) this.f13783;
                ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
                k13 m6389 = k13.m6389((Context) obj10);
                UserScript userScript2 = y13Var.f16513;
                return m6389.m6416(userScript.getScriptId(), userScript2.getGrantedPermissions(), userScript2.isAllowDownloadWithoutConfirmation(), userScript2.isShowToastWhenDownloading(), y13Var.f16512, userScript2.getAllowedHosts(), y13Var.f16508, userScript2.getDeniedHosts(), y13Var.f16509, userScript2.getBlockedHosts());
            }
            lx0 lx0Var = (lx0) obj10;
            MainActivity mainActivity = (MainActivity) ((fd1) obj).f5531;
            try {
                HashSet m4549 = d43.m4549(mainActivity.getApplicationContext(), null);
                File file = lx0Var.f9191;
                if ((!m4549.contains(file.getAbsolutePath()) && !lx0Var.m7014()) || d43.m4273(file.getAbsolutePath(), "/", "/storage", "/storage/emulated", "/mnt", "/mnt/shell", "/mnt/shell/emulated")) {
                    return mainActivity.getString(R.string.invalid_path);
                }
                if (d43.m4271(mainActivity.getApplicationContext(), file.getAbsolutePath())) {
                    return mainActivity.getString(R.string.err_phone_storage_instead_of_sd_card);
                }
            } catch (Throwable th2) {
                return d43.m4429(th2.getMessage(), mainActivity.getString(R.string.invalid_path));
            }
        }
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        ei1 dismissListener;
        int i2 = this.f13781;
        Object obj2 = this.f13784;
        Object obj3 = this.f13780;
        Object obj4 = this.f13783;
        if (i2 == 0) {
            mi1 mi1Var = (mi1) obj4;
            AdblockWhitelistActivity adblockWhitelistActivity = (AdblockWhitelistActivity) obj3;
            Throwable th = (Throwable) this.f13782;
            if (th != null) {
                he0.m5796(mi1Var.f9645, th.getMessage(), 5000).show();
                return;
            }
            new a4(adblockWhitelistActivity).execute();
            d43.m4244(adblockWhitelistActivity.getApplicationContext(), adblockWhitelistActivity.getString(R.string.success_action), 1);
            mi1Var.dismiss();
            return;
        }
        if (i2 == 1) {
            Activity activity = (Activity) this.f13782;
            View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_select_default_app_open_file_types, (ViewGroup) null);
            final ImageView imageView = (ImageView) inflate.findViewById(R.id.video_app_icon);
            final ImageView imageView2 = (ImageView) inflate.findViewById(R.id.audio_app_icon);
            final ImageView imageView3 = (ImageView) inflate.findViewById(R.id.image_app_icon);
            final ImageView imageView4 = (ImageView) inflate.findViewById(R.id.apk_app_icon);
            final ImageView imageView5 = (ImageView) inflate.findViewById(R.id.archive_app_icon);
            final ImageView imageView6 = (ImageView) inflate.findViewById(R.id.text_app_icon);
            final ImageView imageView7 = (ImageView) inflate.findViewById(R.id.folder_app_icon);
            final ETextView eTextView = (ETextView) inflate.findViewById(R.id.video_app_name);
            final ETextView eTextView2 = (ETextView) inflate.findViewById(R.id.audio_app_name);
            final ETextView eTextView3 = (ETextView) inflate.findViewById(R.id.image_app_name);
            final ETextView eTextView4 = (ETextView) inflate.findViewById(R.id.archive_app_name);
            final ETextView eTextView5 = (ETextView) inflate.findViewById(R.id.apk_app_name);
            final ETextView eTextView6 = (ETextView) inflate.findViewById(R.id.text_app_name);
            final ETextView eTextView7 = (ETextView) inflate.findViewById(R.id.folder_app_name);
            final ETextView eTextView8 = (ETextView) inflate.findViewById(R.id.video_package_name);
            final ETextView eTextView9 = (ETextView) inflate.findViewById(R.id.audio_package_name);
            final ETextView eTextView10 = (ETextView) inflate.findViewById(R.id.image_package_name);
            final ETextView eTextView11 = (ETextView) inflate.findViewById(R.id.apk_package_name);
            final ETextView eTextView12 = (ETextView) inflate.findViewById(R.id.archive_package_name);
            final ETextView eTextView13 = (ETextView) inflate.findViewById(R.id.text_package_name);
            final ETextView eTextView14 = (ETextView) inflate.findViewById(R.id.folder_package_name);
            final HashMap hashMap = (HashMap) obj2;
            idm.internet.download.manager.a.m10852(hashMap, imageView2, eTextView2, eTextView9, 3);
            idm.internet.download.manager.a.m10852(hashMap, imageView, eTextView, eTextView8, 4);
            idm.internet.download.manager.a.m10852(hashMap, imageView3, eTextView3, eTextView10, 5);
            idm.internet.download.manager.a.m10852(hashMap, imageView4, eTextView5, eTextView11, 96);
            idm.internet.download.manager.a.m10852(hashMap, imageView5, eTextView4, eTextView12, 97);
            idm.internet.download.manager.a.m10852(hashMap, imageView6, eTextView6, eTextView13, 98);
            idm.internet.download.manager.a.m10852(hashMap, imageView7, eTextView7, eTextView14, 99);
            View findViewById = inflate.findViewById(R.id.select_audio_app);
            final Activity activity2 = (Activity) this.f13782;
            final IDMSettingsActivity iDMSettingsActivity = (IDMSettingsActivity) obj4;
            final int i3 = 0;
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i4 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity3 = activity2;
                        intent.setDataAndType(new lx0(d43.m4567(activity3).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity3.getString(R.string.select_default_app_to_open_x_files, activity3.getString(R.string.audio)), d43.m4567(activity3).m7843(3, null), new r50(activity3, hashMap, imageView2, eTextView2, eTextView9, 4), intent);
                        return;
                    }
                    if (i4 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity4 = activity2;
                        intent2.setDataAndType(new lx0(d43.m4567(activity4).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity4.getString(R.string.select_default_app_to_open_x_files, activity4.getString(R.string.video)), d43.m4567(activity4).m7843(4, null), new r50(activity4, hashMap, imageView2, eTextView2, eTextView9, 0), intent2);
                        return;
                    }
                    if (i4 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity5 = activity2;
                        intent3.setDataAndType(new lx0(d43.m4567(activity5).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity5.getString(R.string.select_default_app_to_open_x_files, activity5.getString(R.string.image)), d43.m4567(activity5).m7843(5, null), new r50(activity5, hashMap, imageView2, eTextView2, eTextView9, 6), intent3);
                        return;
                    }
                    if (i4 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity6 = activity2;
                        intent4.setDataAndType(new lx0(d43.m4567(activity6).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity6.getString(R.string.select_default_app_to_open_x_files, activity6.getString(R.string.apk)), d43.m4567(activity6).m7843(96, null), new r50(activity6, hashMap, imageView2, eTextView2, eTextView9, 1), intent4);
                        return;
                    }
                    if (i4 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity7 = activity2;
                        intent5.setDataAndType(new lx0(d43.m4567(activity7).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity7.getString(R.string.select_default_app_to_open_x_files, activity7.getString(R.string.archive)), d43.m4567(activity7).m7843(97, null), new r50(activity7, hashMap, imageView2, eTextView2, eTextView9, 5), intent5);
                        return;
                    }
                    if (i4 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity8 = activity2;
                        intent6.setDataAndType(new lx0(d43.m4567(activity8).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity8.getString(R.string.select_default_app_to_open_x_files, activity8.getString(R.string.text)), d43.m4567(activity8).m7843(98, null), new r50(activity8, hashMap, imageView2, eTextView2, eTextView9, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity2;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView2, eTextView2, eTextView9, 2), intent7, intent8, intent9);
                }
            });
            View findViewById2 = inflate.findViewById(R.id.select_video_app);
            final Activity activity3 = (Activity) this.f13782;
            final int i4 = 1;
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i4;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i42 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity32 = activity3;
                        intent.setDataAndType(new lx0(d43.m4567(activity32).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity32.getString(R.string.select_default_app_to_open_x_files, activity32.getString(R.string.audio)), d43.m4567(activity32).m7843(3, null), new r50(activity32, hashMap, imageView, eTextView, eTextView8, 4), intent);
                        return;
                    }
                    if (i42 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity4 = activity3;
                        intent2.setDataAndType(new lx0(d43.m4567(activity4).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity4.getString(R.string.select_default_app_to_open_x_files, activity4.getString(R.string.video)), d43.m4567(activity4).m7843(4, null), new r50(activity4, hashMap, imageView, eTextView, eTextView8, 0), intent2);
                        return;
                    }
                    if (i42 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity5 = activity3;
                        intent3.setDataAndType(new lx0(d43.m4567(activity5).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity5.getString(R.string.select_default_app_to_open_x_files, activity5.getString(R.string.image)), d43.m4567(activity5).m7843(5, null), new r50(activity5, hashMap, imageView, eTextView, eTextView8, 6), intent3);
                        return;
                    }
                    if (i42 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity6 = activity3;
                        intent4.setDataAndType(new lx0(d43.m4567(activity6).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity6.getString(R.string.select_default_app_to_open_x_files, activity6.getString(R.string.apk)), d43.m4567(activity6).m7843(96, null), new r50(activity6, hashMap, imageView, eTextView, eTextView8, 1), intent4);
                        return;
                    }
                    if (i42 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity7 = activity3;
                        intent5.setDataAndType(new lx0(d43.m4567(activity7).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity7.getString(R.string.select_default_app_to_open_x_files, activity7.getString(R.string.archive)), d43.m4567(activity7).m7843(97, null), new r50(activity7, hashMap, imageView, eTextView, eTextView8, 5), intent5);
                        return;
                    }
                    if (i42 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity8 = activity3;
                        intent6.setDataAndType(new lx0(d43.m4567(activity8).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity8.getString(R.string.select_default_app_to_open_x_files, activity8.getString(R.string.text)), d43.m4567(activity8).m7843(98, null), new r50(activity8, hashMap, imageView, eTextView, eTextView8, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity3;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView, eTextView, eTextView8, 2), intent7, intent8, intent9);
                }
            });
            View findViewById3 = inflate.findViewById(R.id.select_image_app);
            final Activity activity4 = (Activity) this.f13782;
            final int i5 = 2;
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i5;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i42 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity32 = activity4;
                        intent.setDataAndType(new lx0(d43.m4567(activity32).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity32.getString(R.string.select_default_app_to_open_x_files, activity32.getString(R.string.audio)), d43.m4567(activity32).m7843(3, null), new r50(activity32, hashMap, imageView3, eTextView3, eTextView10, 4), intent);
                        return;
                    }
                    if (i42 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity42 = activity4;
                        intent2.setDataAndType(new lx0(d43.m4567(activity42).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity42.getString(R.string.select_default_app_to_open_x_files, activity42.getString(R.string.video)), d43.m4567(activity42).m7843(4, null), new r50(activity42, hashMap, imageView3, eTextView3, eTextView10, 0), intent2);
                        return;
                    }
                    if (i42 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity5 = activity4;
                        intent3.setDataAndType(new lx0(d43.m4567(activity5).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity5.getString(R.string.select_default_app_to_open_x_files, activity5.getString(R.string.image)), d43.m4567(activity5).m7843(5, null), new r50(activity5, hashMap, imageView3, eTextView3, eTextView10, 6), intent3);
                        return;
                    }
                    if (i42 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity6 = activity4;
                        intent4.setDataAndType(new lx0(d43.m4567(activity6).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity6.getString(R.string.select_default_app_to_open_x_files, activity6.getString(R.string.apk)), d43.m4567(activity6).m7843(96, null), new r50(activity6, hashMap, imageView3, eTextView3, eTextView10, 1), intent4);
                        return;
                    }
                    if (i42 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity7 = activity4;
                        intent5.setDataAndType(new lx0(d43.m4567(activity7).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity7.getString(R.string.select_default_app_to_open_x_files, activity7.getString(R.string.archive)), d43.m4567(activity7).m7843(97, null), new r50(activity7, hashMap, imageView3, eTextView3, eTextView10, 5), intent5);
                        return;
                    }
                    if (i42 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity8 = activity4;
                        intent6.setDataAndType(new lx0(d43.m4567(activity8).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity8.getString(R.string.select_default_app_to_open_x_files, activity8.getString(R.string.text)), d43.m4567(activity8).m7843(98, null), new r50(activity8, hashMap, imageView3, eTextView3, eTextView10, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity4;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView3, eTextView3, eTextView10, 2), intent7, intent8, intent9);
                }
            });
            View findViewById4 = inflate.findViewById(R.id.select_apk_app);
            final Activity activity5 = (Activity) this.f13782;
            final int i6 = 3;
            findViewById4.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i6;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i42 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity32 = activity5;
                        intent.setDataAndType(new lx0(d43.m4567(activity32).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity32.getString(R.string.select_default_app_to_open_x_files, activity32.getString(R.string.audio)), d43.m4567(activity32).m7843(3, null), new r50(activity32, hashMap, imageView4, eTextView5, eTextView11, 4), intent);
                        return;
                    }
                    if (i42 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity42 = activity5;
                        intent2.setDataAndType(new lx0(d43.m4567(activity42).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity42.getString(R.string.select_default_app_to_open_x_files, activity42.getString(R.string.video)), d43.m4567(activity42).m7843(4, null), new r50(activity42, hashMap, imageView4, eTextView5, eTextView11, 0), intent2);
                        return;
                    }
                    if (i42 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity52 = activity5;
                        intent3.setDataAndType(new lx0(d43.m4567(activity52).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity52.getString(R.string.select_default_app_to_open_x_files, activity52.getString(R.string.image)), d43.m4567(activity52).m7843(5, null), new r50(activity52, hashMap, imageView4, eTextView5, eTextView11, 6), intent3);
                        return;
                    }
                    if (i42 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity6 = activity5;
                        intent4.setDataAndType(new lx0(d43.m4567(activity6).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity6.getString(R.string.select_default_app_to_open_x_files, activity6.getString(R.string.apk)), d43.m4567(activity6).m7843(96, null), new r50(activity6, hashMap, imageView4, eTextView5, eTextView11, 1), intent4);
                        return;
                    }
                    if (i42 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity7 = activity5;
                        intent5.setDataAndType(new lx0(d43.m4567(activity7).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity7.getString(R.string.select_default_app_to_open_x_files, activity7.getString(R.string.archive)), d43.m4567(activity7).m7843(97, null), new r50(activity7, hashMap, imageView4, eTextView5, eTextView11, 5), intent5);
                        return;
                    }
                    if (i42 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity8 = activity5;
                        intent6.setDataAndType(new lx0(d43.m4567(activity8).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity8.getString(R.string.select_default_app_to_open_x_files, activity8.getString(R.string.text)), d43.m4567(activity8).m7843(98, null), new r50(activity8, hashMap, imageView4, eTextView5, eTextView11, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity5;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView4, eTextView5, eTextView11, 2), intent7, intent8, intent9);
                }
            });
            View findViewById5 = inflate.findViewById(R.id.select_archive_app);
            final Activity activity6 = (Activity) this.f13782;
            final int i7 = 4;
            findViewById5.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i7;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i42 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity32 = activity6;
                        intent.setDataAndType(new lx0(d43.m4567(activity32).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity32.getString(R.string.select_default_app_to_open_x_files, activity32.getString(R.string.audio)), d43.m4567(activity32).m7843(3, null), new r50(activity32, hashMap, imageView5, eTextView4, eTextView12, 4), intent);
                        return;
                    }
                    if (i42 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity42 = activity6;
                        intent2.setDataAndType(new lx0(d43.m4567(activity42).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity42.getString(R.string.select_default_app_to_open_x_files, activity42.getString(R.string.video)), d43.m4567(activity42).m7843(4, null), new r50(activity42, hashMap, imageView5, eTextView4, eTextView12, 0), intent2);
                        return;
                    }
                    if (i42 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity52 = activity6;
                        intent3.setDataAndType(new lx0(d43.m4567(activity52).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity52.getString(R.string.select_default_app_to_open_x_files, activity52.getString(R.string.image)), d43.m4567(activity52).m7843(5, null), new r50(activity52, hashMap, imageView5, eTextView4, eTextView12, 6), intent3);
                        return;
                    }
                    if (i42 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity62 = activity6;
                        intent4.setDataAndType(new lx0(d43.m4567(activity62).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity62.getString(R.string.select_default_app_to_open_x_files, activity62.getString(R.string.apk)), d43.m4567(activity62).m7843(96, null), new r50(activity62, hashMap, imageView5, eTextView4, eTextView12, 1), intent4);
                        return;
                    }
                    if (i42 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity7 = activity6;
                        intent5.setDataAndType(new lx0(d43.m4567(activity7).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity7.getString(R.string.select_default_app_to_open_x_files, activity7.getString(R.string.archive)), d43.m4567(activity7).m7843(97, null), new r50(activity7, hashMap, imageView5, eTextView4, eTextView12, 5), intent5);
                        return;
                    }
                    if (i42 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity8 = activity6;
                        intent6.setDataAndType(new lx0(d43.m4567(activity8).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity8.getString(R.string.select_default_app_to_open_x_files, activity8.getString(R.string.text)), d43.m4567(activity8).m7843(98, null), new r50(activity8, hashMap, imageView5, eTextView4, eTextView12, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity6;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView5, eTextView4, eTextView12, 2), intent7, intent8, intent9);
                }
            });
            View findViewById6 = inflate.findViewById(R.id.select_text_app);
            final Activity activity7 = (Activity) this.f13782;
            final int i8 = 5;
            findViewById6.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i8;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i42 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity32 = activity7;
                        intent.setDataAndType(new lx0(d43.m4567(activity32).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity32.getString(R.string.select_default_app_to_open_x_files, activity32.getString(R.string.audio)), d43.m4567(activity32).m7843(3, null), new r50(activity32, hashMap, imageView6, eTextView6, eTextView13, 4), intent);
                        return;
                    }
                    if (i42 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity42 = activity7;
                        intent2.setDataAndType(new lx0(d43.m4567(activity42).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity42.getString(R.string.select_default_app_to_open_x_files, activity42.getString(R.string.video)), d43.m4567(activity42).m7843(4, null), new r50(activity42, hashMap, imageView6, eTextView6, eTextView13, 0), intent2);
                        return;
                    }
                    if (i42 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity52 = activity7;
                        intent3.setDataAndType(new lx0(d43.m4567(activity52).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity52.getString(R.string.select_default_app_to_open_x_files, activity52.getString(R.string.image)), d43.m4567(activity52).m7843(5, null), new r50(activity52, hashMap, imageView6, eTextView6, eTextView13, 6), intent3);
                        return;
                    }
                    if (i42 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity62 = activity7;
                        intent4.setDataAndType(new lx0(d43.m4567(activity62).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity62.getString(R.string.select_default_app_to_open_x_files, activity62.getString(R.string.apk)), d43.m4567(activity62).m7843(96, null), new r50(activity62, hashMap, imageView6, eTextView6, eTextView13, 1), intent4);
                        return;
                    }
                    if (i42 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity72 = activity7;
                        intent5.setDataAndType(new lx0(d43.m4567(activity72).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity72.getString(R.string.select_default_app_to_open_x_files, activity72.getString(R.string.archive)), d43.m4567(activity72).m7843(97, null), new r50(activity72, hashMap, imageView6, eTextView6, eTextView13, 5), intent5);
                        return;
                    }
                    if (i42 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity8 = activity7;
                        intent6.setDataAndType(new lx0(d43.m4567(activity8).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity8.getString(R.string.select_default_app_to_open_x_files, activity8.getString(R.string.text)), d43.m4567(activity8).m7843(98, null), new r50(activity8, hashMap, imageView6, eTextView6, eTextView13, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity7;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView6, eTextView6, eTextView13, 2), intent7, intent8, intent9);
                }
            });
            View findViewById7 = inflate.findViewById(R.id.select_folder_app);
            final Activity activity8 = (Activity) this.f13782;
            final int i9 = 6;
            findViewById7.setOnClickListener(new View.OnClickListener() { // from class: i.q50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i42 = i9;
                    IDMSettingsActivity iDMSettingsActivity2 = iDMSettingsActivity;
                    if (i42 == 0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        Activity activity32 = activity8;
                        intent.setDataAndType(new lx0(d43.m4567(activity32).m7897(), "audio.mp3").m7017(), "audio/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity32.getString(R.string.select_default_app_to_open_x_files, activity32.getString(R.string.audio)), d43.m4567(activity32).m7843(3, null), new r50(activity32, hashMap, imageView7, eTextView7, eTextView14, 4), intent);
                        return;
                    }
                    if (i42 == 1) {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        Activity activity42 = activity8;
                        intent2.setDataAndType(new lx0(d43.m4567(activity42).m7897(), "video.mp4").m7017(), "video/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity42.getString(R.string.select_default_app_to_open_x_files, activity42.getString(R.string.video)), d43.m4567(activity42).m7843(4, null), new r50(activity42, hashMap, imageView7, eTextView7, eTextView14, 0), intent2);
                        return;
                    }
                    if (i42 == 2) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        Activity activity52 = activity8;
                        intent3.setDataAndType(new lx0(d43.m4567(activity52).m7897(), "image.jpg").m7017(), "image/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity52.getString(R.string.select_default_app_to_open_x_files, activity52.getString(R.string.image)), d43.m4567(activity52).m7843(5, null), new r50(activity52, hashMap, imageView7, eTextView7, eTextView14, 6), intent3);
                        return;
                    }
                    if (i42 == 3) {
                        Intent intent4 = new Intent("android.intent.action.VIEW");
                        Activity activity62 = activity8;
                        intent4.setDataAndType(new lx0(d43.m4567(activity62).m7897(), "apk.apk").m7017(), "application/vnd.android.package-archive");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity62.getString(R.string.select_default_app_to_open_x_files, activity62.getString(R.string.apk)), d43.m4567(activity62).m7843(96, null), new r50(activity62, hashMap, imageView7, eTextView7, eTextView14, 1), intent4);
                        return;
                    }
                    if (i42 == 4) {
                        Intent intent5 = new Intent("android.intent.action.VIEW");
                        Activity activity72 = activity8;
                        intent5.setDataAndType(new lx0(d43.m4567(activity72).m7897(), "archive.zip").m7017(), "application/zip");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity72.getString(R.string.select_default_app_to_open_x_files, activity72.getString(R.string.archive)), d43.m4567(activity72).m7843(97, null), new r50(activity72, hashMap, imageView7, eTextView7, eTextView14, 5), intent5);
                        return;
                    }
                    if (i42 == 5) {
                        Intent intent6 = new Intent("android.intent.action.VIEW");
                        Activity activity82 = activity8;
                        intent6.setDataAndType(new lx0(d43.m4567(activity82).m7897(), "text.txt").m7017(), "text/*");
                        idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity82.getString(R.string.select_default_app_to_open_x_files, activity82.getString(R.string.text)), d43.m4567(activity82).m7843(98, null), new r50(activity82, hashMap, imageView7, eTextView7, eTextView14, 3), intent6);
                        return;
                    }
                    Activity activity9 = activity8;
                    Uri m7017 = new lx0(d43.m4567(activity9).m7897()).m7017();
                    Intent intent7 = new Intent("android.intent.action.VIEW");
                    intent7.setDataAndType(m7017, "resource/folder");
                    Intent intent8 = new Intent("android.intent.action.VIEW");
                    intent8.setDataAndType(m7017, "vnd.android.document/directory");
                    Intent intent9 = new Intent("android.intent.action.VIEW");
                    intent9.setDataAndType(m7017, "org.openintents.action.VIEW_DIRECTORY");
                    idm.internet.download.manager.a.m10867(iDMSettingsActivity2, activity9.getString(R.string.select_file_explorer_app_to_open_folders), d43.m4567(activity9).m7843(99, null), new r50(activity9, hashMap, imageView7, eTextView7, eTextView14, 2), intent7, intent8, intent9);
                }
            });
            e5 e5Var = (e5) obj3;
            dismissListener = new ei1(activity).autoDismiss(false).canceledOnTouchOutside(false).title(activity.getString(R.string.select_default_app_to_open_x_files, "").replaceAll("\\s+", " ")).customView(inflate, true).positiveText(R.string.close).neutralText(R.string.reset).onNeutral(new b40(activity, e5Var)).onPositive(new l50(e5Var)).dismissListener(new i(hashMap, 5));
        } else if (i2 == 2) {
            xd xdVar = (xd) obj2;
            mi1 mi1Var2 = (mi1) obj4;
            if (!d43.m4706((Boolean) obj)) {
                mi1Var2.dismiss();
                xdVar.run();
                return;
            }
            dismissListener = new ei1((Activity) ((ma) obj3).f9497).canceledOnTouchOutside(false).title(R.string.title_warning).content(R.string.file_exists).positiveText(R.string.overwrite_file).negativeText(R.string.action_cancel).onPositive(new s4(22, mi1Var2, xdVar));
        } else {
            if (i2 != 3) {
                UserScript userScript = (UserScript) obj;
                if (userScript != null) {
                    UserScript userScript2 = (UserScript) obj4;
                    if (userScript != userScript2) {
                        UserScriptPermissionActivity.m10992(userScript, userScript2);
                    }
                    ((n1) obj3).run();
                    return;
                }
                return;
            }
            CharSequence charSequence = (CharSequence) obj;
            File file = ((lx0) this.f13782).f9191;
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            MainActivity mainActivity = (MainActivity) ((fd1) obj3).f5531;
            if (isEmpty) {
                d43.m4567(mainActivity.getApplicationContext()).f11085 = file.getAbsolutePath();
                d43.m4566(mainActivity.getApplicationContext()).m7590("external_card_path", file.getAbsolutePath());
                ((mi1) obj4).dismiss();
                ((RadioButton) obj2).setVisibility(0);
                return;
            }
            dismissListener = new ei1(mainActivity).title(mainActivity.getString(R.string.title_error) + "!").content(charSequence).positiveText(mainActivity.getString(R.string.action_ok));
        }
        dismissListener.show();
    }
}
