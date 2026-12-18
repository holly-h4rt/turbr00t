package acr.browser.lightning.dialog;

import acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog;
import acr.browser.lightning.view.DismissListener;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ae0;
import i.ce0;
import i.d43;
import i.ei1;
import i.gk0;
import i.k4;
import i.kr0;
import i.le1;
import i.li1;
import i.ln1;
import i.lx0;
import i.m30;
import i.mi1;
import i.mn1;
import i.oi;
import i.p7;
import i.p80;
import i.r60;
import i.t80;
import i.u30;
import i.va3;
import i.vs1;
import i.vw0;
import i.w81;
import i.xh1;
import i.xm;
import idm.internet.download.manager.DownloadService;
import idm.internet.download.manager.FolderPicker;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MultiPostSocialMediaDownloadDialog {
    private final p80 callback;
    private final String postUrl;
    private final va3 type;
    private final boolean useProxy;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$1 */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends kr0 {
        private final AtomicReference<xm> callAtomicReference = new AtomicReference<>();
        private Throwable error;
        private String pageTitle;
        private int titleId;
        private Map<String, Integer> urlMap;
        final /* synthetic */ Activity val$activity;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$1$1 */
        /* loaded from: classes3.dex */
        public class C00111 extends DismissListener {
            public C00111() {
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
            }
        }

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$1$2 */
        /* loaded from: classes3.dex */
        public class AnonymousClass2 extends DismissListener {
            public AnonymousClass2() {
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, boolean z, int i2, Activity activity2) {
            super(activity, z, i2);
            r5 = activity2;
            this.callAtomicReference = new AtomicReference<>();
        }

        @Override // i.xg0
        public Void doInBackground() {
            StringBuilder sb;
            AtomicInteger atomicInteger;
            va3 va3Var;
            String m4666;
            LinkedHashMap m4648;
            Map<String, Integer> map;
            try {
                sb = new StringBuilder();
                atomicInteger = new AtomicInteger(0);
                va3 va3Var2 = MultiPostSocialMediaDownloadDialog.this.type;
                va3Var = va3.TWITTER;
                m4666 = va3Var2 == va3Var ? "" : d43.m4666(MultiPostSocialMediaDownloadDialog.this.postUrl, null, null, MultiPostSocialMediaDownloadDialog.this.useProxy, 30000, d43.m4525(r5), null, atomicInteger, sb, this.callAtomicReference, false, null);
            } catch (Throwable th) {
                this.error = th;
            }
            if (atomicInteger.get() > 0 && atomicInteger.get() != 404) {
                this.error = new Exception(sb.toString());
                return null;
            }
            if (!TextUtils.isEmpty(m4666) || MultiPostSocialMediaDownloadDialog.this.type == va3Var) {
                String replace = m4666.replace("&quot;", "\"");
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = new StringBuilder();
                va3 va3Var3 = MultiPostSocialMediaDownloadDialog.this.type;
                va3 va3Var4 = va3.TUMBLR;
                MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog = MultiPostSocialMediaDownloadDialog.this;
                if (va3Var3 == va3Var4) {
                    this.urlMap = d43.m4650(replace, multiPostSocialMediaDownloadDialog.postUrl);
                } else {
                    va3 va3Var5 = multiPostSocialMediaDownloadDialog.type;
                    va3 va3Var6 = va3.REDDIT;
                    MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog2 = MultiPostSocialMediaDownloadDialog.this;
                    if (va3Var5 == va3Var6) {
                        m4648 = d43.m4639(sb3, replace, multiPostSocialMediaDownloadDialog2.postUrl);
                    } else if (multiPostSocialMediaDownloadDialog2.type == va3Var) {
                        m4648 = d43.m4648(this.callAtomicReference, MultiPostSocialMediaDownloadDialog.this.postUrl);
                    } else {
                        this.urlMap = null;
                        this.titleId = 0;
                        map = this.urlMap;
                        if ((map != null || map.size() <= 0) && sb2.length() > 0) {
                            throw new Exception(sb2.toString());
                        }
                    }
                    this.urlMap = m4648;
                    this.pageTitle = sb3.toString();
                }
                this.titleId = R.string.slide_number_x;
                map = this.urlMap;
                if (map != null) {
                }
                throw new Exception(sb2.toString());
            }
            return null;
        }

        @Override // i.kr0
        public void onCancelled2() {
            d43.m4364(this.callAtomicReference);
            super.onCancelled2();
            MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r13) {
            CharSequence charSequence;
            ei1 positiveText;
            DialogInterface.OnDismissListener anonymousClass2;
            super.onPostExecute(r13);
            if (this.error != null) {
                positiveText = new ei1(r5).title(r5.getString(R.string.title_error) + "!").canceledOnTouchOutside(false).content(TextUtils.isEmpty(this.error.getMessage()) ? r5.getString(R.string.no_download_links) : this.error.getMessage()).positiveText(r5.getString(R.string.action_ok));
                anonymousClass2 = new DismissListener() { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.1.1
                    public C00111() {
                    }

                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
                    }
                };
            } else {
                Map<String, Integer> map = this.urlMap;
                if (map != null && map.size() != 0) {
                    MultiPostSocialMediaDownloadDialog.this.showDialog(r5, this.urlMap, this.titleId, this.pageTitle);
                    return;
                }
                if (MultiPostSocialMediaDownloadDialog.this.type == va3.TUMBLR) {
                    Activity activity = r5;
                    charSequence = TextUtils.concat(r5.getString(R.string.no_download_links), ". ", d43.m4451(activity, R.string.login_website_x, activity.getString(R.string.tumblr), r5.getString(R.string.app_name_browser)));
                } else if (MultiPostSocialMediaDownloadDialog.this.type == va3.REDDIT) {
                    Activity activity2 = r5;
                    charSequence = TextUtils.concat(r5.getString(R.string.no_download_links), ". ", d43.m4451(activity2, R.string.login_website_x, activity2.getString(R.string.reddit), r5.getString(R.string.app_name_browser)));
                } else if (MultiPostSocialMediaDownloadDialog.this.type == va3.TWITTER) {
                    Activity activity3 = r5;
                    charSequence = TextUtils.concat(r5.getString(R.string.no_download_links), ". ", d43.m4451(activity3, R.string.login_website_x, activity3.getString(R.string.twitter), r5.getString(R.string.app_name_browser)));
                } else {
                    charSequence = "";
                }
                positiveText = new ei1(r5).title(r5.getString(R.string.title_error) + "!").content(charSequence).positiveText(r5.getString(R.string.action_ok));
                anonymousClass2 = new DismissListener() { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.1.2
                    public AnonymousClass2() {
                    }

                    @Override // acr.browser.lightning.view.DismissListener
                    public void onDialogDismiss(DialogInterface dialogInterface) {
                        MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
                    }
                };
            }
            positiveText.dismissListener(anonymousClass2).show();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements ae0 {
        final /* synthetic */ MaterialEditText val$location;

        public AnonymousClass2(MaterialEditText materialEditText) {
            this.val$location = materialEditText;
        }

        public static /* synthetic */ void lambda$onIconClick$0(CharSequence charSequence) {
            t80.m9252().m9257().m7411(charSequence.toString());
        }

        @Override // i.ae0
        public void onDismiss(ce0 ce0Var) {
        }

        @Override // i.ae0
        public void onIconClick(ce0 ce0Var, int i2, CharSequence charSequence) {
            p7.m8078().m8122(new b(1, charSequence));
            ce0Var.m3954(i2);
        }

        @Override // i.ae0
        public void onItemClick(ce0 ce0Var, int i2, CharSequence charSequence) {
            this.val$location.setEnabled(true);
            this.val$location.setText(charSequence);
            try {
                ce0Var.dismiss();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$3 */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 extends DismissListener {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass3(Activity activity) {
            r2 = activity;
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            ComponentCallbacks2 componentCallbacks2 = r2;
            if (componentCallbacks2 instanceof vw0) {
                ((vw0) componentCallbacks2).setActivityResultListener(null);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$4 */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 extends kr0 {
        private int count = 0;
        private Throwable error;
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean val$download;
        final /* synthetic */ String val$downloadLocation;
        final /* synthetic */ boolean val$skipExisting;
        final /* synthetic */ String val$title;
        final /* synthetic */ List val$urls;
        final /* synthetic */ boolean val$wifi;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Activity activity, boolean z, List list, String str, boolean z2, Activity activity2, String str2, boolean z3) {
            super(activity);
            r3 = z;
            r4 = list;
            r5 = str;
            r6 = z2;
            r7 = activity2;
            r8 = str2;
            r9 = z3;
            this.count = 0;
        }

        @Override // i.xg0
        public Void doInBackground() {
            try {
                ArrayList arrayList = new ArrayList();
                HashSet m7379 = r3 ? t80.m9252().m9257().m7379() : null;
                long currentTimeMillis = System.currentTimeMillis();
                int i2 = 0;
                for (String str : r4) {
                    i2++;
                    if (m7379 == null || !m7379.contains(str)) {
                        DownloadInfo dir = new DownloadInfo(true).setDir(r5);
                        dir.setWifiOnly(r6).setUri(str).setRetry(d43.m4561(r7.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(r7.getApplicationContext(), false).f11026).setProxy(MultiPostSocialMediaDownloadDialog.this.useProxy).setAddedOn(currentTimeMillis).setThreadnum(d43.m4561(r7.getApplicationContext(), false).f11066, true).setDefaultLimits(r7.getApplicationContext()).setReferer(MultiPostSocialMediaDownloadDialog.this.postUrl);
                        currentTimeMillis++;
                        if (!TextUtils.isEmpty(r8)) {
                            dir.setNameOrig((i2 <= 0 || r4.size() <= 0) ? r8 : TextUtils.concat(r8, " - ", String.valueOf(i2)).toString());
                        }
                        if (t80.m9252().m9257().m7415(dir, null, false)) {
                            arrayList.add(dir);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    if (r9) {
                        DownloadService.m10554(r7.getApplicationContext(), arrayList, false, R.id.date_asc);
                    }
                    this.count = arrayList.size();
                }
            } catch (Throwable th) {
                this.error = th;
            }
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r6) {
            Activity activity;
            String string;
            super.onPostExecute(r6);
            int i2 = this.count;
            int i3 = R.string.n_links_added;
            if (i2 > 0) {
                Activity activity2 = r7;
                if (r9) {
                    i3 = R.string.n_links_downloaded;
                }
                d43.m4244(activity2, activity2.getString(i3, Integer.valueOf(i2)), 1);
                MultiPostSocialMediaDownloadDialog.this.callback.onFinish(true);
                return;
            }
            Throwable th = this.error;
            if (th == null || TextUtils.isEmpty(th.getMessage())) {
                activity = r7;
                if (r9) {
                    i3 = R.string.n_links_downloaded;
                }
                string = activity.getString(i3, 0);
            } else {
                activity = r7;
                string = this.error.getMessage();
            }
            d43.m4315(activity, string, 1);
            MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
        }
    }

    public MultiPostSocialMediaDownloadDialog(String str, va3 va3Var, boolean z, p80 p80Var) {
        StringBuilder sb;
        String group;
        String m4687 = d43.m4687(str, false, false);
        if (va3Var == va3.TUMBLR) {
            Pair m4509 = d43.m4509(m4687);
            String m4512 = d43.m4512((Uri) m4509.getValue());
            String path = ((Uri) m4509.getValue()).getPath();
            if (path != null) {
                if ("tumblr".equals(m4512)) {
                    Matcher matcher = Pattern.compile("^/(?:blog/(?:view/)?|video/)?([A-Za-z0-9_-]+)/([0-9]+)(?:/|$)").matcher(path);
                    if (matcher.find()) {
                        sb = new StringBuilder("https://www.tumblr.com/");
                        sb.append(matcher.group(1));
                        sb.append("/");
                        group = matcher.group(2);
                        sb.append(group);
                        m4687 = sb.toString();
                    }
                } else if (m4512.endsWith(".tumblr") && !m4512.equals("media.tumblr") && !m4512.endsWith(".media.tumblr")) {
                    Matcher matcher2 = Pattern.compile("^/(?:post|image|video)/([0-9]+)(?:/|$)").matcher(path);
                    if (matcher2.find()) {
                        sb = new StringBuilder("https://www.tumblr.com/");
                        sb.append(m4512.substring(0, m4512.length() - 7));
                        sb.append("/");
                        group = matcher2.group(1);
                        sb.append(group);
                        m4687 = sb.toString();
                    }
                }
            }
        }
        this.postUrl = m4687;
        this.type = va3Var;
        this.useProxy = z;
        this.callback = p80Var;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [i.mn1, java.lang.Object] */
    private List<mn1> convert(Activity activity, int i2, Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList(map.size());
        int i3 = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            int i4 = entry.getValue().intValue() == 3 ? isDarkTheme(activity) ? R.drawable.ic_action_video_dark : R.drawable.ic_action_video_light : entry.getValue().intValue() == 2 ? isDarkTheme(activity) ? R.drawable.ic_action_music_dark : R.drawable.ic_action_music_light : entry.getValue().intValue() == 1 ? isDarkTheme(activity) ? R.drawable.ic_action_photo_dark : R.drawable.ic_action_photo_light : isDarkTheme(activity) ? R.drawable.ic_action_other_dark : R.drawable.ic_action_other_light;
            String key = entry.getKey();
            i3++;
            String string = activity.getString(i2, Integer.valueOf(i3));
            int intValue = entry.getValue().intValue();
            ?? obj = new Object();
            obj.f9717 = i4;
            obj.f9718 = key;
            obj.f9716 = string;
            obj.f9714 = intValue;
            obj.f9715 = true;
            arrayList.add(obj);
        }
        return arrayList;
    }

    private void handleUrlDownload(Activity activity, List<String> list, boolean z, boolean z2, boolean z3, String str, String str2) {
        new kr0(activity) { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.4
            private int count = 0;
            private Throwable error;
            final /* synthetic */ Activity val$activity;
            final /* synthetic */ boolean val$download;
            final /* synthetic */ String val$downloadLocation;
            final /* synthetic */ boolean val$skipExisting;
            final /* synthetic */ String val$title;
            final /* synthetic */ List val$urls;
            final /* synthetic */ boolean val$wifi;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(Activity activity2, boolean z32, List list2, String str22, boolean z22, Activity activity22, String str3, boolean z4) {
                super(activity22);
                r3 = z32;
                r4 = list2;
                r5 = str22;
                r6 = z22;
                r7 = activity22;
                r8 = str3;
                r9 = z4;
                this.count = 0;
            }

            @Override // i.xg0
            public Void doInBackground() {
                try {
                    ArrayList arrayList = new ArrayList();
                    HashSet m7379 = r3 ? t80.m9252().m9257().m7379() : null;
                    long currentTimeMillis = System.currentTimeMillis();
                    int i2 = 0;
                    for (String str3 : r4) {
                        i2++;
                        if (m7379 == null || !m7379.contains(str3)) {
                            DownloadInfo dir = new DownloadInfo(true).setDir(r5);
                            dir.setWifiOnly(r6).setUri(str3).setRetry(d43.m4561(r7.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(r7.getApplicationContext(), false).f11026).setProxy(MultiPostSocialMediaDownloadDialog.this.useProxy).setAddedOn(currentTimeMillis).setThreadnum(d43.m4561(r7.getApplicationContext(), false).f11066, true).setDefaultLimits(r7.getApplicationContext()).setReferer(MultiPostSocialMediaDownloadDialog.this.postUrl);
                            currentTimeMillis++;
                            if (!TextUtils.isEmpty(r8)) {
                                dir.setNameOrig((i2 <= 0 || r4.size() <= 0) ? r8 : TextUtils.concat(r8, " - ", String.valueOf(i2)).toString());
                            }
                            if (t80.m9252().m9257().m7415(dir, null, false)) {
                                arrayList.add(dir);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        if (r9) {
                            DownloadService.m10554(r7.getApplicationContext(), arrayList, false, R.id.date_asc);
                        }
                        this.count = arrayList.size();
                    }
                } catch (Throwable th) {
                    this.error = th;
                }
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r6) {
                Activity activity2;
                String string;
                super.onPostExecute(r6);
                int i2 = this.count;
                int i3 = R.string.n_links_added;
                if (i2 > 0) {
                    Activity activity22 = r7;
                    if (r9) {
                        i3 = R.string.n_links_downloaded;
                    }
                    d43.m4244(activity22, activity22.getString(i3, Integer.valueOf(i2)), 1);
                    MultiPostSocialMediaDownloadDialog.this.callback.onFinish(true);
                    return;
                }
                Throwable th = this.error;
                if (th == null || TextUtils.isEmpty(th.getMessage())) {
                    activity2 = r7;
                    if (r9) {
                        i3 = R.string.n_links_downloaded;
                    }
                    string = activity2.getString(i3, 0);
                } else {
                    activity2 = r7;
                    string = this.error.getMessage();
                }
                d43.m4315(activity2, string, 1);
                MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
            }
        }.execute();
    }

    private boolean isDarkTheme(Activity activity) {
        return d43.m4716(activity);
    }

    public static void lambda$showDialog$0(ln1 ln1Var, CompoundButton compoundButton, boolean z) {
        Iterator it = ln1Var.f9059.iterator();
        while (it.hasNext()) {
            ((mn1) it.next()).f9715 = z;
        }
        ln1Var.notifyDataSetChanged();
    }

    public static /* synthetic */ void lambda$showDialog$1(Activity activity, View view) {
        new ei1(activity).title(R.string.information).content(R.string.click_on_icon_to_preview).positiveText(R.string.action_ok).show();
    }

    public /* synthetic */ void lambda$showDialog$2(Activity activity, MaterialEditText materialEditText, View view) {
        try {
            ArrayList m7400 = t80.m9252().m9257().m7400();
            if (m7400.size() > 0) {
                new ce0(activity, view, m7400, ContextCompat.getDrawable(activity, isDarkTheme(activity) ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light), new AnonymousClass2(materialEditText)).m3956();
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void lambda$showDialog$3(MaterialEditText materialEditText, Activity activity, View view) {
        activity.startActivityForResult((TextUtils.isEmpty(materialEditText.getText()) || !new lx0(materialEditText.getText().toString()).m7005()) ? new Intent(activity, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", d43.m4567(activity).m7897()) : new Intent(activity, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", 140).putExtra("path", materialEditText.getText().toString()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
    }

    public /* synthetic */ void lambda$showDialog$4(mi1 mi1Var, m30 m30Var) {
        mi1Var.dismiss();
        this.callback.onFinish(false);
    }

    public /* synthetic */ void lambda$showDialog$5(ln1 ln1Var, Activity activity, CheckBox checkBox, CheckBox checkBox2, MaterialEditText materialEditText, MaterialEditText materialEditText2, mi1 mi1Var, m30 m30Var) {
        ArrayList m6776 = ln1Var.m6776();
        if (m6776.size() != 0) {
            handleUrlDownload(activity, m6776, false, checkBox.isChecked(), checkBox2.isChecked(), d43.m4347(materialEditText.getText()), vs1.m9734(materialEditText2));
            mi1Var.dismiss();
            return;
        }
        new ei1(activity).title(activity.getString(R.string.title_error) + "!").content(activity.getString(R.string.select_files)).positiveText(activity.getString(R.string.action_ok)).show();
    }

    public /* synthetic */ void lambda$showDialog$6(ln1 ln1Var, Activity activity, CheckBox checkBox, CheckBox checkBox2, MaterialEditText materialEditText, MaterialEditText materialEditText2, mi1 mi1Var, m30 m30Var) {
        ArrayList m6776 = ln1Var.m6776();
        if (m6776.size() != 0) {
            handleUrlDownload(activity, m6776, true, checkBox.isChecked(), checkBox2.isChecked(), d43.m4347(materialEditText.getText()), vs1.m9734(materialEditText2));
            mi1Var.dismiss();
            return;
        }
        new ei1(activity).title(activity.getString(R.string.title_error) + "!").content(activity.getString(R.string.select_files_to_download)).positiveText(activity.getString(R.string.action_ok)).show();
    }

    public static /* synthetic */ boolean lambda$showDialog$7(MaterialEditText materialEditText, int i2, int i3, Intent intent) {
        if (i2 != 123) {
            return false;
        }
        if (i3 != -1) {
            return true;
        }
        String stringExtra = intent.getStringExtra("result");
        if (TextUtils.isEmpty(stringExtra)) {
            return true;
        }
        materialEditText.setEnabled(true);
        materialEditText.setText(stringExtra);
        materialEditText.setSelection(materialEditText.length());
        t80.m9252().m9257().m7348(stringExtra);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$showDialog$8(Activity activity, MaterialEditText materialEditText, DialogInterface dialogInterface) {
        if (activity instanceof vw0) {
            ((vw0) activity).setActivityResultListener(new oi(materialEditText, 5));
        }
    }

    public /* synthetic */ void lambda$showDialog$9(DialogInterface dialogInterface) {
        this.callback.onFinish(false);
    }

    public void load(Activity activity) {
        new kr0(activity, true, -1) { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.1
            private final AtomicReference<xm> callAtomicReference = new AtomicReference<>();
            private Throwable error;
            private String pageTitle;
            private int titleId;
            private Map<String, Integer> urlMap;
            final /* synthetic */ Activity val$activity;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$1$1 */
            /* loaded from: classes3.dex */
            public class C00111 extends DismissListener {
                public C00111() {
                }

                @Override // acr.browser.lightning.view.DismissListener
                public void onDialogDismiss(DialogInterface dialogInterface) {
                    MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
                }
            }

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog$1$2 */
            /* loaded from: classes3.dex */
            public class AnonymousClass2 extends DismissListener {
                public AnonymousClass2() {
                }

                @Override // acr.browser.lightning.view.DismissListener
                public void onDialogDismiss(DialogInterface dialogInterface) {
                    MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Activity activity2, boolean z, int i2, Activity activity22) {
                super(activity22, z, i2);
                r5 = activity22;
                this.callAtomicReference = new AtomicReference<>();
            }

            @Override // i.xg0
            public Void doInBackground() {
                StringBuilder sb;
                AtomicInteger atomicInteger;
                va3 va3Var;
                String m4666;
                LinkedHashMap m4648;
                Map<String, Integer> map;
                try {
                    sb = new StringBuilder();
                    atomicInteger = new AtomicInteger(0);
                    va3 va3Var2 = MultiPostSocialMediaDownloadDialog.this.type;
                    va3Var = va3.TWITTER;
                    m4666 = va3Var2 == va3Var ? "" : d43.m4666(MultiPostSocialMediaDownloadDialog.this.postUrl, null, null, MultiPostSocialMediaDownloadDialog.this.useProxy, 30000, d43.m4525(r5), null, atomicInteger, sb, this.callAtomicReference, false, null);
                } catch (Throwable th) {
                    this.error = th;
                }
                if (atomicInteger.get() > 0 && atomicInteger.get() != 404) {
                    this.error = new Exception(sb.toString());
                    return null;
                }
                if (!TextUtils.isEmpty(m4666) || MultiPostSocialMediaDownloadDialog.this.type == va3Var) {
                    String replace = m4666.replace("&quot;", "\"");
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    va3 va3Var3 = MultiPostSocialMediaDownloadDialog.this.type;
                    va3 va3Var4 = va3.TUMBLR;
                    MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog = MultiPostSocialMediaDownloadDialog.this;
                    if (va3Var3 == va3Var4) {
                        this.urlMap = d43.m4650(replace, multiPostSocialMediaDownloadDialog.postUrl);
                    } else {
                        va3 va3Var5 = multiPostSocialMediaDownloadDialog.type;
                        va3 va3Var6 = va3.REDDIT;
                        MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog2 = MultiPostSocialMediaDownloadDialog.this;
                        if (va3Var5 == va3Var6) {
                            m4648 = d43.m4639(sb3, replace, multiPostSocialMediaDownloadDialog2.postUrl);
                        } else if (multiPostSocialMediaDownloadDialog2.type == va3Var) {
                            m4648 = d43.m4648(this.callAtomicReference, MultiPostSocialMediaDownloadDialog.this.postUrl);
                        } else {
                            this.urlMap = null;
                            this.titleId = 0;
                            map = this.urlMap;
                            if ((map != null || map.size() <= 0) && sb2.length() > 0) {
                                throw new Exception(sb2.toString());
                            }
                        }
                        this.urlMap = m4648;
                        this.pageTitle = sb3.toString();
                    }
                    this.titleId = R.string.slide_number_x;
                    map = this.urlMap;
                    if (map != null) {
                    }
                    throw new Exception(sb2.toString());
                }
                return null;
            }

            @Override // i.kr0
            public void onCancelled2() {
                d43.m4364(this.callAtomicReference);
                super.onCancelled2();
                MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r13) {
                CharSequence charSequence;
                ei1 positiveText;
                DialogInterface.OnDismissListener anonymousClass2;
                super.onPostExecute(r13);
                if (this.error != null) {
                    positiveText = new ei1(r5).title(r5.getString(R.string.title_error) + "!").canceledOnTouchOutside(false).content(TextUtils.isEmpty(this.error.getMessage()) ? r5.getString(R.string.no_download_links) : this.error.getMessage()).positiveText(r5.getString(R.string.action_ok));
                    anonymousClass2 = new DismissListener() { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.1.1
                        public C00111() {
                        }

                        @Override // acr.browser.lightning.view.DismissListener
                        public void onDialogDismiss(DialogInterface dialogInterface) {
                            MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
                        }
                    };
                } else {
                    Map<String, Integer> map = this.urlMap;
                    if (map != null && map.size() != 0) {
                        MultiPostSocialMediaDownloadDialog.this.showDialog(r5, this.urlMap, this.titleId, this.pageTitle);
                        return;
                    }
                    if (MultiPostSocialMediaDownloadDialog.this.type == va3.TUMBLR) {
                        Activity activity2 = r5;
                        charSequence = TextUtils.concat(r5.getString(R.string.no_download_links), ". ", d43.m4451(activity2, R.string.login_website_x, activity2.getString(R.string.tumblr), r5.getString(R.string.app_name_browser)));
                    } else if (MultiPostSocialMediaDownloadDialog.this.type == va3.REDDIT) {
                        Activity activity22 = r5;
                        charSequence = TextUtils.concat(r5.getString(R.string.no_download_links), ". ", d43.m4451(activity22, R.string.login_website_x, activity22.getString(R.string.reddit), r5.getString(R.string.app_name_browser)));
                    } else if (MultiPostSocialMediaDownloadDialog.this.type == va3.TWITTER) {
                        Activity activity3 = r5;
                        charSequence = TextUtils.concat(r5.getString(R.string.no_download_links), ". ", d43.m4451(activity3, R.string.login_website_x, activity3.getString(R.string.twitter), r5.getString(R.string.app_name_browser)));
                    } else {
                        charSequence = "";
                    }
                    positiveText = new ei1(r5).title(r5.getString(R.string.title_error) + "!").content(charSequence).positiveText(r5.getString(R.string.action_ok));
                    anonymousClass2 = new DismissListener() { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.1.2
                        public AnonymousClass2() {
                        }

                        @Override // acr.browser.lightning.view.DismissListener
                        public void onDialogDismiss(DialogInterface dialogInterface) {
                            MultiPostSocialMediaDownloadDialog.this.callback.onFinish(false);
                        }
                    };
                }
                positiveText.dismissListener(anonymousClass2).show();
            }
        }.execute();
    }

    public void showDialog(Activity activity, Map<String, Integer> map, int i2, String str) {
        showDialog(activity, map, i2, str, null);
    }

    public void showDialog(final Activity activity, Map<String, Integer> map, int i2, String str, CharSequence charSequence) {
        String str2;
        if (map.size() == 1) {
            DownloadInfo dir = new DownloadInfo(true).setDir(d43.m4505(activity.getApplicationContext(), d43.m4567(activity.getApplicationContext()).m7897(), 7, false));
            dir.setWifiOnly(d43.m4561(activity.getApplicationContext(), false).f11001).setUri(map.keySet().iterator().next()).setRetry(d43.m4561(activity.getApplicationContext(), false).f11024).setMaxRetries(d43.m4561(activity.getApplicationContext(), false).f11026).setProxy(this.useProxy).setThreadnum(d43.m4561(activity.getApplicationContext(), false).f11066, true).setDefaultLimits(activity.getApplicationContext()).setReferer(this.postUrl);
            this.callback.showAddDialog(dir, null, d43.m4347(str), true);
            return;
        }
        final ln1 ln1Var = new ln1(activity, this.useProxy, convert(activity, i2, map));
        View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_multi_post_download, (ViewGroup) null);
        final MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.title);
        final MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.location);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.download_list);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(ln1Var);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.select_all);
        final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.skip_existing_url);
        final CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.wifi);
        checkBox.setOnCheckedChangeListener(new xh1(ln1Var, 9));
        checkBox3.setChecked(d43.m4567(activity).f11001);
        materialEditText.setText(str);
        materialEditText2.setText(d43.m4567(activity).m7897());
        if (TextUtils.isEmpty(charSequence)) {
            va3 va3Var = this.type;
            str2 = va3Var == va3.TUMBLR ? activity.getString(R.string.download_x_files, activity.getString(R.string.tumblr)) : va3Var == va3.REDDIT ? activity.getString(R.string.download_x_files, activity.getString(R.string.reddit)) : va3Var == va3.TWITTER ? activity.getString(R.string.download_x_files, activity.getString(R.string.twitter)) : va3Var == va3.TIKTOK ? activity.getString(R.string.download_x_files, activity.getString(R.string.tiktok)) : "";
        } else {
            str2 = charSequence;
        }
        ((TextView) inflate.findViewById(R.id.dialog_title)).setText(str2);
        inflate.findViewById(R.id.action_help).setOnClickListener(new u30(activity, 1));
        inflate.findViewById(R.id.fmDestRecent).setOnClickListener(new k4(this, activity, materialEditText2, 17));
        inflate.findViewById(R.id.fmDestBrowse).setOnClickListener(new r60(22, materialEditText2, activity));
        final int i3 = 0;
        ei1 onNeutral = new ei1(activity).autoDismiss(false).disableAnimation(true).canceledOnTouchOutside(false).customView(inflate, false).positiveText(activity.getString(R.string.action_download)).negativeText(activity.getString(R.string.action_cancel)).neutralText(activity.getString(R.string.add)).onNegative(new le1(this, 7)).onNeutral(new li1(this) { // from class: i.in1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ MultiPostSocialMediaDownloadDialog f7350;

            {
                this.f7350 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i4 = i3;
                MaterialEditText materialEditText3 = materialEditText;
                MaterialEditText materialEditText4 = materialEditText2;
                MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog = this.f7350;
                if (i4 != 0) {
                    multiPostSocialMediaDownloadDialog.lambda$showDialog$6(ln1Var, activity, checkBox3, checkBox2, materialEditText3, materialEditText4, mi1Var, m30Var);
                } else {
                    multiPostSocialMediaDownloadDialog.lambda$showDialog$5(ln1Var, activity, checkBox3, checkBox2, materialEditText3, materialEditText4, mi1Var, m30Var);
                }
            }
        });
        final int i4 = 1;
        onNeutral.onPositive(new li1(this) { // from class: i.in1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ MultiPostSocialMediaDownloadDialog f7350;

            {
                this.f7350 = this;
            }

            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                int i42 = i4;
                MaterialEditText materialEditText3 = materialEditText;
                MaterialEditText materialEditText4 = materialEditText2;
                MultiPostSocialMediaDownloadDialog multiPostSocialMediaDownloadDialog = this.f7350;
                if (i42 != 0) {
                    multiPostSocialMediaDownloadDialog.lambda$showDialog$6(ln1Var, activity, checkBox3, checkBox2, materialEditText3, materialEditText4, mi1Var, m30Var);
                } else {
                    multiPostSocialMediaDownloadDialog.lambda$showDialog$5(ln1Var, activity, checkBox3, checkBox2, materialEditText3, materialEditText4, mi1Var, m30Var);
                }
            }
        }).showListener(new w81(activity, materialEditText2, 1)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.dialog.MultiPostSocialMediaDownloadDialog.3
            final /* synthetic */ Activity val$activity;

            public AnonymousClass3(final Activity activity2) {
                r2 = activity2;
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                ComponentCallbacks2 componentCallbacks2 = r2;
                if (componentCallbacks2 instanceof vw0) {
                    ((vw0) componentCallbacks2).setActivityResultListener(null);
                }
            }
        }).cancelListener(new gk0(this, 5)).show();
    }
}
