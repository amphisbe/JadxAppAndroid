package com.bytedance.applog.exposure;

import J9.g;
import J9.p;
import W9.a;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.widget.ImageView;
import ba.z;
import com.bytedance.applog.InitConfig;
import com.bytedance.bdtracker.a1;
import com.bytedance.bdtracker.c5;
import com.bytedance.bdtracker.d;
import com.bytedance.bdtracker.l0;
import com.bytedance.bdtracker.p0;
import com.bytedance.bdtracker.r0;
import com.bytedance.bdtracker.s0;
import com.bytedance.bdtracker.t0;
import com.bytedance.bdtracker.u0;
import com.bytedance.bdtracker.v0;
import com.example.shortsky.model.PointRaceTaskModel;
import com.mbridge.msdk.MBridgeConstans;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 82\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 R2\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0!0!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/bytedance/applog/exposure/ViewExposureManager;", "", "Lcom/bytedance/applog/AppLogInstance;", "appLog", "<init>", "(Lcom/bytedance/applog/AppLogInstance;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "LJ9/A;", "observeViewExposure", "(Landroid/view/View;)V", "Lcom/bytedance/applog/exposure/ViewExposureData;", "data", "(Landroid/view/View;Lcom/bytedance/applog/exposure/ViewExposureData;)V", "disposeViewExposure", "Landroid/app/Activity;", "activity", "checkViewExposureFromActivity$agent_liteGlobalRelease", "(Landroid/app/Activity;)V", "checkViewExposureFromActivity", "Lcom/bytedance/applog/exposure/ViewExposureConfig;", "viewExposureConfig", "updateViewExposureConfig", "(Lcom/bytedance/applog/exposure/ViewExposureConfig;)V", "getCurrActivity", "()Landroid/app/Activity;", "sendViewExposureEvent", "start", "()V", "Lcom/bytedance/applog/exposure/ExposureCheckType;", "exposureCheckType", "updateExposureCheckStrategy", "(Lcom/bytedance/applog/exposure/ExposureCheckType;)V", "Ljava/util/WeakHashMap;", "Lcom/bytedance/applog/exposure/ViewExposureHolder;", "activitiesMap", "Ljava/util/WeakHashMap;", "getActivitiesMap$agent_liteGlobalRelease", "()Ljava/util/WeakHashMap;", "Lcom/bytedance/applog/AppLogInstance;", "getAppLog", "()Lcom/bytedance/applog/AppLogInstance;", "globalConfig", "Lcom/bytedance/applog/exposure/ViewExposureConfig;", "", "started", "Z", "Lcom/bytedance/applog/exposure/task/ViewExposureTask;", "task$delegate", "LJ9/g;", "getTask", "()Lcom/bytedance/applog/exposure/task/ViewExposureTask;", PointRaceTaskModel.TYPE_TASK, "Lcom/bytedance/applog/exposure/ViewTreeChangeObserver;", "viewTreeChangeObserver", "Lcom/bytedance/applog/exposure/ViewTreeChangeObserver;", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class ViewExposureManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap<Activity, WeakHashMap<View, s0>> f17364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v0 f17366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewExposureConfig f17367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f17368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f17362g = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ViewExposureManager.class), PointRaceTaskModel.TYPE_TASK, "getTask()Lcom/bytedance/applog/exposure/task/ViewExposureTask;"))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ViewExposureConfig f17363h = new ViewExposureConfig(Float.valueOf(1.0f), null, 2, null);

    public static final class b extends Lambda implements a {
        public b() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            return new a1(ViewExposureManager.this);
        }
    }

    public ViewExposureManager(d appLog) {
        Intrinsics.checkParameterIsNotNull(appLog, "appLog");
        this.f17369f = appLog;
        this.f17364a = new WeakHashMap<>();
        Application application = appLog.f17471n;
        if (application == null) {
            throw new p("null cannot be cast to non-null type android.app.Application");
        }
        this.f17366c = new v0(application);
        this.f17367d = f17363h;
        this.f17368e = C8.a.l(new b());
        InitConfig initConfig = appLog.getInitConfig();
        if (initConfig == null || !initConfig.isExposureEnabled() || this.f17365b) {
            return;
        }
        this.f17366c.b(new t0(this));
        this.f17366c.a(new u0(this));
        this.f17365b = true;
    }

    public static final /* synthetic */ a1 access$getTask$p(ViewExposureManager viewExposureManager) {
        g gVar = viewExposureManager.f17368e;
        z zVar = f17362g[0];
        return (a1) gVar.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.view.View r9, com.bytedance.applog.exposure.ViewExposureData r10) {
        /*
            r8 = this;
            com.bytedance.bdtracker.d r0 = r8.f17369f
            r1 = 7
            r2 = 0
            if (r10 == 0) goto L10
            java.lang.String r3 = r10.getEventName()     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L10
            goto L12
        Ld:
            r9 = move-exception
            goto L9b
        L10:
            java.lang.String r3 = "$bav2b_exposure"
        L12:
            r4 = 1
            com.bytedance.bdtracker.v3 r9 = com.bytedance.bdtracker.l0.b.a(r9, r4)     // Catch: java.lang.Throwable -> Ld
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Ld
            r4.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r5 = "page_key"
            java.lang.String r6 = r9.f18020v     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.lang.String r5 = "page_title"
            java.lang.String r6 = r9.f18021w     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.lang.String r5 = "element_path"
            java.lang.String r6 = r9.f18022x     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.lang.String r5 = "element_width"
            int r6 = r9.f18016C     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.lang.String r5 = "element_height"
            int r6 = r9.f18017D     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.lang.String r5 = "element_id"
            java.lang.String r6 = r9.f18023y     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.lang.String r5 = "element_type"
            java.lang.String r6 = r9.f18024z     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.util.ArrayList<java.lang.String> r5 = r9.f18015B     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            if (r5 == 0) goto L67
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            if (r5 == 0) goto L58
            goto L67
        L58:
            java.lang.String r5 = "positions"
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.util.ArrayList<java.lang.String> r7 = r9.f18015B     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            goto L67
        L65:
            r9 = move-exception
            goto L8a
        L67:
            java.util.ArrayList<java.lang.String> r5 = r9.f18014A     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            if (r5 == 0) goto L7e
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            if (r5 == 0) goto L72
            goto L7e
        L72:
            java.lang.String r5 = "texts"
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            java.util.ArrayList<java.lang.String> r9 = r9.f18014A     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r6.<init>(r9)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
        L7e:
            if (r10 == 0) goto L95
            org.json.JSONObject r9 = r10.getProperties()     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            if (r9 == 0) goto L95
            com.bytedance.bdtracker.l0.b.b(r9, r4)     // Catch: java.lang.Throwable -> Ld java.lang.Exception -> L65
            goto L95
        L8a:
            com.bytedance.bdtracker.d r10 = r8.f17369f     // Catch: java.lang.Throwable -> Ld
            com.bytedance.applog.log.IAppLogLogger r10 = r10.f17455D     // Catch: java.lang.Throwable -> Ld
            java.lang.String r5 = "JSON handle failed"
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Ld
            r10.error(r1, r5, r9, r6)     // Catch: java.lang.Throwable -> Ld
        L95:
            com.bytedance.bdtracker.d r9 = r8.f17369f     // Catch: java.lang.Throwable -> Ld
            r9.onEventV3(r3, r4, r2)     // Catch: java.lang.Throwable -> Ld
            goto La4
        L9b:
            com.bytedance.applog.log.IAppLogLogger r10 = r0.f17455D
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r2 = "Run task failed"
            r10.error(r1, r2, r9, r0)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.exposure.ViewExposureManager.a(android.view.View, com.bytedance.applog.exposure.ViewExposureData):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void checkViewExposureFromActivity$agent_liteGlobalRelease(android.app.Activity r14) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.exposure.ViewExposureManager.checkViewExposureFromActivity$agent_liteGlobalRelease(android.app.Activity):void");
    }

    public final void disposeViewExposure(View view) {
        Activity activityA;
        s0 s0VarRemove;
        Intrinsics.checkParameterIsNotNull(view, "view");
        d dVar = this.f17369f;
        if (view == null) {
            activityA = null;
        } else {
            try {
                activityA = l0.b.a(view.getContext());
            } catch (Throwable th) {
                dVar.f17455D.error(7, "Run task failed", th, new Object[0]);
                return;
            }
        }
        if (activityA != null) {
            Intrinsics.checkExpressionValueIsNotNull(activityA, "ActivityUtil.findActivit…view) ?: return@runSafely");
            WeakHashMap<View, s0> weakHashMap = this.f17364a.get(activityA);
            if (weakHashMap == null || (s0VarRemove = weakHashMap.remove(view)) == null) {
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(s0VarRemove, "activitiesMap[activity]?…view) ?: return@runSafely");
            ViewExposureConfig config = s0VarRemove.f17920a.getConfig();
            if (Intrinsics.areEqual(config != null ? config.getVisualDiagnosis() : null, Boolean.TRUE)) {
                l0.b.a(view);
            }
        }
    }

    public final WeakHashMap<Activity, WeakHashMap<View, s0>> getActivitiesMap$agent_liteGlobalRelease() {
        return this.f17364a;
    }

    /* JADX INFO: renamed from: getAppLog, reason: from getter */
    public final d getF17369f() {
        return this.f17369f;
    }

    public final Activity getCurrActivity() {
        return this.f17366c.f17997a.get();
    }

    public final void observeViewExposure(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        observeViewExposure(view, null);
    }

    public final void updateExposureCheckStrategy(r0 r0Var) {
        g gVar = this.f17368e;
        z zVar = f17362g[0];
        ((a1) gVar.getValue()).a(r0Var);
    }

    public final void updateViewExposureConfig(ViewExposureConfig viewExposureConfig) {
        Intrinsics.checkParameterIsNotNull(viewExposureConfig, "viewExposureConfig");
        this.f17367d = viewExposureConfig;
    }

    public final void observeViewExposure(View view, ViewExposureData data) {
        Float areaRatio;
        Boolean visualDiagnosis;
        Intrinsics.checkParameterIsNotNull(view, "view");
        d dVar = this.f17369f;
        try {
            InitConfig initConfig = dVar.getInitConfig();
            if (initConfig != null && initConfig.isExposureEnabled()) {
                Activity activityA = view == null ? null : l0.b.a(view.getContext());
                if (activityA == null) {
                    this.f17369f.f17455D.warn(7, "[ViewExposure] observe failed: The view context is not Activity.", new Object[0]);
                    return;
                }
                if (c5.b(view)) {
                    this.f17369f.f17455D.warn(7, "[ViewExposure] observe failed: The view is ignored.", new Object[0]);
                    return;
                }
                WeakHashMap<View, s0> weakHashMap = this.f17364a.get(activityA);
                if (weakHashMap == null) {
                    weakHashMap = new WeakHashMap<>();
                    this.f17364a.put(activityA, weakHashMap);
                }
                ViewExposureConfig copyWith = this.f17367d;
                ViewExposureConfig config = data != null ? data.getConfig() : null;
                Intrinsics.checkParameterIsNotNull(copyWith, "$this$copyWith");
                if (config == null || (areaRatio = config.getAreaRatio()) == null) {
                    areaRatio = copyWith.getAreaRatio();
                }
                if (config == null || (visualDiagnosis = config.getVisualDiagnosis()) == null) {
                    visualDiagnosis = copyWith.getVisualDiagnosis();
                }
                ViewExposureConfig viewExposureConfig = new ViewExposureConfig(areaRatio, visualDiagnosis);
                weakHashMap.put(view, new s0(new ViewExposureData(data != null ? data.getEventName() : null, data != null ? data.getProperties() : null, viewExposureConfig), false, 2));
                if (Intrinsics.areEqual(viewExposureConfig.getVisualDiagnosis(), Boolean.TRUE)) {
                    Intrinsics.checkParameterIsNotNull(view, "$this$enableViewExposureDebugMode");
                    if (view instanceof ImageView) {
                        ImageView imageView = (ImageView) view;
                        imageView.setImageDrawable(new p0(imageView.getDrawable()));
                    }
                    view.setBackground(new p0(view.getBackground()));
                }
                checkViewExposureFromActivity$agent_liteGlobalRelease(activityA);
                this.f17366c.a(view);
                this.f17369f.f17455D.debug(7, "[ViewExposure] observe successful, data=" + data + ", view=" + view, new Object[0]);
                return;
            }
            this.f17369f.f17455D.warn(7, "[ViewExposure] observe failed: InitConfig.exposureEnabled is not true.", new Object[0]);
        } catch (Throwable th) {
            dVar.f17455D.error(7, "Run task failed", th, new Object[0]);
        }
    }
}
