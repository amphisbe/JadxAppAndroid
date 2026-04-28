package ka;

import ba.InterfaceC1001f;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: ka.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C3825t extends PropertyReference1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3825t f34037a = new C3825t();

    @Override // kotlin.jvm.internal.PropertyReference1
    public final Object get(Object obj) {
        return ((Ia.b) obj).e();
    }

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "outerClassId";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinClass(Ia.b.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
    }
}
