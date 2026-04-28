package com.unity3d.ads.adplayer;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import androidx.view.LifecycleOwnerKt;
import com.unity3d.ads.adplayer.DisplayMessage;
import kotlin.Metadata;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.InterfaceC4153j;
import rb.InterfaceC4369f;
import rb.O;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1", f = "FullScreenWebViewDisplay.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lrb/f;", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "LJ9/A;", "<anonymous>", "(Lrb/f;)V"}, k = 3, mv = {1, 8, 0})
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1 extends j implements p {
    final /* synthetic */ InterfaceC4153j $continuation;
    int label;
    final /* synthetic */ FullScreenWebViewDisplay this$0;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1, reason: invalid class name */
    @e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1", f = "FullScreenWebViewDisplay.kt", l = {102}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ InterfaceC4153j $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullScreenWebViewDisplay fullScreenWebViewDisplay, InterfaceC4153j interfaceC4153j, d dVar) {
            super(2, dVar);
            this.this$0 = fullScreenWebViewDisplay;
            this.$continuation = interfaceC4153j;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4131A interfaceC4131A;
            a aVar = a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                InterfaceC4131A interfaceC4131A2 = (InterfaceC4131A) this.L$0;
                O displayMessages = AndroidFullscreenWebViewAdPlayer.INSTANCE.getDisplayMessages();
                DisplayMessage.WebViewInstanceRequest webViewInstanceRequest = new DisplayMessage.WebViewInstanceRequest(this.this$0.opportunityId);
                this.L$0 = interfaceC4131A2;
                this.label = 1;
                if (displayMessages.emit(webViewInstanceRequest, this) == aVar) {
                    return aVar;
                }
                interfaceC4131A = interfaceC4131A2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4131A = (InterfaceC4131A) this.L$0;
                I4.d.u(obj);
            }
            AbstractC4133C.m(interfaceC4131A.getCoroutineContext());
            InterfaceC4153j interfaceC4153j = this.$continuation;
            A a3 = A.f4453a;
            interfaceC4153j.resumeWith(a3);
            return a3;
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((AnonymousClass1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(FullScreenWebViewDisplay fullScreenWebViewDisplay, InterfaceC4153j interfaceC4153j, d dVar) {
        super(2, dVar);
        this.this$0 = fullScreenWebViewDisplay;
        this.$continuation = interfaceC4153j;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        return new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this.this$0, this.$continuation, dVar);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f6161a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        I4.d.u(obj);
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this.this$0), this.this$0.getDispatchers().getDefault(), null, new AnonymousClass1(this.this$0, this.$continuation, null), 2);
        return A.f4453a;
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4369f interfaceC4369f, d dVar) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1) create(interfaceC4369f, dVar)).invokeSuspend(A.f4453a);
    }
}
