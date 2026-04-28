package com.unity3d.ads.adplayer;

import J9.A;
import N9.d;
import O9.a;
import P9.e;
import P9.j;
import W9.p;
import kotlin.Metadata;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$3$2$1", f = "AndroidEmbeddableWebViewAdPlayer.kt", l = {106}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
public final class AndroidEmbeddableWebViewAdPlayer$show$3$2$1 extends j implements p {
    int label;
    final /* synthetic */ AndroidEmbeddableWebViewAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEmbeddableWebViewAdPlayer$show$3$2$1(AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer, d dVar) {
        super(2, dVar);
        this.this$0 = androidEmbeddableWebViewAdPlayer;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        return new AndroidEmbeddableWebViewAdPlayer$show$3$2$1(this.this$0, dVar);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f6161a;
        int i7 = this.label;
        if (i7 == 0) {
            I4.d.u(obj);
            AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer = this.this$0;
            this.label = 1;
            if (androidEmbeddableWebViewAdPlayer.destroy(this) == aVar) {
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
        return ((AndroidEmbeddableWebViewAdPlayer$show$3$2$1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
