package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.HostSource;
import com.aspsine.multithreaddownload.StringPair;
import com.turbr00t.idm.R;
import idm.internet.download.manager.Archive;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.HostsWhitelistManagement;
import idm.internet.download.manager.adblocker.BadFilterInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g9 extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f6001;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Object f6002;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f6003;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f6004;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g9(MyAppCompatActivity myAppCompatActivity, Object obj, Object obj2, Object obj3, int i2) {
        super(obj);
        this.f6001 = i2;
        this.f6003 = myAppCompatActivity;
        this.f6002 = obj2;
        this.f6004 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(c01 c01Var, g62 g62Var, n9 n9Var) {
        super(c01Var);
        this.f6001 = 2;
        this.f6003 = g62Var;
        this.f6004 = n9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01a0 A[Catch: all -> 0x0203, TRY_LEAVE, TryCatch #0 {all -> 0x0203, blocks: (B:77:0x019d, B:79:0x01a0, B:92:0x01ec), top: B:76:0x019d }] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        File file;
        AtomicBoolean atomicBoolean;
        int i2 = this.f6001;
        Object obj = this.f6003;
        File file2 = null;
        if (i2 == 0) {
            StringPair[] stringPairArr = (StringPair[]) this.f6002;
            Archive archive = (Archive) obj;
            ConcurrentHashMap concurrentHashMap = archive.f17557;
            try {
                file = new File(archive.getCacheDir(), "archived_pages");
                try {
                    file.mkdirs();
                } catch (Throwable unused) {
                    file2 = file;
                    file = file2;
                    while (r2 < r1) {
                    }
                    ArrayList arrayList = new ArrayList(stringPairArr.length);
                    Collections.addAll(arrayList, stringPairArr);
                    return arrayList;
                }
            } catch (Throwable unused2) {
            }
            try {
                for (StringPair stringPair : stringPairArr) {
                    try {
                        File file3 = new File(stringPair.getKey());
                        if (!file3.canRead()) {
                            String str = (String) concurrentHashMap.get(stringPair.getKey());
                            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                                File file4 = new File(file, file3.getName());
                                d43.m4375(file3, file4);
                                str = file4.getAbsolutePath();
                                concurrentHashMap.put(stringPair.getKey(), str);
                            }
                            if (!TextUtils.isEmpty(str)) {
                                stringPair.setKey(str);
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    stringPair.setKey(Uri.fromFile(new File(stringPair.getKey())).toString());
                }
            } catch (Throwable unused4) {
            }
            ArrayList arrayList2 = new ArrayList(stringPairArr.length);
            Collections.addAll(arrayList2, stringPairArr);
            return arrayList2;
        }
        if (i2 == 1) {
            BadFiltersManagement badFiltersManagement = (BadFiltersManagement) obj;
            zj0 m8972 = rz0.m8972(badFiltersManagement.getApplicationContext());
            if (m8972 == null) {
                mw.m7326("Unable to open database");
                return null;
            }
            Collection<BadFilterInfo> collection = (Collection) this.f6002;
            if (collection != null && collection.size() != 0) {
                SQLiteDatabase writableDatabase = m8972.getWritableDatabase();
                HashSet hashSet = new HashSet(collection.size());
                for (BadFilterInfo badFilterInfo : collection) {
                    if (badFilterInfo != null) {
                        hashSet.add(String.valueOf(badFilterInfo.getId()));
                        if (hashSet.size() > 99) {
                            writableDatabase.delete("bad_filters", d43.m4487(hashSet.size(), "_id"), (String[]) hashSet.toArray(new String[0]));
                            hashSet.clear();
                        }
                    }
                }
                if (hashSet.size() > 0) {
                    writableDatabase.delete("bad_filters", d43.m4487(hashSet.size(), "_id"), (String[]) hashSet.toArray(new String[0]));
                    hashSet.clear();
                }
            }
            atomicBoolean = badFiltersManagement.f17564;
        } else {
            if (i2 == 2) {
                return ((g62) obj).mo5488((String) this.f6002);
            }
            HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj;
            mz m7342 = mz.m7342(hostsWhitelistManagement.getApplicationContext());
            Collection<HostSource> collection2 = (Collection) this.f6002;
            om2 om2Var = (om2) m7342.f9939;
            om2Var.getClass();
            if (collection2 != null && collection2.size() != 0) {
                SQLiteDatabase writableDatabase2 = ((cz) om2Var.f10826).getWritableDatabase();
                HashSet hashSet2 = new HashSet(collection2.size());
                HashSet hashSet3 = new HashSet(collection2.size());
                for (HostSource hostSource : collection2) {
                    if (hostSource != null) {
                        hashSet2.add(String.valueOf(hostSource.getId()));
                        if (hashSet2.size() > 99) {
                            writableDatabase2.delete("host_whitelist", d43.m4487(hashSet2.size(), "_id"), (String[]) hashSet2.toArray(new String[0]));
                            hashSet2.clear();
                        }
                        if (!TextUtils.isEmpty(hostSource.getUrl())) {
                            hashSet3.add(hostSource.getUrl());
                        }
                        if (hashSet3.size() > 99) {
                            writableDatabase2.delete("host_whitelist", d43.m4487(hashSet3.size(), "host"), (String[]) hashSet3.toArray(new String[0]));
                            hashSet3.clear();
                        }
                    }
                }
                if (hashSet2.size() > 0) {
                    writableDatabase2.delete("host_whitelist", d43.m4487(hashSet2.size(), "_id"), (String[]) hashSet2.toArray(new String[0]));
                    hashSet2.clear();
                }
                if (hashSet3.size() > 0) {
                    writableDatabase2.delete("host_whitelist", d43.m4487(hashSet3.size(), "host"), (String[]) hashSet3.toArray(new String[0]));
                    hashSet3.clear();
                }
            }
            atomicBoolean = hostsWhitelistManagement.f17838;
        }
        atomicBoolean.set(true);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        Object obj2;
        BadFiltersManagement badFiltersManagement;
        int i2 = this.f6001;
        Object obj3 = this.f6003;
        Object obj4 = this.f6004;
        if (i2 != 0) {
            if (i2 == 1) {
                BadFiltersManagement badFiltersManagement2 = (BadFiltersManagement) obj3;
                e4 e4Var = badFiltersManagement2.f17565;
                Collection collection = (Collection) this.f6002;
                BadFiltersManagement badFiltersManagement3 = (BadFiltersManagement) e4Var.f4830;
                ArrayList arrayList = e4Var.f4832;
                badFiltersManagement = badFiltersManagement2;
                if (collection != null) {
                    badFiltersManagement = badFiltersManagement2;
                    if (collection.size() != 0) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            int indexOf = arrayList.indexOf((BadFilterInfo) it.next());
                            if (indexOf != -1) {
                                ((ArrayList) e4Var.f4834).remove((BadFilterInfo) arrayList.remove(indexOf));
                                e4Var.notifyItemRemoved(indexOf);
                            }
                        }
                        MyAppCompatActivity.setVisibility(badFiltersManagement3.f17568, arrayList.size() == 0 ? 0 : 8);
                        badFiltersManagement = badFiltersManagement2;
                        if (!e4Var.clearSelection()) {
                            BadFiltersManagement.m10481(badFiltersManagement3);
                            badFiltersManagement = badFiltersManagement2;
                        }
                    }
                }
            } else if (i2 != 2) {
                HostsWhitelistManagement hostsWhitelistManagement = (HostsWhitelistManagement) obj3;
                e4 e4Var2 = hostsWhitelistManagement.f17839;
                Collection collection2 = (Collection) this.f6002;
                HostsWhitelistManagement hostsWhitelistManagement2 = (HostsWhitelistManagement) e4Var2.f4830;
                ArrayList arrayList2 = e4Var2.f4832;
                badFiltersManagement = hostsWhitelistManagement;
                if (collection2 != null) {
                    badFiltersManagement = hostsWhitelistManagement;
                    if (collection2.size() != 0) {
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            int indexOf2 = arrayList2.indexOf((HostSource) it2.next());
                            if (indexOf2 != -1) {
                                ((ArrayList) e4Var2.f4834).remove((HostSource) arrayList2.remove(indexOf2));
                                e4Var2.notifyItemRemoved(indexOf2);
                            }
                        }
                        MyAppCompatActivity.setVisibility(hostsWhitelistManagement2.f17841, arrayList2.size() == 0 ? 0 : 8);
                        badFiltersManagement = hostsWhitelistManagement;
                        if (!e4Var2.clearSelection()) {
                            HostsWhitelistManagement.m10726(hostsWhitelistManagement2);
                            badFiltersManagement = hostsWhitelistManagement;
                        }
                    }
                }
            } else {
                obj2 = (String) obj;
            }
            d43.m4244(badFiltersManagement, badFiltersManagement.getString(R.string.success_action), 1);
            ((mi1) obj4).dismiss();
            return;
        }
        obj2 = (ArrayList) obj;
        ((n9) obj4).mo1159(obj2);
    }
}
