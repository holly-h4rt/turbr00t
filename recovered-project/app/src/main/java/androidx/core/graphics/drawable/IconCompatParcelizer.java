package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import i.jk;
import i.y43;
import i.z43;
import java.nio.charset.Charset;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IconCompatParcelizer {
    public static IconCompat read(y43 y43Var) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        iconCompat.f1037 = y43Var.m10036(iconCompat.f1037, 1);
        byte[] bArr = iconCompat.f1038;
        if (y43Var.mo10035(2)) {
            Parcel parcel = ((z43) y43Var).f17142;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1038 = bArr;
        iconCompat.f1031 = y43Var.m10040(iconCompat.f1031, 3);
        iconCompat.f1029 = y43Var.m10036(iconCompat.f1029, 4);
        iconCompat.f1030 = y43Var.m10036(iconCompat.f1030, 5);
        iconCompat.f1034 = (ColorStateList) y43Var.m10040(iconCompat.f1034, 6);
        String str = iconCompat.f1032;
        if (y43Var.mo10035(7)) {
            str = ((z43) y43Var).f17142.readString();
        }
        iconCompat.f1032 = str;
        String str2 = iconCompat.f1033;
        if (y43Var.mo10035(8)) {
            str2 = ((z43) y43Var).f17142.readString();
        }
        iconCompat.f1033 = str2;
        iconCompat.f1035 = PorterDuff.Mode.valueOf(iconCompat.f1032);
        switch (iconCompat.f1037) {
            case -1:
                parcelable = iconCompat.f1031;
                if (parcelable == null) {
                    jk.m6316("Invalid icon");
                    return null;
                }
                break;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f1031;
                if (parcelable == null) {
                    byte[] bArr3 = iconCompat.f1038;
                    iconCompat.f1036 = bArr3;
                    iconCompat.f1037 = 3;
                    iconCompat.f1029 = 0;
                    iconCompat.f1030 = bArr3.length;
                    return iconCompat;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f1038, Charset.forName("UTF-16"));
                iconCompat.f1036 = str3;
                if (iconCompat.f1037 != 2 || iconCompat.f1033 != null) {
                    return iconCompat;
                }
                iconCompat.f1033 = str3.split(":", -1)[0];
                return iconCompat;
            case 3:
                iconCompat.f1036 = iconCompat.f1038;
                return iconCompat;
        }
        iconCompat.f1036 = parcelable;
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, y43 y43Var) {
        y43Var.getClass();
        iconCompat.f1032 = iconCompat.f1035.name();
        switch (iconCompat.f1037) {
            case -1:
            case 1:
            case 5:
                iconCompat.f1031 = (Parcelable) iconCompat.f1036;
                break;
            case 2:
                iconCompat.f1038 = ((String) iconCompat.f1036).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1038 = (byte[]) iconCompat.f1036;
                break;
            case 4:
            case 6:
                iconCompat.f1038 = iconCompat.f1036.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i2 = iconCompat.f1037;
        if (-1 != i2) {
            y43Var.m10039(i2, 1);
        }
        byte[] bArr = iconCompat.f1038;
        if (bArr != null) {
            y43Var.mo10038(2);
            Parcel parcel = ((z43) y43Var).f17142;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1031;
        if (parcelable != null) {
            y43Var.mo10038(3);
            ((z43) y43Var).f17142.writeParcelable(parcelable, 0);
        }
        int i3 = iconCompat.f1029;
        if (i3 != 0) {
            y43Var.m10039(i3, 4);
        }
        int i4 = iconCompat.f1030;
        if (i4 != 0) {
            y43Var.m10039(i4, 5);
        }
        ColorStateList colorStateList = iconCompat.f1034;
        if (colorStateList != null) {
            y43Var.mo10038(6);
            ((z43) y43Var).f17142.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1032;
        if (str != null) {
            y43Var.mo10038(7);
            ((z43) y43Var).f17142.writeString(str);
        }
        String str2 = iconCompat.f1033;
        if (str2 != null) {
            y43Var.mo10038(8);
            ((z43) y43Var).f17142.writeString(str2);
        }
    }
}
