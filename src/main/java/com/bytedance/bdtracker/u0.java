package com.bytedance.bdtracker;

import J9.A;
import android.app.Activity;
import android.view.View;
import com.bytedance.applog.exposure.ViewExposureManager;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewExposureManager f17978a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(ViewExposureManager viewExposureManager) {
        super(1);
        this.f17978a = viewExposureManager;
    }

    @Override // W9.l
    public Object invoke(Object obj) {
        WeakHashMap<View, s0> weakHashMap;
        Activity activity = (Activity) obj;
        if (activity != null && (weakHashMap = this.f17978a.getActivitiesMap$agent_liteGlobalRelease().get(activity)) != null) {
            Intrinsics.checkExpressionValueIsNotNull(weakHashMap, "activitiesMap[activity] …erActivityStoppedCallback");
            Iterator<Map.Entry<View, s0>> it = weakHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().f17921b = false;
            }
        }
        return A.f4453a;
    }
}
