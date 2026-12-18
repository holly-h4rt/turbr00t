package i;

import acr.browser.lightning.dialog.DataUsageDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aspsine.multithreaddownload.core.Pair;
import com.dropbox.core.oauth.DbxCredential;
import com.frostwire.jlibtorrent.swig.libtorrent_jni;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.List;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kd1 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f8348;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f8349;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd1(MainActivity mainActivity, MainActivity mainActivity2, int i2) {
        super(mainActivity2);
        this.f8348 = i2;
        this.f8349 = mainActivity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        int i2 = this.f8348;
        MainActivity mainActivity = this.f8349;
        if (i2 == 0) {
            return new Pair(mz.m7342(mainActivity.getApplicationContext()).m7393(), mz.m7342(mainActivity.getApplicationContext()).m7359());
        }
        if (i2 != 1) {
            return Boolean.valueOf(d43.m4717(mainActivity.getApplicationContext()));
        }
        try {
            return String.valueOf(mz.m7342(mainActivity.getApplicationContext()).m7392());
        } catch (Throwable unused) {
            return "N/A";
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:14|(4:16|(1:18)(1:(1:71)(1:72))|19|(3:21|(1:23)(1:50)|24)(22:51|(1:53)(1:69)|54|(1:56)(1:(1:67)(1:68))|57|(1:59)(1:(1:64)(1:65))|60|(1:62)|26|(1:28)(1:49)|29|30|31|(1:33)|35|(1:37)(1:47)|38|(1:40)|41|42|(1:44)(1:46)|45))(3:73|(1:75)(1:77)|76)|25|26|(0)(0)|29|30|31|(0)|35|(0)(0)|38|(0)|41|42|(0)(0)|45) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x023f, code lost:
    
        r12.setLength(0);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0227 A[Catch: all -> 0x023f, TRY_LEAVE, TryCatch #0 {all -> 0x023f, blocks: (B:31:0x021f, B:33:0x0227), top: B:30:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02c2 A[LOOP:0: B:39:0x02c0->B:40:0x02c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0202  */
    @Override // i.bb1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess2(Object obj) {
        CharSequence concat;
        List list;
        y50 y50Var;
        boolean z;
        List list2;
        String str;
        boolean z2;
        CharSequence charSequence;
        List list3;
        y50 y50Var2;
        boolean isEmpty;
        View.OnClickListener onClickListener;
        int i2;
        int i3;
        ei1 onNegative;
        int i4 = this.f8348;
        MainActivity mainActivity = this.f8349;
        final int i5 = 3;
        final int i6 = 2;
        final int i7 = 0;
        int i8 = 1;
        if (i4 == 0) {
            Pair pair = (Pair) obj;
            ce ceVar = new ce(this, 8);
            boolean m4746 = d43.m4746((List) pair.getKey());
            MainActivity mainActivity2 = this.f8349;
            if (m4746 || d43.m4746((List) pair.getValue())) {
                if (!d43.m4746((List) pair.getKey())) {
                    concat = mainActivity2.getString(R.string.manage_open_tabs);
                    list = (List) pair.getKey();
                    y50Var = new y50(mainActivity2, 1);
                    z = false;
                } else {
                    if (d43.m4746((List) pair.getValue())) {
                        d43.m4315(mainActivity2, mainActivity2.getString(R.string.no_open_tabs), 1);
                        return;
                    }
                    concat = TextUtils.concat(mainActivity2.getString(R.string.manage_open_tabs), " - ", mainActivity2.getString(R.string.incognito));
                    list = (List) pair.getValue();
                    y50Var = new y50(mainActivity2, 1);
                    z = true;
                }
                list2 = null;
                str = null;
                z2 = z;
                charSequence = concat;
                list3 = list;
                y50Var2 = y50Var;
            } else {
                CharSequence string = mainActivity2.getString(R.string.manage_open_tabs);
                List list4 = (List) pair.getKey();
                List list5 = (List) pair.getValue();
                str = mainActivity2.getString(R.string.incognito);
                list2 = list5;
                z2 = false;
                y50Var2 = new y50(mainActivity2, 1);
                charSequence = string;
                list3 = list4;
            }
            idm.internet.download.manager.a.m10869(mainActivity2, charSequence, y50Var2, list3, ceVar, list2, str, z2);
            return;
        }
        if (i4 != 1) {
            Boolean bool = (Boolean) obj;
            if (bool != null && bool.booleanValue()) {
                new DataUsageDialog(mainActivity).show();
                return;
            }
            onNegative = new ei1(mainActivity).cancelable(false).title(mainActivity.getString(R.string.information)).content(mainActivity.getString(R.string.desc_app_usage_access)).positiveText(mainActivity.getString(R.string.action_yes)).negativeText(mainActivity.getString(R.string.action_no)).callback(new cn0(this, i8));
        } else {
            String str2 = (String) obj;
            String m4680 = d43.m4680(mainActivity, true);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mainActivity.getString(R.string.theme));
            StringBuilder sb = new StringBuilder("<b>: ");
            if (d43.m4567(mainActivity).m7923()) {
                ox0 m4567 = d43.m4567(mainActivity);
                int i9 = m4567.f11018;
                String str3 = i9 == 2 ? m4567.f11278 : i9 == 3 ? m4567.f11271 : "";
                if (TextUtils.isEmpty(str3)) {
                    sb.append(mainActivity.getString(mainActivity.isDarkTheme() ? R.string.theme_dark_custom : R.string.theme_light_custom));
                    sb.append(" ");
                    sb.append(mainActivity.getString(R.string.by_you));
                    sb.append("</b>");
                } else {
                    sb.append(mainActivity.getString(mainActivity.isDarkTheme() ? R.string.theme_dark_custom : R.string.theme_light_custom));
                    sb.append(" (");
                    sb.append(str3);
                    sb.append(") ");
                    ox0 m45672 = d43.m4567(mainActivity);
                    int i10 = m45672.f11018;
                    sb.append(mainActivity.getString(R.string.by_x, i10 == 2 ? m45672.f11279 : i10 == 3 ? m45672.f11268 : ""));
                    sb.append("</b>");
                    spannableStringBuilder.append((CharSequence) Html.fromHtml(sb.toString()));
                    ox0 m45673 = d43.m4567(mainActivity);
                    int i11 = m45673.f11018;
                    String str4 = i11 == 2 ? m45673.f11270 : i11 == 3 ? m45673.f11274 : "";
                    if (!TextUtils.isEmpty(str4)) {
                        spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) mainActivity.getString(R.string.theme_link)).append(d43.m4327(": ")).append(d43.m4327(rz0.m8986(mainActivity, str4)));
                    }
                    View inflate = mainActivity.getLayoutInflater().inflate(R.layout.dialog_about, (ViewGroup) null);
                    inflate.findViewById(R.id.contact_me).setOnClickListener(new View.OnClickListener(this) { // from class: i.ld1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ kd1 f8951;

                        {
                            this.f8951 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i12 = i7;
                            MainActivity mainActivity3 = this.f8951.f8349;
                            if (i12 == 0) {
                                d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                                return;
                            }
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                                    return;
                                }
                                Context applicationContext = mainActivity3.getApplicationContext();
                                if (i12 != 3) {
                                    d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                                    return;
                                } else {
                                    d43.m4282(applicationContext);
                                    return;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                            String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                            if (str5 == null) {
                                str5 = "";
                            } else if (str5.equalsIgnoreCase("default")) {
                                str5 = Locale.getDefault().getLanguage();
                            }
                            sb2.append(str5);
                            mainActivity3.m10788(sb2.toString(), mainActivity3.getString(R.string.privacy_policy));
                        }
                    });
                    final int i12 = 1;
                    inflate.findViewById(R.id.privacy_policy).setOnClickListener(new View.OnClickListener(this) { // from class: i.ld1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ kd1 f8951;

                        {
                            this.f8951 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i122 = i12;
                            MainActivity mainActivity3 = this.f8951.f8349;
                            if (i122 == 0) {
                                d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                                return;
                            }
                            if (i122 != 1) {
                                if (i122 == 2) {
                                    mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                                    return;
                                }
                                Context applicationContext = mainActivity3.getApplicationContext();
                                if (i122 != 3) {
                                    d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                                    return;
                                } else {
                                    d43.m4282(applicationContext);
                                    return;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                            String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                            if (str5 == null) {
                                str5 = "";
                            } else if (str5.equalsIgnoreCase("default")) {
                                str5 = Locale.getDefault().getLanguage();
                            }
                            sb2.append(str5);
                            mainActivity3.m10788(sb2.toString(), mainActivity3.getString(R.string.privacy_policy));
                        }
                    });
                    inflate.findViewById(R.id.changelog).setOnClickListener(new View.OnClickListener(this) { // from class: i.ld1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ kd1 f8951;

                        {
                            this.f8951 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i122 = i6;
                            MainActivity mainActivity3 = this.f8951.f8349;
                            if (i122 == 0) {
                                d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                                return;
                            }
                            if (i122 != 1) {
                                if (i122 == 2) {
                                    mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                                    return;
                                }
                                Context applicationContext = mainActivity3.getApplicationContext();
                                if (i122 != 3) {
                                    d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                                    return;
                                } else {
                                    d43.m4282(applicationContext);
                                    return;
                                }
                            }
                            StringBuilder sb2 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                            String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                            if (str5 == null) {
                                str5 = "";
                            } else if (str5.equalsIgnoreCase("default")) {
                                str5 = Locale.getDefault().getLanguage();
                            }
                            sb2.append(str5);
                            mainActivity3.m10788(sb2.toString(), mainActivity3.getString(R.string.privacy_policy));
                        }
                    });
                    isEmpty = TextUtils.isEmpty(d43.m4567(mainActivity.getApplicationContext()).f11196);
                    TextView textView = (TextView) inflate.findViewById(R.id.telegram);
                    final int i13 = 4;
                    if (isEmpty) {
                        onClickListener = new View.OnClickListener(this) { // from class: i.ld1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ kd1 f8951;

                            {
                                this.f8951 = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i122 = i13;
                                MainActivity mainActivity3 = this.f8951.f8349;
                                if (i122 == 0) {
                                    d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                                    return;
                                }
                                if (i122 != 1) {
                                    if (i122 == 2) {
                                        mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                                        return;
                                    }
                                    Context applicationContext = mainActivity3.getApplicationContext();
                                    if (i122 != 3) {
                                        d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                                        return;
                                    } else {
                                        d43.m4282(applicationContext);
                                        return;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                                String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                                if (str5 == null) {
                                    str5 = "";
                                } else if (str5.equalsIgnoreCase("default")) {
                                    str5 = Locale.getDefault().getLanguage();
                                }
                                sb2.append(str5);
                                mainActivity3.m10788(sb2.toString(), mainActivity3.getString(R.string.privacy_policy));
                            }
                        };
                    } else {
                        textView.setText(mainActivity.getString(R.string.rate, mainActivity.getString(R.string.my_app_name)));
                        onClickListener = new View.OnClickListener(this) { // from class: i.ld1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ kd1 f8951;

                            {
                                this.f8951 = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i122 = i5;
                                MainActivity mainActivity3 = this.f8951.f8349;
                                if (i122 == 0) {
                                    d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                                    return;
                                }
                                if (i122 != 1) {
                                    if (i122 == 2) {
                                        mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                                        return;
                                    }
                                    Context applicationContext = mainActivity3.getApplicationContext();
                                    if (i122 != 3) {
                                        d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                                        return;
                                    } else {
                                        d43.m4282(applicationContext);
                                        return;
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                                String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                                if (str5 == null) {
                                    str5 = "";
                                } else if (str5.equalsIgnoreCase("default")) {
                                    str5 = Locale.getDefault().getLanguage();
                                }
                                sb2.append(str5);
                                mainActivity3.m10788(sb2.toString(), mainActivity3.getString(R.string.privacy_policy));
                            }
                        };
                    }
                    textView.setOnClickListener(onClickListener);
                    TextView textView2 = (TextView) inflate.findViewById(R.id.message);
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    StringBuilder sb2 = new StringBuilder();
                    if (d43.f4101.get()) {
                        sb2.append(mainActivity.getString(R.string.torrent));
                        sb2.append("<b>: ");
                        sb2.append(libtorrent_jni.version());
                        sb2.append("</b><br />");
                    }
                    String m8991 = rz0.m8991(mainActivity);
                    String string2 = mainActivity.getString(!d43.m4719(mainActivity.getApplicationContext()) ? R.string.yes : R.string.no);
                    String string3 = mainActivity.getString(R.string.user);
                    String string4 = mainActivity.getString(R.string.version_default);
                    String valueOf = String.valueOf(30257);
                    String string5 = mainActivity.getString(R.string.db_version);
                    String valueOf2 = String.valueOf(81);
                    String string6 = mainActivity.getString(R.string.android_version);
                    String valueOf3 = String.valueOf(Build.VERSION.SDK_INT);
                    CharSequence[] charSequenceArr = {String.valueOf(Runtime.getRuntime().availableProcessors()), d43.m4644(mainActivity.getApplicationContext()), str2};
                    Object[] objArr = new Object[3];
                    i3 = 0;
                    for (i2 = 3; i3 < i2; i2 = 3) {
                        int i14 = i3;
                        objArr[i14] = "<b>" + ((Object) charSequenceArr[i14]) + "</b>";
                        i3 = i14 + 1;
                    }
                    int i15 = 14;
                    textView2.setText(TextUtils.concat("", Html.fromHtml(TextUtils.concat(string3, "<b>: ", m8991, "</b> ", string4, "<b>: ", "20.0", " (", valueOf, ")", "</b><br />", string5, "<b>: ", valueOf2, "</b> ", sb2, string6, "<b>: ", valueOf3, "</b><br />", mainActivity.getString(R.string.x_cpu_y_ram_z_open_tabs, objArr), "<br />", mainActivity.getString(R.string.battery_optimized), "<b>: ", string2, "</b><br />", mainActivity.getString(R.string.manufacturer), "<b>: ", d43.m4429(Build.MANUFACTURER, Build.BRAND, "-"), "</b><br />", mainActivity.getString(R.string.model), "<b>: ", d43.m4429(Build.MODEL, Build.PRODUCT, "-"), "</b><br />ROM<b>: ", d43.m4429(Build.DISPLAY, "-"), "</b><br />", mainActivity.getString(R.string.title_download_location), "<b>: ", d43.m4429(d43.m4567(mainActivity.getApplicationContext()).m7897(), "-"), "</b><br />").toString()), spannableStringBuilder, Html.fromHtml(TextUtils.concat("<br />", mainActivity.getString(R.string.webview), "<b>: ", d43.m4429(m4680, "-"), "</b>").toString())));
                    ei1 neutralText = new ei1(mainActivity).canceledOnTouchOutside(false).title(R.string.my_app_name).titleRightIcon(!mainActivity.isDarkTheme() ? R.drawable.ic_action_copy_dark : R.drawable.ic_action_copy_light, new hu0(i15, this, textView2)).customView(inflate, false).autoDismiss(false).negativeText(mainActivity.getString(R.string.refresh_server_settings)).positiveText(mainActivity.getString(R.string.close)).neutralText(mainActivity.getString(R.string.rate, mainActivity.getString(R.string.my_app_name)), isEmpty);
                    final int i16 = 0;
                    final int i17 = 1;
                    onNegative = neutralText.onNeutral(new li1(this) { // from class: i.md1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ kd1 f9563;

                        {
                            this.f9563 = this;
                        }

                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i18 = i16;
                            kd1 kd1Var = this.f9563;
                            if (i18 == 0) {
                                d43.m4282(kd1Var.f8349.getApplicationContext());
                                mi1Var.dismiss();
                                return;
                            }
                            MainActivity mainActivity3 = kd1Var.f8349;
                            int i19 = MainActivity.f17890;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(mainActivity3.getApplicationContext());
                            long currentTimeMillis = System.currentTimeMillis();
                            long j = defaultSharedPreferences.getLong("idm_pref_manual_server_settings_refresh_last_time", 0L) + DbxCredential.EXPIRE_MARGIN;
                            if (currentTimeMillis >= j) {
                                new h80(mainActivity3, mainActivity3, mainActivity3.getString(R.string.syncing_settings), defaultSharedPreferences, mi1Var).execute();
                            } else {
                                d43.m4315(mainActivity3.getApplicationContext(), mainActivity3.getString(R.string.refresh_server_settings_rate_limited, Long.valueOf(Math.max(1L, ((j - currentTimeMillis) + 59999) / 60000))), 1);
                            }
                        }
                    }).onPositive(new hb1(12)).onNegative(new li1(this) { // from class: i.md1

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ kd1 f9563;

                        {
                            this.f9563 = this;
                        }

                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i18 = i17;
                            kd1 kd1Var = this.f9563;
                            if (i18 == 0) {
                                d43.m4282(kd1Var.f8349.getApplicationContext());
                                mi1Var.dismiss();
                                return;
                            }
                            MainActivity mainActivity3 = kd1Var.f8349;
                            int i19 = MainActivity.f17890;
                            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(mainActivity3.getApplicationContext());
                            long currentTimeMillis = System.currentTimeMillis();
                            long j = defaultSharedPreferences.getLong("idm_pref_manual_server_settings_refresh_last_time", 0L) + DbxCredential.EXPIRE_MARGIN;
                            if (currentTimeMillis >= j) {
                                new h80(mainActivity3, mainActivity3, mainActivity3.getString(R.string.syncing_settings), defaultSharedPreferences, mi1Var).execute();
                            } else {
                                d43.m4315(mainActivity3.getApplicationContext(), mainActivity3.getString(R.string.refresh_server_settings_rate_limited, Long.valueOf(Math.max(1L, ((j - currentTimeMillis) + 59999) / 60000))), 1);
                            }
                        }
                    });
                }
            } else {
                sb.append(mainActivity.getString(mainActivity.isDarkTheme() ? R.string.theme_dark : R.string.theme_light));
                sb.append(" (");
                sb.append(mainActivity.getString(R.string.agent_default));
                sb.append(")</b>");
            }
            spannableStringBuilder.append((CharSequence) Html.fromHtml(sb.toString()));
            View inflate2 = mainActivity.getLayoutInflater().inflate(R.layout.dialog_about, (ViewGroup) null);
            inflate2.findViewById(R.id.contact_me).setOnClickListener(new View.OnClickListener(this) { // from class: i.ld1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kd1 f8951;

                {
                    this.f8951 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i122 = i7;
                    MainActivity mainActivity3 = this.f8951.f8349;
                    if (i122 == 0) {
                        d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                        return;
                    }
                    if (i122 != 1) {
                        if (i122 == 2) {
                            mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                            return;
                        }
                        Context applicationContext = mainActivity3.getApplicationContext();
                        if (i122 != 3) {
                            d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                            return;
                        } else {
                            d43.m4282(applicationContext);
                            return;
                        }
                    }
                    StringBuilder sb22 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                    String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                    if (str5 == null) {
                        str5 = "";
                    } else if (str5.equalsIgnoreCase("default")) {
                        str5 = Locale.getDefault().getLanguage();
                    }
                    sb22.append(str5);
                    mainActivity3.m10788(sb22.toString(), mainActivity3.getString(R.string.privacy_policy));
                }
            });
            final int i122 = 1;
            inflate2.findViewById(R.id.privacy_policy).setOnClickListener(new View.OnClickListener(this) { // from class: i.ld1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kd1 f8951;

                {
                    this.f8951 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i1222 = i122;
                    MainActivity mainActivity3 = this.f8951.f8349;
                    if (i1222 == 0) {
                        d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                        return;
                    }
                    if (i1222 != 1) {
                        if (i1222 == 2) {
                            mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                            return;
                        }
                        Context applicationContext = mainActivity3.getApplicationContext();
                        if (i1222 != 3) {
                            d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                            return;
                        } else {
                            d43.m4282(applicationContext);
                            return;
                        }
                    }
                    StringBuilder sb22 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                    String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                    if (str5 == null) {
                        str5 = "";
                    } else if (str5.equalsIgnoreCase("default")) {
                        str5 = Locale.getDefault().getLanguage();
                    }
                    sb22.append(str5);
                    mainActivity3.m10788(sb22.toString(), mainActivity3.getString(R.string.privacy_policy));
                }
            });
            inflate2.findViewById(R.id.changelog).setOnClickListener(new View.OnClickListener(this) { // from class: i.ld1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kd1 f8951;

                {
                    this.f8951 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i1222 = i6;
                    MainActivity mainActivity3 = this.f8951.f8349;
                    if (i1222 == 0) {
                        d43.m4319(mainActivity3, "https://www.apps2sd.info/contact", true);
                        return;
                    }
                    if (i1222 != 1) {
                        if (i1222 == 2) {
                            mainActivity3.m10788("file:///android_asset/changelog.html?app=1", mainActivity3.getString(R.string.changelog));
                            return;
                        }
                        Context applicationContext = mainActivity3.getApplicationContext();
                        if (i1222 != 3) {
                            d43.m4311(applicationContext, d43.m4567(applicationContext).f11196);
                            return;
                        } else {
                            d43.m4282(applicationContext);
                            return;
                        }
                    }
                    StringBuilder sb22 = new StringBuilder("https://www.apps2sd.info/idmp/ppa.html?hl=");
                    String str5 = d43.m4567(mainActivity3.getApplicationContext()).f11010;
                    if (str5 == null) {
                        str5 = "";
                    } else if (str5.equalsIgnoreCase("default")) {
                        str5 = Locale.getDefault().getLanguage();
                    }
                    sb22.append(str5);
                    mainActivity3.m10788(sb22.toString(), mainActivity3.getString(R.string.privacy_policy));
                }
            });
            isEmpty = TextUtils.isEmpty(d43.m4567(mainActivity.getApplicationContext()).f11196);
            TextView textView3 = (TextView) inflate2.findViewById(R.id.telegram);
            final int i132 = 4;
            if (isEmpty) {
            }
            textView3.setOnClickListener(onClickListener);
            TextView textView22 = (TextView) inflate2.findViewById(R.id.message);
            textView22.setMovementMethod(LinkMovementMethod.getInstance());
            StringBuilder sb22 = new StringBuilder();
            if (d43.f4101.get()) {
            }
            String m89912 = rz0.m8991(mainActivity);
            String string22 = mainActivity.getString(!d43.m4719(mainActivity.getApplicationContext()) ? R.string.yes : R.string.no);
            String string32 = mainActivity.getString(R.string.user);
            String string42 = mainActivity.getString(R.string.version_default);
            String valueOf4 = String.valueOf(30257);
            String string52 = mainActivity.getString(R.string.db_version);
            String valueOf22 = String.valueOf(81);
            String string62 = mainActivity.getString(R.string.android_version);
            String valueOf32 = String.valueOf(Build.VERSION.SDK_INT);
            CharSequence[] charSequenceArr2 = {String.valueOf(Runtime.getRuntime().availableProcessors()), d43.m4644(mainActivity.getApplicationContext()), str2};
            Object[] objArr2 = new Object[3];
            i3 = 0;
            while (i3 < i2) {
            }
            int i152 = 14;
            textView22.setText(TextUtils.concat("", Html.fromHtml(TextUtils.concat(string32, "<b>: ", m89912, "</b> ", string42, "<b>: ", "20.0", " (", valueOf4, ")", "</b><br />", string52, "<b>: ", valueOf22, "</b> ", sb22, string62, "<b>: ", valueOf32, "</b><br />", mainActivity.getString(R.string.x_cpu_y_ram_z_open_tabs, objArr2), "<br />", mainActivity.getString(R.string.battery_optimized), "<b>: ", string22, "</b><br />", mainActivity.getString(R.string.manufacturer), "<b>: ", d43.m4429(Build.MANUFACTURER, Build.BRAND, "-"), "</b><br />", mainActivity.getString(R.string.model), "<b>: ", d43.m4429(Build.MODEL, Build.PRODUCT, "-"), "</b><br />ROM<b>: ", d43.m4429(Build.DISPLAY, "-"), "</b><br />", mainActivity.getString(R.string.title_download_location), "<b>: ", d43.m4429(d43.m4567(mainActivity.getApplicationContext()).m7897(), "-"), "</b><br />").toString()), spannableStringBuilder, Html.fromHtml(TextUtils.concat("<br />", mainActivity.getString(R.string.webview), "<b>: ", d43.m4429(m4680, "-"), "</b>").toString())));
            ei1 neutralText2 = new ei1(mainActivity).canceledOnTouchOutside(false).title(R.string.my_app_name).titleRightIcon(!mainActivity.isDarkTheme() ? R.drawable.ic_action_copy_dark : R.drawable.ic_action_copy_light, new hu0(i152, this, textView22)).customView(inflate2, false).autoDismiss(false).negativeText(mainActivity.getString(R.string.refresh_server_settings)).positiveText(mainActivity.getString(R.string.close)).neutralText(mainActivity.getString(R.string.rate, mainActivity.getString(R.string.my_app_name)), isEmpty);
            final int i162 = 0;
            final int i172 = 1;
            onNegative = neutralText2.onNeutral(new li1(this) { // from class: i.md1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kd1 f9563;

                {
                    this.f9563 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i18 = i162;
                    kd1 kd1Var = this.f9563;
                    if (i18 == 0) {
                        d43.m4282(kd1Var.f8349.getApplicationContext());
                        mi1Var.dismiss();
                        return;
                    }
                    MainActivity mainActivity3 = kd1Var.f8349;
                    int i19 = MainActivity.f17890;
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(mainActivity3.getApplicationContext());
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = defaultSharedPreferences.getLong("idm_pref_manual_server_settings_refresh_last_time", 0L) + DbxCredential.EXPIRE_MARGIN;
                    if (currentTimeMillis >= j) {
                        new h80(mainActivity3, mainActivity3, mainActivity3.getString(R.string.syncing_settings), defaultSharedPreferences, mi1Var).execute();
                    } else {
                        d43.m4315(mainActivity3.getApplicationContext(), mainActivity3.getString(R.string.refresh_server_settings_rate_limited, Long.valueOf(Math.max(1L, ((j - currentTimeMillis) + 59999) / 60000))), 1);
                    }
                }
            }).onPositive(new hb1(12)).onNegative(new li1(this) { // from class: i.md1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ kd1 f9563;

                {
                    this.f9563 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i18 = i172;
                    kd1 kd1Var = this.f9563;
                    if (i18 == 0) {
                        d43.m4282(kd1Var.f8349.getApplicationContext());
                        mi1Var.dismiss();
                        return;
                    }
                    MainActivity mainActivity3 = kd1Var.f8349;
                    int i19 = MainActivity.f17890;
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(mainActivity3.getApplicationContext());
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = defaultSharedPreferences.getLong("idm_pref_manual_server_settings_refresh_last_time", 0L) + DbxCredential.EXPIRE_MARGIN;
                    if (currentTimeMillis >= j) {
                        new h80(mainActivity3, mainActivity3, mainActivity3.getString(R.string.syncing_settings), defaultSharedPreferences, mi1Var).execute();
                    } else {
                        d43.m4315(mainActivity3.getApplicationContext(), mainActivity3.getString(R.string.refresh_server_settings_rate_limited, Long.valueOf(Math.max(1L, ((j - currentTimeMillis) + 59999) / 60000))), 1);
                    }
                }
            });
        }
        onNegative.show();
    }
}
