package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import i.a53;
import i.y43;
import i.z43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(y43 y43Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        a53 a53Var = remoteActionCompat.f1020;
        boolean z = true;
        if (y43Var.mo10035(1)) {
            a53Var = y43Var.m10041();
        }
        remoteActionCompat.f1020 = (IconCompat) a53Var;
        CharSequence charSequence = remoteActionCompat.f1019;
        if (y43Var.mo10035(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((z43) y43Var).f17142);
        }
        remoteActionCompat.f1019 = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1021;
        if (y43Var.mo10035(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((z43) y43Var).f17142);
        }
        remoteActionCompat.f1021 = charSequence2;
        remoteActionCompat.f1018 = (PendingIntent) y43Var.m10040(remoteActionCompat.f1018, 4);
        boolean z2 = remoteActionCompat.f1016;
        if (y43Var.mo10035(5)) {
            z2 = ((z43) y43Var).f17142.readInt() != 0;
        }
        remoteActionCompat.f1016 = z2;
        boolean z3 = remoteActionCompat.f1017;
        if (!y43Var.mo10035(6)) {
            z = z3;
        } else if (((z43) y43Var).f17142.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f1017 = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, y43 y43Var) {
        y43Var.getClass();
        IconCompat iconCompat = remoteActionCompat.f1020;
        y43Var.mo10038(1);
        y43Var.m10034(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1019;
        y43Var.mo10038(2);
        Parcel parcel = ((z43) y43Var).f17142;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1021;
        y43Var.mo10038(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.f1018;
        y43Var.mo10038(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.f1016;
        y43Var.mo10038(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f1017;
        y43Var.mo10038(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
