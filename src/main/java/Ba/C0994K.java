package ba;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0994K extends FunctionReferenceImpl implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0994K f11844a = new C0994K(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);

    @Override // W9.l
    public final Object invoke(Object obj) {
        Class p02 = (Class) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return p02.getComponentType();
    }
}
