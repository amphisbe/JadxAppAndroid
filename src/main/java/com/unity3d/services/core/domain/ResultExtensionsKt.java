package com.unity3d.services.core.domain;

import J9.l;
import androidx.exifinterface.media.ExifInterface;
import com.unity3d.services.core.domain.task.InitializationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0002\u0018\u0001*\u00060\u0000j\u0002`\u0001*\u0006\u0012\u0002\b\u00030\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u0006\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0002\u0018\u0001*\u00060\u0000j\u0002`\u0001*\u0006\u0012\u0002\b\u00030\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001a\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0006\u0012\u0002\b\u00030\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0018\u0010\n\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u0003ø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", ExifInterface.LONGITUDE_EAST, "LJ9/l;", "getCustomExceptionOrNull", "(Ljava/lang/Object;)Ljava/lang/Exception;", "getCustomExceptionOrThrow", "Lcom/unity3d/services/core/domain/task/InitializationException;", "getInitializationExceptionOrNull", "(Ljava/lang/Object;)Lcom/unity3d/services/core/domain/task/InitializationException;", "getInitializationExceptionOrThrow", "unity-ads_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ResultExtensionsKt {
    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrNull(Object obj) {
        Throwable thA = l.a(obj);
        Intrinsics.reifiedOperationMarker(3, ExifInterface.LONGITUDE_EAST);
        if (thA instanceof Exception) {
            return (E) thA;
        }
        return null;
    }

    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrThrow(Object obj) {
        Throwable thA = l.a(obj);
        Intrinsics.reifiedOperationMarker(3, ExifInterface.LONGITUDE_EAST);
        if (thA instanceof Exception) {
            return (E) thA;
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }

    public static final InitializationException getInitializationExceptionOrNull(Object obj) {
        Throwable thA = l.a(obj);
        if (thA instanceof InitializationException) {
            return (InitializationException) thA;
        }
        return null;
    }

    public static final InitializationException getInitializationExceptionOrThrow(Object obj) {
        Throwable thA = l.a(obj);
        if (thA instanceof InitializationException) {
            return (InitializationException) thA;
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }
}
