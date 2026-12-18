package i;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w2 extends v2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15527;

    public /* synthetic */ w2(int i2) {
        this.f15527 = i2;
    }

    @Override // i.v2
    /* renamed from: ۦۖۨ */
    public e1 mo9604(Context context, Object obj) {
        if (this.f15527 != 0) {
            return super.mo9604(context, obj);
        }
        String[] strArr = (String[]) obj;
        strArr.getClass();
        int length = strArr.length;
        if (length == 0) {
            return new e1(yf0.f16742);
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return null;
            }
        }
        int m6547 = kh1.m6547(length);
        if (m6547 < 16) {
            m6547 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
        for (String str2 : strArr) {
            linkedHashMap.put(str2, Boolean.TRUE);
        }
        return new e1(linkedHashMap);
    }

    @Override // i.v2
    /* renamed from: ۦۖ۫ */
    public final Intent mo9605(Context context, Object obj) {
        Intent putExtra;
        Bundle bundleExtra;
        int i2 = this.f15527;
        if (i2 == 0) {
            String[] strArr = (String[]) obj;
            strArr.getClass();
            putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
        } else {
            if (i2 != 1) {
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                putExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent = intentSenderRequest.f584;
                if (intent != null && (bundleExtra = intent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    putExtra.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        intentSenderRequest = new IntentSenderRequest(intentSenderRequest.f583, null, intentSenderRequest.f586, intentSenderRequest.f585);
                    }
                }
                putExtra.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                if (FragmentManager.isLoggingEnabled(2)) {
                    putExtra.toString();
                }
                return putExtra;
            }
            putExtra = (Intent) obj;
        }
        putExtra.getClass();
        return putExtra;
    }

    @Override // i.v2
    /* renamed from: ۦۖ۬ */
    public final Object mo9606(int i2, Intent intent) {
        int i3 = this.f15527;
        if (i3 != 0) {
            return i3 != 1 ? new ActivityResult(i2, intent) : new ActivityResult(i2, intent);
        }
        if (i2 == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra != null && stringArrayExtra != null) {
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i4 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i4 == 0));
                }
                return kh1.m6543(lr.m6853(ja.m6227(stringArrayExtra), arrayList));
            }
        }
        return yf0.f16742;
    }
}
