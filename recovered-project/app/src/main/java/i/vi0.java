package i;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.Callable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class vi0 implements Callable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Context f15263;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15264;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Parcelable f15265;

    public /* synthetic */ vi0(Context context, Parcelable parcelable, int i2) {
        this.f15264 = i2;
        this.f15263 = context;
        this.f15265 = parcelable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f15264;
        Parcelable parcelable = this.f15265;
        Context context = this.f15263;
        if (i2 == 0) {
            return FcmBroadcastProcessor.m3182(context, (Intent) parcelable);
        }
        MainActivity mainActivity = (MainActivity) context;
        Uri uri = (Uri) parcelable;
        int i3 = MainActivity.f17890;
        String uri2 = uri.toString();
        return uri.getScheme() != null ? uri.getScheme().equalsIgnoreCase("file") ? uri.getPath() : uri.getScheme().equalsIgnoreCase("content") ? lx0.m6951(mainActivity.getApplicationContext(), uri) : uri2 : uri2;
    }
}
