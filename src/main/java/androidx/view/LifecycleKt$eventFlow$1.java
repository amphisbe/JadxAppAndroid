package androidx.view;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import a.AbstractC0687a;
import androidx.view.Lifecycle;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Metadata;
import qb.w;
import qb.x;

/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.lifecycle.LifecycleKt$eventFlow$1", f = "Lifecycle.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqb/x;", "Landroidx/lifecycle/Lifecycle$Event;", "LJ9/A;", "<anonymous>", "(Lqb/x;)V"}, k = 3, mv = {1, 8, 0})
public final class LifecycleKt$eventFlow$1 extends j implements p {
    final /* synthetic */ Lifecycle $this_eventFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleKt$eventFlow$1(Lifecycle lifecycle, d dVar) {
        super(2, dVar);
        this.$this_eventFlow = lifecycle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(x xVar, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        ((w) xVar).f(event);
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        LifecycleKt$eventFlow$1 lifecycleKt$eventFlow$1 = new LifecycleKt$eventFlow$1(this.$this_eventFlow, dVar);
        lifecycleKt$eventFlow$1.L$0 = obj;
        return lifecycleKt$eventFlow$1;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f6161a;
        int i7 = this.label;
        if (i7 == 0) {
            I4.d.u(obj);
            x xVar = (x) this.L$0;
            final c cVar = new c(xVar, 0);
            this.$this_eventFlow.addObserver(cVar);
            final Lifecycle lifecycle = this.$this_eventFlow;
            W9.a aVar2 = new W9.a() { // from class: androidx.lifecycle.LifecycleKt$eventFlow$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // W9.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m4invoke();
                    return A.f4453a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m4invoke() {
                    lifecycle.removeObserver(cVar);
                }
            };
            this.label = 1;
            if (AbstractC0687a.c(xVar, aVar2, this) == aVar) {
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
    public final Object invoke(x xVar, d dVar) {
        return ((LifecycleKt$eventFlow$1) create(xVar, dVar)).invokeSuspend(A.f4453a);
    }
}
