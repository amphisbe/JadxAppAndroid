package ja;

import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: ja.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3727o extends jb.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f33489c;

    public C3727o(String str, Ref.ObjectRef objectRef) {
        this.f33488b = str;
        this.f33489c = objectRef;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [T, ja.m] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, ja.m] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, ja.m] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, ja.m] */
    @Override // jb.m
    public final boolean d(Object obj) {
        InterfaceC3811f javaClassDescriptor = (InterfaceC3811f) obj;
        Intrinsics.checkNotNullParameter(javaClassDescriptor, "javaClassDescriptor");
        String strY = com.facebook.appevents.n.y(javaClassDescriptor, this.f33488b);
        boolean zContains = C3731s.f33505b.contains(strY);
        Ref.ObjectRef objectRef = this.f33489c;
        if (zContains) {
            objectRef.element = EnumC3725m.f33481a;
        } else if (C3731s.f33507d.contains(strY)) {
            objectRef.element = EnumC3725m.f33482b;
        } else if (C3731s.f33506c.contains(strY)) {
            objectRef.element = EnumC3725m.f33483c;
        } else if (C3731s.f33504a.contains(strY)) {
            objectRef.element = EnumC3725m.f33485e;
        }
        return objectRef.element == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jb.m
    public final Object k() {
        EnumC3725m enumC3725m = (EnumC3725m) this.f33489c.element;
        return enumC3725m == null ? EnumC3725m.f33484d : enumC3725m;
    }
}
