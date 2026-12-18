package i;

import android.content.Intent;
import android.text.TextUtils;
import com.rengwuxian.materialedittext.MaterialEditText;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class dk1 implements li1, y2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ jk1 f4511;

    public /* synthetic */ dk1(jk1 jk1Var) {
        this.f4511 = jk1Var;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        if (i2 != 123) {
            return false;
        }
        if (i3 != -1) {
            return true;
        }
        String stringExtra = intent.getStringExtra("result");
        if (TextUtils.isEmpty(stringExtra)) {
            return true;
        }
        MaterialEditText materialEditText = this.f4511.f7865;
        if (materialEditText != null) {
            materialEditText.setEnabled(true);
            materialEditText.setText(stringExtra);
            materialEditText.setSelection(materialEditText.length());
        }
        t80.m9252().m9257().m7348(stringExtra);
        return true;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int m7286 = mi1Var.m7286();
        if (m7286 < 0 || m7286 > 3) {
            return;
        }
        jk1 jk1Var = this.f4511;
        if (jk1Var.f7868 != m7286) {
            ArrayList arrayList = new ArrayList(jk1Var.f7867);
            Iterator<Object> it = jk1Var.getValues().iterator();
            while (it.hasNext()) {
                ck1 ck1Var = (ck1) it.next();
                if (!ck1Var.f3763) {
                    arrayList.add(ck1Var);
                }
            }
            ArrayList m6323 = jk1.m6323(m7286, arrayList);
            jk1Var.clear(false);
            jk1Var.addAll(m6323, false);
            jk1Var.f7868 = m7286;
            jk1Var.notifyDataSetChanged();
        }
    }
}
