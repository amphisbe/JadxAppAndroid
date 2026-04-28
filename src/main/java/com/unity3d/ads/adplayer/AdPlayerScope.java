package com.unity3d.ads.adplayer;

import N9.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.AbstractC4167w;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/unity3d/ads/adplayer/AdPlayerScope;", "Lob/A;", "Lob/w;", "defaultDispatcher", "<init>", "(Lob/w;)V", "Lob/w;", "LN9/i;", "getCoroutineContext", "()LN9/i;", "coroutineContext", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdPlayerScope implements InterfaceC4131A {
    private final /* synthetic */ InterfaceC4131A $$delegate_0;
    private final AbstractC4167w defaultDispatcher;

    public AdPlayerScope(AbstractC4167w defaultDispatcher) {
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.defaultDispatcher = defaultDispatcher;
        this.$$delegate_0 = AbstractC4133C.b(defaultDispatcher);
    }

    @Override // ob.InterfaceC4131A
    public i getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
