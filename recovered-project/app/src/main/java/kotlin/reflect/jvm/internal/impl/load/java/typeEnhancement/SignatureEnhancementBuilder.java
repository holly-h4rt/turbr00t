package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import i.ga;
import i.ha;
import i.kh1;
import i.mq0;
import i.nr;
import i.ut1;
import i.v11;
import i.yc0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.ReturnValueStatus;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class SignatureEnhancementBuilder {
    private final Map<String, PredefinedFunctionEnhancementInfo> signatures = new LinkedHashMap();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public final class ClassEnhancementBuilder {
        private final String className;
        final /* synthetic */ SignatureEnhancementBuilder this$0;

        /* compiled from: RBMods */
        /* loaded from: classes3.dex */
        public final class FunctionEnhancementBuilder {
            private final String errorsSinceLanguageVersion;
            private final String functionName;
            private final List<ut1> parameters;
            private ut1 returnType;
            private ReturnValueStatus returnValueStatus;
            final /* synthetic */ ClassEnhancementBuilder this$0;

            public FunctionEnhancementBuilder(ClassEnhancementBuilder classEnhancementBuilder, String str, String str2) {
                str.getClass();
                this.this$0 = classEnhancementBuilder;
                this.functionName = str;
                this.errorsSinceLanguageVersion = str2;
                this.parameters = new ArrayList();
                this.returnType = new ut1("V", null);
            }

            public final ut1 build() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
                String className = this.this$0.getClassName();
                String str = this.functionName;
                List<ut1> list = this.parameters;
                ArrayList arrayList = new ArrayList(nr.m7566(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((ut1) it.next()).f14851);
                }
                String signature = signatureBuildingComponents.signature(className, signatureBuildingComponents.jvmDescriptor(str, arrayList, (String) this.returnType.f14851));
                TypeEnhancementInfo typeEnhancementInfo = (TypeEnhancementInfo) this.returnType.f14852;
                List<ut1> list2 = this.parameters;
                ArrayList arrayList2 = new ArrayList(nr.m7566(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((TypeEnhancementInfo) ((ut1) it2.next()).f14852);
                }
                return new ut1(signature, new PredefinedFunctionEnhancementInfo(typeEnhancementInfo, arrayList2, this.errorsSinceLanguageVersion, this.returnValueStatus));
            }

            public final void mustUseReturnValue() {
                this.returnValueStatus = ReturnValueStatus.MustUse;
            }

            public final void parameter(String str, JavaTypeQualifiers... javaTypeQualifiersArr) {
                TypeEnhancementInfo typeEnhancementInfo;
                str.getClass();
                javaTypeQualifiersArr.getClass();
                List<ut1> list = this.parameters;
                if (javaTypeQualifiersArr.length == 0) {
                    typeEnhancementInfo = null;
                } else {
                    ha haVar = new ha(new ga(javaTypeQualifiersArr, 0), 1);
                    int m6547 = kh1.m6547(nr.m7566(haVar, 10));
                    if (m6547 < 16) {
                        m6547 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
                    Iterator it = haVar.iterator();
                    while (true) {
                        yc0 yc0Var = (yc0) it;
                        if (!yc0Var.f16693.hasNext()) {
                            break;
                        }
                        v11 v11Var = (v11) yc0Var.next();
                        linkedHashMap.put(Integer.valueOf(v11Var.f14949), (JavaTypeQualifiers) v11Var.f14948);
                    }
                    typeEnhancementInfo = new TypeEnhancementInfo(linkedHashMap);
                }
                list.add(new ut1(str, typeEnhancementInfo));
            }

            public final void returns(String str, JavaTypeQualifiers... javaTypeQualifiersArr) {
                str.getClass();
                javaTypeQualifiersArr.getClass();
                ha haVar = new ha(new ga(javaTypeQualifiersArr, 0), 1);
                int m6547 = kh1.m6547(nr.m7566(haVar, 10));
                if (m6547 < 16) {
                    m6547 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m6547);
                Iterator it = haVar.iterator();
                while (true) {
                    yc0 yc0Var = (yc0) it;
                    if (!yc0Var.f16693.hasNext()) {
                        this.returnType = new ut1(str, new TypeEnhancementInfo(linkedHashMap));
                        return;
                    } else {
                        v11 v11Var = (v11) yc0Var.next();
                        linkedHashMap.put(Integer.valueOf(v11Var.f14949), (JavaTypeQualifiers) v11Var.f14948);
                    }
                }
            }

            public final void returns(JvmPrimitiveType jvmPrimitiveType) {
                jvmPrimitiveType.getClass();
                String desc = jvmPrimitiveType.getDesc();
                desc.getClass();
                this.returnType = new ut1(desc, null);
            }
        }

        public ClassEnhancementBuilder(SignatureEnhancementBuilder signatureEnhancementBuilder, String str) {
            str.getClass();
            this.this$0 = signatureEnhancementBuilder;
            this.className = str;
        }

        public static /* synthetic */ void function$default(ClassEnhancementBuilder classEnhancementBuilder, String str, String str2, mq0 mq0Var, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            classEnhancementBuilder.function(str, str2, mq0Var);
        }

        public final void function(String str, String str2, mq0 mq0Var) {
            str.getClass();
            mq0Var.getClass();
            Map map = this.this$0.signatures;
            FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(this, str, str2);
            mq0Var.invoke(functionEnhancementBuilder);
            ut1 build = functionEnhancementBuilder.build();
            map.put(build.f14851, build.f14852);
        }

        public final String getClassName() {
            return this.className;
        }
    }

    public final Map<String, PredefinedFunctionEnhancementInfo> build() {
        return this.signatures;
    }
}
