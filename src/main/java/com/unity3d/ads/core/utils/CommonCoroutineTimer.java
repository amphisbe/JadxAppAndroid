package com.unity3d.ads.core.utils;

import J9.A;
import N9.d;
import P9.e;
import P9.j;
import W9.a;
import W9.p;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.InterfaceC4131A;
import ob.InterfaceC4150h0;
import ob.r;
import ob.y0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/core/utils/CommonCoroutineTimer;", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "Lob/w;", "dispatcher", "<init>", "(Lob/w;)V", "", "delayStartMillis", "repeatMillis", "Lkotlin/Function0;", "LJ9/A;", TextureRenderKeys.KEY_IS_ACTION, "Lob/h0;", "start", "(JJLW9/a;)Lob/h0;", "Lob/w;", "Lob/r;", "job", "Lob/r;", "Lob/A;", "scope", "Lob/A;", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CommonCoroutineTimer implements CoroutineTimer {
    private final AbstractC4167w dispatcher;
    private final r job;
    private final InterfaceC4131A scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1, reason: invalid class name */
    @e(c = "com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1", f = "CommonCoroutineTimer.kt", l = {21, 24}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ a $action;
        final /* synthetic */ long $delayStartMillis;
        final /* synthetic */ long $repeatMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, a aVar, long j9, d dVar) {
            super(2, dVar);
            this.$delayStartMillis = j;
            this.$action = aVar;
            this.$repeatMillis = j9;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayStartMillis, this.$action, this.$repeatMillis, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4131A interfaceC4131A;
            O9.a aVar = O9.a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                interfaceC4131A = (InterfaceC4131A) this.L$0;
                long j = this.$delayStartMillis;
                this.L$0 = interfaceC4131A;
                this.label = 1;
                if (AbstractC4133C.k(j, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1 && i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4131A = (InterfaceC4131A) this.L$0;
                I4.d.u(obj);
            }
            while (AbstractC4133C.u(interfaceC4131A)) {
                this.$action.invoke();
                long j9 = this.$repeatMillis;
                this.L$0 = interfaceC4131A;
                this.label = 2;
                if (AbstractC4133C.k(j9, this) == aVar) {
                    return aVar;
                }
            }
            return A.f4453a;
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((AnonymousClass1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    public CommonCoroutineTimer(AbstractC4167w dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        y0 y0VarE = AbstractC4133C.e();
        this.job = y0VarE;
        this.scope = AbstractC4133C.b(dispatcher.plus(y0VarE));
    }

    @Override // com.unity3d.ads.core.utils.CoroutineTimer
    public InterfaceC4150h0 start(long delayStartMillis, long repeatMillis, a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return AbstractC4133C.w(this.scope, this.dispatcher, null, new AnonymousClass1(delayStartMillis, action, repeatMillis, null), 2);
    }
}
