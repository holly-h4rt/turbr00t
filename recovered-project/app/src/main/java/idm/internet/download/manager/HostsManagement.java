package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.utils.AdBlockRefreshEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.util.Linkify;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.turbr00t.idm.R;
import i.d43;
import i.ei1;
import i.f5;
import i.h80;
import i.hi1;
import i.hq;
import i.lx0;
import i.mz;
import i.ox0;
import i.st0;
import i.tt0;
import i.xg0;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsManagement;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class HostsManagement extends MyAppCompatActivity {

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final /* synthetic */ int f17820 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MyTextView f17821;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public View f17822;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public f5 f17823;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ListView f17824;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public MaterialProgressBar f17825;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MyTextView f17826;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public FloatingActionButton f17827;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public Toolbar f17828;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity
    public final boolean isMenuMultiLine() {
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 117 && i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (!d43.m4749(stringExtra)) {
                lx0 lx0Var = new lx0(stringExtra);
                if (lx0Var.m7014()) {
                    new h80(this, this, lx0Var, 3).execute();
                    return;
                }
            }
            d43.m4315(getApplicationContext(), getString(R.string.invalid_file), 1);
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hosts_management);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f17825 = materialProgressBar;
        final int i2 = 0;
        materialProgressBar.setVisibility(0);
        this.f17828 = (Toolbar) findViewById(R.id.toolbar);
        this.f17824 = (ListView) findViewById(R.id.hosts_list);
        MyTextView myTextView = (MyTextView) findViewById(R.id.totalCount);
        this.f17826 = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17821 = (MyTextView) findViewById(R.id.note);
        this.f17822 = findViewById(R.id.line);
        this.f17821.setText(d43.m4251(getString(R.string.hosts_note).trim(), ".").trim() + ". " + getString(R.string.hosts_note_extra, getString(R.string.my_app_name)));
        this.f17821.setTextColor(d43.m4483(getApplicationContext()));
        this.f17827 = (FloatingActionButton) findViewById(R.id.fab);
        f5 f5Var = new f5(this, new ArrayList());
        this.f17823 = f5Var;
        this.f17824.setAdapter((ListAdapter) f5Var);
        this.f17828.setTitle(getString(R.string.hosts_management));
        try {
            setSupportActionBar(this.f17828);
        } catch (Exception unused) {
        }
        this.f17828.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f17828.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.rt0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HostsManagement f13060;

            {
                this.f13060 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                HostsManagement hostsManagement = this.f13060;
                try {
                    if (i3 != 0) {
                        int i4 = HostsManagement.f17820;
                        hostsManagement.startActivityForResult(new Intent(hostsManagement.getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar).putExtra("path", d43.m4541()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar);
                    } else {
                        int i5 = HostsManagement.f17820;
                        hostsManagement.finish();
                    }
                } catch (Exception unused2) {
                }
            }
        });
        final int i3 = 1;
        this.f17827.setOnClickListener(new View.OnClickListener(this) { // from class: i.rt0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HostsManagement f13060;

            {
                this.f13060 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                HostsManagement hostsManagement = this.f13060;
                try {
                    if (i32 != 0) {
                        int i4 = HostsManagement.f17820;
                        hostsManagement.startActivityForResult(new Intent(hostsManagement.getApplicationContext(), (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar).putExtra("path", d43.m4541()), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowActionBar);
                    } else {
                        int i5 = HostsManagement.f17820;
                        hostsManagement.finish();
                    }
                } catch (Exception unused2) {
                }
            }
        });
        new tt0(this).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        String str;
        menu.clear();
        getMenuInflater().inflate(R.menu.host_management, menu);
        MenuItem findItem = menu.findItem(R.id.action_use_hosts_to_block_website);
        if (findItem != null) {
            findItem.setChecked(d43.m4567(getApplicationContext()).f11355);
        }
        MenuItem findItem2 = menu.findItem(R.id.action_disable_default_hosts_file);
        if (findItem2 != null) {
            findItem2.setChecked(d43.m4567(getApplicationContext()).f11149);
        }
        MenuItem findItem3 = menu.findItem(R.id.action_download_rebuild_hosts_auto);
        if (findItem3 != null) {
            int i2 = d43.m4567(getApplicationContext()).f11259;
            if (i2 > 0) {
                str = String.valueOf(i2);
            } else {
                str = "(" + getString(R.string.never) + ")";
            }
            findItem3.setTitle(d43.m4451(this, R.string.auto_download_rebuild_hosts_every_x_days, str));
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        try {
            BrowserApp.getBus(getApplicationContext()).m7683(new AdBlockRefreshEvent());
        } catch (Throwable unused) {
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ei1 positiveText;
        xg0 st0Var;
        Intent intent;
        if (menuItem.getItemId() == R.id.action_use_hosts_to_block_website) {
            menuItem.setChecked(!menuItem.isChecked());
            ox0 m4567 = d43.m4567(getApplicationContext());
            Context applicationContext = getApplicationContext();
            boolean isChecked = menuItem.isChecked();
            m4567.f11355 = isChecked;
            d43.m4566(applicationContext).m7591("use_hosts_to_block_website", isChecked);
            return true;
        }
        if (menuItem.getItemId() != R.id.action_disable_default_hosts_file) {
            if (menuItem.getItemId() == R.id.action_manage_whitelist) {
                intent = new Intent(this, (Class<?>) HostsWhitelistManagement.class);
            } else {
                if (menuItem.getItemId() != R.id.action_hosts_sources) {
                    if (menuItem.getItemId() == R.id.action_download_rebuild_hosts_auto) {
                        int i2 = d43.m4567(getApplicationContext()).f11259;
                        positiveText = new ei1(this).showKeyboard(false).title(getString(R.string.auto_download_rebuild_hosts_every_x_days, "n")).inputType(2).input((CharSequence) null, (CharSequence) (i2 > 0 ? String.valueOf(i2) : null), true, (hi1) new hq(29)).cancelable(false).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onPositive(new mz(this, 24));
                    } else {
                        if (menuItem.getItemId() != R.id.action_download_rebuild_hosts) {
                            if (menuItem.getItemId() == R.id.action_help) {
                                SpannableString spannableString = new SpannableString(getBoldString(R.string.note_adblock_hosts_false_positives, getString(R.string.hosts_management), getString(R.string.disable_adblocker_website), "https://www.apps2sd.info/contact"));
                                Linkify.addLinks(spannableString, 1);
                                positiveText = new ei1(this).title(R.string.information).canceledOnTouchOutside(false).content(spannableString).positiveText(R.string.action_ok);
                            }
                            return true;
                        }
                        st0Var = new st0(this, this);
                    }
                    positiveText.show();
                    return true;
                }
                intent = new Intent(this, (Class<?>) HostsSourceManagement.class);
            }
            startActivity(intent);
            return true;
        }
        menuItem.setChecked(!menuItem.isChecked());
        ox0 m45672 = d43.m4567(getApplicationContext());
        Context applicationContext2 = getApplicationContext();
        boolean isChecked2 = menuItem.isChecked();
        m45672.f11149 = isChecked2;
        d43.m4566(applicationContext2).m7591("disable_default_hosts_file", isChecked2);
        st0Var = new tt0(this);
        st0Var.execute();
        return true;
    }
}
