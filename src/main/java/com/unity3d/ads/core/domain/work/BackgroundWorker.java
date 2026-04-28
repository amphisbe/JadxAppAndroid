package com.unity3d.ads.core.domain.work;

import S1.l;
import a2.f;
import a2.j;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.c;
import androidx.work.e;
import androidx.work.s;
import androidx.work.x;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086\n¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/unity3d/ads/core/domain/work/BackgroundWorker;", "", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "Lcom/unity3d/ads/core/domain/work/UniversalRequestJob;", "T", "Lcom/unity3d/ads/core/domain/work/UniversalRequestWorkerData;", "universalRequestWorkerData", "LJ9/A;", "invoke", "(Lcom/unity3d/ads/core/domain/work/UniversalRequestWorkerData;)V", "Landroidx/work/x;", "workManager", "Landroidx/work/x;", "getWorkManager", "()Landroidx/work/x;", "Companion", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackgroundWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundWorker.kt\ncom/unity3d/ads/core/domain/work/BackgroundWorker\n+ 2 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,34:1\n29#2:35\n*S KotlinDebug\n*F\n+ 1 BackgroundWorker.kt\ncom/unity3d/ads/core/domain/work/BackgroundWorker\n*L\n23#1:35\n*E\n"})
public final class BackgroundWorker {
    public static final String TAG = "UnityAdsBackgroundWorker";
    private final x workManager;

    public BackgroundWorker(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        l lVarB = l.b(applicationContext);
        Intrinsics.checkNotNullExpressionValue(lVarB, "getInstance(applicationContext)");
        this.workManager = lVarB;
    }

    public final x getWorkManager() {
        return this.workManager;
    }

    public final <T extends UniversalRequestJob> void invoke(UniversalRequestWorkerData universalRequestWorkerData) {
        Intrinsics.checkNotNullParameter(universalRequestWorkerData, "universalRequestWorkerData");
        e eVar = new e();
        c cVar = new c();
        cVar.f10366a = 1;
        cVar.f10371f = -1L;
        cVar.f10372g = -1L;
        new HashSet();
        cVar.f10367b = false;
        cVar.f10368c = false;
        cVar.f10366a = 2;
        cVar.f10369d = false;
        cVar.f10370e = false;
        cVar.f10373h = eVar;
        cVar.f10371f = -1L;
        cVar.f10372g = -1L;
        Intrinsics.checkNotNullExpressionValue(cVar, "Builder()\n            .s…TED)\n            .build()");
        Intrinsics.reifiedOperationMarker(4, "T");
        f fVar = new f(ListenableWorker.class);
        ((j) fVar.f9077c).j = cVar;
        ((j) fVar.f9077c).f9088e = universalRequestWorkerData.invoke();
        ((HashSet) fVar.f9078d).add(TAG);
        s sVarH = fVar.h();
        Intrinsics.checkNotNullExpressionValue(sVarH, "OneTimeWorkRequestBuilde…TAG)\n            .build()");
        getWorkManager().a(sVarH);
    }
}
