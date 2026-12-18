package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.CommitInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetTemporaryUploadLinkArg {
    protected final CommitInfo commitInfo;
    protected final double duration;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetTemporaryUploadLinkArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetTemporaryUploadLinkArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetTemporaryUploadLinkArg getTemporaryUploadLinkArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Double valueOf = Double.valueOf(14400.0d);
                CommitInfo commitInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("commit_info".equals(mo4081)) {
                        commitInfo = CommitInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("duration".equals(mo4081)) {
                        valueOf = StoneSerializers.float64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (commitInfo != null) {
                    getTemporaryUploadLinkArg = new GetTemporaryUploadLinkArg(commitInfo, valueOf.doubleValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(getTemporaryUploadLinkArg, getTemporaryUploadLinkArg.toStringMultiline());
                    return getTemporaryUploadLinkArg;
                }
                m5288 = "Required field \"commit_info\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getTemporaryUploadLinkArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetTemporaryUploadLinkArg getTemporaryUploadLinkArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("commit_info");
            CommitInfo.Serializer.INSTANCE.serialize((CommitInfo.Serializer) getTemporaryUploadLinkArg.commitInfo, w51Var);
            w51Var.mo5803("duration");
            StoneSerializers.float64().serialize((StoneSerializer<Double>) Double.valueOf(getTemporaryUploadLinkArg.duration), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetTemporaryUploadLinkArg(CommitInfo commitInfo) {
        this(commitInfo, 14400.0d);
    }

    public GetTemporaryUploadLinkArg(CommitInfo commitInfo, double d) {
        if (commitInfo == null) {
            jk.m6316("Required value for 'commitInfo' is null");
            throw null;
        }
        this.commitInfo = commitInfo;
        if (d < 60.0d) {
            jk.m6316("Number 'duration' is smaller than 60.0");
            throw null;
        }
        if (d <= 14400.0d) {
            this.duration = d;
        } else {
            jk.m6316("Number 'duration' is larger than 14400.0");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GetTemporaryUploadLinkArg getTemporaryUploadLinkArg;
        CommitInfo commitInfo;
        CommitInfo commitInfo2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((commitInfo = this.commitInfo) == (commitInfo2 = (getTemporaryUploadLinkArg = (GetTemporaryUploadLinkArg) obj).commitInfo) || commitInfo.equals(commitInfo2)) && this.duration == getTemporaryUploadLinkArg.duration;
        }
        return true;
    }

    public CommitInfo getCommitInfo() {
        return this.commitInfo;
    }

    public double getDuration() {
        return this.duration;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.commitInfo, Double.valueOf(this.duration)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
