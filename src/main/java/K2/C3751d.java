package k2;

import J9.A;
import W9.p;
import f2.C3428b;
import f2.C3429c;
import j2.m;
import kotlin.jvm.internal.Ref;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: k2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3751d extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3756i f33734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f33735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f33736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2.h f33737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f33739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C3429c f33740h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3751d(C3756i c3756i, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, p2.h hVar, Object obj, Ref.ObjectRef objectRef3, C3429c c3429c, N9.d dVar) {
        super(2, dVar);
        this.f33734b = c3756i;
        this.f33735c = objectRef;
        this.f33736d = objectRef2;
        this.f33737e = hVar;
        this.f33738f = obj;
        this.f33739g = objectRef3;
        this.f33740h = c3429c;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new C3751d(this.f33734b, this.f33735c, this.f33736d, this.f33737e, this.f33738f, this.f33739g, this.f33740h, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C3751d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f33733a;
        if (i7 == 0) {
            I4.d.u(obj);
            m mVar = (m) this.f33735c.element;
            C3428b c3428b = (C3428b) this.f33736d.element;
            p2.l lVar = (p2.l) this.f33739g.element;
            this.f33733a = 1;
            obj = C3756i.a(this.f33734b, mVar, c3428b, this.f33737e, this.f33738f, lVar, this.f33740h, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }
}
