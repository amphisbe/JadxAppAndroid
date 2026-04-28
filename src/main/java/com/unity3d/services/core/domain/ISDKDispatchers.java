package com.unity3d.services.core.domain;

import com.ss.ttvideoengine.DataLoaderHelper;
import kotlin.Metadata;
import ob.AbstractC4167w;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/unity3d/services/core/domain/ISDKDispatchers;", "", "Lob/w;", "getIo", "()Lob/w;", "io", "getDefault", DataLoaderHelper.PRELOAD_DEFAULT_SCENE, "getMain", "main", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ISDKDispatchers {
    AbstractC4167w getDefault();

    AbstractC4167w getIo();

    AbstractC4167w getMain();
}
