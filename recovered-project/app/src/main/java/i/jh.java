package i;

import android.content.Context;
import android.content.DialogInterface;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jh {
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m6257(BiometricPrompt.Builder builder, CharSequence charSequence) {
        builder.setDescription(charSequence);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static void m6258(BiometricPrompt.Builder builder, CharSequence charSequence, Executor executor, DialogInterface.OnClickListener onClickListener) {
        builder.setNegativeButton(charSequence, executor, onClickListener);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static BiometricPrompt.Builder m6259(Context context) {
        return new BiometricPrompt.Builder(context);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m6260(BiometricPrompt.Builder builder, CharSequence charSequence) {
        builder.setSubtitle(charSequence);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m6261(BiometricPrompt.Builder builder, CharSequence charSequence) {
        builder.setTitle(charSequence);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m6262(BiometricPrompt biometricPrompt, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
        biometricPrompt.authenticate(cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m6263(BiometricPrompt biometricPrompt, BiometricPrompt.CryptoObject cryptoObject, CancellationSignal cancellationSignal, Executor executor, BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback) {
        biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, biometricPrompt$AuthenticationCallback);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static BiometricPrompt m6264(BiometricPrompt.Builder builder) {
        return builder.build();
    }
}
