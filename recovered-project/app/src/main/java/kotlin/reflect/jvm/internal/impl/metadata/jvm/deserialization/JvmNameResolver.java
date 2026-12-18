package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import i.ag0;
import i.lr;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class JvmNameResolver extends JvmNameResolverBase {
    private final JvmProtoBuf.StringTableTypes types;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JvmNameResolver(JvmProtoBuf.StringTableTypes stringTableTypes, String[] strArr) {
        super(strArr, r0, JvmNameResolverKt.toExpandedRecordsList(r1));
        stringTableTypes.getClass();
        strArr.getClass();
        List<Integer> localNameList = stringTableTypes.getLocalNameList();
        Set m6850 = localNameList.isEmpty() ? ag0.f2710 : lr.m6850(localNameList);
        List<JvmProtoBuf.StringTableTypes.Record> recordList = stringTableTypes.getRecordList();
        recordList.getClass();
        this.types = stringTableTypes;
    }
}
