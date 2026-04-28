package o3;

import J9.A;
import e3.C3351a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f35392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35394c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(List list, String str, String str2, N9.d dVar) {
        super(2, dVar);
        this.f35392a = list;
        this.f35393b = str;
        this.f35394c = str2;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new j(this.f35392a, this.f35393b, this.f35394c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        Object value = l.f35396a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        f3.b creator = new f3.b(this.f35393b, this.f35394c);
        List transactions = this.f35392a;
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(creator, "creator");
        return ((com.google.gson.o) value).i(new C3351a(transactions, creator));
    }
}
