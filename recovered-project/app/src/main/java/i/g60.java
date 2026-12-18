package i;

import android.app.Activity;
import android.content.DialogInterface;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.frostwire.jlibtorrent.TorrentInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import idm.internet.download.manager.MyTextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g60 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public Object f5958;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final Object f5959;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public Object f5960;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f5961;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public View f5962;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f5963;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f5964;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f5965;

    public g60(Activity activity, String str, String str2, boolean z, String str3, View view, Runnable runnable) {
        this.f5961 = 0;
        this.f5963 = activity;
        this.f5958 = str;
        this.f5959 = str2;
        this.f5964 = z;
        this.f5960 = str3;
        this.f5962 = view;
        this.f5965 = runnable;
    }

    public g60(b71 b71Var, View view, EditText editText, AtomicBoolean atomicBoolean, DialogInterface dialogInterface, RecyclerView recyclerView) {
        this.f5961 = 2;
        this.f5965 = b71Var;
        this.f5962 = view;
        this.f5963 = editText;
        this.f5958 = atomicBoolean;
        this.f5959 = dialogInterface;
        this.f5960 = recyclerView;
        this.f5964 = false;
    }

    public g60(MainActivity mainActivity, StringBuilder sb, boolean z, View view, mg1 mg1Var) {
        this.f5961 = 1;
        this.f5965 = mainActivity;
        this.f5959 = new ArrayList();
        this.f5964 = z;
        this.f5962 = view;
        this.f5963 = mg1Var;
        this.f5958 = (MaterialProgressBar) view.findViewById(R.id.progressWheel);
        this.f5960 = sb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.FileFilter, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.File] */
    @Override // i.xg0
    public final Object doInBackground() {
        Cursor cursor;
        String str;
        String str2;
        int i2 = this.f5961;
        if (i2 == 0) {
            return idm.internet.download.manager.a.m10856((Activity) this.f5963);
        }
        if (i2 != 1) {
            b71 b71Var = (b71) this.f5965;
            try {
                StringBuilder sb = new StringBuilder();
                Uri uri = MediaStore.Audio.Media.INTERNAL_CONTENT_URI;
                sb.append(uri.toString());
                sb.append("/");
                String sb2 = sb.toString();
                String str3 = (String) b71Var.f3040;
                ArrayList arrayList = (ArrayList) b71Var.f3033;
                ArrayList arrayList2 = (ArrayList) b71Var.f3032;
                t62 t62Var = (t62) b71Var.f3036;
                if (TextUtils.isEmpty(str3) || !str3.startsWith(sb2)) {
                    if (TextUtils.isEmpty(str3)) {
                        t62Var.f13838 = 0;
                    } else if (str3.equals("content://settings/system/notification_sound")) {
                        t62Var.f13838 = 1;
                    }
                    str = null;
                } else {
                    str = str3.substring(sb2.length());
                }
                boolean z = 1;
                arrayList2.add(new v62("", ((Activity) b71Var.f3039).getString(R.string.pref_ringtone_silent)));
                arrayList2.add(new v62("content://settings/system/notification_sound", ((Activity) b71Var.f3039).getString(R.string.default_notification_sound)));
                String str4 = str;
                Cursor cursor2 = ((Activity) b71Var.f3039).getContentResolver().query(uri, null, null, null, "upper(_display_name)");
                try {
                    cursor2.moveToFirst();
                    while (!cursor2.isAfterLast()) {
                        String string = cursor2.getString(cursor2.getColumnIndexOrThrow("_id"));
                        String charSequence = TextUtils.concat(sb2, string).toString();
                        String string2 = cursor2.getString(cursor2.getColumnIndexOrThrow("_display_name"));
                        HashMap hashMap = d43.O;
                        if (!TextUtils.isEmpty(string2)) {
                            int lastIndexOf = string2.lastIndexOf(46);
                            if (lastIndexOf != -1) {
                                string2 = string2.substring(0, lastIndexOf);
                            }
                            string2 = d43.m4366(string2);
                        }
                        if (TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(string2)) {
                            str2 = str4;
                        } else {
                            if (TextUtils.isEmpty(str4)) {
                                str2 = str4;
                            } else {
                                str2 = str4;
                                if (string.equals(str2)) {
                                    t62Var.f13838 = arrayList2.size();
                                }
                            }
                            arrayList2.add(new v62(charSequence, string2));
                        }
                        cursor2.moveToNext();
                        str4 = str2;
                    }
                    d43.m4385(cursor2);
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        Uri uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        sb3.append(uri2.toString());
                        sb3.append("/");
                        String sb4 = sb3.toString();
                        String substring = (TextUtils.isEmpty(str3) || !str3.startsWith(sb4)) ? null : str3.substring(sb4.length());
                        arrayList.add(new v62("", ((Activity) b71Var.f3039).getString(R.string.pref_ringtone_silent)));
                        cursor2 = ((Activity) b71Var.f3039).getContentResolver().query(uri2, null, null, null, "upper(_display_name)");
                        cursor2.moveToFirst();
                        while (!cursor2.isAfterLast()) {
                            String string3 = cursor2.getString(cursor2.getColumnIndexOrThrow("_id"));
                            CharSequence[] charSequenceArr = new CharSequence[2];
                            charSequenceArr[0] = sb4;
                            charSequenceArr[z] = string3;
                            String charSequence2 = TextUtils.concat(charSequenceArr).toString();
                            String string4 = cursor2.getString(cursor2.getColumnIndexOrThrow("_display_name"));
                            if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(string4)) {
                                if (!TextUtils.isEmpty(substring) && string3.equals(substring)) {
                                    t62Var.f13838 = arrayList.size();
                                    this.f5964 = z;
                                }
                                arrayList.add(new v62(charSequence2, string4));
                            }
                            cursor2.moveToNext();
                            z = 1;
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursor2;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
        } else {
            ArrayList arrayList3 = (ArrayList) this.f5959;
            ArrayList arrayList4 = new ArrayList();
            ?? obj = new Object();
            File[] listFiles = new File(((StringBuilder) this.f5960).toString()).listFiles(obj);
            if (listFiles == null || listFiles.length == 0) {
                boolean equals = ((StringBuilder) this.f5960).toString().equals("/storage/emulated");
                StringBuilder sb5 = (StringBuilder) this.f5960;
                if (equals) {
                    sb5.setLength(0);
                    boolean z2 = this.f5964;
                    StringBuilder sb6 = (StringBuilder) this.f5960;
                    if (z2) {
                        sb6.append("/storage");
                    } else {
                        sb6.append("/storage/emulated/0");
                    }
                    listFiles = new File(((StringBuilder) this.f5960).toString()).listFiles(obj);
                } else if (sb5.toString().equals("/")) {
                    try {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(new File("/cache"));
                        arrayList5.add(new File("/data"));
                        File file = new File("/mnt");
                        if (file.exists()) {
                            arrayList5.add(file);
                        }
                        File file2 = new File("/storage");
                        if (file2.exists()) {
                            arrayList5.add(file2);
                        }
                        File[] fileArr = (File[]) arrayList5.toArray(new File[0]);
                        try {
                            arrayList5.clear();
                        } catch (Throwable unused) {
                        }
                        listFiles = fileArr;
                    } catch (Throwable unused2) {
                    }
                }
            }
            if (listFiles != null && (listFiles.length) != 0) {
                for (File file3 : listFiles) {
                    if (file3.isFile()) {
                        try {
                            TorrentInfo torrentInfo = new TorrentInfo(file3);
                            if (torrentInfo.isValid() && !d43.m4749(z41.m10297(torrentInfo))) {
                                arrayList4.add(new lg1(file3.getName(), z41.m10297(torrentInfo), true));
                            }
                        } catch (Throwable unused3) {
                        }
                    } else if (file3.isDirectory()) {
                        arrayList4.add(new lg1(file3.getName(), "", false));
                    }
                }
            }
            Collections.sort(arrayList4, new z3(3, new AlphanumComparator()));
            if (!d43.m4749(d43.m4251(((StringBuilder) this.f5960).toString(), "/"))) {
                arrayList3.add(new lg1("../", "", false));
            }
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                lg1 lg1Var = (lg1) it.next();
                try {
                    if (lg1Var.f8975) {
                        arrayList3.add(new lg1(lg1Var.f8974, lg1Var.f8973, true));
                    }
                } catch (Exception unused4) {
                }
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                lg1 lg1Var2 = (lg1) it2.next();
                try {
                    if (!lg1Var2.f8975) {
                        arrayList3.add(new lg1(lg1Var2.f8974, lg1Var2.f8973, false));
                    }
                } catch (Exception unused5) {
                }
            }
        }
        return null;
    }

    @Override // i.xg0
    public void onError(Throwable th) {
        int i2 = this.f5961;
        Object obj = this.f5959;
        Object obj2 = this.f5965;
        if (i2 == 0) {
            if (idm.internet.download.manager.a.m10879((Activity) this.f5963)) {
                return;
            }
            idm.internet.download.manager.a.m10853((Activity) this.f5963, (String) this.f5958, (String) obj, this.f5964, (String) this.f5960, false, this.f5962, null, null, (Runnable) obj2);
        } else if (i2 != 2) {
            super.onError(th);
        } else {
            d43.m4315((Activity) ((b71) obj2).f3039, th.getMessage(), 1);
            ((DialogInterface) obj).dismiss();
        }
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        Object obj2;
        int i2 = this.f5961;
        Object obj3 = this.f5965;
        Object obj4 = this.f5959;
        if (i2 == 0) {
            String str = (String) obj;
            if (idm.internet.download.manager.a.m10879((Activity) this.f5963)) {
                return;
            }
            idm.internet.download.manager.a.m10853((Activity) this.f5963, (String) this.f5958, (String) obj4, this.f5964, (String) this.f5960, false, this.f5962, null, str, (Runnable) obj3);
            return;
        }
        if (i2 != 1) {
            DialogInterface dialogInterface = (DialogInterface) obj4;
            b71 b71Var = (b71) obj3;
            t62 t62Var = (t62) b71Var.f3036;
            this.f5962.setVisibility(8);
            EditText editText = (EditText) this.f5963;
            editText.setVisibility(0);
            editText.addTextChangedListener(new ai1(this, 4));
            boolean z = this.f5964;
            m30 m30Var = m30.f9337;
            if (z) {
                ((AtomicBoolean) this.f5958).set(false);
                ((mi1) dialogInterface).m7293(m30Var).setText(R.string.internal);
                obj2 = b71Var.f3033;
            } else {
                obj2 = b71Var.f3032;
            }
            t62.m9235(t62Var, (ArrayList) obj2, false);
            ((mi1) dialogInterface).m7293(m30Var).setVisibility(0);
            int i3 = t62Var.f13838;
            if (i3 > 1) {
                ((RecyclerView) this.f5960).scrollToPosition(i3);
                return;
            }
            return;
        }
        ((mg1) this.f5963).clear();
        ArrayList arrayList = (ArrayList) obj4;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((mg1) this.f5963).add((lg1) it.next());
        }
        arrayList.clear();
        ((MyTextView) this.f5962.findViewById(R.id.folderPath)).setText(((MainActivity) obj3).getString(R.string.path) + ": " + ((StringBuilder) this.f5960).toString());
        ((mg1) this.f5963).notifyDataSetChanged();
        this.f5962.findViewById(R.id.dummy).setVisibility(8);
        ((MaterialProgressBar) this.f5958).setVisibility(8);
        this.f5962.findViewById(R.id.folder_list_container).setVisibility(0);
        this.f5963 = null;
        this.f5962 = null;
        this.f5960 = null;
        this.f5958 = null;
    }

    @Override // i.xg0
    public void onPreExecute() {
        if (this.f5961 != 1) {
            super.onPreExecute();
            return;
        }
        ((MaterialProgressBar) this.f5958).setVisibility(0);
        this.f5962.findViewById(R.id.dummy).setVisibility(0);
        this.f5962.findViewById(R.id.folder_list_container).setVisibility(8);
    }
}
