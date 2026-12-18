package i;

import android.app.Activity;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.turbr00t.idm.R;
import idm.internet.download.manager.MainActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class id1 extends kr0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public String f7217;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f7218;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ MainActivity f7219;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id1(MainActivity mainActivity, Activity activity) {
        super(activity, true, 0, activity.getString(R.string.working));
        this.f7219 = mainActivity;
        this.f7218 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x04e4, code lost:
    
        if (r2.equals(r3 + "_a.ts") != false) goto L79;
     */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        Object obj;
        HashMap hashMap;
        Pattern pattern;
        Map.Entry entry;
        Iterator it;
        HashMap hashMap2;
        HashSet hashSet;
        Iterator it2;
        HashSet hashSet2;
        String str;
        boolean z;
        Pattern pattern2;
        Pattern pattern3;
        DownloadInfo m7385;
        boolean z2;
        MainActivity mainActivity = this.f7219;
        try {
            HashSet hashSet3 = new HashSet();
            HashMap m7376 = mz.m7342(mainActivity.getApplicationContext()).m7376(hashSet3);
            HashSet m7381 = mz.m7342(mainActivity.getApplicationContext()).m7381();
            m7381.addAll(mz.m7342(mainActivity.getApplicationContext()).m7400());
            String m7897 = d43.m4567(mainActivity.getApplicationContext()).m7897();
            obj = null;
            HashSet hashSet4 = hashSet3;
            if (TextUtils.isEmpty(m7897)) {
                hashMap = m7376;
            } else {
                hashMap = m7376;
                try {
                    m7381.add(m7897 + "/Compressed");
                    m7381.add(m7897 + "/Documents");
                    m7381.add(m7897 + "/Music");
                    m7381.add(m7897 + "/Videos");
                    m7381.add(m7897 + "/Photos");
                    m7381.add(m7897 + "/Programs");
                    m7381.add(m7897 + "/Others");
                    m7381.add(m7897 + "/General");
                    m7381.add(m7897 + "/.hidden");
                    m7381.add(m7897 + "/Torrents");
                    m7381.add(m7897 + "/Subtitles");
                } catch (Throwable th) {
                    th = th;
                    this.f7217 = th.getMessage();
                    return obj;
                }
            }
            String m7888 = d43.m4567(mainActivity.getApplicationContext()).m7888(true);
            if (!TextUtils.isEmpty(m7888)) {
                m7381.add(m7888 + "/Compressed");
                m7381.add(m7888 + "/Documents");
                m7381.add(m7888 + "/Music");
                m7381.add(m7888 + "/Videos");
                m7381.add(m7888 + "/Photos");
                m7381.add(m7888 + "/Programs");
                m7381.add(m7888 + "/Others");
                m7381.add(m7888 + "/General");
                m7381.add(m7888 + "/.hidden");
                m7381.add(m7888 + "/Torrents");
                m7381.add(m7897 + "/Subtitles");
            }
            String m7900 = d43.m4567(mainActivity.getApplicationContext()).m7900();
            if (!TextUtils.isEmpty(m7900)) {
                m7381.add(m7900 + "/Compressed");
                m7381.add(m7900 + "/Documents");
                m7381.add(m7900 + "/Music");
                m7381.add(m7900 + "/Videos");
                m7381.add(m7900 + "/Photos");
                m7381.add(m7900 + "/Programs");
                m7381.add(m7900 + "/Others");
                m7381.add(m7900 + "/General");
                m7381.add(m7900 + "/.hidden");
                m7381.add(m7900 + "/Torrents");
                m7381.add(m7897 + "/Subtitles");
            }
            HashSet hashSet5 = new HashSet();
            String m4642 = d43.m4642(mainActivity.getApplicationContext(), false);
            if (!TextUtils.isEmpty(m4642)) {
                hashSet5.add(m4642 + "/Android/data/" + mainActivity.getPackageName() + "/cache");
            }
            String m46422 = d43.m4642(mainActivity.getApplicationContext(), true);
            if (!TextUtils.isEmpty(m46422)) {
                hashSet5.add(m46422 + "/Android/data/" + mainActivity.getPackageName() + "/cache");
            }
            hashSet5.add(mainActivity.getCacheDir().getAbsolutePath());
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put(1, m7381);
            hashMap3.put(2, hashSet5);
            mainActivity.runOnUiThread(new z81(this, m7381, hashSet5, 5));
            Pattern compile = Pattern.compile("\\.a\\d+(\\.dec)?(\\.txt)?$");
            Pattern compile2 = Pattern.compile("\\.v\\d+(\\.dec)?(\\.txt)?$");
            Pattern compile3 = Pattern.compile("\\.\\d+(\\.dec)?(\\.txt)?$");
            Pattern compile4 = Pattern.compile("_v(\\.txt)?(\\.ts|\\.mp4)?");
            Pattern compile5 = Pattern.compile("_a(\\.txt)?(\\.ts|\\.aac|\\.mp3)?");
            Pattern compile6 = Pattern.compile("_ofile(_a|_v)?(\\.[^.]*)?$");
            AtomicInteger atomicInteger = new AtomicInteger(0);
            Iterator it3 = hashMap3.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                Iterator it4 = ((Set) entry2.getValue()).iterator();
                while (it4.hasNext()) {
                    String str2 = (String) it4.next();
                    if (!isCancelled()) {
                        ArrayList m7029 = new lx0(str2 + "/.tmp").m7029();
                        if (m7029 == null || m7029.size() <= 0) {
                            pattern = compile2;
                            entry = entry2;
                            it = it4;
                            hashMap2 = hashMap;
                            hashSet = hashSet4;
                            it2 = it3;
                        } else {
                            hashMap2 = hashMap;
                            Set set = (Set) hashMap2.get(str2);
                            Iterator it5 = m7029.iterator();
                            while (it5.hasNext()) {
                                lx0 lx0Var = (lx0) it5.next();
                                if (isCancelled()) {
                                    break;
                                }
                                Iterator it6 = it3;
                                String name = lx0Var.f9191.getName();
                                Iterator it7 = it5;
                                Map.Entry entry3 = entry2;
                                Iterator it8 = it4;
                                if (((Integer) entry2.getKey()).intValue() == 1) {
                                    if (name.endsWith(".parts")) {
                                        z2 = false;
                                        str = name.substring(0, name.length() - 6);
                                    } else {
                                        z2 = false;
                                        Matcher matcher = compile.matcher(name);
                                        if (!matcher.find()) {
                                            matcher = compile2.matcher(name);
                                            if (!matcher.find()) {
                                                matcher = compile3.matcher(name);
                                                if (!matcher.find()) {
                                                    matcher = compile5.matcher(name);
                                                    if (!matcher.find()) {
                                                        matcher = compile4.matcher(name);
                                                        if (!matcher.find()) {
                                                            Matcher matcher2 = compile6.matcher(name);
                                                            if (matcher2.find()) {
                                                                str = matcher2.replaceFirst("");
                                                                HashSet hashSet6 = hashSet4;
                                                                if (hashSet6.contains(str)) {
                                                                    str = null;
                                                                }
                                                                hashSet2 = hashSet6;
                                                                z = true;
                                                            } else {
                                                                str = null;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        hashSet2 = hashSet4;
                                        str = matcher.replaceFirst("");
                                        z = false;
                                    }
                                    boolean z3 = z2;
                                    hashSet2 = hashSet4;
                                    z = z3;
                                } else {
                                    hashSet2 = hashSet4;
                                    Matcher matcher3 = compile6.matcher(name);
                                    if (matcher3.find()) {
                                        str = matcher3.replaceFirst("");
                                        if (hashSet2.contains(str)) {
                                            str = null;
                                        }
                                        z = true;
                                    } else {
                                        str = null;
                                        z = false;
                                    }
                                }
                                if (str == null || !hashSet2.contains(str)) {
                                    pattern2 = compile;
                                    pattern3 = compile2;
                                } else {
                                    pattern2 = compile;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str);
                                    pattern3 = compile2;
                                    sb.append("_v.ts");
                                    if (!name.equals(sb.toString())) {
                                    }
                                    str = null;
                                }
                                if (!TextUtils.isEmpty(str) && ((set == null || !set.contains(str)) && ((!z || (!((Set) t80.m9252().f13864).contains(str) && ((m7385 = mz.m7342(mainActivity.getApplicationContext()).m7385(str)) == null || m7385.getOriginalState() == 105 || m7385.getOriginalState() == 135))) && lx0Var.m6999()))) {
                                    this.f7218++;
                                }
                                it3 = it6;
                                compile = pattern2;
                                entry2 = entry3;
                                it5 = it7;
                                compile2 = pattern3;
                                hashSet4 = hashSet2;
                                it4 = it8;
                            }
                            it2 = it3;
                            pattern = compile2;
                            entry = entry2;
                            it = it4;
                            hashSet = hashSet4;
                        }
                        Pattern pattern4 = compile;
                        atomicInteger.incrementAndGet();
                        mainActivity.runOnUiThread(new ja0(27, this, atomicInteger));
                        it3 = it2;
                        compile = pattern4;
                        entry2 = entry;
                        compile2 = pattern;
                        hashSet4 = hashSet;
                        hashMap = hashMap2;
                        it4 = it;
                    }
                }
                it3 = it3;
                compile = compile;
                compile2 = compile2;
                hashSet4 = hashSet4;
                hashMap = hashMap;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        return obj;
    }

    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r4) {
        super.onPostExecute(r4);
        boolean isEmpty = TextUtils.isEmpty(this.f7217);
        MainActivity mainActivity = this.f7219;
        if (isEmpty) {
            d43.m4244(mainActivity.getApplicationContext(), mainActivity.getString(R.string.n_files_deleted, Integer.valueOf(this.f7218)), 1);
        } else {
            d43.m4315(mainActivity.getApplicationContext(), this.f7217, 1);
        }
    }
}
