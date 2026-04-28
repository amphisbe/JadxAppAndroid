package xa;

import ka.InterfaceC3800O;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import wa.C4568a;

/* JADX INFO: renamed from: xa.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4633w implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f38865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qa.t f38866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ref.ObjectRef f38867d;

    public /* synthetic */ C4633w(z zVar, qa.t tVar, Ref.ObjectRef objectRef, int i7) {
        this.f38864a = i7;
        this.f38865b = zVar;
        this.f38866c = tVar;
        this.f38867d = objectRef;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f38864a) {
            case 0:
                z this$0 = this.f38865b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                qa.t field = this.f38866c;
                Intrinsics.checkNotNullParameter(field, "$field");
                Ref.ObjectRef propertyDescriptor = this.f38867d;
                Intrinsics.checkNotNullParameter(propertyDescriptor, "$propertyDescriptor");
                Ya.l lVar = ((C4568a) this$0.f38875b.f190b).f38600a;
                C4633w c4633w = new C4633w(this$0, field, propertyDescriptor, 1);
                lVar.getClass();
                return new Ya.h(lVar, c4633w);
            default:
                z this$02 = this.f38865b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                qa.t field2 = this.f38866c;
                Intrinsics.checkNotNullParameter(field2, "$field");
                Ref.ObjectRef propertyDescriptor2 = this.f38867d;
                Intrinsics.checkNotNullParameter(propertyDescriptor2, "$propertyDescriptor");
                C4568a c4568a = (C4568a) this$02.f38875b.f190b;
                InterfaceC3800O descriptor = (InterfaceC3800O) propertyDescriptor2.element;
                c4568a.f38607h.getClass();
                Intrinsics.checkNotNullParameter(field2, "field");
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                return null;
        }
    }
}
