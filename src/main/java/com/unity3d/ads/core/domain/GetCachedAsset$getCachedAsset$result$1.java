package com.unity3d.ads.core.domain;

import J9.A;
import N9.d;
import P9.e;
import P9.j;
import W9.p;
import com.unity3d.ads.core.data.repository.CacheRepository;
import kotlin.Metadata;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.domain.GetCachedAsset$getCachedAsset$result$1", f = "GetCachedAsset.kt", l = {39}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(Lob/A;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, k = 3, mv = {1, 8, 0})
public final class GetCachedAsset$getCachedAsset$result$1 extends j implements p {
    final /* synthetic */ String $fileName;
    int label;
    final /* synthetic */ GetCachedAsset this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCachedAsset$getCachedAsset$result$1(GetCachedAsset getCachedAsset, String str, d dVar) {
        super(2, dVar);
        this.this$0 = getCachedAsset;
        this.$fileName = str;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        return new GetCachedAsset$getCachedAsset$result$1(this.this$0, this.$fileName, dVar);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.label;
        if (i7 == 0) {
            I4.d.u(obj);
            CacheRepository cacheRepository = this.this$0.cacheRepository;
            String str = this.$fileName;
            this.label = 1;
            obj = cacheRepository.retrieveFile(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        return obj;
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
        return ((GetCachedAsset$getCachedAsset$result$1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
