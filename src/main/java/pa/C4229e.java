package pa;

import Va.m;
import java.util.ArrayList;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import qa.r;
import za.InterfaceC4750c;

/* JADX INFO: renamed from: pa.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4229e implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4229e f36096b = new C4229e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4229e f36097c = new C4229e();

    public g a(InterfaceC4750c javaElement) {
        Intrinsics.checkNotNullParameter(javaElement, "javaElement");
        return new g((r) javaElement);
    }

    @Override // Va.m
    public void b(InterfaceC3811f descriptor, ArrayList unresolvedSuperClasses) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // Va.m
    public void c(InterfaceC3809d descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
