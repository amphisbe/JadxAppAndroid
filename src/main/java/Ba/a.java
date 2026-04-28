package Ba;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements W9.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f582b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f583c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f584a;

    public /* synthetic */ a(int i7) {
        this.f584a = i7;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        c loadConstantFromProperty = (c) obj;
        q it = (q) obj2;
        switch (this.f584a) {
            case 0:
                Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
                Intrinsics.checkNotNullParameter(it, "it");
                return loadConstantFromProperty.f591c.get(it);
            default:
                Intrinsics.checkNotNullParameter(loadConstantFromProperty, "$this$loadConstantFromProperty");
                Intrinsics.checkNotNullParameter(it, "it");
                return loadConstantFromProperty.f590b.get(it);
        }
    }
}
