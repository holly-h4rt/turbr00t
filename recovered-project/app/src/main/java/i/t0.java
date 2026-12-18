package i;

import com.arthenica.ffmpegkit.FFmpegKitConfig;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class t0 {

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final AtomicLong f13698 = new AtomicLong(1);

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f13699;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String[] f13700;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final LinkedList f13701;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Date f13702;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public qb1 f13703;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f13704;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Object f13705;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f13706;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Date f13707;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final long f13708;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Date f13709;

    public t0(String[] strArr, int i2) {
        long andIncrement = f13698.getAndIncrement();
        this.f13708 = andIncrement;
        this.f13707 = new Date();
        this.f13709 = null;
        this.f13702 = null;
        this.f13700 = strArr;
        this.f13701 = new LinkedList();
        this.f13705 = new Object();
        this.f13706 = 1;
        this.f13703 = null;
        this.f13704 = null;
        this.f13699 = i2;
        synchronized (FFmpegKitConfig.f1778) {
            ci0 ci0Var = FFmpegKitConfig.f1786;
            if (!ci0Var.containsKey(Long.valueOf(andIncrement))) {
                ci0Var.put(Long.valueOf(andIncrement), this);
                FFmpegKitConfig.f1780.add(this);
                while (true) {
                    LinkedList linkedList = FFmpegKitConfig.f1780;
                    if (linkedList.size() <= FFmpegKitConfig.f1784) {
                        break;
                    }
                    try {
                        t0 t0Var = (t0) linkedList.remove(0);
                        if (t0Var != null) {
                            FFmpegKitConfig.f1786.remove(Long.valueOf(t0Var.f13708));
                        }
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
            }
        }
    }

    /* renamed from: ۦۖۢ */
    public abstract boolean mo4846();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String m9221() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f13705) {
            Iterator it = this.f13701.iterator();
            while (it.hasNext()) {
                sb.append(((ob1) it.next()).f10650);
            }
        }
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedList m9222() {
        LinkedList linkedList;
        long currentTimeMillis = System.currentTimeMillis();
        while (FFmpegKitConfig.messagesInTransmit(this.f13708) != 0 && System.currentTimeMillis() < 5000 + currentTimeMillis) {
            synchronized (this) {
                try {
                    wait(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
        if (FFmpegKitConfig.messagesInTransmit(this.f13708) != 0) {
            String.format("getAllLogs was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.f13708));
        }
        synchronized (this.f13705) {
            linkedList = new LinkedList(this.f13701);
        }
        return linkedList;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final qb1 m9223() {
        return this.f13703;
    }
}
