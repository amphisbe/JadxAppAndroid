package com.unity3d.ads.core.domain.exposure;

import N9.d;
import P9.c;
import P9.e;
import com.ss.ttm.player.MediaPlayer;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1", f = "CommonAdViewerExposedFunctions.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME}, m = "invoke")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CommonAdViewerExposedFunctionsKt.C32411 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1(CommonAdViewerExposedFunctionsKt.C32411 c32411, d dVar) {
        super(dVar);
        this.this$0 = c32411;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.invoke((Object[]) null, (d) this);
    }
}
