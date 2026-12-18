package i;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ml extends ThreadLocal {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f9683;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f9683) {
            case 0:
                return new ConcurrentLinkedQueue();
            case 1:
                return Boolean.FALSE;
            case 2:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(ve3.f15213);
                return simpleDateFormat;
            case 3:
                return new Random();
            case 4:
                return new ArrayList();
            case 5:
                return new ArrayList();
            case 6:
                return new ArrayList();
            case 7:
                return new ArrayList();
            default:
                return new ArrayList();
        }
    }
}
