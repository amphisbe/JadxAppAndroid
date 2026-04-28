package Ka;

import ba.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f4936b;

    public l(Object obj, m mVar) {
        this.f4936b = mVar;
        this.f4935a = obj;
    }

    public final Object a(Object obj, z property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.f4935a;
    }

    public final void b(Object obj, z property, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.f4936b.f4960a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
        this.f4935a = obj2;
        Intrinsics.checkNotNullParameter(property, "property");
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f4935a + ')';
    }
}
