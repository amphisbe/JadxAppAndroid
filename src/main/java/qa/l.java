package qa;

import ba.InterfaceC1001f;
import java.lang.reflect.Field;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l extends FunctionReference implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f36425a = new l(1);

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "<init>";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinClass(t.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "<init>(Ljava/lang/reflect/Field;)V";
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Field p02 = (Field) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return new t(p02);
    }
}
