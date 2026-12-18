package i;

import acr.browser.lightning.view.BookmarksWriter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.firebase.messaging.Constants;
import com.turbr00t.idm.R;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rh2 extends r {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f12925;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String f12926;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final qh2 f12927;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f12928;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final String f12929;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final String f12930;

    public rh2(JSONObject jSONObject, qh2 qh2Var) {
        this.f12927 = qh2Var;
        this.f12928 = jSONObject.optString("id");
        this.f12930 = d43.m4429(jSONObject.optString(BookmarksWriter.TITLE), jSONObject.optString("url"));
        this.f12929 = jSONObject.optString("url");
        this.f12925 = jSONObject.optString(Constants.ScionAnalytics.PARAM_SOURCE);
        this.f12926 = jSONObject.optString("topic");
    }

    @Override // i.r
    public final void configureSheet(p pVar) {
        pVar.f11425 = false;
        pVar.f11426 = false;
        pVar.f11423 = 24;
    }

    @Override // i.r
    public final View onCreateSheetView(q qVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.bottom_sheet_start_page_news_options, (ViewGroup) null, false);
    }

    @Override // i.r
    public final void onSheetViewCreated(q qVar, View view) {
        view.setBackground(createTopRoundedDrawable(getSheetColors().f9275, 24));
        final int i2 = 0;
        m8833(view, R.id.startPageNewsOpenNewTabRow, R.id.startPageNewsOpenNewTabLabel, new Runnable(this) { // from class: i.ph2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ rh2 f11701;

            {
                this.f11701 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                qh2 qh2Var;
                boolean z;
                qh2 qh2Var2;
                String str;
                String str2;
                String str3;
                String str4;
                int i3 = i2;
                rh2 rh2Var = this.f11701;
                if (i3 != 0) {
                    z = true;
                    if (i3 == 1) {
                        rh2Var.f12927.onPreview(rh2Var.f12929);
                        return;
                    }
                    if (i3 != 2) {
                        if (i3 == 3) {
                            rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                            return;
                        }
                        if (i3 == 4) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "hide";
                        } else if (i3 != 5) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                        } else {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "topic";
                        }
                        qh2Var2.onFeedback(str4, str, str2, str3);
                        return;
                    }
                    qh2Var = rh2Var.f12927;
                } else {
                    qh2Var = rh2Var.f12927;
                    z = false;
                }
                qh2Var.onOpen(rh2Var.f12929, z);
            }
        });
        final int i3 = 1;
        m8833(view, R.id.startPageNewsPreviewRow, R.id.startPageNewsPreviewLabel, new Runnable(this) { // from class: i.ph2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ rh2 f11701;

            {
                this.f11701 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                qh2 qh2Var;
                boolean z;
                qh2 qh2Var2;
                String str;
                String str2;
                String str3;
                String str4;
                int i32 = i3;
                rh2 rh2Var = this.f11701;
                if (i32 != 0) {
                    z = true;
                    if (i32 == 1) {
                        rh2Var.f12927.onPreview(rh2Var.f12929);
                        return;
                    }
                    if (i32 != 2) {
                        if (i32 == 3) {
                            rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                            return;
                        }
                        if (i32 == 4) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "hide";
                        } else if (i32 != 5) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                        } else {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "topic";
                        }
                        qh2Var2.onFeedback(str4, str, str2, str3);
                        return;
                    }
                    qh2Var = rh2Var.f12927;
                } else {
                    qh2Var = rh2Var.f12927;
                    z = false;
                }
                qh2Var.onOpen(rh2Var.f12929, z);
            }
        });
        final int i4 = 2;
        m8833(view, R.id.startPageNewsOpenIncognitoRow, R.id.startPageNewsOpenIncognitoLabel, new Runnable(this) { // from class: i.ph2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ rh2 f11701;

            {
                this.f11701 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                qh2 qh2Var;
                boolean z;
                qh2 qh2Var2;
                String str;
                String str2;
                String str3;
                String str4;
                int i32 = i4;
                rh2 rh2Var = this.f11701;
                if (i32 != 0) {
                    z = true;
                    if (i32 == 1) {
                        rh2Var.f12927.onPreview(rh2Var.f12929);
                        return;
                    }
                    if (i32 != 2) {
                        if (i32 == 3) {
                            rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                            return;
                        }
                        if (i32 == 4) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "hide";
                        } else if (i32 != 5) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                        } else {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "topic";
                        }
                        qh2Var2.onFeedback(str4, str, str2, str3);
                        return;
                    }
                    qh2Var = rh2Var.f12927;
                } else {
                    qh2Var = rh2Var.f12927;
                    z = false;
                }
                qh2Var.onOpen(rh2Var.f12929, z);
            }
        });
        final int i5 = 3;
        m8833(view, R.id.startPageNewsShareRow, R.id.startPageNewsShareLabel, new Runnable(this) { // from class: i.ph2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ rh2 f11701;

            {
                this.f11701 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                qh2 qh2Var;
                boolean z;
                qh2 qh2Var2;
                String str;
                String str2;
                String str3;
                String str4;
                int i32 = i5;
                rh2 rh2Var = this.f11701;
                if (i32 != 0) {
                    z = true;
                    if (i32 == 1) {
                        rh2Var.f12927.onPreview(rh2Var.f12929);
                        return;
                    }
                    if (i32 != 2) {
                        if (i32 == 3) {
                            rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                            return;
                        }
                        if (i32 == 4) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "hide";
                        } else if (i32 != 5) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                        } else {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "topic";
                        }
                        qh2Var2.onFeedback(str4, str, str2, str3);
                        return;
                    }
                    qh2Var = rh2Var.f12927;
                } else {
                    qh2Var = rh2Var.f12927;
                    z = false;
                }
                qh2Var.onOpen(rh2Var.f12929, z);
            }
        });
        final int i6 = 4;
        m8833(view, R.id.startPageNewsHideRow, R.id.startPageNewsHideLabel, new Runnable(this) { // from class: i.ph2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ rh2 f11701;

            {
                this.f11701 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                qh2 qh2Var;
                boolean z;
                qh2 qh2Var2;
                String str;
                String str2;
                String str3;
                String str4;
                int i32 = i6;
                rh2 rh2Var = this.f11701;
                if (i32 != 0) {
                    z = true;
                    if (i32 == 1) {
                        rh2Var.f12927.onPreview(rh2Var.f12929);
                        return;
                    }
                    if (i32 != 2) {
                        if (i32 == 3) {
                            rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                            return;
                        }
                        if (i32 == 4) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "hide";
                        } else if (i32 != 5) {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                        } else {
                            qh2Var2 = rh2Var.f12927;
                            str = rh2Var.f12928;
                            str2 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "topic";
                        }
                        qh2Var2.onFeedback(str4, str, str2, str3);
                        return;
                    }
                    qh2Var = rh2Var.f12927;
                } else {
                    qh2Var = rh2Var.f12927;
                    z = false;
                }
                qh2Var.onOpen(rh2Var.f12929, z);
            }
        });
        View findViewById = view.findViewById(R.id.startPageNewsTopicRow);
        String str = this.f12926;
        if (TextUtils.isEmpty(str)) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
            final int i7 = 5;
            m8833(view, R.id.startPageNewsTopicRow, R.id.startPageNewsTopicLabel, new Runnable(this) { // from class: i.ph2

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ rh2 f11701;

                {
                    this.f11701 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    qh2 qh2Var;
                    boolean z;
                    qh2 qh2Var2;
                    String str2;
                    String str22;
                    String str3;
                    String str4;
                    int i32 = i7;
                    rh2 rh2Var = this.f11701;
                    if (i32 != 0) {
                        z = true;
                        if (i32 == 1) {
                            rh2Var.f12927.onPreview(rh2Var.f12929);
                            return;
                        }
                        if (i32 != 2) {
                            if (i32 == 3) {
                                rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                                return;
                            }
                            if (i32 == 4) {
                                qh2Var2 = rh2Var.f12927;
                                str2 = rh2Var.f12928;
                                str22 = rh2Var.f12925;
                                str3 = rh2Var.f12926;
                                str4 = "hide";
                            } else if (i32 != 5) {
                                qh2Var2 = rh2Var.f12927;
                                str2 = rh2Var.f12928;
                                str22 = rh2Var.f12925;
                                str3 = rh2Var.f12926;
                                str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                            } else {
                                qh2Var2 = rh2Var.f12927;
                                str2 = rh2Var.f12928;
                                str22 = rh2Var.f12925;
                                str3 = rh2Var.f12926;
                                str4 = "topic";
                            }
                            qh2Var2.onFeedback(str4, str2, str22, str3);
                            return;
                        }
                        qh2Var = rh2Var.f12927;
                    } else {
                        qh2Var = rh2Var.f12927;
                        z = false;
                    }
                    qh2Var.onOpen(rh2Var.f12929, z);
                }
            });
            ((TextView) view.findViewById(R.id.startPageNewsTopicLabel)).setText(m8834(R.string.start_page_news_not_interested, str));
        }
        View findViewById2 = view.findViewById(R.id.startPageNewsSourceRow);
        String str2 = this.f12925;
        if (TextUtils.isEmpty(str2)) {
            findViewById2.setVisibility(8);
            return;
        }
        findViewById2.setVisibility(0);
        final int i8 = 6;
        m8833(view, R.id.startPageNewsSourceRow, R.id.startPageNewsSourceLabel, new Runnable(this) { // from class: i.ph2

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ rh2 f11701;

            {
                this.f11701 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                qh2 qh2Var;
                boolean z;
                qh2 qh2Var2;
                String str22;
                String str222;
                String str3;
                String str4;
                int i32 = i8;
                rh2 rh2Var = this.f11701;
                if (i32 != 0) {
                    z = true;
                    if (i32 == 1) {
                        rh2Var.f12927.onPreview(rh2Var.f12929);
                        return;
                    }
                    if (i32 != 2) {
                        if (i32 == 3) {
                            rh2Var.f12927.onShare(rh2Var.f12929, rh2Var.f12930);
                            return;
                        }
                        if (i32 == 4) {
                            qh2Var2 = rh2Var.f12927;
                            str22 = rh2Var.f12928;
                            str222 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "hide";
                        } else if (i32 != 5) {
                            qh2Var2 = rh2Var.f12927;
                            str22 = rh2Var.f12928;
                            str222 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = Constants.ScionAnalytics.PARAM_SOURCE;
                        } else {
                            qh2Var2 = rh2Var.f12927;
                            str22 = rh2Var.f12928;
                            str222 = rh2Var.f12925;
                            str3 = rh2Var.f12926;
                            str4 = "topic";
                        }
                        qh2Var2.onFeedback(str4, str22, str222, str3);
                        return;
                    }
                    qh2Var = rh2Var.f12927;
                } else {
                    qh2Var = rh2Var.f12927;
                    z = false;
                }
                qh2Var.onOpen(rh2Var.f12929, z);
            }
        });
        ((TextView) view.findViewById(R.id.startPageNewsSourceLabel)).setText(m8834(R.string.start_page_news_dont_show_source, str2));
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m8833(View view, int i2, int i3, Runnable runnable) {
        View findViewById = view.findViewById(i2);
        ((TextView) findViewById.findViewById(i3)).setTextColor(getSheetColors().f9273);
        findViewById.setOnClickListener(new r60(29, this, runnable));
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final SpannableString m8834(int i2, String str) {
        String string = getString(i2, str);
        SpannableString spannableString = new SpannableString(string);
        int indexOf = string.indexOf(str);
        if (indexOf >= 0) {
            spannableString.setSpan(new StyleSpan(1), indexOf, str.length() + indexOf, 33);
        }
        return spannableString;
    }
}
