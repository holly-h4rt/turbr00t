package i;

import acr.browser.lightning.activity.GrabberActivity;
import acr.browser.lightning.utils.DataHolder;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.EditText;
import com.aspsine.multithreaddownload.StringPair;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class yc1 implements y2, li1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16695;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f16696;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ EditText f16697;

    public /* synthetic */ yc1(MainActivity mainActivity, EditText editText, int i2) {
        this.f16695 = i2;
        this.f16696 = mainActivity;
        this.f16697 = editText;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        int i4 = MainActivity.f17890;
        if (i2 != 145) {
            return false;
        }
        if (i3 == -1) {
            String stringExtra = intent.getStringExtra("result");
            if (!TextUtils.isEmpty(stringExtra)) {
                new h80(this.f16696, stringExtra, this.f16697).execute();
            }
        }
        return true;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        Intent addFlags;
        int i2;
        int i3 = this.f16695;
        EditText editText = this.f16697;
        MainActivity mainActivity = this.f16696;
        if (i3 != 1) {
            int i4 = MainActivity.f17890;
            AbstractCollection<String> m4603 = d43.m4603(editText.getText().toString().trim(), true, true, false, null);
            if (m4603.size() <= 0) {
                editText.setError(mainActivity.getString(R.string.no_link_found));
                mi1Var.dismiss();
            }
            ArrayList arrayList = new ArrayList(m4603.size());
            HashSet hashSet = new HashSet(m4603.size());
            for (String str : m4603) {
                if (!hashSet.contains(str)) {
                    hashSet.add(str);
                    arrayList.add(new StringPair(str));
                }
            }
            addFlags = new Intent(mainActivity, (Class<?>) GrabberActivity.class).putExtra("extra_download_info_uuid", DataHolder.getInstance().save(UUID.randomUUID().toString(), arrayList)).putExtra("proxy", d43.m4567(mainActivity.getApplicationContext()).f11258);
            i2 = 135;
        } else {
            int i5 = MainActivity.f17890;
            AbstractCollection m46032 = d43.m4603(editText.getText().toString().trim(), true, true, false, null);
            if (m46032.size() <= 0) {
                editText.setError(mainActivity.getString(R.string.no_link_found));
                return;
            }
            ArrayList arrayList2 = new ArrayList(m46032.size());
            Iterator it = m46032.iterator();
            while (it.hasNext()) {
                arrayList2.add(new StringPair((String) it.next()));
            }
            m46032.clear();
            addFlags = new Intent(mainActivity.getApplicationContext(), (Class<?>) rz0.m8960(mainActivity.getApplicationContext(), false)).putExtra("reordered", true).putExtra("extra_called_from_within_app", true).putExtra("extra_url_title_list", arrayList2).addFlags(131072);
            i2 = me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedHeightMajor;
        }
        mainActivity.startActivityForResult(addFlags, i2);
        mi1Var.dismiss();
    }
}
