package androidx.view;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import androidx.view.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import qb.EnumC4291a;
import qb.w;
import qb.x;
import rb.C4366c;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lrb/e;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "flowWithLifecycle", "(Lrb/e;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;)Lrb/e;", "lifecycle-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlowExtKt {

    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1, reason: invalid class name */
    @e(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lqb/x;", "LJ9/A;", "<anonymous>", "(Lqb/x;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ InterfaceC4368e $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name and collision with other inner class name */
        @e(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
        public static final class C00001 extends j implements p {
            final /* synthetic */ x $$this$callbackFlow;
            final /* synthetic */ InterfaceC4368e $this_flowWithLifecycle;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00001(InterfaceC4368e interfaceC4368e, x xVar, d dVar) {
                super(2, dVar);
                this.$this_flowWithLifecycle = interfaceC4368e;
                this.$$this$callbackFlow = xVar;
            }

            @Override // P9.a
            public final d create(Object obj, d dVar) {
                return new C00001(this.$this_flowWithLifecycle, this.$$this$callbackFlow, dVar);
            }

            @Override // P9.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f6161a;
                int i7 = this.label;
                if (i7 == 0) {
                    I4.d.u(obj);
                    InterfaceC4368e interfaceC4368e = this.$this_flowWithLifecycle;
                    final x xVar = this.$$this$callbackFlow;
                    InterfaceC4369f interfaceC4369f = new InterfaceC4369f() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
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
                return A.f4453a;
            }

            @Override // W9.p
            public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
                return ((C00001) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, InterfaceC4368e interfaceC4368e, d dVar) {
            super(2, dVar);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = interfaceC4368e;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, dVar);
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
                x xVar2 = (x) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                C00001 c00001 = new C00001(this.$this_flowWithLifecycle, xVar2, null);
                this.L$0 = xVar2;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c00001, this) == aVar) {
                    return aVar;
                }
                xVar = xVar2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xVar = (x) this.L$0;
                I4.d.u(obj);
            }
            ((w) xVar).c0(null);
            return A.f4453a;
        }

        @Override // W9.p
        public final Object invoke(x xVar, d dVar) {
            return ((AnonymousClass1) create(xVar, dVar)).invokeSuspend(A.f4453a);
        }
    }

    public static final <T> InterfaceC4368e flowWithLifecycle(InterfaceC4368e interfaceC4368e, Lifecycle lifecycle, Lifecycle.State minActiveState) {
        Intrinsics.checkNotNullParameter(interfaceC4368e, "<this>");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minActiveState, "minActiveState");
        return new C4366c(new AnonymousClass1(lifecycle, minActiveState, interfaceC4368e, null), N9.j.f5971a, -2, EnumC4291a.f36456a);
    }

    public static /* synthetic */ InterfaceC4368e flowWithLifecycle$default(InterfaceC4368e interfaceC4368e, Lifecycle lifecycle, Lifecycle.State state, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(interfaceC4368e, lifecycle, state);
    }
}
