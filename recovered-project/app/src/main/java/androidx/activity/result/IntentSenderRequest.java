package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import i.t2;
import kotlin.Metadata;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/activity/result/IntentSenderRequest;", "Landroid/os/Parcelable;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new t2(8);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final IntentSender f583;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Intent f584;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f585;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f586;

    public IntentSenderRequest(IntentSender intentSender, Intent intent, int i2, int i3) {
        this.f583 = intentSender;
        this.f584 = intent;
        this.f586 = i2;
        this.f585 = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f583, i2);
        parcel.writeParcelable(this.f584, i2);
        parcel.writeInt(this.f586);
        parcel.writeInt(this.f585);
    }
}
