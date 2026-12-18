package androidx.work.impl;

import androidx.work.impl.WorkDatabase_Impl;
import i.a42;
import i.al2;
import i.b30;
import i.b42;
import i.dd3;
import i.e31;
import i.ed3;
import i.gx1;
import i.hl2;
import i.lq0;
import i.nd3;
import i.p12;
import i.pd3;
import i.qb;
import i.rc3;
import i.tc3;
import i.we0;
import i.xf0;
import i.zl1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/work/impl/WorkDatabase_Impl;", "Landroidx/work/impl/WorkDatabase;", "<init>", "()V", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final al2 f1718;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final al2 f1719;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final al2 f1720;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final al2 f1721;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final al2 f1722;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final al2 f1723;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final al2 f1724;

    public WorkDatabase_Impl() {
        final int i2 = 0;
        this.f1721 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i3 = i2;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        final int i3 = 1;
        this.f1722 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i32 = i3;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? i32 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        final int i4 = 2;
        this.f1719 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i32 = i4;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? i32 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        final int i5 = 3;
        this.f1720 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i32 = i5;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? i32 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        final int i6 = 4;
        this.f1724 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i32 = i6;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? i32 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        final int i7 = 5;
        this.f1723 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i32 = i7;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? i32 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        final int i8 = 6;
        this.f1718 = new al2(new lq0(this) { // from class: i.sc3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WorkDatabase_Impl f13431;

            {
                this.f13431 = this;
            }

            @Override // i.lq0
            public final Object invoke() {
                int i32 = i8;
                WorkDatabase_Impl workDatabase_Impl = this.f13431;
                return i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? i32 != 4 ? i32 != 5 ? new gx1(workDatabase_Impl) : new ed3(workDatabase_Impl) : new dd3(workDatabase_Impl) : new hl2(workDatabase_Impl) : new pd3(workDatabase_Impl) : new b30(workDatabase_Impl) : new nd3(workDatabase_Impl);
            }
        });
        new al2(new qb(this, 10));
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۖۖ */
    public final b30 mo2601() {
        return (b30) this.f1722.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۖۗ */
    public final gx1 mo2602() {
        return (gx1) this.f1718.getValue();
    }

    @Override // i.a72
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final we0 mo2608() {
        return new tc3(this);
    }

    @Override // i.a72
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final e31 mo2609() {
        return new e31(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // i.a72
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final LinkedHashMap mo2610() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b42 b42Var = a42.f2510;
        KClass orCreateKotlinClass = b42Var.getOrCreateKotlinClass(nd3.class);
        xf0 xf0Var = xf0.f16260;
        linkedHashMap.put(orCreateKotlinClass, xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(b30.class), xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(pd3.class), xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(hl2.class), xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(dd3.class), xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(ed3.class), xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(gx1.class), xf0Var);
        linkedHashMap.put(b42Var.getOrCreateKotlinClass(p12.class), xf0Var);
        return linkedHashMap;
    }

    @Override // i.a72
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final Set mo2611() {
        return new LinkedHashSet();
    }

    @Override // i.a72
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final List mo2612(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        int i2 = 13;
        int i3 = 14;
        arrayList.add(new zl1(i2, i3, 10));
        arrayList.add(new rc3(0));
        int i4 = 16;
        int i5 = 17;
        arrayList.add(new zl1(i4, i5, 11));
        int i6 = 18;
        arrayList.add(new zl1(i5, i6, 12));
        arrayList.add(new zl1(i6, 19, i2));
        arrayList.add(new rc3(1));
        arrayList.add(new zl1(20, 21, i3));
        int i7 = 23;
        arrayList.add(new zl1(22, i7, 15));
        arrayList.add(new zl1(i7, 24, i4));
        return arrayList;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۗۡ */
    public final nd3 mo2603() {
        return (nd3) this.f1721.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۗۢ */
    public final pd3 mo2604() {
        return (pd3) this.f1719.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۗۤ */
    public final ed3 mo2605() {
        return (ed3) this.f1723.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۗ۫ */
    public final hl2 mo2606() {
        return (hl2) this.f1720.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    /* renamed from: ۦۗ۬ */
    public final dd3 mo2607() {
        return (dd3) this.f1724.getValue();
    }
}
