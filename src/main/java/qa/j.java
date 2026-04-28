package qa;

import ba.InterfaceC1001f;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j extends FunctionReference implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f36423a = new j(1);

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinClass(q.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Constructor;)V";
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Constructor p02 = (Constructor) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new q(p02);
    }
}
