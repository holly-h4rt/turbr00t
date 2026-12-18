package i;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Trace;
import androidx.collection.LruCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ln0 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final LruCache f9056 = new LruCache(2);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final k1 f9055 = new k1(16);

    /* JADX WARN: Type inference failed for: r11v1, types: [i.kn0, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static ProviderInfo m6773(PackageManager packageManager, mn0 mn0Var, Resources resources) {
        int i2;
        k1 k1Var = f9055;
        LruCache lruCache = f9056;
        Trace.beginSection(ji.m6280("FontProvider.getProvider"));
        try {
            List list = mn0Var.f9710;
            String str = mn0Var.f9712;
            String str2 = mn0Var.f9711;
            if (list == null) {
                list = qe3.m8525(resources, 0);
            }
            ?? obj = new Object();
            obj.f8482 = str;
            obj.f8481 = str2;
            obj.f8483 = list;
            ProviderInfo providerInfo = (ProviderInfo) lruCache.get(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo == null) {
                    throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
                }
                if (!providerInfo.packageName.equals(str2)) {
                    throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
                }
                Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                Collections.sort(arrayList, k1Var);
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ArrayList arrayList2 = new ArrayList((Collection) list.get(i3));
                    Collections.sort(arrayList2, k1Var);
                    if (arrayList.size() == arrayList2.size()) {
                        for (0; i2 < arrayList.size(); i2 + 1) {
                            i2 = Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2)) ? i2 + 1 : 0;
                        }
                        lruCache.put(obj, providerInfo);
                    }
                }
                Trace.endSection();
                return null;
            }
            Trace.endSection();
            return providerInfo;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static gb m6774(Context context, List list) {
        gb gbVar;
        Trace.beginSection(ji.m6280("FontProvider.getFontFamilyResult"));
        try {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    gbVar = new gb(1, arrayList);
                    break;
                }
                mn0 mn0Var = (mn0) list.get(i2);
                ProviderInfo m6773 = m6773(context.getPackageManager(), mn0Var, context.getResources());
                if (m6773 == null) {
                    gbVar = new gb(1, false);
                    break;
                }
                arrayList.add(m6775(context, mn0Var, m6773.authority));
                i2++;
            }
            return gbVar;
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static xn0[] m6775(Context context, mn0 mn0Var, String str) {
        Trace.beginSection(ji.m6280("FontProvider.query"));
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                Trace.beginSection(ji.m6280("ContentQueryWrapper.query"));
                try {
                    String[] strArr2 = {mn0Var.f9713};
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                            cursor = acquireUnstableContentProviderClient.query(build, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException unused) {
                        }
                    }
                    Trace.endSection();
                    if (cursor != null && cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            int i2 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                            arrayList2.add(new xn0(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i2));
                        }
                        arrayList = arrayList2;
                    }
                    return (xn0[]) arrayList.toArray(new xn0[0]);
                } finally {
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                if (acquireUnstableContentProviderClient != null) {
                    acquireUnstableContentProviderClient.close();
                }
            }
        } finally {
        }
    }
}
