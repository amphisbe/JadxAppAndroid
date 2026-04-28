package androidx.view;

import A0.f;
import C1.C;
import J9.A;
import N9.d;
import N9.i;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.view.FlowLiveDataConversions;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.M;
import ob.r0;
import ob.t0;
import qb.EnumC4291a;
import qb.w;
import qb.x;
import rb.C4366c;
import rb.InterfaceC4368e;
import rb.InterfaceC4369f;
import rb.W;
import rb.a0;
import tb.r;
import vb.C4545e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"T", "Lrb/e;", "LN9/i;", "context", "", "timeoutInMs", "Landroidx/lifecycle/LiveData;", "asLiveData", "(Lrb/e;LN9/i;J)Landroidx/lifecycle/LiveData;", "asFlow", "(Landroidx/lifecycle/LiveData;)Lrb/e;", "Ljava/time/Duration;", "timeout", "(Lrb/e;Ljava/time/Duration;LN9/i;)Landroidx/lifecycle/LiveData;", "lifecycle-livedata_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlowLiveDataConversions {

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1, reason: invalid class name */
    @e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {107, 112, 113, 115}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lqb/x;", "LJ9/A;", "<anonymous>", "(Lqb/x;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ LiveData<T> $this_asFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1, reason: invalid class name and collision with other inner class name */
        @e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
        public static final class C00021 extends j implements p {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00021(LiveData<T> liveData, Observer<T> observer, d dVar) {
                super(2, dVar);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            @Override // P9.a
            public final d create(Object obj, d dVar) {
                return new C00021(this.$this_asFlow, this.$observer, dVar);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // P9.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f6161a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                this.$this_asFlow.observeForever(this.$observer);
                return A.f4453a;
            }

            @Override // W9.p
            public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
                return ((C00021) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2, reason: invalid class name */
        @e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
        public static final class AnonymousClass2 extends j implements p {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LiveData<T> liveData, Observer<T> observer, d dVar) {
                super(2, dVar);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            @Override // P9.a
            public final d create(Object obj, d dVar) {
                return new AnonymousClass2(this.$this_asFlow, this.$observer, dVar);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // P9.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f6161a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                this.$this_asFlow.observeForever(this.$observer);
                return A.f4453a;
            }

            @Override // W9.p
            public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
                return ((AnonymousClass2) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$3, reason: invalid class name */
        @e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$3", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
        public static final class AnonymousClass3 extends j implements p {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(LiveData<T> liveData, Observer<T> observer, d dVar) {
                super(2, dVar);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            @Override // P9.a
            public final d create(Object obj, d dVar) {
                return new AnonymousClass3(this.$this_asFlow, this.$observer, dVar);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // P9.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f6161a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
                this.$this_asFlow.removeObserver(this.$observer);
                return A.f4453a;
            }

            @Override // W9.p
            public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
                return ((AnonymousClass3) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LiveData<T> liveData, d dVar) {
            super(2, dVar);
            this.$this_asFlow = liveData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(x xVar, Object obj) {
            ((w) xVar).f(obj);
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_asFlow, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.Observer, int] */
        @Override // P9.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Observer observer;
            a aVar = a.f6161a;
            ?? r12 = this.label;
            try {
                if (r12 == 0) {
                    I4.d.u(obj);
                    final x xVar = (x) this.L$0;
                    observer = new Observer() { // from class: androidx.lifecycle.b
                        @Override // androidx.view.Observer
                        public final void onChanged(Object obj2) {
                            FlowLiveDataConversions.AnonymousClass1.invokeSuspend$lambda$0(xVar, obj2);
                        }
                    };
                    C4545e c4545e = M.f35587a;
                    r0 r0VarL = r.f37683a.l();
                    C00021 c00021 = new C00021(this.$this_asFlow, observer, null);
                    this.L$0 = observer;
                    this.label = 1;
                    if (AbstractC4133C.G(r0VarL, c00021, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 == 2) {
                            observer = (Observer) this.L$0;
                            I4.d.u(obj);
                            this.L$0 = observer;
                            this.label = 3;
                            AbstractC4133C.h(this);
                            return aVar;
                        }
                        if (r12 == 3) {
                            I4.d.u(obj);
                            throw new f();
                        }
                        if (r12 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) this.L$0;
                        I4.d.u(obj);
                        throw th;
                    }
                    observer = (Observer) this.L$0;
                    I4.d.u(obj);
                }
                C4545e c4545e2 = M.f35587a;
                r0 r0VarL2 = r.f37683a.l();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_asFlow, observer, null);
                this.L$0 = observer;
                this.label = 2;
                if (AbstractC4133C.G(r0VarL2, anonymousClass2, this) == aVar) {
                    return aVar;
                }
                this.L$0 = observer;
                this.label = 3;
                AbstractC4133C.h(this);
                return aVar;
            } catch (Throwable th2) {
                C4545e c4545e3 = M.f35587a;
                i iVarPlus = r.f37683a.l().plus(t0.f35659a);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_asFlow, r12, null);
                this.L$0 = th2;
                this.label = 4;
                if (AbstractC4133C.G(iVarPlus, anonymousClass3, this) == aVar) {
                    return aVar;
                }
                throw th2;
            }
        }

        @Override // W9.p
        public final Object invoke(x xVar, d dVar) {
            return ((AnonymousClass1) create(xVar, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asLiveData$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {78}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/lifecycle/LiveDataScope;", "LJ9/A;", "<anonymous>", "(Landroidx/lifecycle/LiveDataScope;)V"}, k = 3, mv = {1, 8, 0})
    public static final class C07891 extends j implements p {
        final /* synthetic */ InterfaceC4368e $this_asLiveData;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07891(InterfaceC4368e interfaceC4368e, d dVar) {
            super(2, dVar);
            this.$this_asLiveData = interfaceC4368e;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            C07891 c07891 = new C07891(this.$this_asLiveData, dVar);
            c07891.L$0 = obj;
            return c07891;
        }

        @Override // W9.p
        public final Object invoke(LiveDataScope<T> liveDataScope, d dVar) {
            return ((C07891) create(liveDataScope, dVar)).invokeSuspend(A.f4453a);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                final LiveDataScope liveDataScope = (LiveDataScope) this.L$0;
                InterfaceC4368e interfaceC4368e = this.$this_asLiveData;
                InterfaceC4369f interfaceC4369f = new InterfaceC4369f() { // from class: androidx.lifecycle.FlowLiveDataConversions.asLiveData.1.1
                    @Override // rb.InterfaceC4369f
                    public final Object emit(T t10, d dVar) {
                        Object objEmit = liveDataScope.emit(t10, dVar);
                        return objEmit == a.f6161a ? objEmit : A.f4453a;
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
    }

    public static final <T> InterfaceC4368e asFlow(LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return W.f(new C4366c(new AnonymousClass1(liveData, null), N9.j.f5971a, -2, EnumC4291a.f36456a), -1);
    }

    public static final <T> LiveData<T> asLiveData(InterfaceC4368e interfaceC4368e) {
        Intrinsics.checkNotNullParameter(interfaceC4368e, "<this>");
        return asLiveData$default(interfaceC4368e, (i) null, 0L, 3, (Object) null);
    }

    public static /* synthetic */ LiveData asLiveData$default(InterfaceC4368e interfaceC4368e, i iVar, long j, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            iVar = N9.j.f5971a;
        }
        if ((i7 & 2) != 0) {
            j = 5000;
        }
        return asLiveData(interfaceC4368e, iVar, j);
    }

    public static final <T> LiveData<T> asLiveData(InterfaceC4368e interfaceC4368e, i context) {
        Intrinsics.checkNotNullParameter(interfaceC4368e, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return asLiveData$default(interfaceC4368e, context, 0L, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> LiveData<T> asLiveData(InterfaceC4368e interfaceC4368e, i context, long j) {
        Intrinsics.checkNotNullParameter(interfaceC4368e, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        C c5 = (LiveData<T>) CoroutineLiveDataKt.liveData(context, j, new C07891(interfaceC4368e, null));
        if (interfaceC4368e instanceof a0) {
            if (ArchTaskExecutor.getInstance().isMainThread()) {
                c5.setValue(((a0) interfaceC4368e).getValue());
            } else {
                c5.postValue(((a0) interfaceC4368e).getValue());
            }
        }
        return c5;
    }

    public static /* synthetic */ LiveData asLiveData$default(InterfaceC4368e interfaceC4368e, Duration duration, i iVar, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            iVar = N9.j.f5971a;
        }
        return asLiveData(interfaceC4368e, duration, iVar);
    }

    public static final <T> LiveData<T> asLiveData(InterfaceC4368e interfaceC4368e, Duration timeout, i context) {
        Intrinsics.checkNotNullParameter(interfaceC4368e, "<this>");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(context, "context");
        return asLiveData(interfaceC4368e, context, Api26Impl.INSTANCE.toMillis(timeout));
    }
}
