package com.unity3d.ads.adplayer;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.l;
import W9.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.C4162q;
import ob.C4164t;
import ob.F;
import ob.InterfaceC4131A;
import ob.InterfaceC4161p;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\f\u001a\u00020\u000b2\u001e\b\u0002\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/adplayer/Invocation;", "", "", "location", "", "parameters", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "Lkotlin/Function1;", "LN9/d;", "handler", "LJ9/A;", "handle", "(LW9/l;LN9/d;)Ljava/lang/Object;", "getResult", "(LN9/d;)Ljava/lang/Object;", "Ljava/lang/String;", "getLocation", "()Ljava/lang/String;", "[Ljava/lang/Object;", "getParameters", "()[Ljava/lang/Object;", "Lob/p;", "_isHandled", "Lob/p;", "completableDeferred", "Lob/F;", "isHandled", "()Lob/F;", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Invocation {
    private final InterfaceC4161p _isHandled;
    private final InterfaceC4161p completableDeferred;
    private final String location;
    private final Object[] parameters;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.Invocation$handle$2, reason: invalid class name */
    @e(c = "com.unity3d.ads.adplayer.Invocation$handle$2", f = "Invocation.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LJ9/A;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass2 extends j implements l {
        int label;

        public AnonymousClass2(d dVar) {
            super(1, dVar);
        }

        @Override // P9.a
        public final d create(d dVar) {
            return new AnonymousClass2(dVar);
        }

        @Override // W9.l
        public final Object invoke(d dVar) {
            return ((AnonymousClass2) create(dVar)).invokeSuspend(A.f4453a);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
            return A.f4453a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.Invocation$handle$3, reason: invalid class name */
    @e(c = "com.unity3d.ads.adplayer.Invocation$handle$3", f = "Invocation.kt", l = {23}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass3 extends j implements p {
        final /* synthetic */ l $handler;
        int label;
        final /* synthetic */ Invocation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(l lVar, Invocation invocation, d dVar) {
            super(2, dVar);
            this.$handler = lVar;
            this.this$0 = invocation;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return new AnonymousClass3(this.$handler, this.this$0, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    I4.d.u(obj);
                    l lVar = this.$handler;
                    this.label = 1;
                    obj = lVar.invoke(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                ((C4162q) this.this$0.completableDeferred).M(obj);
            } catch (Throwable th) {
                C4162q c4162q = (C4162q) this.this$0.completableDeferred;
                c4162q.getClass();
                c4162q.M(new C4164t(false, th));
            }
            return A.f4453a;
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((AnonymousClass3) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    public Invocation(String location, Object[] parameters) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.location = location;
        this.parameters = parameters;
        this._isHandled = AbstractC4133C.a();
        this.completableDeferred = AbstractC4133C.a();
    }

    public static /* synthetic */ Object handle$default(Invocation invocation, l lVar, d dVar, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            lVar = new AnonymousClass2(null);
        }
        return invocation.handle(lVar, dVar);
    }

    public final String getLocation() {
        return this.location;
    }

    public final Object[] getParameters() {
        return this.parameters;
    }

    public final Object getResult(d dVar) throws Throwable {
        Object objS = ((C4162q) this.completableDeferred).s(dVar);
        a aVar = a.f6161a;
        return objS;
    }

    public final Object handle(l lVar, d dVar) {
        InterfaceC4161p interfaceC4161p = this._isHandled;
        A a3 = A.f4453a;
        ((C4162q) interfaceC4161p).M(a3);
        AbstractC4133C.w(AbstractC4133C.b(dVar.getContext()), null, null, new AnonymousClass3(lVar, this, null), 3);
        return a3;
    }

    public final F isHandled() {
        return this._isHandled;
    }
}
