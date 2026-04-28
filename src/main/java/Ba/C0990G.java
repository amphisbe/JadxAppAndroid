package ba;

import java.lang.reflect.Type;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ba.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0990G extends FunctionReferenceImpl implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0990G f11838a = new C0990G(1, S3.b.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);

    @Override // W9.l
    public final Object invoke(Object obj) {
        Type p02 = (Type) obj;
        Intrinsics.checkNotNullParameter(p02, "p0");
        return S3.b.e(p02);
    }
}
