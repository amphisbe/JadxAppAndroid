package com.kuaishou.weapon.p0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class cy {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile cy f21282b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21283a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Application.ActivityLifecycleCallbacks f21284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21285d;

    public cy(Context context) {
        this.f21283a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            Context context = this.f21283a;
            if (context == null) {
                return;
            }
            h hVarA = h.a(context, "re_po_rt");
            if (hVarA.b(dd.f21360w, 0) == 0) {
                return;
            }
            final int[] iArr = {0};
            final int[] iArr2 = {hVarA.b(dd.k, 1)};
            if (this.f21283a instanceof Application) {
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.kuaishou.weapon.p0.cy.2
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        try {
                            int[] iArr3 = iArr;
                            iArr3[0] = iArr3[0] + 1;
                            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cy.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    if (iArr[0] < 20 && iArr2[0] <= 0) {
                                        ((Application) cy.this.f21283a).unregisterActivityLifecycleCallbacks(cy.this.f21284c);
                                        return;
                                    }
                                    iArr2[0] = r1[0] - 1;
                                    cv.a(cy.this.f21283a).a(106);
                                    db.a(cy.this.f21283a).a(106);
                                    cz.a(cy.this.f21283a).a(106, 0);
                                    cx.a(cy.this.f21283a).a(106);
                                    dc.a(cy.this.f21283a).a(106);
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }
                };
                this.f21284c = activityLifecycleCallbacks;
                ((Application) this.f21283a).registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        } catch (Throwable unused) {
        }
    }

    public static cy a(Context context) {
        if (f21282b == null) {
            synchronized (cy.class) {
                try {
                    if (f21282b == null) {
                        f21282b = new cy(context);
                    }
                } finally {
                }
            }
        }
        return f21282b;
    }

    public void a() {
        try {
            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        h hVarA = h.a(cy.this.f21283a, "re_po_rt");
                        boolean zE = hVarA.e("a1_p_s_p_s");
                        boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
                        if ((zE || zE2) && !cy.this.f21285d) {
                            cy.this.f21285d = true;
                            cy.this.b();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
