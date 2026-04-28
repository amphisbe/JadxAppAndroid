package androidx.view;

import N9.d;
import P9.c;
import P9.e;
import com.ss.ttvideoengine.model.VideoRef;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, VideoRef.VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE}, m = "emitSource$lifecycle_livedata_release")
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class CoroutineLiveData$emitSource$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CoroutineLiveData<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineLiveData$emitSource$1(CoroutineLiveData<T> coroutineLiveData, d dVar) {
        super(dVar);
        this.this$0 = coroutineLiveData;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emitSource$lifecycle_livedata_release(null, this);
    }
}
