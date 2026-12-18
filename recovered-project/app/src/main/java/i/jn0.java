package i;

import android.content.Context;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import idm.internet.download.manager.FolderPicker;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jn0 extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public String f7926;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f7927;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f7928;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final WeakReference f7929;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f7930;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public boolean f7933;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public boolean f7934;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f7932 = new ArrayList();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final HashSet f7931 = new HashSet();

    public jn0(FolderPicker folderPicker, String str, boolean z, int i2, int i3) {
        this.f7926 = str;
        this.f7930 = z;
        this.f7927 = i2;
        this.f7928 = i3;
        this.f7933 = folderPicker.f17804;
        this.f7934 = folderPicker.O;
        this.f7929 = new WeakReference(folderPicker);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x02eb, code lost:
    
        if (r4.contains(r12.f9191.getAbsolutePath()) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x035c, code lost:
    
        if (m6343() != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x035e, code lost:
    
        java.util.Collections.sort(r2, new i.xk(r19, new com.aspsine.multithreaddownload.core.AlphanumComparator(), 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x036f, code lost:
    
        if (m6343() != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0371, code lost:
    
        r4 = i.d43.m4749(i.d43.m4251(r19.f7926, "/"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x037b, code lost:
    
        r5 = r19.f7932;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x037d, code lost:
    
        if (r4 != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x037f, code lost:
    
        r5.add(new i.en0("../", false, 0, 0));
        r19.f7933 = new i.lx0(r19.f7926).m7005();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x039e, code lost:
    
        r4 = i.d43.m4642(((idm.internet.download.manager.FolderPicker) r1.get()).getApplicationContext(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03ac, code lost:
    
        if (r4 == null) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03ae, code lost:
    
        r4 = i.d43.m4251(r4, "/");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03b2, code lost:
    
        r7 = i.d43.m4251(r19.f7926, "/");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x03bc, code lost:
    
        if (i.d43.m4749(r4) != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03c2, code lost:
    
        if (r7.equalsIgnoreCase(r4) != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x03d7, code lost:
    
        if (r7.startsWith(r4 + "/") == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03d9, code lost:
    
        r19.f7934 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03ee, code lost:
    
        if (((idm.internet.download.manager.FolderPicker) r1.get()).f17810 != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03f8, code lost:
    
        if (((idm.internet.download.manager.FolderPicker) r1.get()).f17808 != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0402, code lost:
    
        if (((idm.internet.download.manager.FolderPicker) r1.get()).f17809 != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x040c, code lost:
    
        if (((idm.internet.download.manager.FolderPicker) r1.get()).f17813 != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0416, code lost:
    
        if (((idm.internet.download.manager.FolderPicker) r1.get()).f17814 == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0455, code lost:
    
        r0 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x045d, code lost:
    
        if (r0.hasNext() == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x045f, code lost:
    
        r1 = (i.dn0) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0467, code lost:
    
        if (r1.f4545 == false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0469, code lost:
    
        r5.add(new i.en0(r1.f4544, false, r1.f4542, r1.f4541));
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0418, code lost:
    
        if (r10 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x041a, code lost:
    
        r5.add(new i.en0(r10.f9191.getName(), true, r10.m7020(), r10.m7021(false)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0431, code lost:
    
        r0 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0439, code lost:
    
        if (r0.hasNext() == false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x043b, code lost:
    
        r1 = (i.dn0) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0443, code lost:
    
        if (r1.f4543 == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0445, code lost:
    
        r5.add(new i.en0(r1.f4544, true, r1.f4542, r1.f4541));
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03dc, code lost:
    
        r19.f7934 = ((idm.internet.download.manager.FolderPicker) r1.get()).f17812;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x039c, code lost:
    
        r19.f7933 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x031d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ef A[Catch: all -> 0x0479, TRY_LEAVE, TryCatch #1 {all -> 0x0479, blocks: (B:3:0x0007, B:12:0x0029, B:14:0x0035, B:16:0x003f, B:18:0x0049, B:20:0x0053, B:23:0x0060, B:25:0x0069, B:26:0x0077, B:28:0x007d, B:31:0x008a, B:33:0x013f, B:35:0x0145, B:39:0x0151, B:40:0x0157, B:42:0x0167, B:44:0x0172, B:45:0x017e, B:46:0x0194, B:48:0x019a, B:50:0x01ab, B:55:0x01b8, B:57:0x01c7, B:58:0x01d2, B:62:0x01dd, B:64:0x01e3, B:65:0x01e8, B:67:0x01ee, B:69:0x01fa, B:71:0x0204, B:73:0x020a, B:75:0x0218, B:80:0x031a, B:82:0x022f, B:84:0x0239, B:86:0x023f, B:90:0x02ef, B:93:0x02f7, B:95:0x0304, B:101:0x024d, B:103:0x0257, B:105:0x025d, B:107:0x0273, B:110:0x027d, B:112:0x0287, B:114:0x028d, B:116:0x02a3, B:119:0x02ac, B:121:0x02b6, B:123:0x02bc, B:125:0x02d2, B:128:0x02db, B:130:0x02e1, B:134:0x0320, B:136:0x0326, B:137:0x0333, B:139:0x0339, B:141:0x0345, B:144:0x0358, B:146:0x035e, B:148:0x0371, B:151:0x037f, B:152:0x039e, B:154:0x03ae, B:155:0x03b2, B:157:0x03be, B:159:0x03c4, B:161:0x03d9, B:162:0x03e6, B:164:0x03f0, B:166:0x03fa, B:168:0x0404, B:170:0x040e, B:172:0x0455, B:173:0x0459, B:175:0x045f, B:178:0x0469, B:185:0x041a, B:186:0x0431, B:187:0x0435, B:189:0x043b, B:191:0x0445, B:196:0x03dc, B:197:0x039c, B:200:0x0090, B:202:0x0098, B:204:0x009c, B:205:0x00a3, B:207:0x00ac, B:209:0x00b1, B:210:0x009f, B:211:0x00bb, B:214:0x00fc, B:217:0x0106, B:218:0x0114, B:220:0x011c, B:230:0x006e), top: B:2:0x0007 }] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        ArrayList arrayList;
        lx0 lx0Var;
        WeakReference weakReference = this.f7929;
        try {
            if (!m6343()) {
                try {
                    if (((FolderPicker) weakReference.get()).f17799 == null) {
                        ((FolderPicker) weakReference.get()).f17799 = d43.m4631().split("\r?\n");
                    }
                } catch (Throwable unused) {
                }
                final int i2 = 1;
                final int i3 = 0;
                boolean z = ((FolderPicker) weakReference.get()).f17814 || ((FolderPicker) weakReference.get()).f17810 || ((FolderPicker) weakReference.get()).f17808 || ((FolderPicker) weakReference.get()).f17809 || ((FolderPicker) weakReference.get()).f17813;
                lx0 lx0Var2 = new lx0(this.f7926);
                ArrayList<lx0> m7029 = z ? lx0Var2.m7029() : lx0Var2.m7033(new kj0(this) { // from class: i.in0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ jn0 f7345;

                    {
                        this.f7345 = this;
                    }

                    @Override // i.kj0
                    /* renamed from: ۦۖ۬ */
                    public final boolean mo3795(lx0 lx0Var3) {
                        int i4 = i3;
                        boolean m6343 = this.f7345.m6343();
                        if (i4 != 0) {
                            if (m6343 || !lx0Var3.m7023()) {
                                return false;
                            }
                        } else if (m6343 || !lx0Var3.m7023()) {
                            return false;
                        }
                        return true;
                    }
                });
                if (!m6343()) {
                    ArrayList arrayList2 = new ArrayList();
                    if (m7029 == null || m7029.size() == 0) {
                        if (this.f7926.equals("/storage/emulated")) {
                            if (this.f7930) {
                                this.f7926 = "/storage";
                            } else {
                                this.f7926 = "/storage/emulated/0";
                            }
                            lx0 lx0Var3 = new lx0(this.f7926);
                            arrayList = z ? lx0Var3.m7029() : lx0Var3.m7033(new kj0(this) { // from class: i.in0

                                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                public final /* synthetic */ jn0 f7345;

                                {
                                    this.f7345 = this;
                                }

                                @Override // i.kj0
                                /* renamed from: ۦۖ۬ */
                                public final boolean mo3795(lx0 lx0Var32) {
                                    int i4 = i2;
                                    boolean m6343 = this.f7345.m6343();
                                    if (i4 != 0) {
                                        if (m6343 || !lx0Var32.m7023()) {
                                            return false;
                                        }
                                    } else if (m6343 || !lx0Var32.m7023()) {
                                        return false;
                                    }
                                    return true;
                                }
                            });
                        } else if (this.f7926.equals("/")) {
                            try {
                                arrayList = new ArrayList();
                                arrayList.add(new lx0("/cache"));
                                arrayList.add(new lx0("/data"));
                                lx0 lx0Var4 = new lx0("/mnt");
                                if (lx0Var4.m7014()) {
                                    arrayList.add(lx0Var4);
                                }
                                lx0 lx0Var5 = new lx0("/storage");
                                if (lx0Var5.m7014()) {
                                    arrayList.add(lx0Var5);
                                }
                            } catch (Throwable unused2) {
                            }
                        } else if (this.f7926.equals("/data")) {
                            m7029 = new ArrayList(1);
                            m7029.add(new lx0("/data/data"));
                        } else if (this.f7926.equals("/data/data")) {
                            m7029 = new ArrayList(1);
                            m7029.add(new lx0("/data/data/" + ((FolderPicker) weakReference.get()).getPackageName()));
                        }
                        m7029 = arrayList;
                    }
                    if (!m6343()) {
                        boolean equals = this.f7926.equals("/storage");
                        HashSet hashSet = this.f7931;
                        if (equals) {
                            if (m7029 == null) {
                                m7029 = new ArrayList();
                            }
                            if (!TextUtils.isEmpty(d43.m4642((Context) weakReference.get(), true))) {
                                lx0 lx0Var6 = new lx0("/storage/emulated");
                                if (!m7029.contains(lx0Var6)) {
                                    m7029.add(lx0Var6);
                                    hashSet.add(lx0Var6.f9191.getAbsolutePath());
                                }
                            }
                            Iterator it = d43.m4549((Context) weakReference.get(), ((FolderPicker) weakReference.get()).f17799).iterator();
                            while (it.hasNext()) {
                                lx0 lx0Var7 = new lx0((String) it.next());
                                if (!m7029.contains(lx0Var7)) {
                                    m7029.add(lx0Var7);
                                    hashSet.add(lx0Var7.f9191.getAbsolutePath());
                                }
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (((FolderPicker) weakReference.get()).f17806 != null) {
                            Collections.addAll(arrayList3, ((FolderPicker) weakReference.get()).f17806);
                        }
                        boolean z2 = arrayList3.size() > 0;
                        if (m7029 == null || m7029.size() == 0) {
                            lx0Var = null;
                        } else {
                            lx0Var = null;
                            for (lx0 lx0Var8 : m7029) {
                                if (m6343()) {
                                    break;
                                }
                                if (((FolderPicker) weakReference.get()).f17814 && lx0Var8.m7024()) {
                                    if (!d43.m4749(((FolderPicker) weakReference.get()).f17802) && lx0Var8.f9191.getName().equals(((FolderPicker) weakReference.get()).f17802)) {
                                        lx0Var = lx0Var8;
                                    }
                                    arrayList2.add(lx0Var8);
                                } else if (((FolderPicker) weakReference.get()).f17810 && lx0Var8.m7024()) {
                                    if (d43.m4728(lx0Var8.f9191.getName())) {
                                        arrayList2.add(lx0Var8);
                                    }
                                    if (!z2) {
                                    }
                                } else if (((FolderPicker) weakReference.get()).f17808 && lx0Var8.m7024()) {
                                    String name = lx0Var8.f9191.getName();
                                    HashMap hashMap = d43.O;
                                    String lowerCase = name.toLowerCase(Locale.ROOT);
                                    if (!lowerCase.endsWith(".dat")) {
                                        if (lowerCase.endsWith(".p2p")) {
                                        }
                                        if (!z2) {
                                        }
                                    }
                                    arrayList2.add(lx0Var8);
                                } else if (((FolderPicker) weakReference.get()).f17809 && lx0Var8.m7024()) {
                                    String name2 = lx0Var8.f9191.getName();
                                    HashMap hashMap2 = d43.O;
                                    String lowerCase2 = name2.toLowerCase(Locale.ROOT);
                                    if (!lowerCase2.endsWith(".txt")) {
                                        if (lowerCase2.equals("hosts")) {
                                        }
                                        if (!z2) {
                                        }
                                    }
                                    arrayList2.add(lx0Var8);
                                } else if (((FolderPicker) weakReference.get()).f17813 && lx0Var8.m7024()) {
                                    String name3 = lx0Var8.f9191.getName();
                                    HashMap hashMap3 = d43.O;
                                    String lowerCase3 = name3.toLowerCase(Locale.ROOT);
                                    if (!lowerCase3.endsWith(".idm")) {
                                        if (lowerCase3.endsWith(".1dm")) {
                                        }
                                        if (!z2) {
                                            boolean m7024 = lx0Var8.m7024();
                                            File file = lx0Var8.f9191;
                                            if (m7024) {
                                                int lastIndexOf = file.getName().lastIndexOf(46);
                                                if (lastIndexOf != -1) {
                                                    if (!arrayList3.contains(file.getName().substring(lastIndexOf + 1).toLowerCase(Locale.ROOT))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList2.add(lx0Var8);
                                } else {
                                    if (!lx0Var8.m7023()) {
                                    }
                                    arrayList2.add(lx0Var8);
                                }
                            }
                        }
                        if (!m6343()) {
                            ArrayList arrayList4 = new ArrayList(arrayList2.size());
                            Iterator it2 = arrayList2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                lx0 lx0Var9 = (lx0) it2.next();
                                if (m6343()) {
                                    break;
                                }
                                arrayList4.add(new dn0(lx0Var9, hashSet.contains(lx0Var9.f9191.getAbsolutePath())));
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        WeakReference weakReference = this.f7929;
        FolderPicker folderPicker = (FolderPicker) weakReference.get();
        if (folderPicker == null || folderPicker.isFinishing() || folderPicker.isDestroyed() || folderPicker.f17817.get() != this.f7927) {
            return;
        }
        folderPicker.f17797 = this.f7926;
        folderPicker.f17804 = this.f7933;
        folderPicker.O = this.f7934;
        try {
            ((FolderPicker) weakReference.get()).f17815.setVisibility(8);
            ((FolderPicker) weakReference.get()).f17793.setVisibility(0);
            if (!((FolderPicker) weakReference.get()).f17810 && !((FolderPicker) weakReference.get()).f17808 && !((FolderPicker) weakReference.get()).f17809 && !((FolderPicker) weakReference.get()).f17813 && !((FolderPicker) weakReference.get()).f17814) {
                ((FolderPicker) weakReference.get()).f17816.setVisibility(0);
            }
            gn0 gn0Var = ((FolderPicker) weakReference.get()).f17792;
            ArrayList arrayList = this.f7932;
            ArrayList arrayList2 = gn0Var.f6255;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            gn0Var.clear();
            gn0Var.addAll(arrayList);
            ((FolderPicker) weakReference.get()).f17798.setText(((FolderPicker) weakReference.get()).getString(R.string.path) + ": " + ((FolderPicker) weakReference.get()).f17797);
            if (!((FolderPicker) weakReference.get()).O || ((FolderPicker) weakReference.get()).f17804) {
                ((FolderPicker) weakReference.get()).f17794.setVisibility(8);
            } else {
                ((FolderPicker) weakReference.get()).f17794.setVisibility(0);
            }
            if (((FolderPicker) weakReference.get()).f17792.getCount() > 0) {
                ((FolderPicker) weakReference.get()).f17796.setSelection(0);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // i.xg0
    public final void onPreExecute() {
        WeakReference weakReference = this.f7929;
        if (weakReference.get() != null) {
            try {
                ((FolderPicker) weakReference.get()).f17815.setVisibility(0);
                ((FolderPicker) weakReference.get()).f17793.setVisibility(8);
                ((FolderPicker) weakReference.get()).f17816.setVisibility(8);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean m6343() {
        FolderPicker folderPicker = (FolderPicker) this.f7929.get();
        return folderPicker == null || folderPicker.f17817.get() != this.f7927;
    }
}
