package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.bi1;
import i.ck;
import i.d43;
import i.d60;
import i.ei1;
import i.ge0;
import i.h80;
import i.hs;
import i.j80;
import i.l50;
import i.p7;
import idm.internet.download.manager.DomainPartLimitActivity;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class DomainPartLimitActivity extends MyAppCompatActivity {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ int f17619 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public j80 f17620;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ListView f17621;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public MaterialProgressBar f17622;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public MyTextView f17623;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public FloatingActionButton f17624;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String stringExtra;
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            if (intent == null) {
                stringExtra = null;
            } else {
                try {
                    stringExtra = intent.getStringExtra("result");
                } catch (Throwable unused) {
                    return;
                }
            }
            int i4 = 1;
            if (d43.m4749(stringExtra)) {
                d43.m4315(getApplicationContext(), i2 == 129 ? getString(R.string.invalid_file) : getString(R.string.invalid_path), 1);
                return;
            }
            if (i2 == 128) {
                new h80(this, this, stringExtra, 0).execute();
            } else if (i2 == 129) {
                try {
                    new hs(i4, this, this, stringExtra).execute();
                } catch (Throwable th) {
                    d43.m4315(getApplicationContext(), th.getMessage(), 1);
                }
            }
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_domain_part_limit);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f17622 = materialProgressBar;
        final int i2 = 0;
        materialProgressBar.setVisibility(0);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f17621 = (ListView) findViewById(R.id.domain_list);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.f17623 = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17624 = (FloatingActionButton) findViewById(R.id.fab);
        j80 j80Var = new j80(this, new ArrayList());
        this.f17620 = j80Var;
        this.f17621.setAdapter((ListAdapter) j80Var);
        toolbar.setTitle(getString(R.string.limit_number_of_part_for_domains));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.g80

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ DomainPartLimitActivity f5997;

            {
                this.f5997 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                DomainPartLimitActivity domainPartLimitActivity = this.f5997;
                if (i3 != 0) {
                    int i4 = DomainPartLimitActivity.f17619;
                    domainPartLimitActivity.m10506(null);
                } else {
                    int i5 = DomainPartLimitActivity.f17619;
                    try {
                        domainPartLimitActivity.finish();
                    } catch (Exception unused2) {
                    }
                }
            }
        });
        final int i3 = 1;
        this.f17624.setOnClickListener(new View.OnClickListener(this) { // from class: i.g80

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ DomainPartLimitActivity f5997;

            {
                this.f5997 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                DomainPartLimitActivity domainPartLimitActivity = this.f5997;
                if (i32 != 0) {
                    int i4 = DomainPartLimitActivity.f17619;
                    domainPartLimitActivity.m10506(null);
                } else {
                    int i5 = DomainPartLimitActivity.f17619;
                    try {
                        domainPartLimitActivity.finish();
                    } catch (Exception unused2) {
                    }
                }
            }
        });
        new d60(this, (ge0) null).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_domain_part_limit, menu);
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        p7.m8078().m8122(new i.n1(this, 13));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intent putExtra;
        int i2;
        if (menuItem.getItemId() == R.id.action_delete_all) {
            if (this.f17620.getCount() != 0) {
                new ei1(this).canceledOnTouchOutside(false).content(getString(R.string.delete_all_limits)).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new bi1(this, 28)).show();
            }
            d43.m4244(getApplicationContext(), getString(R.string.no_records_found), 1);
        } else {
            if (menuItem.getItemId() == R.id.action_export) {
                if (this.f17620.getCount() != 0) {
                    putExtra = new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140);
                    i2 = 128;
                }
                d43.m4244(getApplicationContext(), getString(R.string.no_records_found), 1);
            } else if (menuItem.getItemId() == R.id.action_import) {
                putExtra = new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor);
                i2 = 129;
            }
            startActivityForResult(putExtra, i2);
        }
        return true;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10506(DomainPartLimit domainPartLimit) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_save_domain_part_limit, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.domain);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.limit);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.use4Subdomain);
        materialEditText2.setHint(d43.m4519(getString(R.string.number_parts), ":"));
        if (domainPartLimit != null) {
            if (!d43.m4749(domainPartLimit.getDomain())) {
                materialEditText.setText(domainPartLimit.getDomain());
            }
            materialEditText2.setText(String.valueOf(domainPartLimit.getNumberOfParts()));
            checkBox.setChecked(domainPartLimit.isUseForSubDomain());
        }
        new ei1(this).cancelable(false).autoDismiss(false).title(getString(R.string.limit_number_of_part_for_domains)).customView(inflate, false).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onPositive(new ck(this, materialEditText, materialEditText2, domainPartLimit, checkBox, 3)).onNegative(new l50(9)).show();
    }
}
