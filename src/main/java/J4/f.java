package J4;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.internal.A;
import com.facebook.internal.x;
import com.facebook.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f4365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f4366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f4367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4368d;

    public f(View view, Handler handler, HashSet listenerSet, String activityName) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(listenerSet, "listenerSet");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.f4365a = new WeakReference(view);
        this.f4367c = listenerSet;
        this.f4368d = activityName;
        handler.postDelayed(this, 200L);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(J4.e r6, android.view.View r7, K4.c r8) {
        /*
            r5 = this;
            android.view.View r0 = r6.a()
            if (r0 != 0) goto L7
            return
        L7:
            android.view.View$OnClickListener r1 = K4.g.e(r0)
            boolean r2 = r1 instanceof J4.a
            if (r2 == 0) goto L21
            if (r1 == 0) goto L19
            J4.a r1 = (J4.a) r1
            boolean r1 = r1.f4348e
            if (r1 == 0) goto L21
            r1 = 1
            goto L22
        L19:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener"
            r6.<init>(r7)
            throw r6
        L21:
            r1 = 0
        L22:
            java.util.HashSet r2 = r5.f4367c
            java.lang.String r6 = r6.f4364b
            boolean r3 = r2.contains(r6)
            if (r3 != 0) goto L58
            if (r1 != 0) goto L58
            java.lang.Class<J4.c> r1 = J4.c.class
            boolean r3 = Y4.a.b(r1)
            r4 = 0
            if (r3 == 0) goto L38
            goto L52
        L38:
            java.lang.String r3 = "mapping"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r3 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r3 = "hostView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)     // Catch: java.lang.Throwable -> L4e
            J4.a r3 = new J4.a     // Catch: java.lang.Throwable -> L4e
            r3.<init>(r8, r7, r0)     // Catch: java.lang.Throwable -> L4e
            r4 = r3
            goto L52
        L4e:
            r7 = move-exception
            Y4.a.a(r1, r7)
        L52:
            r0.setOnClickListener(r4)
            r2.add(r6)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.f.a(J4.e, android.view.View, K4.c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(J4.e r6, android.view.View r7, K4.c r8) {
        /*
            r5 = this;
            android.view.View r0 = r6.a()
            android.widget.AdapterView r0 = (android.widget.AdapterView) r0
            if (r0 != 0) goto L9
            return
        L9:
            android.widget.AdapterView$OnItemClickListener r1 = r0.getOnItemClickListener()
            boolean r2 = r1 instanceof J4.b
            if (r2 == 0) goto L23
            if (r1 == 0) goto L1b
            J4.b r1 = (J4.b) r1
            boolean r1 = r1.f4353e
            if (r1 == 0) goto L23
            r1 = 1
            goto L24
        L1b:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener"
            r6.<init>(r7)
            throw r6
        L23:
            r1 = 0
        L24:
            java.util.HashSet r2 = r5.f4367c
            java.lang.String r6 = r6.f4364b
            boolean r3 = r2.contains(r6)
            if (r3 != 0) goto L5a
            if (r1 != 0) goto L5a
            java.lang.Class<J4.c> r1 = J4.c.class
            boolean r3 = Y4.a.b(r1)
            r4 = 0
            if (r3 == 0) goto L3a
            goto L54
        L3a:
            java.lang.String r3 = "mapping"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)     // Catch: java.lang.Throwable -> L50
            java.lang.String r3 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)     // Catch: java.lang.Throwable -> L50
            java.lang.String r3 = "hostView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)     // Catch: java.lang.Throwable -> L50
            J4.b r3 = new J4.b     // Catch: java.lang.Throwable -> L50
            r3.<init>(r8, r7, r0)     // Catch: java.lang.Throwable -> L50
            r4 = r3
            goto L54
        L50:
            r7 = move-exception
            Y4.a.a(r1, r7)
        L54:
            r0.setOnItemClickListener(r4)
            r2.add(r6)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.f.b(J4.e, android.view.View, K4.c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(J4.e r6, android.view.View r7, K4.c r8) {
        /*
            r5 = this;
            android.view.View r0 = r6.a()
            if (r0 != 0) goto L7
            return
        L7:
            android.view.View$OnTouchListener r1 = K4.g.f(r0)
            boolean r2 = r1 instanceof J4.h
            if (r2 == 0) goto L21
            if (r1 == 0) goto L19
            J4.h r1 = (J4.h) r1
            boolean r1 = r1.f4380e
            if (r1 == 0) goto L21
            r1 = 1
            goto L22
        L19:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener"
            r6.<init>(r7)
            throw r6
        L21:
            r1 = 0
        L22:
            java.util.HashSet r2 = r5.f4367c
            java.lang.String r6 = r6.f4364b
            boolean r3 = r2.contains(r6)
            if (r3 != 0) goto L58
            if (r1 != 0) goto L58
            java.lang.Class<J4.i> r1 = J4.i.class
            boolean r3 = Y4.a.b(r1)
            r4 = 0
            if (r3 == 0) goto L38
            goto L52
        L38:
            java.lang.String r3 = "mapping"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r3 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r3 = "hostView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)     // Catch: java.lang.Throwable -> L4e
            J4.h r3 = new J4.h     // Catch: java.lang.Throwable -> L4e
            r3.<init>(r8, r7, r0)     // Catch: java.lang.Throwable -> L4e
            r4 = r3
            goto L52
        L4e:
            r7 = move-exception
            Y4.a.a(r1, r7)
        L52:
            r0.setOnTouchListener(r4)
            r2.add(r6)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.f.c(J4.e, android.view.View, K4.c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9 A[Catch: all -> 0x00b6, TryCatch #2 {all -> 0x00b6, blocks: (B:37:0x0087, B:46:0x00a9, B:48:0x00b1, B:43:0x00a1, B:40:0x0091), top: B:76:0x0087, outer: #1, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9 A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:29:0x0070, B:32:0x0078, B:53:0x00bd, B:55:0x00c5, B:56:0x00c9, B:59:0x00df, B:61:0x00e3, B:62:0x00e7, B:64:0x00eb, B:51:0x00b7, B:37:0x0087, B:46:0x00a9, B:48:0x00b1, B:43:0x00a1), top: B:74:0x0070, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df A[Catch: Exception -> 0x00ef, TryCatch #1 {Exception -> 0x00ef, blocks: (B:29:0x0070, B:32:0x0078, B:53:0x00bd, B:55:0x00c5, B:56:0x00c9, B:59:0x00df, B:61:0x00e3, B:62:0x00e7, B:64:0x00eb, B:51:0x00b7, B:37:0x0087, B:46:0x00a9, B:48:0x00b1, B:43:0x00a1), top: B:74:0x0070, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J4.f.d():void");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        d();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        d();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        if (Y4.a.b(this)) {
            return;
        }
        try {
            x xVarB = A.b(v.b());
            if (xVarB != null && xVarB.f19758g) {
                JSONArray jSONArray = xVarB.f19759h;
                ArrayList arrayList = new ArrayList();
                if (jSONArray != null) {
                    try {
                        int length = jSONArray.length();
                        if (length > 0) {
                            int i7 = 0;
                            while (true) {
                                int i9 = i7 + 1;
                                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "array.getJSONObject(i)");
                                arrayList.add(P4.f.s(jSONObject));
                                if (i9 >= length) {
                                    break;
                                } else {
                                    i7 = i9;
                                }
                            }
                        }
                    } catch (IllegalArgumentException | JSONException unused) {
                    }
                }
                this.f4366b = arrayList;
                View view = (View) this.f4365a.get();
                if (view == null) {
                    return;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    viewTreeObserver.addOnScrollChangedListener(this);
                }
                d();
                return;
                Y4.a.a(this, th);
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }
}
