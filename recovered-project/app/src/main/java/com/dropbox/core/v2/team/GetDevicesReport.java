package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.DevicesActive;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetDevicesReport extends BaseDfbReport {
    protected final DevicesActive active1Day;
    protected final DevicesActive active28Day;
    protected final DevicesActive active7Day;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetDevicesReport> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetDevicesReport deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetDevicesReport getDevicesReport = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                DevicesActive devicesActive = null;
                DevicesActive devicesActive2 = null;
                DevicesActive devicesActive3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("start_date".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("active_1_day".equals(mo4081)) {
                        devicesActive = DevicesActive.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("active_7_day".equals(mo4081)) {
                        devicesActive2 = DevicesActive.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("active_28_day".equals(mo4081)) {
                        devicesActive3 = DevicesActive.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"start_date\" missing.";
                } else if (devicesActive == null) {
                    m5288 = "Required field \"active_1_day\" missing.";
                } else if (devicesActive2 == null) {
                    m5288 = "Required field \"active_7_day\" missing.";
                } else {
                    if (devicesActive3 != null) {
                        getDevicesReport = new GetDevicesReport(str2, devicesActive, devicesActive2, devicesActive3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getDevicesReport, getDevicesReport.toStringMultiline());
                        return getDevicesReport;
                    }
                    m5288 = "Required field \"active_28_day\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getDevicesReport;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetDevicesReport getDevicesReport, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("start_date");
            StoneSerializers.string().serialize((StoneSerializer<String>) getDevicesReport.startDate, w51Var);
            w51Var.mo5803("active_1_day");
            DevicesActive.Serializer serializer = DevicesActive.Serializer.INSTANCE;
            serializer.serialize((DevicesActive.Serializer) getDevicesReport.active1Day, w51Var);
            w51Var.mo5803("active_7_day");
            serializer.serialize((DevicesActive.Serializer) getDevicesReport.active7Day, w51Var);
            w51Var.mo5803("active_28_day");
            serializer.serialize((DevicesActive.Serializer) getDevicesReport.active28Day, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetDevicesReport(String str, DevicesActive devicesActive, DevicesActive devicesActive2, DevicesActive devicesActive3) {
        super(str);
        if (devicesActive == null) {
            jk.m6316("Required value for 'active1Day' is null");
            throw null;
        }
        this.active1Day = devicesActive;
        if (devicesActive2 == null) {
            jk.m6316("Required value for 'active7Day' is null");
            throw null;
        }
        this.active7Day = devicesActive2;
        if (devicesActive3 != null) {
            this.active28Day = devicesActive3;
        } else {
            jk.m6316("Required value for 'active28Day' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public boolean equals(Object obj) {
        GetDevicesReport getDevicesReport;
        String str;
        String str2;
        DevicesActive devicesActive;
        DevicesActive devicesActive2;
        DevicesActive devicesActive3;
        DevicesActive devicesActive4;
        DevicesActive devicesActive5;
        DevicesActive devicesActive6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.startDate) == (str2 = (getDevicesReport = (GetDevicesReport) obj).startDate) || str.equals(str2)) && (((devicesActive = this.active1Day) == (devicesActive2 = getDevicesReport.active1Day) || devicesActive.equals(devicesActive2)) && (((devicesActive3 = this.active7Day) == (devicesActive4 = getDevicesReport.active7Day) || devicesActive3.equals(devicesActive4)) && ((devicesActive5 = this.active28Day) == (devicesActive6 = getDevicesReport.active28Day) || devicesActive5.equals(devicesActive6))));
        }
        return true;
    }

    public DevicesActive getActive1Day() {
        return this.active1Day;
    }

    public DevicesActive getActive28Day() {
        return this.active28Day;
    }

    public DevicesActive getActive7Day() {
        return this.active7Day;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String getStartDate() {
        return this.startDate;
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.active1Day, this.active7Day, this.active28Day});
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.BaseDfbReport
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
