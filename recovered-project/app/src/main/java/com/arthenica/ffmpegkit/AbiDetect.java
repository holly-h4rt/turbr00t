package com.arthenica.ffmpegkit;

import i.e10;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class AbiDetect {
    static {
        e10.m5044("ffmpegkit_abidetect");
    }

    public static native String getNativeAbi();

    public static native String getNativeBuildConf();

    public static native String getNativeCpuAbi();

    public static native boolean isNativeLTSBuild();
}
