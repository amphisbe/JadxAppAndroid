package qa;

import ba.InterfaceC1001f;
import java.lang.reflect.Method;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m extends FunctionReference implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f36426a = new m(1);

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinClass(w.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Method;)V";
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Method p02 = (Method) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new w(p02);
    }
}
