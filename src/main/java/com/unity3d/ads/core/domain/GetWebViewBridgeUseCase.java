package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewBridge;
import kotlin.Metadata;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "", "Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;", "webViewContainer", "Lob/A;", "adPlayerScope", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "invoke", "(Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;Lob/A;)Lcom/unity3d/ads/adplayer/WebViewBridge;", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GetWebViewBridgeUseCase {
    WebViewBridge invoke(AndroidWebViewContainer webViewContainer, InterfaceC4131A adPlayerScope);
}
