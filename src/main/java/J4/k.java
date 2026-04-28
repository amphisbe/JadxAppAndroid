package J4;

import A0.p;
import android.app.Activity;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.facebook.v;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.ref.WeakReference;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f4389a;

    public k(l lVar) {
        this.f4389a = lVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        try {
            boolean zB = Y4.a.b(l.class);
            Handler handler = null;
            l lVar = this.f4389a;
            if (zB) {
                weakReference = null;
            } else {
                try {
                    weakReference = lVar.f4392b;
                } catch (Throwable th) {
                    Y4.a.a(l.class, th);
                    weakReference = null;
                }
            }
            Activity activity = (Activity) weakReference.get();
            View viewB = O4.e.b(activity);
            if (activity != null && viewB != null) {
                String simpleName = activity.getClass().getSimpleName();
                d dVar = d.f4355a;
                boolean z3 = false;
                if (!Y4.a.b(d.class)) {
                    try {
                        z3 = d.f4361g.get();
                    } catch (Throwable th2) {
                        Y4.a.a(d.class, th2);
                    }
                }
                if (z3) {
                    String str = "";
                    if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                        T8.a.s("CaptureViewHierarchy", "");
                        return;
                    }
                    FutureTask futureTask = new FutureTask(new j(viewB));
                    if (!Y4.a.b(l.class)) {
                        try {
                            handler = lVar.f4391a;
                        } catch (Throwable th3) {
                            Y4.a.a(l.class, th3);
                        }
                    }
                    handler.post(futureTask);
                    try {
                        str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                    } catch (Exception e2) {
                        Log.e(l.a(), "Failed to take screenshot.", e2);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("screenname", simpleName);
                        jSONObject.put("screenshot", str);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(K4.g.c(viewB));
                        jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, jSONArray);
                    } catch (JSONException unused) {
                        Log.e(l.a(), "Failed to create JSONObject");
                    }
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                    if (Y4.a.b(l.class)) {
                        return;
                    }
                    try {
                        lVar.getClass();
                        if (!Y4.a.b(lVar)) {
                            try {
                                v.c().execute(new p(12, string, lVar));
                            } catch (Throwable th4) {
                                Y4.a.a(lVar, th4);
                            }
                        }
                    } catch (Throwable th5) {
                        Y4.a.a(l.class, th5);
                    }
                }
            }
        } catch (Exception e10) {
            Log.e(l.a(), "UI Component tree indexing failure!", e10);
        }
    }
}
