package m4;

import J9.A;
import K9.F;
import K9.q;
import W9.p;
import f7.C3471a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ob.InterfaceC4131A;
import y2.AbstractC4670e;

/* JADX INFO: renamed from: m4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3911b extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f34484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3917h f34485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34486c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3911b(String str, C3917h c3917h, String str2, N9.d dVar) {
        super(2, dVar);
        this.f34484a = str;
        this.f34485b = c3917h;
        this.f34486c = str2;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3911b(this.f34484a, this.f34485b, this.f34486c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        C3911b c3911b = (C3911b) create((InterfaceC4131A) obj, (N9.d) obj2);
        A a3 = A.f4453a;
        c3911b.invokeSuspend(a3);
        return a3;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        ConcurrentHashMap concurrentHashMap = AbstractC4670e.f39255a;
        List list = (List) AbstractC4670e.b().c(this.f34484a, C3471a.a(String.class).f31914b);
        if (list != null) {
            List list2 = list;
            int iA = F.A(q.k0(list2, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj2 : list2) {
                linkedHashMap.put(obj2, com.example.shortsky.common.language.e.a((String) obj2));
            }
            this.f34485b.a(linkedHashMap, this.f34486c);
        }
        return A.f4453a;
    }
}
