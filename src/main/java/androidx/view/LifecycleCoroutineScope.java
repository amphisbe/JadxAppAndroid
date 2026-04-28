package androidx.view;

import J9.A;
import N9.d;
import N9.i;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.InterfaceC4150h0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\f\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ3\u0010\r\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u000e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScope;", "Lob/A;", "<init>", "()V", "Lkotlin/Function2;", "LN9/d;", "LJ9/A;", "", "block", "Lob/h0;", "launchWhenCreated", "(LW9/p;)Lob/h0;", "launchWhenStarted", "launchWhenResumed", "Landroidx/lifecycle/Lifecycle;", "getLifecycle$lifecycle_common", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LifecycleCoroutineScope implements InterfaceC4131A {

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1, reason: invalid class name */
    @e(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.jvm.kt", l = {55}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ p $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(p pVar, d dVar) {
            super(2, dVar);
            this.$block = pVar;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return LifecycleCoroutineScope.this.new AnonymousClass1(this.$block, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, pVar, this) == aVar) {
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
            return ((AnonymousClass1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.jvm.kt", l = {93}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class C07901 extends j implements p {
        final /* synthetic */ p $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07901(p pVar, d dVar) {
            super(2, dVar);
            this.$block = pVar;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return LifecycleCoroutineScope.this.new C07901(this.$block, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, pVar, this) == aVar) {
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
            return ((C07901) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.jvm.kt", l = {74}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class C07911 extends j implements p {
        final /* synthetic */ p $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07911(p pVar, d dVar) {
            super(2, dVar);
            this.$block = pVar;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return LifecycleCoroutineScope.this.new C07911(this.$block, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, pVar, this) == aVar) {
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
            return ((C07911) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    @Override // ob.InterfaceC4131A
    public abstract /* synthetic */ i getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    public final InterfaceC4150h0 launchWhenCreated(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return AbstractC4133C.w(this, null, null, new AnonymousClass1(block, null), 3);
    }

    public final InterfaceC4150h0 launchWhenResumed(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return AbstractC4133C.w(this, null, null, new C07901(block, null), 3);
    }

    public final InterfaceC4150h0 launchWhenStarted(p block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return AbstractC4133C.w(this, null, null, new C07911(block, null), 3);
    }
}
