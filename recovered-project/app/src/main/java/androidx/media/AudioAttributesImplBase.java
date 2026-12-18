package androidx.media;

import i.f30;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f1211 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1210 = 0;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f1212 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f1209 = -1;

    public final boolean equals(Object obj) {
        int i2;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f1210 != audioAttributesImplBase.f1210) {
            return false;
        }
        int i3 = this.f1212;
        int i4 = audioAttributesImplBase.f1212;
        int i5 = audioAttributesImplBase.f1209;
        if (i5 == -1) {
            int i6 = audioAttributesImplBase.f1211;
            int i7 = AudioAttributesCompat.f1205;
            if ((i4 & 1) != 1) {
                i2 = 4;
                if ((i4 & 4) != 4) {
                    switch (i6) {
                        case 2:
                            i2 = 0;
                            break;
                        case 3:
                            i2 = 8;
                            break;
                        case 4:
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i2 = 5;
                            break;
                        case 6:
                            i2 = 2;
                            break;
                        case 11:
                            i2 = 10;
                            break;
                        case 12:
                        default:
                            i2 = 3;
                            break;
                        case 13:
                            i2 = 1;
                            break;
                    }
                } else {
                    i2 = 6;
                }
            } else {
                i2 = 7;
            }
        } else {
            i2 = i5;
        }
        if (i2 == 6) {
            i4 |= 4;
        } else if (i2 == 7) {
            i4 |= 1;
        }
        return i3 == (i4 & 273) && this.f1211 == audioAttributesImplBase.f1211 && this.f1209 == i5;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1210), Integer.valueOf(this.f1212), Integer.valueOf(this.f1211), Integer.valueOf(this.f1209)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f1209 != -1) {
            sb.append(" stream=");
            sb.append(this.f1209);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i2 = this.f1211;
        int i3 = AudioAttributesCompat.f1205;
        switch (i2) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case 5:
                str = "USAGE_NOTIFICATION";
                break;
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 15:
            default:
                str = f30.m5276(i2, "unknown usage ");
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.f1210);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f1212).toUpperCase());
        return sb.toString();
    }
}
