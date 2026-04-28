package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Looper;
import com.bytedance.applog.aggregation.IAggregation;
import com.bytedance.applog.aggregation.IAggregationFlushCallback;
import com.bytedance.applog.aggregation.IMetricsTracker;
import com.bytedance.applog.aggregation.Metrics;
import com.bytedance.applog.aggregation.MetricsSQLiteCache;
import com.ss.texturerender.TextureRenderKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\r2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR'\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00130\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/bytedance/applog/monitor/MetricsTrackerHelper;", "", "Landroid/os/Looper;", "looper", "", "appId", "Landroid/content/Context;", "context", "<init>", "(Landroid/os/Looper;Ljava/lang/String;Landroid/content/Context;)V", "Lkotlin/Function1;", "", "Lcom/bytedance/applog/aggregation/Metrics;", "LJ9/A;", TextureRenderKeys.KEY_IS_CALLBACK, "flush", "(LW9/l;)V", "Lcom/bytedance/applog/monitor/model/BaseTrace;", "data", "Lcom/bytedance/applog/aggregation/IMetricsTracker;", "metricsTracker", "(Lcom/bytedance/applog/monitor/model/BaseTrace;)Lcom/bytedance/applog/aggregation/IMetricsTracker;", "Lcom/bytedance/applog/aggregation/IAggregation;", "aggregation$delegate", "LJ9/g;", "getAggregation", "()Lcom/bytedance/applog/aggregation/IAggregation;", "aggregation", "", "trackMap$delegate", "getTrackMap", "()Ljava/util/Map;", "trackMap", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class j2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f17655c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(j2.class), "aggregation", "getAggregation()Lcom/bytedance/applog/aggregation/IAggregation;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(j2.class), "trackMap", "getTrackMap()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J9.g f17656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.g f17657b;

    public static final class a extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f17658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f17659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Looper f17660c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Context context, Looper looper) {
            super(0);
            this.f17658a = str;
            this.f17659b = context;
            this.f17660c = looper;
        }

        @Override // W9.a
        public Object invoke() {
            StringBuilder sbA = com.bytedance.bdtracker.a.a("applog-aggregation-");
            sbA.append(this.f17658a);
            return IAggregation.INSTANCE.newInstance(new MetricsSQLiteCache(this.f17659b, sbA.toString()), this.f17660c);
        }
    }

    public static final class b implements IAggregationFlushCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W9.l f17661a;

        public b(W9.l lVar) {
            this.f17661a = lVar;
        }

        @Override // com.bytedance.applog.aggregation.IAggregationFlushCallback
        public void onFinish(List<Metrics> metrics) {
            Intrinsics.checkParameterIsNotNull(metrics, "metrics");
            this.f17661a.invoke(metrics);
        }
    }

    public static final class c extends Lambda implements W9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f17662a = new c();

        public c() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new LinkedHashMap();
        }
    }

    public j2(Looper looper, String appId, Context context) {
        Intrinsics.checkParameterIsNotNull(looper, "looper");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f17656a = C8.a.l(new a(appId, context, looper));
        this.f17657b = C8.a.l(c.f17662a);
    }

    public final void a(W9.l callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        J9.g gVar = this.f17656a;
        ba.z zVar = f17655c[0];
        ((IAggregation) gVar.getValue()).flush(new b(callback));
    }

    public final IMetricsTracker a(q2 data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        J9.g gVar = this.f17657b;
        ba.z[] zVarArr = f17655c;
        ba.z zVar = zVarArr[1];
        IMetricsTracker iMetricsTracker = (IMetricsTracker) ((Map) gVar.getValue()).get(Intrinsics.stringPlus(Reflection.getOrCreateKotlinClass(data.getClass()).getSimpleName(), data.a()));
        if (iMetricsTracker != null) {
            return iMetricsTracker;
        }
        J9.g gVar2 = this.f17656a;
        ba.z zVar2 = zVarArr[0];
        IAggregation iAggregation = (IAggregation) gVar2.getValue();
        String simpleName = data.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "data::class.java.simpleName");
        IMetricsTracker iMetricsTrackerNewMetricsTracker = iAggregation.newMetricsTracker(simpleName, data.c(), data.a(), data.f());
        J9.g gVar3 = this.f17657b;
        ba.z zVar3 = zVarArr[1];
        ((Map) gVar3.getValue()).put(Intrinsics.stringPlus(Reflection.getOrCreateKotlinClass(data.getClass()).getSimpleName(), data.a()), iMetricsTrackerNewMetricsTracker);
        return iMetricsTrackerNewMetricsTracker;
    }
}
