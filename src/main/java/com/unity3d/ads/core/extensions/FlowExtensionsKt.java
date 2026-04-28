package com.unity3d.ads.core.extensions;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import qb.EnumC4291a;
import qb.w;
import qb.x;
import rb.C4367d;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001ab\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"T", "Lrb/e;", "", "timeoutMillis", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Lkotlin/Function2;", "Lkotlin/Function0;", "LJ9/A;", "LN9/d;", "", "block", "timeoutAfter", "(Lrb/e;JZLW9/p;)Lrb/e;", "unity-ads_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlowExtensionsKt {

    /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1, reason: invalid class name */
    @e(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1", f = "FlowExtensions.kt", l = {15, 17}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lqb/x;", "LJ9/A;", "<anonymous>", "(Lqb/x;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ boolean $active;
        final /* synthetic */ p $block;
        final /* synthetic */ InterfaceC4368e $this_timeoutAfter;
        final /* synthetic */ long $timeoutMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1, reason: invalid class name and collision with other inner class name */
        @e(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1", f = "FlowExtensions.kt", l = {10}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
        public static final class C03161 extends j implements p {
            final /* synthetic */ x $$this$channelFlow;
            final /* synthetic */ InterfaceC4368e $this_timeoutAfter;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03161(InterfaceC4368e interfaceC4368e, x xVar, d dVar) {
                super(2, dVar);
                this.$this_timeoutAfter = interfaceC4368e;
                this.$$this$channelFlow = xVar;
            }

            @Override // P9.a
            public final d create(Object obj, d dVar) {
                return new C03161(this.$this_timeoutAfter, this.$$this$channelFlow, dVar);
            }

            @Override // P9.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f6161a;
                int i7 = this.label;
                if (i7 == 0) {
                    I4.d.u(obj);
                    InterfaceC4368e interfaceC4368e = this.$this_timeoutAfter;
                    final x xVar = this.$$this$channelFlow;
                    InterfaceC4369f interfaceC4369f = new InterfaceC4369f() { // from class: com.unity3d.ads.core.extensions.FlowExtensionsKt.timeoutAfter.1.1.1
                        @Override // rb.InterfaceC4369f
                        public final Object emit(T t10, d dVar) {
                            Object objE = ((w) xVar).f36522d.e(dVar, t10);
                            return objE == a.f6161a ? objE : A.f4453a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC4368e.collect(interfaceC4369f, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                }
                ((w) this.$$this$channelFlow).c0(null);
                return A.f4453a;
            }

            @Override // W9.p
            public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
                return ((C03161) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$2, reason: invalid class name */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements W9.a {
            public AnonymousClass2(Object obj) {
                super(0, obj, x.class, "close", "close(Ljava/lang/Throwable;)Z", 8);
            }

            @Override // W9.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m95invoke();
                return A.f4453a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m95invoke() {
                ((w) ((x) this.receiver)).c0(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, boolean z3, p pVar, InterfaceC4368e interfaceC4368e, d dVar) {
            super(2, dVar);
            this.$timeoutMillis = j;
            this.$active = z3;
            this.$block = pVar;
            this.$this_timeoutAfter = interfaceC4368e;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMillis, this.$active, this.$block, this.$this_timeoutAfter, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            x xVar;
            a aVar = a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                xVar = (x) this.L$0;
                AbstractC4133C.w(xVar, null, null, new C03161(this.$this_timeoutAfter, xVar, null), 3);
                long j = this.$timeoutMillis;
                this.L$0 = xVar;
                this.label = 1;
                if (AbstractC4133C.k(j, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    I4.d.u(obj);
                    return A.f4453a;
                }
                xVar = (x) this.L$0;
                I4.d.u(obj);
            }
            if (this.$active) {
                p pVar = this.$block;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(xVar);
                this.L$0 = null;
                this.label = 2;
                if (pVar.invoke(anonymousClass2, this) == aVar) {
                    return aVar;
                }
            }
            return A.f4453a;
        }

        @Override // W9.p
        public final Object invoke(x xVar, d dVar) {
            return ((AnonymousClass1) create(xVar, dVar)).invokeSuspend(A.f4453a);
        }
    }

    public static final <T> InterfaceC4368e timeoutAfter(InterfaceC4368e interfaceC4368e, long j, boolean z3, p block) {
        Intrinsics.checkNotNullParameter(interfaceC4368e, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return new C4367d(new AnonymousClass1(j, z3, block, interfaceC4368e, null), N9.j.f5971a, -2, EnumC4291a.f36456a);
    }

    public static /* synthetic */ InterfaceC4368e timeoutAfter$default(InterfaceC4368e interfaceC4368e, long j, boolean z3, p pVar, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z3 = true;
        }
        return timeoutAfter(interfaceC4368e, j, z3, pVar);
    }
}
