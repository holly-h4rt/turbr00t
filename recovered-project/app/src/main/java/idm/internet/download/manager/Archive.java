package idm.internet.download.manager;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.activity.ReadingActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.WebArchive;
import com.rengwuxian.materialedittext.ERecyclerView;
import com.turbr00t.idm.R;
import i.a9;
import i.bi1;
import i.c5;
import i.c9;
import i.d43;
import i.ei1;
import i.g9;
import i.hi1;
import i.k9;
import i.l9;
import i.li1;
import i.lx0;
import i.n2;
import i.n9;
import i.p7;
import i.rz0;
import i.vs1;
import idm.internet.download.manager.Archive;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class Archive extends MyAppCompatActivity {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ int f17556 = 0;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ConcurrentHashMap f17557 = new ConcurrentHashMap();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public Toolbar f17558;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public MaterialProgressBar f17559;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public k9 f17560;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public MyTextView f17561;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static void m10476(int i2, final int i3, final WebArchive webArchive, final Archive archive) {
        ei1 negativeText;
        li1 li1Var;
        final int i4 = 1;
        final int i5 = 0;
        try {
            if (i2 == R.id.action_edit) {
                negativeText = new ei1(archive).showKeyboard(false).title(archive.getString(R.string.edit_title) + "!").input((CharSequence) archive.getString(R.string.hint_title), (CharSequence) webArchive.getTitle(), false, (hi1) new c5(6)).inputMatchParent(true).positiveText(archive.getString(R.string.action_save)).negativeText(archive.getString(R.string.action_cancel));
                li1Var = new li1() { // from class: i.b9
                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        e9 e9Var;
                        if (i5 != 0) {
                            int i6 = Archive.f17556;
                            e9Var = new e9(archive, mi1Var, webArchive, i3, mi1Var, 1);
                        } else {
                            int i7 = Archive.f17556;
                            String trim = mi1Var.f9660.getText().toString().trim();
                            WebArchive webArchive2 = webArchive;
                            webArchive2.setTitle(trim);
                            e9Var = new e9(archive, mi1Var, webArchive2, i3, mi1Var, 0);
                        }
                        e9Var.execute();
                    }
                };
            } else {
                if (i2 == R.id.action_view) {
                    archive.m10480(webArchive);
                    return;
                }
                if (i2 == R.id.action_view_browser) {
                    archive.m10479(new a9(archive, i4), new StringPair(webArchive.getPath()));
                    return;
                }
                if (i2 == R.id.action_view_live) {
                    archive.startActivityForResult(new Intent(archive.getApplicationContext(), (Class<?>) rz0.m8960(archive.getApplicationContext(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).setData(Uri.parse(webArchive.getUrl())), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
                    return;
                }
                if (i2 == R.id.action_reading_mode) {
                    Intent intent = new Intent(archive, (Class<?>) ReadingActivity.class);
                    intent.putExtra("ReadingUrl", webArchive.getUrl());
                    archive.startActivity(intent);
                    return;
                } else if (i2 == R.id.action_share) {
                    d43.m4236(archive, archive.getString(R.string.action_share), null, webArchive.getPath());
                    return;
                } else {
                    if (i2 != R.id.action_delete) {
                        return;
                    }
                    negativeText = new ei1(archive).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.delete_record).positiveText(archive.getString(R.string.action_yes)).negativeText(archive.getString(R.string.action_no));
                    li1Var = new li1() { // from class: i.b9
                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            e9 e9Var;
                            if (i4 != 0) {
                                int i6 = Archive.f17556;
                                e9Var = new e9(archive, mi1Var, webArchive, i3, mi1Var, 1);
                            } else {
                                int i7 = Archive.f17556;
                                String trim = mi1Var.f9660.getText().toString().trim();
                                WebArchive webArchive2 = webArchive;
                                webArchive2.setTitle(trim);
                                e9Var = new e9(archive, mi1Var, webArchive2, i3, mi1Var, 0);
                            }
                            e9Var.execute();
                        }
                    };
                }
            }
            negativeText.onPositive(li1Var).show();
        } catch (Throwable th) {
            d43.m4243(archive, th);
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m10477(Archive archive) {
        k9 k9Var;
        if (archive.f17558 == null || (k9Var = archive.f17560) == null) {
            return;
        }
        boolean z = ((LinkedHashMap) k9Var.f8278).size() > 0;
        Menu menu = archive.f17558.getMenu();
        MenuItem findItem = menu.findItem(R.id.action_select_all);
        MenuItem findItem2 = menu.findItem(R.id.action_delete);
        MenuItem findItem3 = menu.findItem(R.id.action_view_browser);
        MenuItem findItem4 = menu.findItem(R.id.action_view_live);
        MenuItem findItem5 = menu.findItem(R.id.action_reading_mode);
        menu.findItem(R.id.action_share);
        if (findItem != null) {
            findItem.setVisible(z);
        }
        if (findItem2 != null) {
            findItem2.setVisible(z);
        }
        if (findItem3 != null) {
            findItem3.setVisible(z);
        }
        if (findItem4 != null) {
            findItem4.setVisible(z);
        }
        if (findItem5 != null) {
            findItem5.setVisible(((LinkedHashMap) archive.f17560.f8278).size() == 1);
        }
        archive.f17558.setTitle(z ? archive.getString(R.string.x_selected, Integer.valueOf(((LinkedHashMap) archive.f17560.f8278).size())) : archive.getString(R.string.saved_pages));
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10478(Archive archive, String str) {
        try {
            if (d43.m4749(str)) {
                return;
            }
            new lx0(str).m7000();
        } catch (Throwable unused) {
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 120) {
            new l9(this, 0).execute();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public final void onBackPressed() {
        if (((LinkedHashMap) this.f17560.f8278).size() > 0) {
            this.f17560.clearSelection();
        } else {
            super.onBackPressed();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_archive);
        MaterialProgressBar materialProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.f17559 = materialProgressBar;
        int i2 = 0;
        materialProgressBar.setVisibility(0);
        this.f17558 = (Toolbar) findViewById(R.id.toolbar);
        ERecyclerView eRecyclerView = (ERecyclerView) findViewById(R.id.archive_list);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.f17561 = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.f17560 = new k9(this, new ArrayList());
        eRecyclerView.setLayoutManager(new LinearLayoutManager());
        eRecyclerView.setItemAnimator(null);
        eRecyclerView.setAdapter(this.f17560);
        this.f17558.setTitle(getString(R.string.saved_pages));
        try {
            setSupportActionBar(this.f17558);
        } catch (Exception unused) {
        }
        this.f17558.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.f17558.setNavigationOnClickListener(new n2(this, 2));
        new l9(this, i2).execute();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_saved_pages, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, menu.findItem(R.id.action_select_all), menu, R.id.action_delete), m7873.intValue());
        }
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (this.f17557.size() > 0) {
            p7.m8078().m8122(new i.n1(this, 2));
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int i2;
        try {
            i2 = 0;
        } catch (Throwable th) {
            d43.m4243(this, th);
        }
        if (menuItem.getItemId() == R.id.action_select_all) {
            k9 k9Var = this.f17560;
            ArrayList arrayList = (ArrayList) k9Var.f8276;
            LinkedHashMap linkedHashMap = (LinkedHashMap) k9Var.f8278;
            linkedHashMap.clear();
            while (i2 < arrayList.size()) {
                WebArchive webArchive = (WebArchive) arrayList.get(i2);
                linkedHashMap.put(Integer.valueOf(webArchive.getId()), webArchive);
                i2++;
            }
            k9Var.notifyDataSetChanged();
            m10477((Archive) k9Var.f8277);
            return true;
        }
        if (menuItem.getItemId() == R.id.action_delete) {
            new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_delete_selected_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new bi1(this, 2)).show();
            return true;
        }
        if (menuItem.getItemId() == R.id.action_view_browser) {
            ArrayList arrayList2 = new ArrayList(((LinkedHashMap) this.f17560.f8278).size());
            for (WebArchive webArchive2 : ((LinkedHashMap) this.f17560.f8278).values()) {
                arrayList2.add(new StringPair(webArchive2.getPath(), webArchive2.getTitle()));
            }
            m10479(new a9(this, i2), (StringPair[]) arrayList2.toArray(new StringPair[0]));
            return true;
        }
        if (menuItem.getItemId() == R.id.action_view_live) {
            ArrayList arrayList3 = new ArrayList(((LinkedHashMap) this.f17560.f8278).size());
            for (WebArchive webArchive3 : ((LinkedHashMap) this.f17560.f8278).values()) {
                arrayList3.add(new StringPair(webArchive3.getUrl(), webArchive3.getTitle()));
            }
            startActivityForResult(new Intent(getApplicationContext(), (Class<?>) rz0.m8960(getApplicationContext(), false)).putExtra("reordered", true).addFlags(131072).putExtra("extra_called_from_within_app", true).putExtra("extra_url_title_list", arrayList3), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor);
        } else {
            if (menuItem.getItemId() != R.id.action_reading_mode) {
                if (menuItem.getItemId() == R.id.action_share) {
                    if (((LinkedHashMap) this.f17560.f8278).size() == 1) {
                        d43.m4236(this, getString(R.string.action_share), null, ((WebArchive) ((LinkedHashMap) this.f17560.f8278).values().iterator().next()).getPath());
                    } else if (((LinkedHashMap) this.f17560.f8278).size() > 1) {
                        ArrayList arrayList4 = new ArrayList(((LinkedHashMap) this.f17560.f8278).size());
                        Iterator it = ((LinkedHashMap) this.f17560.f8278).values().iterator();
                        while (it.hasNext()) {
                            arrayList4.add(((WebArchive) it.next()).getPath());
                        }
                        d43.m4306(this, getString(R.string.action_share), arrayList4);
                    }
                }
                return true;
            }
            if (((LinkedHashMap) this.f17560.f8278).size() > 0) {
                WebArchive webArchive4 = (WebArchive) ((LinkedHashMap) this.f17560.f8278).values().iterator().next();
                Intent intent = new Intent(this, (Class<?>) ReadingActivity.class);
                intent.putExtra("ReadingUrl", webArchive4.getUrl());
                startActivity(intent);
            }
        }
        this.f17560.clearSelection();
        return true;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final synchronized void m10479(n9 n9Var, StringPair... stringPairArr) {
        Throwable th;
        try {
            try {
                new g9(this, this, stringPairArr, n9Var, 0).execute();
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10480(WebArchive webArchive) {
        try {
            m10479(new c9(this, webArchive, 0), new StringPair(webArchive.getPath()));
        } catch (Throwable th) {
            new ei1(this).title(getString(R.string.title_error) + "!").content(th.getMessage()).positiveText(getString(R.string.action_ok)).show();
        }
    }
}
