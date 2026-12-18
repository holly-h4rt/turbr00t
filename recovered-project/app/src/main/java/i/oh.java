package i;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.turbr00t.idm.R;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class oh extends Fragment {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public wh f10722;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Handler f10723 = new Handler(Looper.getMainLooper());

    public final void dismiss() {
        m7665();
        wh whVar = this.f10722;
        whVar.f15760 = false;
        if (!whVar.f15758 && isAdded()) {
            getParentFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        }
        Context context = getContext();
        if (context != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : context.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                if (str.equals(str2)) {
                    wh whVar2 = this.f10722;
                    whVar2.f15762 = true;
                    this.f10723.postDelayed(new nh(whVar2, 1), 600L);
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1) {
            wh whVar = this.f10722;
            whVar.f15758 = false;
            int i4 = -1;
            if (i3 != -1) {
                m7662(10, getString(R.string.generic_error_user_canceled));
                return;
            }
            if (whVar.f15754) {
                whVar.f15754 = false;
            } else {
                i4 = 1;
            }
            sh shVar = new sh(null, i4);
            if (whVar.f15757) {
                whVar.f15757 = false;
                Executor executor = whVar.f15770;
                if (executor == null) {
                    executor = new mh(1);
                }
                executor.execute(new z4(11, this, shVar));
            }
            dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r0v13, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r0v15, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r1v10, types: [i.wa1, i.rn1] */
    /* JADX WARN: Type inference failed for: r1v9, types: [i.wa1, i.rn1] */
    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        wh whVar = this.f10722;
        final int i2 = 1;
        if (whVar == null) {
            whVar = uh.m9489(this, getArguments().getBoolean("host_activity", true));
            this.f10722 = whVar;
        }
        rn1 rn1Var = whVar.f15756;
        rn1 rn1Var2 = rn1Var;
        if (rn1Var == null) {
            ?? wa1Var = new wa1();
            whVar.f15756 = wa1Var;
            rn1Var2 = wa1Var;
        }
        final int i3 = 0;
        rn1Var2.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var3;
                int i4 = i3;
                oh ohVar = this.f7256;
                int i5 = 0;
                CharSequence charSequence = null;
                if (i4 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar2 = ohVar.f10722;
                        if (whVar2.f15757) {
                            whVar2.f15757 = false;
                            Executor executor = whVar2.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar3 = ohVar.f10722;
                        rn1 rn1Var4 = whVar3.f15756;
                        rn1 rn1Var5 = rn1Var4;
                        if (rn1Var4 == null) {
                            ?? wa1Var2 = new wa1();
                            whVar3.f15756 = wa1Var2;
                            rn1Var5 = wa1Var2;
                        }
                        wh.m9796(rn1Var5, null);
                        return;
                    }
                    return;
                }
                if (i4 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i6 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i6) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i6 = 8;
                            break;
                        case 18:
                        case 21:
                            i6 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i6);
                        }
                        wh whVar4 = ohVar.f10722;
                        if (i6 == 5) {
                            int i7 = whVar4.f15759;
                            if (i7 == 0 || i7 == 3) {
                                ohVar.m7663(i6, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar4.f15777) {
                                ohVar.m7662(i6, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i6, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i5 = 2000;
                                handler.postDelayed(hhVar, i5);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i6;
                        }
                        ohVar.m7662(i6, charSequence2);
                    }
                } else {
                    if (i4 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i4 != 3) {
                            if (i4 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar5 = ohVar.f10722;
                                        String str2 = whVar5.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar5.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i4 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar6 = ohVar.f10722;
                                rn1 rn1Var6 = whVar6.f15778;
                                rn1Var3 = rn1Var6;
                                if (rn1Var6 == null) {
                                    ?? wa1Var3 = new wa1();
                                    whVar6.f15778 = wa1Var3;
                                    rn1Var3 = wa1Var3;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar7 = ohVar.f10722;
                                rn1 rn1Var7 = whVar7.f15773;
                                rn1Var3 = rn1Var7;
                                if (rn1Var7 == null) {
                                    ?? wa1Var4 = new wa1();
                                    whVar7.f15773 = wa1Var4;
                                    rn1Var3 = wa1Var4;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var8 = whVar9.f15774;
                            rn1Var3 = rn1Var8;
                            if (rn1Var8 == null) {
                                ?? wa1Var5 = new wa1();
                                whVar9.f15774 = wa1Var5;
                                rn1Var3 = wa1Var5;
                            }
                        }
                        wh.m9796(rn1Var3, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
        wh whVar2 = this.f10722;
        rn1 rn1Var3 = whVar2.f15779;
        rn1 rn1Var4 = rn1Var3;
        if (rn1Var3 == null) {
            ?? wa1Var2 = new wa1();
            whVar2.f15779 = wa1Var2;
            rn1Var4 = wa1Var2;
        }
        rn1Var4.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var32;
                int i4 = i2;
                oh ohVar = this.f7256;
                int i5 = 0;
                CharSequence charSequence = null;
                if (i4 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar22 = ohVar.f10722;
                        if (whVar22.f15757) {
                            whVar22.f15757 = false;
                            Executor executor = whVar22.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar3 = ohVar.f10722;
                        rn1 rn1Var42 = whVar3.f15756;
                        rn1 rn1Var5 = rn1Var42;
                        if (rn1Var42 == null) {
                            ?? wa1Var22 = new wa1();
                            whVar3.f15756 = wa1Var22;
                            rn1Var5 = wa1Var22;
                        }
                        wh.m9796(rn1Var5, null);
                        return;
                    }
                    return;
                }
                if (i4 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i6 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i6) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i6 = 8;
                            break;
                        case 18:
                        case 21:
                            i6 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i6);
                        }
                        wh whVar4 = ohVar.f10722;
                        if (i6 == 5) {
                            int i7 = whVar4.f15759;
                            if (i7 == 0 || i7 == 3) {
                                ohVar.m7663(i6, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar4.f15777) {
                                ohVar.m7662(i6, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i6, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i5 = 2000;
                                handler.postDelayed(hhVar, i5);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i6;
                        }
                        ohVar.m7662(i6, charSequence2);
                    }
                } else {
                    if (i4 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i4 != 3) {
                            if (i4 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar5 = ohVar.f10722;
                                        String str2 = whVar5.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar5.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i4 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar6 = ohVar.f10722;
                                rn1 rn1Var6 = whVar6.f15778;
                                rn1Var32 = rn1Var6;
                                if (rn1Var6 == null) {
                                    ?? wa1Var3 = new wa1();
                                    whVar6.f15778 = wa1Var3;
                                    rn1Var32 = wa1Var3;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar7 = ohVar.f10722;
                                rn1 rn1Var7 = whVar7.f15773;
                                rn1Var32 = rn1Var7;
                                if (rn1Var7 == null) {
                                    ?? wa1Var4 = new wa1();
                                    whVar7.f15773 = wa1Var4;
                                    rn1Var32 = wa1Var4;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var8 = whVar9.f15774;
                            rn1Var32 = rn1Var8;
                            if (rn1Var8 == null) {
                                ?? wa1Var5 = new wa1();
                                whVar9.f15774 = wa1Var5;
                                rn1Var32 = wa1Var5;
                            }
                        }
                        wh.m9796(rn1Var32, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
        wh whVar3 = this.f10722;
        rn1 rn1Var5 = whVar3.f15780;
        rn1 rn1Var6 = rn1Var5;
        if (rn1Var5 == null) {
            ?? wa1Var3 = new wa1();
            whVar3.f15780 = wa1Var3;
            rn1Var6 = wa1Var3;
        }
        final int i4 = 2;
        rn1Var6.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var32;
                int i42 = i4;
                oh ohVar = this.f7256;
                int i5 = 0;
                CharSequence charSequence = null;
                if (i42 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar22 = ohVar.f10722;
                        if (whVar22.f15757) {
                            whVar22.f15757 = false;
                            Executor executor = whVar22.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar32 = ohVar.f10722;
                        rn1 rn1Var42 = whVar32.f15756;
                        rn1 rn1Var52 = rn1Var42;
                        if (rn1Var42 == null) {
                            ?? wa1Var22 = new wa1();
                            whVar32.f15756 = wa1Var22;
                            rn1Var52 = wa1Var22;
                        }
                        wh.m9796(rn1Var52, null);
                        return;
                    }
                    return;
                }
                if (i42 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i6 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i6) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i6 = 8;
                            break;
                        case 18:
                        case 21:
                            i6 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i6);
                        }
                        wh whVar4 = ohVar.f10722;
                        if (i6 == 5) {
                            int i7 = whVar4.f15759;
                            if (i7 == 0 || i7 == 3) {
                                ohVar.m7663(i6, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar4.f15777) {
                                ohVar.m7662(i6, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i6, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i5 = 2000;
                                handler.postDelayed(hhVar, i5);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i6;
                        }
                        ohVar.m7662(i6, charSequence2);
                    }
                } else {
                    if (i42 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i42 != 3) {
                            if (i42 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar5 = ohVar.f10722;
                                        String str2 = whVar5.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar5.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i42 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar6 = ohVar.f10722;
                                rn1 rn1Var62 = whVar6.f15778;
                                rn1Var32 = rn1Var62;
                                if (rn1Var62 == null) {
                                    ?? wa1Var32 = new wa1();
                                    whVar6.f15778 = wa1Var32;
                                    rn1Var32 = wa1Var32;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar7 = ohVar.f10722;
                                rn1 rn1Var7 = whVar7.f15773;
                                rn1Var32 = rn1Var7;
                                if (rn1Var7 == null) {
                                    ?? wa1Var4 = new wa1();
                                    whVar7.f15773 = wa1Var4;
                                    rn1Var32 = wa1Var4;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var8 = whVar9.f15774;
                            rn1Var32 = rn1Var8;
                            if (rn1Var8 == null) {
                                ?? wa1Var5 = new wa1();
                                whVar9.f15774 = wa1Var5;
                                rn1Var32 = wa1Var5;
                            }
                        }
                        wh.m9796(rn1Var32, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
        wh whVar4 = this.f10722;
        rn1 rn1Var7 = whVar4.f15774;
        rn1 rn1Var8 = rn1Var7;
        if (rn1Var7 == null) {
            ?? wa1Var4 = new wa1();
            whVar4.f15774 = wa1Var4;
            rn1Var8 = wa1Var4;
        }
        final int i5 = 3;
        rn1Var8.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var32;
                int i42 = i5;
                oh ohVar = this.f7256;
                int i52 = 0;
                CharSequence charSequence = null;
                if (i42 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar22 = ohVar.f10722;
                        if (whVar22.f15757) {
                            whVar22.f15757 = false;
                            Executor executor = whVar22.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar32 = ohVar.f10722;
                        rn1 rn1Var42 = whVar32.f15756;
                        rn1 rn1Var52 = rn1Var42;
                        if (rn1Var42 == null) {
                            ?? wa1Var22 = new wa1();
                            whVar32.f15756 = wa1Var22;
                            rn1Var52 = wa1Var22;
                        }
                        wh.m9796(rn1Var52, null);
                        return;
                    }
                    return;
                }
                if (i42 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i6 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i6) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i6 = 8;
                            break;
                        case 18:
                        case 21:
                            i6 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i6);
                        }
                        wh whVar42 = ohVar.f10722;
                        if (i6 == 5) {
                            int i7 = whVar42.f15759;
                            if (i7 == 0 || i7 == 3) {
                                ohVar.m7663(i6, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar42.f15777) {
                                ohVar.m7662(i6, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i6, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i52 = 2000;
                                handler.postDelayed(hhVar, i52);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i6;
                        }
                        ohVar.m7662(i6, charSequence2);
                    }
                } else {
                    if (i42 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i42 != 3) {
                            if (i42 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar5 = ohVar.f10722;
                                        String str2 = whVar5.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar5.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i42 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar6 = ohVar.f10722;
                                rn1 rn1Var62 = whVar6.f15778;
                                rn1Var32 = rn1Var62;
                                if (rn1Var62 == null) {
                                    ?? wa1Var32 = new wa1();
                                    whVar6.f15778 = wa1Var32;
                                    rn1Var32 = wa1Var32;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar7 = ohVar.f10722;
                                rn1 rn1Var72 = whVar7.f15773;
                                rn1Var32 = rn1Var72;
                                if (rn1Var72 == null) {
                                    ?? wa1Var42 = new wa1();
                                    whVar7.f15773 = wa1Var42;
                                    rn1Var32 = wa1Var42;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var82 = whVar9.f15774;
                            rn1Var32 = rn1Var82;
                            if (rn1Var82 == null) {
                                ?? wa1Var5 = new wa1();
                                whVar9.f15774 = wa1Var5;
                                rn1Var32 = wa1Var5;
                            }
                        }
                        wh.m9796(rn1Var32, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
        wh whVar5 = this.f10722;
        rn1 rn1Var9 = whVar5.f15772;
        rn1 rn1Var10 = rn1Var9;
        if (rn1Var9 == null) {
            ?? wa1Var5 = new wa1();
            whVar5.f15772 = wa1Var5;
            rn1Var10 = wa1Var5;
        }
        final int i6 = 4;
        rn1Var10.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var32;
                int i42 = i6;
                oh ohVar = this.f7256;
                int i52 = 0;
                CharSequence charSequence = null;
                if (i42 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar22 = ohVar.f10722;
                        if (whVar22.f15757) {
                            whVar22.f15757 = false;
                            Executor executor = whVar22.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar32 = ohVar.f10722;
                        rn1 rn1Var42 = whVar32.f15756;
                        rn1 rn1Var52 = rn1Var42;
                        if (rn1Var42 == null) {
                            ?? wa1Var22 = new wa1();
                            whVar32.f15756 = wa1Var22;
                            rn1Var52 = wa1Var22;
                        }
                        wh.m9796(rn1Var52, null);
                        return;
                    }
                    return;
                }
                if (i42 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i62 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i62) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i62 = 8;
                            break;
                        case 18:
                        case 21:
                            i62 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i62);
                        }
                        wh whVar42 = ohVar.f10722;
                        if (i62 == 5) {
                            int i7 = whVar42.f15759;
                            if (i7 == 0 || i7 == 3) {
                                ohVar.m7663(i62, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar42.f15777) {
                                ohVar.m7662(i62, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i62, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i52 = 2000;
                                handler.postDelayed(hhVar, i52);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i62;
                        }
                        ohVar.m7662(i62, charSequence2);
                    }
                } else {
                    if (i42 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i42 != 3) {
                            if (i42 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar52 = ohVar.f10722;
                                        String str2 = whVar52.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar52.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i42 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar6 = ohVar.f10722;
                                rn1 rn1Var62 = whVar6.f15778;
                                rn1Var32 = rn1Var62;
                                if (rn1Var62 == null) {
                                    ?? wa1Var32 = new wa1();
                                    whVar6.f15778 = wa1Var32;
                                    rn1Var32 = wa1Var32;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar7 = ohVar.f10722;
                                rn1 rn1Var72 = whVar7.f15773;
                                rn1Var32 = rn1Var72;
                                if (rn1Var72 == null) {
                                    ?? wa1Var42 = new wa1();
                                    whVar7.f15773 = wa1Var42;
                                    rn1Var32 = wa1Var42;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var82 = whVar9.f15774;
                            rn1Var32 = rn1Var82;
                            if (rn1Var82 == null) {
                                ?? wa1Var52 = new wa1();
                                whVar9.f15774 = wa1Var52;
                                rn1Var32 = wa1Var52;
                            }
                        }
                        wh.m9796(rn1Var32, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
        wh whVar6 = this.f10722;
        rn1 rn1Var11 = whVar6.f15773;
        rn1 rn1Var12 = rn1Var11;
        if (rn1Var11 == null) {
            ?? wa1Var6 = new wa1();
            whVar6.f15773 = wa1Var6;
            rn1Var12 = wa1Var6;
        }
        final int i7 = 5;
        rn1Var12.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var32;
                int i42 = i7;
                oh ohVar = this.f7256;
                int i52 = 0;
                CharSequence charSequence = null;
                if (i42 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar22 = ohVar.f10722;
                        if (whVar22.f15757) {
                            whVar22.f15757 = false;
                            Executor executor = whVar22.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar32 = ohVar.f10722;
                        rn1 rn1Var42 = whVar32.f15756;
                        rn1 rn1Var52 = rn1Var42;
                        if (rn1Var42 == null) {
                            ?? wa1Var22 = new wa1();
                            whVar32.f15756 = wa1Var22;
                            rn1Var52 = wa1Var22;
                        }
                        wh.m9796(rn1Var52, null);
                        return;
                    }
                    return;
                }
                if (i42 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i62 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i62) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i62 = 8;
                            break;
                        case 18:
                        case 21:
                            i62 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i62);
                        }
                        wh whVar42 = ohVar.f10722;
                        if (i62 == 5) {
                            int i72 = whVar42.f15759;
                            if (i72 == 0 || i72 == 3) {
                                ohVar.m7663(i62, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar42.f15777) {
                                ohVar.m7662(i62, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i62, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i52 = 2000;
                                handler.postDelayed(hhVar, i52);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i62;
                        }
                        ohVar.m7662(i62, charSequence2);
                    }
                } else {
                    if (i42 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i42 != 3) {
                            if (i42 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar52 = ohVar.f10722;
                                        String str2 = whVar52.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar52.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i42 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar62 = ohVar.f10722;
                                rn1 rn1Var62 = whVar62.f15778;
                                rn1Var32 = rn1Var62;
                                if (rn1Var62 == null) {
                                    ?? wa1Var32 = new wa1();
                                    whVar62.f15778 = wa1Var32;
                                    rn1Var32 = wa1Var32;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar7 = ohVar.f10722;
                                rn1 rn1Var72 = whVar7.f15773;
                                rn1Var32 = rn1Var72;
                                if (rn1Var72 == null) {
                                    ?? wa1Var42 = new wa1();
                                    whVar7.f15773 = wa1Var42;
                                    rn1Var32 = wa1Var42;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var82 = whVar9.f15774;
                            rn1Var32 = rn1Var82;
                            if (rn1Var82 == null) {
                                ?? wa1Var52 = new wa1();
                                whVar9.f15774 = wa1Var52;
                                rn1Var32 = wa1Var52;
                            }
                        }
                        wh.m9796(rn1Var32, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
        wh whVar7 = this.f10722;
        rn1 rn1Var13 = whVar7.f15778;
        rn1 rn1Var14 = rn1Var13;
        if (rn1Var13 == null) {
            ?? wa1Var7 = new wa1();
            whVar7.f15778 = wa1Var7;
            rn1Var14 = wa1Var7;
        }
        final int i8 = 6;
        rn1Var14.m9783(this, new nr1(this) { // from class: i.ih

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ oh f7256;

            {
                this.f7256 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:89:0x0128, code lost:
            
                if (i.e10.m5052(r9) == false) goto L82;
             */
            /* JADX WARN: Type inference failed for: r9v22, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v37, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v39, types: [i.wa1, i.rn1] */
            /* JADX WARN: Type inference failed for: r9v4, types: [i.wa1, i.rn1] */
            @Override // i.nr1
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo6107(Object obj) {
                rn1 rn1Var32;
                int i42 = i8;
                oh ohVar = this.f7256;
                int i52 = 0;
                CharSequence charSequence = null;
                if (i42 == 0) {
                    sh shVar = (sh) obj;
                    if (shVar != null) {
                        wh whVar22 = ohVar.f10722;
                        if (whVar22.f15757) {
                            whVar22.f15757 = false;
                            Executor executor = whVar22.f15770;
                            if (executor == null) {
                                executor = new mh(1);
                            }
                            executor.execute(new z4(11, ohVar, shVar));
                        }
                        ohVar.dismiss();
                        wh whVar32 = ohVar.f10722;
                        rn1 rn1Var42 = whVar32.f15756;
                        rn1 rn1Var52 = rn1Var42;
                        if (rn1Var42 == null) {
                            ?? wa1Var22 = new wa1();
                            whVar32.f15756 = wa1Var22;
                            rn1Var52 = wa1Var22;
                        }
                        wh.m9796(rn1Var52, null);
                        return;
                    }
                    return;
                }
                if (i42 == 1) {
                    fh fhVar = (fh) obj;
                    if (fhVar == null) {
                        return;
                    }
                    int i62 = fhVar.f5603;
                    CharSequence charSequence2 = fhVar.f5602;
                    switch (i62) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 20:
                        case 22:
                            break;
                        case 6:
                        case 16:
                        case 17:
                        case 19:
                        default:
                            i62 = 8;
                            break;
                        case 18:
                        case 21:
                            i62 = 1;
                            break;
                    }
                    ohVar.getContext();
                    if (ohVar.m7657()) {
                        if (charSequence2 == null) {
                            charSequence2 = lt2.m6890(ohVar.getContext(), i62);
                        }
                        wh whVar42 = ohVar.f10722;
                        if (i62 == 5) {
                            int i72 = whVar42.f15759;
                            if (i72 == 0 || i72 == 3) {
                                ohVar.m7663(i62, charSequence2);
                            }
                            ohVar.dismiss();
                        } else {
                            if (whVar42.f15777) {
                                ohVar.m7662(i62, charSequence2);
                            } else {
                                ohVar.m7660(charSequence2);
                                Handler handler = ohVar.f10723;
                                hh hhVar = new hh(ohVar, i62, charSequence2, 0);
                                Context context = ohVar.getContext();
                                if (context != null) {
                                    String str = Build.MODEL;
                                }
                                i52 = 2000;
                                handler.postDelayed(hhVar, i52);
                            }
                            ohVar.f10722.f15777 = true;
                        }
                    } else {
                        if (charSequence2 == null) {
                            charSequence2 = ohVar.getString(R.string.default_error_msg) + " " + i62;
                        }
                        ohVar.m7662(i62, charSequence2);
                    }
                } else {
                    if (i42 != 2) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (i42 != 3) {
                            if (i42 == 4) {
                                if (booleanValue) {
                                    if (ohVar.m7659()) {
                                        ohVar.m7658();
                                    } else {
                                        wh whVar52 = ohVar.f10722;
                                        String str2 = whVar52.f15767;
                                        if (str2 != null) {
                                            charSequence = str2;
                                        } else {
                                            t80 t80Var = whVar52.f15765;
                                            if (t80Var != null && (charSequence = (CharSequence) t80Var.f13864) == null) {
                                                charSequence = "";
                                            }
                                        }
                                        if (charSequence == null) {
                                            charSequence = ohVar.getString(R.string.default_error_msg);
                                        }
                                        ohVar.m7662(13, charSequence);
                                        ohVar.m7664(2);
                                    }
                                    ohVar.f10722.m9801(false);
                                    return;
                                }
                                return;
                            }
                            if (i42 != 5) {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7664(1);
                                ohVar.dismiss();
                                wh whVar62 = ohVar.f10722;
                                rn1 rn1Var62 = whVar62.f15778;
                                rn1Var32 = rn1Var62;
                                if (rn1Var62 == null) {
                                    ?? wa1Var32 = new wa1();
                                    whVar62.f15778 = wa1Var32;
                                    rn1Var32 = wa1Var32;
                                }
                            } else {
                                if (!booleanValue) {
                                    return;
                                }
                                ohVar.m7662(22, ohVar.getString(R.string.content_view_more_options_button_clicked));
                                ohVar.m7664(4);
                                wh whVar72 = ohVar.f10722;
                                rn1 rn1Var72 = whVar72.f15773;
                                rn1Var32 = rn1Var72;
                                if (rn1Var72 == null) {
                                    ?? wa1Var42 = new wa1();
                                    whVar72.f15773 = wa1Var42;
                                    rn1Var32 = wa1Var42;
                                }
                            }
                        } else {
                            if (!booleanValue) {
                                return;
                            }
                            if (ohVar.m7657()) {
                                ohVar.m7660(ohVar.getString(R.string.fingerprint_not_recognized));
                            }
                            wh whVar8 = ohVar.f10722;
                            if (whVar8.f15757) {
                                Executor executor2 = whVar8.f15770;
                                if (executor2 == null) {
                                    executor2 = new mh(1);
                                }
                                executor2.execute(new gh(ohVar, 1));
                            }
                            wh whVar9 = ohVar.f10722;
                            rn1 rn1Var82 = whVar9.f15774;
                            rn1Var32 = rn1Var82;
                            if (rn1Var82 == null) {
                                ?? wa1Var52 = new wa1();
                                whVar9.f15774 = wa1Var52;
                                rn1Var32 = wa1Var52;
                            }
                        }
                        wh.m9796(rn1Var32, Boolean.FALSE);
                        return;
                    }
                    CharSequence charSequence3 = (CharSequence) obj;
                    if (charSequence3 == null) {
                        return;
                    }
                    if (ohVar.m7657()) {
                        ohVar.m7660(charSequence3);
                    }
                }
                ohVar.f10722.m9797(null);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && qk0.m8567(this.f10722.f15755)) {
            wh whVar = this.f10722;
            whVar.f15761 = true;
            this.f10723.postDelayed(new nh(whVar, 2), 250L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        wh whVar = this.f10722;
        if (!whVar.f15760 || whVar.f15758) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (isRemoving()) {
            if (activity == null || !activity.isChangingConfigurations()) {
                m7664(0);
            }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean m7657() {
        if (getContext() != null && this.f10722.f15763 != null) {
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
        }
        return false;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m7658() {
        CharSequence charSequence;
        CharSequence charSequence2;
        String string;
        int i2;
        Context context = getContext();
        KeyguardManager keyguardManager = context != null ? (KeyguardManager) context.getSystemService(KeyguardManager.class) : null;
        if (keyguardManager == null) {
            string = getString(R.string.generic_error_no_keyguard);
            i2 = 12;
        } else {
            t80 t80Var = this.f10722.f15765;
            if (t80Var != null) {
                charSequence2 = (CharSequence) t80Var.f13863;
                charSequence = (CharSequence) t80Var.f13865;
            } else {
                charSequence = null;
                charSequence2 = null;
            }
            Intent createConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(charSequence2, charSequence != null ? charSequence : null);
            if (createConfirmDeviceCredentialIntent != null) {
                this.f10722.f15758 = true;
                if (m7657()) {
                    m7665();
                }
                createConfirmDeviceCredentialIntent.setFlags(134742016);
                startActivityForResult(createConfirmDeviceCredentialIntent, 1);
                return;
            }
            string = getString(R.string.generic_error_no_device_credential);
            i2 = 14;
        }
        m7662(i2, string);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m7659() {
        return false;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m7660(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(R.string.default_error_msg);
        }
        this.f10722.m9800(2);
        this.f10722.m9798(charSequence);
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [i.sn, java.lang.Object] */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m7661() {
        CharSequence charSequence;
        CharSequence charSequence2;
        String string;
        int i2;
        CancellationSignal cancellationSignal;
        if (this.f10722.f15760 || getContext() == null) {
            return;
        }
        wh whVar = this.f10722;
        whVar.f15760 = true;
        whVar.f15757 = true;
        Context context = getContext();
        if (context != null) {
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                if (Build.VERSION.SDK_INT == 29) {
                    int i3 = this.f10722.f15755;
                    if ((i3 & 255) == 255 && qk0.m8567(i3)) {
                        this.f10722.f15754 = true;
                    }
                }
            }
            m7658();
            return;
        }
        CharSequence charSequence3 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        t80 t80Var = null;
        if (m7657()) {
            Context applicationContext = requireContext().getApplicationContext();
            FingerprintManager m9163 = sk0.m9163(applicationContext);
            if (m9163 == null || !sk0.m9162(m9163)) {
                i2 = 12;
            } else {
                FingerprintManager m91632 = sk0.m9163(applicationContext);
                i2 = (m91632 == null || !sk0.m9165(m91632)) ? 11 : 0;
            }
            if (i2 != 0) {
                m7662(i2, lt2.m6890(applicationContext, i2));
                return;
            }
            if (!isAdded()) {
                return;
            }
            this.f10722.f15777 = true;
            String str = Build.MODEL;
            if (!e10.m5052(applicationContext)) {
                this.f10723.postDelayed(new gh(this, 0), 500L);
                boolean z = getArguments().getBoolean("host_activity", true);
                lk0 lk0Var = new lk0();
                Bundle bundle = new Bundle();
                bundle.putBoolean("host_activity", z);
                lk0Var.setArguments(bundle);
                lk0Var.show(getParentFragmentManager(), "i.lk0");
            }
            wh whVar2 = this.f10722;
            whVar2.f15759 = 0;
            th thVar = whVar2.f15763;
            if (thVar != null) {
                Cipher cipher = thVar.f14077;
                if (cipher != null) {
                    t80Var = new t80(cipher);
                } else {
                    Signature signature = thVar.f14078;
                    if (signature != null) {
                        t80Var = new t80(signature);
                    } else {
                        Mac mac = thVar.f14079;
                        if (mac != null) {
                            t80Var = new t80(mac);
                        } else {
                            int i4 = Build.VERSION.SDK_INT;
                            if ((i4 < 30 || thVar.f14073 == null) && ((i4 < 33 || thVar.f14074 == null) && i4 >= 36)) {
                                ky.m6639();
                            }
                        }
                    }
                }
            }
            wh whVar3 = this.f10722;
            tn tnVar = whVar3.f15768;
            if (tnVar == null) {
                tnVar = new tn();
                whVar3.f15768 = tnVar;
            }
            sn snVar = tnVar.f14197;
            sn snVar2 = snVar;
            if (snVar == null) {
                ?? obj = new Object();
                tnVar.f14197 = obj;
                snVar2 = obj;
            }
            wh whVar4 = this.f10722;
            nb nbVar = whVar4.f15764;
            if (nbVar == null) {
                nbVar = new nb(new vb(whVar4));
                whVar4.f15764 = nbVar;
            }
            if (nbVar.f10166 == null) {
                nbVar.f10166 = new p12(20);
            }
            try {
                synchronized (snVar2) {
                    if (snVar2.f13546 == null) {
                        CancellationSignal cancellationSignal2 = new CancellationSignal();
                        snVar2.f13546 = cancellationSignal2;
                        if (snVar2.f13545) {
                            cancellationSignal2.cancel();
                        }
                    }
                    cancellationSignal = snVar2.f13546;
                }
                FingerprintManager m91633 = sk0.m9163(applicationContext);
                if (m91633 != null) {
                    sk0.m9164(m91633, sk0.m9161(t80Var), cancellationSignal, new rk0());
                    return;
                }
                return;
            } catch (NullPointerException unused) {
                string = lt2.m6890(applicationContext, 1);
            }
        } else {
            BiometricPrompt.Builder m6259 = jh.m6259(requireContext().getApplicationContext());
            t80 t80Var2 = this.f10722.f15765;
            if (t80Var2 != null) {
                charSequence2 = (CharSequence) t80Var2.f13863;
                charSequence = (CharSequence) t80Var2.f13865;
            } else {
                charSequence = null;
                charSequence2 = null;
            }
            if (charSequence2 != null) {
                jh.m6261(m6259, charSequence2);
            }
            if (charSequence != null) {
                jh.m6260(m6259, charSequence);
            }
            wh whVar5 = this.f10722;
            String str2 = whVar5.f15767;
            if (str2 != null) {
                charSequence3 = str2;
            } else {
                t80 t80Var3 = whVar5.f15765;
                if (t80Var3 != null && (charSequence3 = (CharSequence) t80Var3.f13864) == null) {
                    charSequence3 = "";
                }
            }
            if (!TextUtils.isEmpty(charSequence3)) {
                Executor executor = this.f10722.f15770;
                if (executor == null) {
                    executor = new mh(1);
                }
                wh whVar6 = this.f10722;
                wb wbVar = whVar6.f15769;
                if (wbVar == null) {
                    wbVar = new wb(whVar6, 3);
                    whVar6.f15769 = wbVar;
                }
                jh.m6258(m6259, charSequence3, executor, wbVar);
            }
            int i5 = Build.VERSION.SDK_INT;
            t80 t80Var4 = this.f10722.f15765;
            kh.m6536(m6259, true);
            int i6 = this.f10722.f15755;
            if (i5 >= 30) {
                lh.m6769(m6259, i6);
            } else {
                kh.m6535(m6259, qk0.m8567(i6));
            }
            if (i5 >= 35) {
                wh whVar7 = this.f10722;
                t80 t80Var5 = whVar7.f15765;
                if (whVar7.f15770 == null) {
                    new Handler(Looper.getMainLooper());
                }
                wh whVar8 = this.f10722;
                if (whVar8.f15766 == null) {
                    whVar8.f15766 = new wb(whVar8, 2);
                }
            }
            BiometricPrompt m6264 = jh.m6264(m6259);
            Context context2 = getContext();
            BiometricPrompt.CryptoObject m5624 = gi.m5624(this.f10722.f15763);
            wh whVar9 = this.f10722;
            tn tnVar2 = whVar9.f15768;
            if (tnVar2 == null) {
                tnVar2 = new tn();
                whVar9.f15768 = tnVar2;
            }
            CancellationSignal cancellationSignal3 = tnVar2.f14198;
            if (cancellationSignal3 == null) {
                cancellationSignal3 = new CancellationSignal();
                tnVar2.f14198 = cancellationSignal3;
            }
            mh mhVar = new mh(0);
            wh whVar10 = this.f10722;
            nb nbVar2 = whVar10.f15764;
            if (nbVar2 == null) {
                nbVar2 = new nb(new vb(whVar10));
                whVar10.f15764 = nbVar2;
            }
            mb mbVar = nbVar2.f10167;
            if (mbVar == null) {
                mb mbVar2 = new mb(nbVar2.f10168);
                nbVar2.f10167 = mbVar2;
                mbVar = mbVar2;
            }
            try {
                if (m5624 == null) {
                    jh.m6262(m6264, cancellationSignal3, mhVar, mbVar);
                } else {
                    jh.m6263(m6264, m5624, cancellationSignal3, mhVar, mbVar);
                }
                return;
            } catch (NullPointerException unused2) {
                string = context2 != null ? context2.getString(R.string.default_error_msg) : "";
            }
        }
        m7662(1, string);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m7662(int i2, CharSequence charSequence) {
        m7663(i2, charSequence);
        dismiss();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m7663(int i2, CharSequence charSequence) {
        wh whVar = this.f10722;
        if (whVar.f15758 || !whVar.f15757) {
            return;
        }
        whVar.f15757 = false;
        Executor executor = whVar.f15770;
        if (executor == null) {
            executor = new mh(1);
        }
        executor.execute(new hh(this, i2, charSequence, 1));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7664(int i2) {
        if (i2 == 3 || !this.f10722.f15761) {
            if (m7657()) {
                this.f10722.f15759 = i2;
                if (i2 == 1) {
                    m7663(10, lt2.m6890(getContext(), 10));
                }
            }
            wh whVar = this.f10722;
            tn tnVar = whVar.f15768;
            if (tnVar == null) {
                tnVar = new tn();
                whVar.f15768 = tnVar;
            }
            tnVar.m9363();
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m7665() {
        this.f10722.f15760 = false;
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            lk0 lk0Var = (lk0) parentFragmentManager.findFragmentByTag("i.lk0");
            if (lk0Var != null) {
                if (lk0Var.isAdded()) {
                    lk0Var.dismissAllowingStateLoss();
                } else {
                    parentFragmentManager.beginTransaction().remove(lk0Var).commitAllowingStateLoss();
                }
            }
        }
    }
}
