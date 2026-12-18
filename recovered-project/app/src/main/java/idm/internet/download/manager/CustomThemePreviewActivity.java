package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.turbr00t.idm.R;
import i.bz;
import i.d43;
import i.rz0;
import idm.internet.download.manager.CustomThemePreviewActivity;
import idm.internet.download.manager.DownloadedTheme;
import java.util.regex.Matcher;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CustomThemePreviewActivity extends MyAppCompatActivity {

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final /* synthetic */ int f17605 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public TextView f17606;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public TextView f17607;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public TextView f17608;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public MaterialProgressBar f17609;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public FloatingActionButton f17610;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public TextView f17611;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public TextView f17612;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public View f17613;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public DownloadedTheme f17614;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public ImageView f17615;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public bz f17616;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public TextView f17617;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public TextView f17618;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int m4499;
        super.onCreate(bundle);
        setContentView(R.layout.activity_custom_theme_preview);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f17609 = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f17613 = findViewById(R.id.content_layout);
        this.f17610 = (FloatingActionButton) findViewById(R.id.fab);
        this.f17612 = (TextView) findViewById(R.id.type);
        this.f17611 = (TextView) findViewById(R.id.date);
        this.f17606 = (TextView) findViewById(R.id.download_count);
        this.f17607 = (TextView) findViewById(R.id.title);
        this.f17608 = (TextView) findViewById(R.id.description);
        this.f17617 = (TextView) findViewById(R.id.author);
        this.f17618 = (TextView) findViewById(R.id.url);
        this.f17615 = (ImageView) findViewById(R.id.preview);
        toolbar.setTitle(R.string.custom_theme_preview);
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.az

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ CustomThemePreviewActivity f2911;

            {
                this.f2911 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                CustomThemePreviewActivity customThemePreviewActivity = this.f2911;
                if (i3 == 0) {
                    int i4 = CustomThemePreviewActivity.f17605;
                    try {
                        customThemePreviewActivity.finish();
                    } catch (Exception unused2) {
                    }
                } else {
                    if (i3 != 1) {
                        if (customThemePreviewActivity.f17614 != null) {
                            new ei1(customThemePreviewActivity).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_apply_theme).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new bi1(customThemePreviewActivity, 24)).show();
                            return;
                        } else {
                            d43.m4315(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.no_themes_found), 1);
                            customThemePreviewActivity.finish();
                            return;
                        }
                    }
                    DownloadedTheme downloadedTheme = customThemePreviewActivity.f17614;
                    if (downloadedTheme != null) {
                        if (d43.m4371(customThemePreviewActivity, downloadedTheme.getUrl(), false)) {
                            d43.m4244(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.message_link_copied), 1);
                        } else {
                            d43.m4315(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.unable_to_copy_text), 1);
                        }
                    }
                }
            }
        });
        final int i3 = 1;
        this.f17618.setOnClickListener(new View.OnClickListener(this) { // from class: i.az

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ CustomThemePreviewActivity f2911;

            {
                this.f2911 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                CustomThemePreviewActivity customThemePreviewActivity = this.f2911;
                if (i32 == 0) {
                    int i4 = CustomThemePreviewActivity.f17605;
                    try {
                        customThemePreviewActivity.finish();
                    } catch (Exception unused2) {
                    }
                } else {
                    if (i32 != 1) {
                        if (customThemePreviewActivity.f17614 != null) {
                            new ei1(customThemePreviewActivity).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_apply_theme).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new bi1(customThemePreviewActivity, 24)).show();
                            return;
                        } else {
                            d43.m4315(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.no_themes_found), 1);
                            customThemePreviewActivity.finish();
                            return;
                        }
                    }
                    DownloadedTheme downloadedTheme = customThemePreviewActivity.f17614;
                    if (downloadedTheme != null) {
                        if (d43.m4371(customThemePreviewActivity, downloadedTheme.getUrl(), false)) {
                            d43.m4244(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.message_link_copied), 1);
                        } else {
                            d43.m4315(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.unable_to_copy_text), 1);
                        }
                    }
                }
            }
        });
        final int i4 = 2;
        this.f17610.setOnClickListener(new View.OnClickListener(this) { // from class: i.az

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ CustomThemePreviewActivity f2911;

            {
                this.f2911 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i4;
                CustomThemePreviewActivity customThemePreviewActivity = this.f2911;
                if (i32 == 0) {
                    int i42 = CustomThemePreviewActivity.f17605;
                    try {
                        customThemePreviewActivity.finish();
                    } catch (Exception unused2) {
                    }
                } else {
                    if (i32 != 1) {
                        if (customThemePreviewActivity.f17614 != null) {
                            new ei1(customThemePreviewActivity).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_apply_theme).positiveText(R.string.action_yes).negativeText(R.string.action_no).onPositive(new bi1(customThemePreviewActivity, 24)).show();
                            return;
                        } else {
                            d43.m4315(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.no_themes_found), 1);
                            customThemePreviewActivity.finish();
                            return;
                        }
                    }
                    DownloadedTheme downloadedTheme = customThemePreviewActivity.f17614;
                    if (downloadedTheme != null) {
                        if (d43.m4371(customThemePreviewActivity, downloadedTheme.getUrl(), false)) {
                            d43.m4244(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.message_link_copied), 1);
                        } else {
                            d43.m4315(customThemePreviewActivity, customThemePreviewActivity.getString(R.string.unable_to_copy_text), 1);
                        }
                    }
                }
            }
        });
        Uri data = getIntent() != null ? getIntent().getData() : null;
        String uri = data != null ? data.toString() : null;
        if (!TextUtils.isEmpty(uri)) {
            Matcher matcher = d43.f4087.matcher(uri);
            if (matcher.find() && (m4499 = d43.m4499(0, matcher.group(4))) > 0) {
                bz bzVar = new bz(this, m4499);
                this.f17616 = bzVar;
                bzVar.execute();
                return;
            }
        }
        d43.m4315(this, getString(R.string.no_link_found), 1);
        finish();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        try {
            bz bzVar = this.f17616;
            if (bzVar != null) {
                bzVar.cancel();
            }
        } catch (Throwable unused) {
        }
        super.onDestroy();
        if ((rz0.f13213.get() > 0 || rz0.f13206) && !isTaskRoot()) {
            return;
        }
        try {
            if (rz0.m9012(getApplicationContext())) {
                rz0.m9082(getApplicationContext(), new Intent(getApplicationContext(), (Class<?>) DownloadService.class).setAction("com.turbr00t.idm:action_main_app_stopped"));
            }
        } catch (Exception unused2) {
        }
    }
}
