package i;

import acr.browser.lightning.activity.IncognitoActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import carbon.widget.CheckBox;
import com.rengwuxian.materialedittext.EButton;
import com.rengwuxian.materialedittext.NonCustomColorImageView;
import com.turbr00t.idm.R;
import idm.internet.download.manager.userscript.UserScript;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xz2 extends r {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public UserScript f16464;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public mm f16465;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m9960(xz2 xz2Var, String str) {
        q sheetContextOrNull = xz2Var.getSheetContextOrNull();
        if (sheetContextOrNull != null) {
            Activity activity = sheetContextOrNull.f11924;
            if (str != null) {
                if (str.regionMatches(true, 0, "https://", 0, 8) || str.regionMatches(true, 0, "http://", 0, 7)) {
                    try {
                        activity.startActivity(new Intent(activity, activity instanceof IncognitoActivity ? IncognitoActivity.class : rz0.m8960(activity, false)).setData(Uri.parse(str)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).addFlags(268566528));
                    } catch (Throwable th) {
                        d43.m4243(activity, th);
                    }
                }
            }
        }
    }

    @Override // i.r
    public final void configureSheet(p pVar) {
        pVar.f11425 = true;
        pVar.f11426 = true;
    }

    @Override // i.r
    public final View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.bottom_sheet_userscript_info, (ViewGroup) null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.r
    public final void onSheetViewCreated(q qVar, View view) {
        boolean z;
        Activity activity = qVar.f11924;
        if (this.f16464 == null) {
            d43.m4315(activity, activity.getString(R.string.bottom_sheet_requires_userscript, "UserScriptInfoBottomSheet"), 1);
            dismiss();
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.userscriptInfoHeader);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.toolbar);
        NonCustomColorImageView nonCustomColorImageView = (NonCustomColorImageView) view.findViewById(R.id.btnClose);
        TextView textView = (TextView) view.findViewById(R.id.tvTitle);
        textView.setText(this.f16464.getName());
        final int i2 = 0;
        nonCustomColorImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.tz2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ xz2 f14318;

            {
                this.f14318 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                xz2 xz2Var = this.f14318;
                if (i3 != 0 && i3 != 1) {
                    if (i3 != 2) {
                        xz2Var.f16465.m7298(xz2Var.f16464);
                        return;
                    }
                    mm mmVar = xz2Var.f16465;
                    UserScript userScript = xz2Var.f16464;
                    n9 n9Var = (n9) mmVar.f9698;
                    if (n9Var != null) {
                        try {
                            n9Var.mo1159(userScript);
                            if (mmVar.f9699) {
                                new w3(mmVar, (MyAppCompatActivity) mmVar.f9700, 3).execute();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            Activity activity2 = (Activity) mmVar.f9697;
                            d43.m4315(activity2, activity2.getString(R.string.some_error_occurred), 1);
                        }
                    }
                }
                xz2Var.dismiss();
            }
        });
        WebView webView = (WebView) view.findViewById(R.id.preview);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) view.findViewById(R.id.progressWheel);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.allowDownloadWithoutConfirmation);
        CheckBox checkBox2 = (CheckBox) view.findViewById(R.id.showToastOnDownload);
        EButton eButton = (EButton) view.findViewById(R.id.btnPermissions);
        EButton eButton2 = (EButton) view.findViewById(R.id.btnCancel);
        EButton eButton3 = (EButton) view.findViewById(R.id.btnSave);
        final int i3 = 1;
        applyStandardSheetChrome(linearLayout, linearLayout2, textView, new View[]{nonCustomColorImageView}, view.findViewById(R.id.userscriptInfoContent), view.findViewById(R.id.userscriptInfoActions), new View[0]);
        webView.setBackgroundColor(ContextCompat.getColor(activity, (d43.m4716(activity) && rz0.m9085(webView, null, true, false)) ? R.color.background_dark : R.color.background));
        eButton2.setOnClickListener(new View.OnClickListener(this) { // from class: i.tz2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ xz2 f14318;

            {
                this.f14318 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                xz2 xz2Var = this.f14318;
                if (i32 != 0 && i32 != 1) {
                    if (i32 != 2) {
                        xz2Var.f16465.m7298(xz2Var.f16464);
                        return;
                    }
                    mm mmVar = xz2Var.f16465;
                    UserScript userScript = xz2Var.f16464;
                    n9 n9Var = (n9) mmVar.f9698;
                    if (n9Var != null) {
                        try {
                            n9Var.mo1159(userScript);
                            if (mmVar.f9699) {
                                new w3(mmVar, (MyAppCompatActivity) mmVar.f9700, 3).execute();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            Activity activity2 = (Activity) mmVar.f9697;
                            d43.m4315(activity2, activity2.getString(R.string.some_error_occurred), 1);
                        }
                    }
                }
                xz2Var.dismiss();
            }
        });
        mm mmVar = this.f16465;
        if (mmVar != null) {
            z = false;
            if (((n9) mmVar.f9698) != null) {
                eButton3.setVisibility(0);
                final int i4 = 2;
                eButton3.setOnClickListener(new View.OnClickListener(this) { // from class: i.tz2

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ xz2 f14318;

                    {
                        this.f14318 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i4;
                        xz2 xz2Var = this.f14318;
                        if (i32 != 0 && i32 != 1) {
                            if (i32 != 2) {
                                xz2Var.f16465.m7298(xz2Var.f16464);
                                return;
                            }
                            mm mmVar2 = xz2Var.f16465;
                            UserScript userScript = xz2Var.f16464;
                            n9 n9Var = (n9) mmVar2.f9698;
                            if (n9Var != null) {
                                try {
                                    n9Var.mo1159(userScript);
                                    if (mmVar2.f9699) {
                                        new w3(mmVar2, (MyAppCompatActivity) mmVar2.f9700, 3).execute();
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    Activity activity2 = (Activity) mmVar2.f9697;
                                    d43.m4315(activity2, activity2.getString(R.string.some_error_occurred), 1);
                                }
                            }
                        }
                        xz2Var.dismiss();
                    }
                });
            }
            eButton.setVisibility(0);
            final int i5 = 3;
            eButton.setOnClickListener(new View.OnClickListener(this) { // from class: i.tz2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ xz2 f14318;

                {
                    this.f14318 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i32 = i5;
                    xz2 xz2Var = this.f14318;
                    if (i32 != 0 && i32 != 1) {
                        if (i32 != 2) {
                            xz2Var.f16465.m7298(xz2Var.f16464);
                            return;
                        }
                        mm mmVar2 = xz2Var.f16465;
                        UserScript userScript = xz2Var.f16464;
                        n9 n9Var = (n9) mmVar2.f9698;
                        if (n9Var != null) {
                            try {
                                n9Var.mo1159(userScript);
                                if (mmVar2.f9699) {
                                    new w3(mmVar2, (MyAppCompatActivity) mmVar2.f9700, 3).execute();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                Activity activity2 = (Activity) mmVar2.f9697;
                                d43.m4315(activity2, activity2.getString(R.string.some_error_occurred), 1);
                            }
                        }
                    }
                    xz2Var.dismiss();
                }
            });
            if (this.f16464.isDownloadUsed()) {
                checkBox.setVisibility(0);
                checkBox2.setVisibility(0);
                checkBox.setChecked(this.f16464.isAllowDownloadWithoutConfirmation());
                checkBox2.setChecked(this.f16464.isShowToastWhenDownloading());
                mm mmVar2 = this.f16465;
                if (mmVar2 == null || ((n9) mmVar2.f9698) == null) {
                    z = false;
                    checkBox.setEnabled(false);
                    checkBox2.setEnabled(false);
                } else {
                    z = false;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.uz2

                        /* renamed from: ۦۖۨ, reason: contains not printable characters */
                        public final /* synthetic */ xz2 f14934;

                        {
                            this.f14934 = this;
                        }

                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                            int i6 = objArr;
                            UserScript userScript = this.f14934.f16464;
                            if (i6 != 0) {
                                userScript.setShowToastWhenDownloading(z2);
                            } else {
                                userScript.setAllowDownloadWithoutConfirmation(z2);
                            }
                        }
                    });
                    final int i6 = 1;
                    checkBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: i.uz2

                        /* renamed from: ۦۖۨ, reason: contains not printable characters */
                        public final /* synthetic */ xz2 f14934;

                        {
                            this.f14934 = this;
                        }

                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                            int i62 = i6;
                            UserScript userScript = this.f14934.f16464;
                            if (i62 != 0) {
                                userScript.setShowToastWhenDownloading(z2);
                            } else {
                                userScript.setAllowDownloadWithoutConfirmation(z2);
                            }
                        }
                    });
                }
            }
        } else {
            z = false;
        }
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(z);
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccess(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setSupportMultipleWindows(false);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setUserAgentString(d43.m4524(activity, d43.m4573(activity)));
        } catch (Throwable unused) {
        }
        webView.setWebChromeClient(new vz2(materialProgressBar));
        webView.setWebViewClient(new wz2(this, materialProgressBar));
        webView.loadDataWithBaseURL(null, this.f16464.toHtml(qVar.f11923), "text/html", "UTF-8", null);
    }

    @Override // i.r
    public final void onSheetViewDestroyed(q qVar, View view) {
        WebView webView = (WebView) view.findViewById(R.id.preview);
        if (webView != null) {
            webView.stopLoading();
            webView.onPause();
            webView.clearHistory();
            webView.setVisibility(8);
            webView.removeAllViews();
            webView.destroyDrawingCache();
            webView.destroy();
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m9961() {
        q sheetContextOrNull = getSheetContextOrNull();
        View sheetView = getSheetView();
        if (sheetView == null || sheetContextOrNull == null || this.f16464 == null) {
            return;
        }
        WebView webView = (WebView) sheetView.findViewById(R.id.preview);
        if (webView != null) {
            webView.loadDataWithBaseURL(null, this.f16464.toHtml(sheetContextOrNull.f11923), "text/html", "UTF-8", null);
        }
        CheckBox checkBox = (CheckBox) sheetView.findViewById(R.id.allowDownloadWithoutConfirmation);
        CheckBox checkBox2 = (CheckBox) sheetView.findViewById(R.id.showToastOnDownload);
        if (checkBox != null) {
            checkBox.setChecked(this.f16464.isAllowDownloadWithoutConfirmation());
        }
        if (checkBox2 != null) {
            checkBox2.setChecked(this.f16464.isShowToastWhenDownloading());
        }
    }
}
