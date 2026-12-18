package i;

import android.os.Handler;
import android.os.Message;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class i43 extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z;
        ArrayList arrayList = (ArrayList) k43.f8193.get();
        ArrayList arrayList2 = (ArrayList) k43.f8191.get();
        int i2 = message.what;
        if (i2 == 0) {
            ArrayList arrayList3 = (ArrayList) k43.f8190.get();
            z = arrayList.size() <= 0 && arrayList2.size() <= 0;
            while (arrayList3.size() > 0) {
                ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                arrayList3.clear();
                int size = arrayList4.size();
                for (int i3 = 0; i3 < size; i3++) {
                    k43 k43Var = (k43) arrayList4.get(i3);
                    if (k43Var.f8207 == 0) {
                        k43Var.m6478();
                    } else {
                        arrayList2.add(k43Var);
                    }
                }
            }
        } else if (i2 != 1) {
            return;
        } else {
            z = true;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        ArrayList arrayList5 = (ArrayList) k43.f8195.get();
        ArrayList arrayList6 = (ArrayList) k43.f8194.get();
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            k43 k43Var2 = (k43) arrayList2.get(i4);
            if (k43Var2.f8198) {
                long j = currentAnimationTimeMillis - k43Var2.f8209;
                long j2 = k43Var2.f8207;
                if (j > j2) {
                    k43Var2.f8199 = currentAnimationTimeMillis - (j - j2);
                    k43Var2.f8210 = 1;
                    arrayList5.add(k43Var2);
                }
            } else {
                k43Var2.f8198 = true;
                k43Var2.f8209 = currentAnimationTimeMillis;
            }
        }
        int size3 = arrayList5.size();
        if (size3 > 0) {
            for (int i5 = 0; i5 < size3; i5++) {
                k43 k43Var3 = (k43) arrayList5.get(i5);
                k43Var3.m6478();
                k43Var3.f8204 = true;
                arrayList2.remove(k43Var3);
            }
            arrayList5.clear();
        }
        int size4 = arrayList.size();
        int i6 = 0;
        while (i6 < size4) {
            k43 k43Var4 = (k43) arrayList.get(i6);
            if (k43Var4.m6471(currentAnimationTimeMillis)) {
                arrayList6.add(k43Var4);
            }
            if (arrayList.size() == size4) {
                i6++;
            } else {
                size4--;
                arrayList6.remove(k43Var4);
            }
        }
        if (arrayList6.size() > 0) {
            for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                ((k43) arrayList6.get(i7)).m6469();
            }
            arrayList6.clear();
        }
        if (z) {
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                return;
            }
            sendEmptyMessageDelayed(1, Math.max(0L, k43.f8189 - (AnimationUtils.currentAnimationTimeMillis() - currentAnimationTimeMillis)));
        }
    }
}
