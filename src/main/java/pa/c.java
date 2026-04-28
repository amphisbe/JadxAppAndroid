package Pa;

import W9.l;
import ba.InterfaceC1001f;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import na.C4061Q;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c extends FunctionReference implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6393a = new c(1);

    @Override // kotlin.jvm.internal.CallableReference, ba.InterfaceC0998c
    public final String getName() {
        return "declaresDefaultValue";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final InterfaceC1001f getOwner() {
        return Reflection.getOrCreateKotlinClass(C4061Q.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "declaresDefaultValue()Z";
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        C4061Q p02 = (C4061Q) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return Boolean.valueOf(p02.G0());
    }
}
