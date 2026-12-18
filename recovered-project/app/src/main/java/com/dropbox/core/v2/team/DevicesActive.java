package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DevicesActive {

    /* renamed from: android, reason: collision with root package name */
    protected final List<Long> f18716android;
    protected final List<Long> ios;
    protected final List<Long> linux;
    protected final List<Long> macos;
    protected final List<Long> other;
    protected final List<Long> total;
    protected final List<Long> windows;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DevicesActive> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DevicesActive deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                List list2 = null;
                List list3 = null;
                List list4 = null;
                List list5 = null;
                List list6 = null;
                List list7 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("windows".equals(mo4081)) {
                        list = (List) f30.m5272(f61Var);
                    } else if ("macos".equals(mo4081)) {
                        list2 = (List) f30.m5272(f61Var);
                    } else if ("linux".equals(mo4081)) {
                        list3 = (List) f30.m5272(f61Var);
                    } else if ("ios".equals(mo4081)) {
                        list4 = (List) f30.m5272(f61Var);
                    } else if ("android".equals(mo4081)) {
                        list5 = (List) f30.m5272(f61Var);
                    } else if ("other".equals(mo4081)) {
                        list6 = (List) f30.m5272(f61Var);
                    } else if ("total".equals(mo4081)) {
                        list7 = (List) f30.m5272(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"windows\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"macos\" missing.";
                } else if (list3 == null) {
                    m5288 = "Required field \"linux\" missing.";
                } else if (list4 == null) {
                    m5288 = "Required field \"ios\" missing.";
                } else if (list5 == null) {
                    m5288 = "Required field \"android\" missing.";
                } else if (list6 == null) {
                    m5288 = "Required field \"other\" missing.";
                } else {
                    if (list7 != null) {
                        DevicesActive devicesActive = new DevicesActive(list, list2, list3, list4, list5, list6, list7);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(devicesActive, devicesActive.toStringMultiline());
                        return devicesActive;
                    }
                    m5288 = "Required field \"total\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DevicesActive devicesActive, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("windows");
            f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(f30.m5274(StoneSerializers.list(StoneSerializers.nullable(StoneSerializers.uInt64())), devicesActive.windows, w51Var, "macos"), devicesActive.macos, w51Var, "linux"), devicesActive.linux, w51Var, "ios"), devicesActive.ios, w51Var, "android"), devicesActive.f18716android, w51Var, "other"), devicesActive.other, w51Var, "total").serialize((StoneSerializer) devicesActive.total, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DevicesActive(List<Long> list, List<Long> list2, List<Long> list3, List<Long> list4, List<Long> list5, List<Long> list6, List<Long> list7) {
        if (list == null) {
            jk.m6316("Required value for 'windows' is null");
            throw null;
        }
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'windows' is null");
                throw null;
            }
        }
        this.windows = list;
        if (list2 == null) {
            jk.m6316("Required value for 'macos' is null");
            throw null;
        }
        Iterator<Long> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'macos' is null");
                throw null;
            }
        }
        this.macos = list2;
        if (list3 == null) {
            jk.m6316("Required value for 'linux' is null");
            throw null;
        }
        Iterator<Long> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                jk.m6316("An item in list 'linux' is null");
                throw null;
            }
        }
        this.linux = list3;
        if (list4 == null) {
            jk.m6316("Required value for 'ios' is null");
            throw null;
        }
        Iterator<Long> it4 = list4.iterator();
        while (it4.hasNext()) {
            if (it4.next() == null) {
                jk.m6316("An item in list 'ios' is null");
                throw null;
            }
        }
        this.ios = list4;
        if (list5 == null) {
            jk.m6316("Required value for 'android' is null");
            throw null;
        }
        Iterator<Long> it5 = list5.iterator();
        while (it5.hasNext()) {
            if (it5.next() == null) {
                jk.m6316("An item in list 'android' is null");
                throw null;
            }
        }
        this.f18716android = list5;
        if (list6 == null) {
            jk.m6316("Required value for 'other' is null");
            throw null;
        }
        Iterator<Long> it6 = list6.iterator();
        while (it6.hasNext()) {
            if (it6.next() == null) {
                jk.m6316("An item in list 'other' is null");
                throw null;
            }
        }
        this.other = list6;
        if (list7 == null) {
            jk.m6316("Required value for 'total' is null");
            throw null;
        }
        Iterator<Long> it7 = list7.iterator();
        while (it7.hasNext()) {
            if (it7.next() == null) {
                jk.m6316("An item in list 'total' is null");
                throw null;
            }
        }
        this.total = list7;
    }

    public boolean equals(Object obj) {
        DevicesActive devicesActive;
        List<Long> list;
        List<Long> list2;
        List<Long> list3;
        List<Long> list4;
        List<Long> list5;
        List<Long> list6;
        List<Long> list7;
        List<Long> list8;
        List<Long> list9;
        List<Long> list10;
        List<Long> list11;
        List<Long> list12;
        List<Long> list13;
        List<Long> list14;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.windows) == (list2 = (devicesActive = (DevicesActive) obj).windows) || list.equals(list2)) && (((list3 = this.macos) == (list4 = devicesActive.macos) || list3.equals(list4)) && (((list5 = this.linux) == (list6 = devicesActive.linux) || list5.equals(list6)) && (((list7 = this.ios) == (list8 = devicesActive.ios) || list7.equals(list8)) && (((list9 = this.f18716android) == (list10 = devicesActive.f18716android) || list9.equals(list10)) && (((list11 = this.other) == (list12 = devicesActive.other) || list11.equals(list12)) && ((list13 = this.total) == (list14 = devicesActive.total) || list13.equals(list14)))))));
        }
        return true;
    }

    public List<Long> getAndroid() {
        return this.f18716android;
    }

    public List<Long> getIos() {
        return this.ios;
    }

    public List<Long> getLinux() {
        return this.linux;
    }

    public List<Long> getMacos() {
        return this.macos;
    }

    public List<Long> getOther() {
        return this.other;
    }

    public List<Long> getTotal() {
        return this.total;
    }

    public List<Long> getWindows() {
        return this.windows;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.windows, this.macos, this.linux, this.ios, this.f18716android, this.other, this.total});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
