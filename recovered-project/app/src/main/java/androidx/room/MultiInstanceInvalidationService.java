package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import i.gn1;
import i.hn1;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f1531;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final LinkedHashMap f1532 = new LinkedHashMap();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final hn1 f1534 = new hn1(this);

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final gn1 f1533 = new gn1(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return this.f1533;
    }
}
