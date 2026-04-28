package com.unity3d.ads.core.domain;

import N9.i;
import com.unity3d.services.core.log.DeviceLog;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.C4168x;
import ob.InterfaceC4169y;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1", "LN9/a;", "Lob/y;", "LN9/i;", "context", "", "exception", "LJ9/A;", "handleException", "(LN9/i;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 CleanUpWhenOpportunityExpires.kt\ncom/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires\n*L\n1#1,110:1\n22#2,2:111\n*E\n"})
public final class CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 extends N9.a implements InterfaceC4169y {
    public CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(C4168x c4168x) {
        super(c4168x);
    }

    @Override // ob.InterfaceC4169y
    public void handleException(i context, Throwable exception) {
        DeviceLog.debug("CleanUpExpiredOpportunity: " + exception.getMessage());
    }
}
