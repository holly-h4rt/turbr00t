package i;

import idm.internet.download.manager.userscript.UserScriptLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class m03 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f9316;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ k13 f9317;

    public /* synthetic */ m03(k13 k13Var, int i2) {
        this.f9316 = i2;
        this.f9317 = k13Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    private final void m7148() {
        boolean z;
        k13 k13Var = this.f9317;
        while (true) {
            try {
                ArrayList arrayList = new ArrayList();
                synchronized (k13Var.O) {
                    while (arrayList.size() < 450 && !k13Var.O.isEmpty()) {
                        try {
                            arrayList.add((UserScriptLog) k13Var.O.removeFirst());
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        k13Var.f8126 = false;
                        try {
                            k13Var.O.notifyAll();
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            z = true;
                            while (true) {
                                try {
                                    break;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            throw th;
                        }
                    }
                }
                try {
                    break;
                    throw th;
                } catch (Throwable th4) {
                    th = th4;
                    if (!z) {
                        synchronized (k13Var.O) {
                            k13Var.f8126 = false;
                            k13Var.O.notifyAll();
                        }
                    }
                    throw th;
                }
                k13Var.m6434(arrayList);
            } catch (Throwable th5) {
                th = th5;
                z = false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x006d, code lost:
    
        r5 = r1.f8123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x006f, code lost:
    
        monitor-enter(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0070, code lost:
    
        r6 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0078, code lost:
    
        if (r6.hasNext() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007a, code lost:
    
        r0 = (java.lang.String) r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0080, code lost:
    
        r7 = r1.f8127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0082, code lost:
    
        monitor-enter(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0083, code lost:
    
        r8 = (idm.internet.download.manager.userscript.UserScript) r1.f8110.get(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008b, code lost:
    
        if (r8 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0095, code lost:
    
        if (r8.getId() <= 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0097, code lost:
    
        r9 = r8.getBlockedHosts();
        r10 = r8.getLastError();
        r11 = r8.getExecutionCount();
        r13 = r8.getLastExecutedAt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a8, code lost:
    
        monitor-exit(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ad, code lost:
    
        if (r4.contains(r0) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00af, code lost:
    
        r7 = i.k13.m6410(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b9, code lost:
    
        r7.put("blocked_hosts", i.d43.f4186.m10100(r9));
        r7.put("last_error", r10);
        r7.put("execution_count", java.lang.Long.valueOf(r11));
        r7.put("last_executed_at", java.lang.Long.valueOf(r13));
        r1.getWritableDatabase().update("userscripts", r7, "script_id=?", new java.lang.String[]{r0});
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b4, code lost:
    
        r7 = new android.content.ContentValues();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00eb, code lost:
    
        monitor-exit(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00f2, code lost:
    
        monitor-exit(r5);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i2 = this.f9316;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                m7148();
                return;
            }
            k13 k13Var = this.f9317;
            if (i2 == 2) {
                k13Var.m6433();
                return;
            }
            if (i2 == 3) {
                k13Var.m6426();
                return;
            } else {
                if (k13Var.f8119.get()) {
                    try {
                        k13Var.m6431();
                        k13Var.m6424(null);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            }
        }
        k13 k13Var2 = this.f9317;
        loop0: while (true) {
            try {
                HashSet hashSet = new HashSet();
                try {
                    synchronized (k13Var2.f8127) {
                        try {
                            if (k13Var2.f8127.isEmpty()) {
                                k13Var2.f8128 = false;
                                return;
                            }
                            ArrayList arrayList = new ArrayList(k13Var2.f8127);
                            k13Var2.f8127.clear();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                String str = (String) it.next();
                                if (k13Var2.f8125.remove(str)) {
                                    hashSet.add(str);
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
            try {
                throw th;
            } catch (Throwable th4) {
                th = th4;
                if (!z) {
                    synchronized (k13Var2.f8127) {
                        k13Var2.f8128 = false;
                    }
                }
                throw th;
            }
        }
    }
}
