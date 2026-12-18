package i;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ListView;
import android.widget.TextView;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.aspsine.multithreaddownload.util.Credential;
import com.aspsine.multithreaddownload.util.DomainPartLimit;
import com.aspsine.multithreaddownload.util.WebsiteLimit;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.turbr00t.idm.R;
import idm.internet.download.manager.DomainPartLimitActivity;
import idm.internet.download.manager.MyTextView;
import idm.internet.download.manager.SavedPasswords;
import idm.internet.download.manager.WebsiteDownloadLimit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class d60 extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4236;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f4237;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f4238;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f4239;

    public /* synthetic */ d60(int i2, Activity activity, Object obj, Object obj2) {
        this.f4236 = i2;
        this.f4239 = obj;
        this.f4237 = activity;
        this.f4238 = obj2;
    }

    public d60(Activity activity, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.f4236 = 1;
        this.f4237 = activity;
        this.f4239 = atomicBoolean;
        this.f4238 = atomicReference;
    }

    public d60(DomainPartLimitActivity domainPartLimitActivity, ge0 ge0Var) {
        this.f4236 = 2;
        this.f4238 = domainPartLimitActivity;
        this.f4239 = new ArrayList();
        this.f4237 = ge0Var;
    }

    public d60(SavedPasswords savedPasswords, ge0 ge0Var) {
        this.f4236 = 4;
        this.f4238 = savedPasswords;
        this.f4239 = new ArrayList();
        this.f4237 = ge0Var;
    }

    public d60(WebsiteDownloadLimit websiteDownloadLimit, ge0 ge0Var) {
        this.f4236 = 5;
        this.f4238 = websiteDownloadLimit;
        this.f4239 = new ArrayList();
        this.f4237 = ge0Var;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ArrayList arrayList;
        z3 z3Var;
        int i2 = this.f4236;
        Object obj = this.f4238;
        Object obj2 = this.f4239;
        if (i2 == 0) {
            return mz.m7342((Context) obj2).m7367(new AtomicInteger(0));
        }
        if (i2 == 1) {
            return idm.internet.download.manager.a.m10856((Activity) this.f4237);
        }
        String str = null;
        if (i2 == 2) {
            arrayList = (ArrayList) obj2;
            ge0 ge0Var = (ge0) this.f4237;
            if (ge0Var != null) {
                try {
                    ge0Var.mo7149run();
                } catch (Throwable th) {
                    this.f4237 = null;
                    d43.m4315((DomainPartLimitActivity) obj, th.getMessage(), 1);
                }
            }
            arrayList.addAll(t80.m9252().m9257().m7390().values());
            z3Var = new z3(1, new AlphanumComparator());
        } else {
            if (i2 == 3) {
                CharSequence charSequence = (CharSequence) obj2;
                Activity activity = (Activity) this.f4237;
                try {
                    uh2 uh2Var = new uh2(charSequence.toString(), charSequence.toString(), true);
                    if (uh2Var.f14707 > 0) {
                        return Html.fromHtml(activity.getString(R.string.storage_free, "<font color='" + d43.m4482(activity) + "'>" + d43.m4673(uh2Var.f14701, null, 1, false, false) + "</font>/" + d43.m4673(uh2Var.f14707, null, 1, false, false) + ", <font color='" + d43.m4482(activity) + "'>" + d43.m4731((uh2Var.f14701 / uh2Var.f14707) * 100.0d) + "%</font>"));
                    }
                } catch (Throwable unused) {
                }
                str = activity.getString(R.string.download_1);
                return str;
            }
            arrayList = (ArrayList) obj2;
            ge0 ge0Var2 = (ge0) this.f4237;
            if (i2 != 4) {
                if (ge0Var2 != null) {
                    try {
                        ge0Var2.mo7149run();
                    } catch (Throwable th2) {
                        this.f4237 = null;
                        d43.m4315((WebsiteDownloadLimit) obj, th2.getMessage(), 1);
                    }
                }
                arrayList.addAll(t80.m9252().m9257().m7398().values());
                z3Var = new z3(6, new AlphanumComparator());
            } else {
                if (ge0Var2 != null) {
                    try {
                        ge0Var2.mo7149run();
                    } catch (Throwable th3) {
                        this.f4237 = null;
                        d43.m4315((SavedPasswords) obj, th3.getMessage(), 1);
                    }
                }
                arrayList.addAll(t80.m9252().m9257().m7391().values());
                z3Var = new z3(5, new AlphanumComparator());
            }
        }
        Collections.sort(arrayList, z3Var);
        return str;
    }

    @Override // i.xg0
    public void onError(Throwable th) {
        int i2 = this.f4236;
        if (i2 == 0) {
            Set set = idm.internet.download.manager.a.f18045;
            Activity activity = (Activity) this.f4237;
            set.remove(activity);
            d43.m4243(activity, th);
            return;
        }
        if (i2 != 1) {
            super.onError(th);
            return;
        }
        ((AtomicBoolean) this.f4239).set(false);
        Activity activity2 = (Activity) this.f4237;
        if (idm.internet.download.manager.a.m10879(activity2)) {
            return;
        }
        d43.m4315(activity2, d43.m4429(th.getMessage(), activity2.getString(R.string.feedback_device_info_unavailable)), 1);
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        AdblockerListSource adblockerListSource;
        FloatingActionButton floatingActionButton;
        int i2 = this.f4236;
        Object obj2 = this.f4239;
        Object obj3 = this.f4238;
        int i3 = 1;
        if (i2 == 0) {
            List<AdblockerListSource> list = (List) obj;
            ak0 ak0Var = (ak0) obj3;
            String str = ak0Var.f2764;
            Activity activity = (Activity) this.f4237;
            if (idm.internet.download.manager.a.m10879(activity)) {
                idm.internet.download.manager.a.f18045.remove(activity);
                return;
            }
            String m4519 = d43.m4519(str, "/");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    adblockerListSource = null;
                    break;
                }
                adblockerListSource = (AdblockerListSource) it.next();
                int sourceType = adblockerListSource.getSourceType();
                HashMap hashMap = v4.f14974;
                if (sourceType == 2 && d43.m4273(m4519, adblockerListSource.getSourceUrl())) {
                    break;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (AdblockerListSource adblockerListSource2 : list) {
                i4 = Math.max(i4, adblockerListSource2.getOrderId());
                if (adblockerListSource2.isEnabled()) {
                    i5++;
                    i6 += adblockerListSource2.getTotalFilterCount();
                }
            }
            int i7 = i4 + 1;
            try {
                ei1 dismissListener = new ei1(activity).title(R.string.add_filter_source).canceledOnTouchOutside(false).dismissListener(new i(activity, 6));
                if (adblockerListSource != null) {
                    String string = activity.getString(R.string.filter_source_already_exists);
                    if (!TextUtils.isEmpty(adblockerListSource.getName())) {
                        string = string + ": " + adblockerListSource.getName();
                    }
                    dismissListener.content(idm.internet.download.manager.a.m10854(activity, ak0Var, string)).positiveText(R.string.close);
                } else {
                    dismissListener.content(idm.internet.download.manager.a.m10854(activity, ak0Var, idm.internet.download.manager.a.m10851(i5, i6, activity, str.regionMatches(true, 0, "http:", 0, 5)))).inputType(16385).input((CharSequence) activity.getString(R.string.filter_name_optional), (CharSequence) ak0Var.f2763, true, (hi1) new l50(5)).showKeyboard(false).positiveText(R.string.add).negativeText(R.string.action_cancel).onPositive(new i9(activity, ak0Var, i7, i3));
                }
                dismissListener.show();
                return;
            } catch (RuntimeException e) {
                idm.internet.download.manager.a.f18045.remove(activity);
                e.getMessage();
                return;
            }
        }
        if (i2 == 1) {
            String str2 = (String) obj;
            ((AtomicBoolean) obj2).set(false);
            ((AtomicReference) obj3).set(str2);
            Activity activity2 = (Activity) this.f4237;
            if (idm.internet.download.manager.a.m10879(activity2)) {
                return;
            }
            new ei1(activity2).canceledOnTouchOutside(false).title(R.string.feedback_device_info).content(str2).positiveText(R.string.close).show();
            return;
        }
        if (i2 == 2) {
            ArrayList arrayList = (ArrayList) obj2;
            DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) obj3;
            if (((ge0) this.f4237) != null) {
                d43.m4244(domainPartLimitActivity.getApplicationContext(), domainPartLimitActivity.getString(R.string.success_action), 1);
            }
            domainPartLimitActivity.f17622.setVisibility(8);
            domainPartLimitActivity.f17620.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                domainPartLimitActivity.f17620.add((DomainPartLimit) it2.next());
            }
            arrayList.clear();
            int count = domainPartLimitActivity.f17620.getCount();
            MyTextView myTextView = domainPartLimitActivity.f17623;
            if (count == 0) {
                myTextView.setVisibility(0);
                domainPartLimitActivity.f17621.setVisibility(8);
            } else {
                myTextView.setVisibility(8);
                domainPartLimitActivity.f17621.setVisibility(0);
            }
            domainPartLimitActivity.f17620.notifyDataSetChanged();
            floatingActionButton = domainPartLimitActivity.f17624;
        } else {
            if (i2 == 3) {
                ((TextView) obj3).setText((CharSequence) obj);
                return;
            }
            ArrayList arrayList2 = (ArrayList) obj2;
            if (i2 != 4) {
                WebsiteDownloadLimit websiteDownloadLimit = (WebsiteDownloadLimit) obj3;
                if (((ge0) this.f4237) != null) {
                    d43.m4244(websiteDownloadLimit.getApplicationContext(), websiteDownloadLimit.getString(R.string.success_action), 1);
                }
                websiteDownloadLimit.f18044.setVisibility(8);
                websiteDownloadLimit.f18040.clear();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    websiteDownloadLimit.f18040.add((WebsiteLimit) it3.next());
                }
                arrayList2.clear();
                int count2 = websiteDownloadLimit.f18040.getCount();
                MyTextView myTextView2 = websiteDownloadLimit.f18039;
                if (count2 == 0) {
                    myTextView2.setVisibility(0);
                    websiteDownloadLimit.f18042.setVisibility(8);
                } else {
                    myTextView2.setVisibility(8);
                    websiteDownloadLimit.f18042.setVisibility(0);
                }
                websiteDownloadLimit.f18040.notifyDataSetChanged();
                floatingActionButton = websiteDownloadLimit.f18043;
            } else {
                SavedPasswords savedPasswords = (SavedPasswords) obj3;
                if (((ge0) this.f4237) != null) {
                    d43.m4244(savedPasswords.getApplicationContext(), savedPasswords.getString(R.string.success_action), 1);
                }
                savedPasswords.f17990.setVisibility(8);
                savedPasswords.f17986.clear();
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    savedPasswords.f17986.add((Credential) it4.next());
                }
                arrayList2.clear();
                int count3 = savedPasswords.f17986.getCount();
                MyTextView myTextView3 = savedPasswords.f17985;
                if (count3 == 0) {
                    myTextView3.setVisibility(0);
                    savedPasswords.f17988.setVisibility(8);
                } else {
                    myTextView3.setVisibility(8);
                    savedPasswords.f17988.setVisibility(0);
                }
                savedPasswords.f17986.notifyDataSetChanged();
                floatingActionButton = savedPasswords.f17989;
            }
        }
        floatingActionButton.setVisibility(0);
    }

    @Override // i.xg0
    public void onPreExecute() {
        ListView listView;
        int i2 = this.f4236;
        Object obj = this.f4238;
        if (i2 == 2) {
            DomainPartLimitActivity domainPartLimitActivity = (DomainPartLimitActivity) obj;
            domainPartLimitActivity.f17622.setVisibility(0);
            domainPartLimitActivity.f17623.setVisibility(8);
            domainPartLimitActivity.f17624.setVisibility(8);
            listView = domainPartLimitActivity.f17621;
        } else if (i2 == 4) {
            SavedPasswords savedPasswords = (SavedPasswords) obj;
            savedPasswords.f17990.setVisibility(0);
            savedPasswords.f17985.setVisibility(8);
            savedPasswords.f17989.setVisibility(8);
            listView = savedPasswords.f17988;
        } else {
            if (i2 != 5) {
                super.onPreExecute();
                return;
            }
            WebsiteDownloadLimit websiteDownloadLimit = (WebsiteDownloadLimit) obj;
            websiteDownloadLimit.f18044.setVisibility(0);
            websiteDownloadLimit.f18039.setVisibility(8);
            websiteDownloadLimit.f18043.setVisibility(8);
            listView = websiteDownloadLimit.f18042;
        }
        listView.setVisibility(8);
    }
}
