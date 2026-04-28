package u2;

import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m extends FunctionReferenceImpl implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f37782a = new m(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);

    @Override // W9.a
    public final Object invoke() {
        return Long.valueOf(System.currentTimeMillis());
    }
}
