package d4;

import J9.A;
import P9.j;
import W9.p;
import com.drake.brv.PageRefreshLayout;
import com.example.shortsky.modules.classify.ClassifyActivity;
import java.util.Collection;
import java.util.Iterator;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: d4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3308f extends j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Collection f31019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f31020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f31021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f31023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClassifyActivity f31024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PageRefreshLayout f31025g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3308f(ClassifyActivity classifyActivity, PageRefreshLayout pageRefreshLayout, N9.d dVar) {
        super(2, dVar);
        this.f31024f = classifyActivity;
        this.f31025g = pageRefreshLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        C3308f c3308f = new C3308f(this.f31024f, this.f31025g, dVar);
        c3308f.f31023e = obj;
        return c3308f;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3308f) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0137  */
    /* JADX WARN: Type inference failed for: r6v3, types: [K9.w] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x012f -> B:38:0x0130). Please report as a decompilation issue!!! */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.C3308f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
