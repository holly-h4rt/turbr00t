package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.database.Cursor;
import android.widget.TextView;
import com.aspsine.multithreaddownload.HostSource;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.HostsSourceManagement;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dg extends xg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f4432 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public WeakReference f4433;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ArrayList f4434;

    public /* synthetic */ dg() {
    }

    public dg(BadFiltersManagement badFiltersManagement) {
        this.f4433 = new WeakReference(badFiltersManagement);
        MyAppCompatActivity.setVisibility(badFiltersManagement.f17566, 0);
        MyAppCompatActivity.setVisibility(badFiltersManagement.f17568, 8);
    }

    public dg(HostsWhitelistManagement hostsWhitelistManagement) {
        this.f4433 = new WeakReference(hostsWhitelistManagement);
        hostsWhitelistManagement.f17840.setVisibility(0);
        hostsWhitelistManagement.f17841.setVisibility(8);
        hostsWhitelistManagement.f17842.setVisibility(8);
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ArrayList m10381;
        Cursor cursor;
        int i2 = this.f4432;
        WeakReference weakReference = this.f4433;
        Cursor cursor2 = null;
        if (i2 == 0) {
            if (weakReference.get() != null) {
                m10381 = rz0.m8972(((BadFiltersManagement) weakReference.get()).getApplicationContext()).m10381();
                this.f4434 = m10381;
            }
            return null;
        }
        if (i2 != 1) {
            if (weakReference.get() != null) {
                m10381 = mz.m7342(((HostsWhitelistManagement) weakReference.get()).getApplicationContext()).m7405();
                this.f4434 = m10381;
            }
        } else if (weakReference.get() != null) {
            om2 om2Var = (om2) mz.m7342(((HostsSourceManagement) weakReference.get()).getApplicationContext()).f9939;
            om2Var.getClass();
            ArrayList arrayList = new ArrayList();
            try {
                cursor = ((cz) om2Var.f10826).getReadableDatabase().rawQuery("select _id, host, selected from host_sources order by _id asc", null);
                while (cursor.moveToNext()) {
                    try {
                        arrayList.add(new HostSource(cursor.getInt(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("host")), cursor.getInt(cursor.getColumnIndex("selected"))));
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        d43.m4385(cursor2);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
            }
            d43.m4385(cursor);
            this.f4434 = arrayList;
        }
        return null;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        e4 e4Var;
        String str;
        int i2 = this.f4432;
        WeakReference weakReference = this.f4433;
        if (i2 != 0) {
            if (i2 == 1) {
                if (weakReference.get() != null) {
                    HostsSourceManagement hostsSourceManagement = (HostsSourceManagement) weakReference.get();
                    ArrayList arrayList = this.f4434;
                    hostsSourceManagement.f17832.setVisibility(8);
                    fu0 fu0Var = hostsSourceManagement.f17831;
                    ArrayList arrayList2 = fu0Var.f5778;
                    int size = arrayList2.size();
                    arrayList2.clear();
                    fu0Var.notifyItemRangeRemoved(0, size);
                    hostsSourceManagement.f17831.addAll(arrayList);
                    int size2 = hostsSourceManagement.f17831.f5778.size();
                    TextView textView = hostsSourceManagement.f17834;
                    if (size2 == 0) {
                        textView.setVisibility(0);
                        return;
                    } else {
                        textView.setVisibility(8);
                        return;
                    }
                }
                return;
            }
            if (weakReference.get() == null) {
                return;
            }
            HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) weakReference.get();
            ArrayList arrayList3 = this.f4434;
            hostsWhitelistManagement.f17840.setVisibility(8);
            hostsWhitelistManagement.f17842.setVisibility(0);
            e4Var = hostsWhitelistManagement.f17839;
            ArrayList arrayList4 = e4Var.f4832;
            int size3 = arrayList4.size();
            arrayList4.clear();
            ArrayList arrayList5 = (ArrayList) e4Var.f4834;
            arrayList5.clear();
            ((LinkedHashMap) e4Var.f4833).clear();
            if (size3 > 0) {
                e4Var.notifyItemRangeRemoved(0, size3);
            }
            if (arrayList3 != null && arrayList3.size() > 0) {
                arrayList5.addAll(arrayList3);
            }
            str = ((HostsWhitelistManagement) e4Var.f4830).f17836;
        } else {
            if (weakReference.get() == null) {
                return;
            }
            BadFiltersManagement badFiltersManagement = (BadFiltersManagement) weakReference.get();
            ArrayList arrayList6 = this.f4434;
            badFiltersManagement.f17566.setVisibility(8);
            e4Var = badFiltersManagement.f17565;
            ArrayList arrayList7 = e4Var.f4832;
            int size4 = arrayList7.size();
            arrayList7.clear();
            ArrayList arrayList8 = (ArrayList) e4Var.f4834;
            arrayList8.clear();
            ((LinkedHashMap) e4Var.f4833).clear();
            if (size4 > 0) {
                e4Var.notifyItemRangeRemoved(0, size4);
            }
            if (arrayList6 != null && arrayList6.size() > 0) {
                arrayList8.addAll(arrayList6);
            }
            str = ((BadFiltersManagement) e4Var.f4830).f17567;
        }
        e4Var.search(str);
    }
}
