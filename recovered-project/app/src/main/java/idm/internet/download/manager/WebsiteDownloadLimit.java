package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.c53;
import i.d43;
import i.d60;
import i.ei1;
import i.ge0;
import i.ht2;
import i.mg1;
import i.p7;
import i.pa3;
import i.rz0;
import i.ti;
import i.y93;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class WebsiteDownloadLimit extends MyAppCompatActivity {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f18038 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MyTextView f18039;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public mg1 f18040;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Toolbar f18041;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ListView f18042;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public FloatingActionButton f18043;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MaterialProgressBar f18044;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_website_limit);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f18044 = materialProgressBar;
        materialProgressBar.setVisibility(0);
        this.f18041 = (Toolbar) findViewById(R.id.toolbar);
        this.f18042 = (ListView) findViewById(R.id.website_list);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.f18039 = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.f18043 = (FloatingActionButton) findViewById(R.id.fab);
        mg1 mg1Var = new mg1(this, new ArrayList(), 2);
        this.f18040 = mg1Var;
        this.f18042.setAdapter((ListAdapter) mg1Var);
        this.f18041.setTitle(getString(R.string.website_concurrent_limit));
        try {
            setSupportActionBar(this.f18041);
        } catch (Exception unused) {
        }
        this.f18041.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f18041.setNavigationOnClickListener(new pa3(this, 0));
        this.f18043.setOnClickListener(new pa3(this, 1));
        new d60(this, (ge0) null).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_passwords, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(menu.findItem(R.id.action_delete_all), m7873.intValue());
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        p7.m8078().m8122(new ht2(this, 6));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_delete_all) {
            if (this.f18040.getCount() == 0) {
                d43.m4244(getApplicationContext(), getString(R.string.no_records_found), 1);
            } else {
                new ei1(this).canceledOnTouchOutside(false).content(getString(R.string.delete_all_limits)).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new y93(this, 5)).show();
            }
        }
        return true;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10842(WebsiteLimit websiteLimit) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_save_website_limit, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.website);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.limit);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.download_link);
        CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.referel_link);
        if (websiteLimit != null) {
            if (!d43.m4749(websiteLimit.getDomain())) {
                materialEditText.setText(websiteLimit.getDomain());
            }
            materialEditText2.setText(String.valueOf(websiteLimit.getLimit()));
            checkBox.setChecked(websiteLimit.isDownloadLink());
            checkBox2.setChecked(websiteLimit.isRefererLink());
        }
        new ei1(this).cancelable(false).autoDismiss(false).title(getString(R.string.save_download_limit)).customView(inflate, false).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onPositive(new ti((MyAppCompatActivity) this, (Object) materialEditText, (Object) materialEditText2, (Object) websiteLimit, (Object) checkBox, (Object) checkBox2, 12)).onNegative(new c53(14)).show();
    }
}
