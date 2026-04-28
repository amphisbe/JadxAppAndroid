package X6;

import java.util.UUID;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class M extends FunctionReferenceImpl implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f8365a = new M(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);

    @Override // W9.a
    public final Object invoke() {
        return UUID.randomUUID();
    }
}
