package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.util.Credential;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ao1;
import i.d43;
import i.d60;
import i.ed1;
import i.ei1;
import i.ge0;
import i.ma;
import i.mg1;
import i.p7;
import i.rz0;
import i.ym0;
import i.za2;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SavedPasswords extends MyAppCompatActivity {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final /* synthetic */ int f17984 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public MyTextView f17985;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public mg1 f17986;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Toolbar f17987;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public ListView f17988;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public FloatingActionButton f17989;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MaterialProgressBar f17990;

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_saved_passwords);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f17990 = materialProgressBar;
        materialProgressBar.setVisibility(0);
        this.f17987 = (Toolbar) findViewById(R.id.toolbar);
        this.f17988 = (ListView) findViewById(R.id.password_list);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.f17985 = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        ((TextView) findViewById(R.id.note_password_manger)).setTextColor(d43.m4483(getApplicationContext()));
        this.f17989 = (FloatingActionButton) findViewById(R.id.fab);
        mg1 mg1Var = new mg1(this, new ArrayList(), 1);
        this.f17986 = mg1Var;
        this.f17988.setAdapter((ListAdapter) mg1Var);
        this.f17987.setTitle(getString(R.string.saved_passwords));
        try {
            setSupportActionBar(this.f17987);
        } catch (Exception unused) {
        }
        this.f17987.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f17987.setNavigationOnClickListener(new za2(this, 0));
        this.f17989.setOnClickListener(new za2(this, 1));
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
        p7.m8078().m8122(new ym0(this, 20));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_delete_all) {
            if (this.f17986.getCount() == 0) {
                d43.m4244(getApplicationContext(), getString(R.string.no_records_found), 1);
            } else {
                new ei1(this).canceledOnTouchOutside(false).content(getString(R.string.delete_all_passwords)).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new ed1(this, 15)).show();
            }
        }
        return true;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10827(Credential credential) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_save_password, (ViewGroup) null);
        MaterialEditText materialEditText = (MaterialEditText) inflate.findViewById(R.id.website);
        MaterialEditText materialEditText2 = (MaterialEditText) inflate.findViewById(R.id.username);
        MaterialEditText materialEditText3 = (MaterialEditText) inflate.findViewById(R.id.password);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.use4Subdomain);
        if (credential != null) {
            if (!d43.m4749(credential.getDomain())) {
                materialEditText.setText(credential.getDomain());
            }
            if (!d43.m4749(credential.getUsername())) {
                materialEditText2.setText(credential.getUsername());
            }
            if (!d43.m4749(credential.getPassword())) {
                materialEditText3.setText(credential.getPassword());
            }
            checkBox.setChecked(credential.isUse4SubDomain());
        }
        new ei1(this).cancelable(false).autoDismiss(false).title(getString(R.string.save_password)).customView(inflate, false).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onPositive(new ma(this, materialEditText, materialEditText2, materialEditText3, checkBox, credential)).onNegative(new ao1(29)).show();
    }
}
