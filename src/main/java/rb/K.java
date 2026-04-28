package rb;

import kotlin.jvm.internal.Ref;
import sb.AbstractC4422c;

/* JADX INFO: loaded from: classes4.dex */
public final class K implements InterfaceC4369f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f37015a;

    public K(Ref.ObjectRef objectRef) {
        this.f37015a = objectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rb.InterfaceC4369f
    public final Object emit(Object obj, N9.d dVar) {
        Ref.ObjectRef objectRef = this.f37015a;
        if (objectRef.element != AbstractC4422c.f37301b) {
            throw new IllegalArgumentException("Flow has more than one element");
        }
        objectRef.element = obj;
        return J9.A.f4453a;
    }
}
