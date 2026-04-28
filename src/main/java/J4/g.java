package J4;

import B.RunnableC0324a;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.facebook.p;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f4369f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static g f4370g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4371a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f4372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f4373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f4374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f4375e;

    public g() {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.f4372b = setNewSetFromMap;
        this.f4373c = new LinkedHashSet();
        this.f4374d = new HashSet();
        this.f4375e = new HashMap();
    }

    public final void a(Activity activity) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new p("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.f4372b.add(activity);
            this.f4374d.clear();
            HashSet hashSet = (HashSet) this.f4375e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.f4374d = hashSet;
            }
            if (Y4.a.b(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    b();
                } else {
                    this.f4371a.post(new RunnableC0324a(this, 6));
                }
            } catch (Throwable th) {
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    public final void b() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            for (Activity activity : this.f4372b) {
                if (activity != null) {
                    View viewB = O4.e.b(activity);
                    String activityName = activity.getClass().getSimpleName();
                    Handler handler = this.f4371a;
                    HashSet hashSet = this.f4374d;
                    Intrinsics.checkNotNullExpressionValue(activityName, "activityName");
                    this.f4373c.add(new f(viewB, handler, hashSet, activityName));
                }
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void c(Activity activity) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new p("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.f4372b.remove(activity);
            this.f4373c.clear();
            this.f4375e.put(Integer.valueOf(activity.hashCode()), (HashSet) this.f4374d.clone());
            this.f4374d.clear();
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
