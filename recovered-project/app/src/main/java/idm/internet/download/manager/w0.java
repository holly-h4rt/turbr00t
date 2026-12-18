package idm.internet.download.manager;

import android.widget.SeekBar;
import carbon.widget.CheckBox;
import i.d43;
import i.li1;
import i.m30;
import i.mi1;
import idm.internet.download.manager.MainActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w0 implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18337;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f18338;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f18339;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f18340;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18341;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18342;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ CheckBox f18343;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ MainActivity.a f18344;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ AtomicInteger f18345;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ SeekBar f18346;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ AtomicBoolean f18347;

    public w0(MainActivity.a aVar, AtomicBoolean atomicBoolean, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, CheckBox checkBox4, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, AtomicBoolean atomicBoolean2, AtomicInteger atomicInteger) {
        this.f18344 = aVar;
        this.f18340 = atomicBoolean;
        this.f18341 = checkBox;
        this.f18343 = checkBox2;
        this.f18342 = checkBox3;
        this.f18337 = checkBox4;
        this.f18338 = seekBar;
        this.f18339 = seekBar2;
        this.f18346 = seekBar3;
        this.f18347 = atomicBoolean2;
        this.f18345 = atomicInteger;
    }

    @Override // i.li1
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        this.f18340.set(true);
        boolean isChecked = this.f18341.isChecked();
        boolean isChecked2 = this.f18343.isChecked();
        boolean isChecked3 = this.f18342.isChecked();
        boolean m2625 = this.f18337.m2625();
        int progress = this.f18338.getProgress() + 1;
        new v0(this, this.f18344.getActivity(), isChecked, isChecked3, isChecked2, m2625, d43.m4617(this.f18339.getProgress(), false), progress, d43.m4617(this.f18346.getProgress(), true)).execute();
    }
}
