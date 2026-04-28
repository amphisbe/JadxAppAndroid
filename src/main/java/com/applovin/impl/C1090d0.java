package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: com.applovin.impl.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1090d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f13778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f13779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f13780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f13782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f13783g;
    private Handler k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HandlerThread f13786l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f13788n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference f13784h = new WeakReference(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13785i = 0;
    private Integer j = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f13787m = new L(this, 0);

    /* JADX INFO: renamed from: com.applovin.impl.d0$b */
    public class b implements PixelCopy.OnPixelCopyFinishedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f13790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f13791b;

        public b(d dVar, Bitmap bitmap) {
            this.f13790a = dVar;
            this.f13791b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i7) {
            if (i7 == 0) {
                this.f13790a.a(this.f13791b);
                return;
            }
            com.applovin.impl.sdk.o unused = C1090d0.this.f13778b;
            if (com.applovin.impl.sdk.o.a()) {
                C1090d0.this.f13778b.b("BlackViewDetector", "Failed to capture screenshot with error code: " + i7);
            }
            this.f13790a.a(true);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d0$c */
    public interface c {
        void a(View view);
    }

    /* JADX INFO: renamed from: com.applovin.impl.d0$d */
    public interface d {
        void a(Bitmap bitmap);

        void a(boolean z3);
    }

    public C1090d0(com.applovin.impl.sdk.k kVar) {
        this.f13777a = kVar;
        this.f13778b = kVar.O();
        this.f13779c = ((Long) kVar.a(l4.f14320H5)).longValue();
        this.f13780d = ((Long) kVar.a(l4.f14313G5)).longValue();
        this.f13781e = ((Integer) kVar.a(l4.f14327I5)).intValue();
        this.f13782f = ((Integer) kVar.a(l4.f14335J5)).intValue();
        this.f13783g = ((Integer) kVar.a(l4.f14340K5)).intValue();
    }

    public static /* synthetic */ int e(C1090d0 c1090d0) {
        int i7 = c1090d0.f13785i;
        c1090d0.f13785i = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.f13788n = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        long j = this.f13779c;
        if (j <= 0) {
            if (this.f13785i == 1) {
                e();
            }
            g();
        } else {
            if (this.f13785i > 1) {
                e();
                g();
                return;
            }
            Handler handler = this.k;
            if (handler != null) {
                handler.postDelayed(this.f13787m, j);
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.k("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            g();
        }
    }

    private void e() {
        View view = (View) this.f13784h.get();
        if (com.applovin.impl.sdk.o.a()) {
            this.f13778b.k("BlackViewDetector", "Detected black view: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new E(6, this, view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f13785i = 0;
        this.j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f13784h.get() != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.a("BlackViewDetector", "Stopped monitoring view: " + this.f13784h.get());
            }
            this.f13784h.clear();
        }
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacks(this.f13787m);
            this.k = null;
        }
        if (this.f13788n != null) {
            AppLovinSdkUtils.runOnUiThread(new L(this, 1));
        }
    }

    public void b() {
        g();
        HandlerThread handlerThread = this.f13786l;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f13786l = null;
        }
    }

    public void a(View view, c cVar) {
        if (((Boolean) this.f13777a.a(l4.f14306F5)).booleanValue()) {
            View view2 = (View) this.f13784h.get();
            if (view2 != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f13778b.k("BlackViewDetector", "Monitoring is already in progress for a view: " + view2);
                    return;
                }
                return;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.a("BlackViewDetector", "Started monitoring view: " + view);
            }
            try {
                if (this.f13786l == null) {
                    HandlerThread handlerThread = new HandlerThread("AppLovinSdk:black_view_detector");
                    this.f13786l = handlerThread;
                    handlerThread.start();
                } else {
                    this.f13777a.E().a(y1.f16345q0, "BlackViewDetector:maybeStartMonitoring() unexpectedly called multiple times");
                    g();
                }
                this.f13788n = cVar;
                this.f13784h = new WeakReference(view);
                f();
                Handler handler = new Handler(this.f13786l.getLooper());
                this.k = handler;
                handler.postDelayed(this.f13787m, this.f13780d);
            } catch (Throwable th) {
                g();
                this.f13777a.E().a("BlackViewDetector", "maybeStartMonitoring", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d0$a */
    public class a implements d {
        public a() {
        }

        @Override // com.applovin.impl.C1090d0.d
        public void a(Bitmap bitmap) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i7 = width / C1090d0.this.f13781e;
                int i9 = height / C1090d0.this.f13781e;
                int i10 = i7 / 2;
                for (int i11 = i9 / 2; i11 < height; i11 += i9) {
                    for (int i12 = i10; i12 < width; i12 += i7) {
                        int pixel = bitmap.getPixel(i12, i11);
                        if (C1090d0.this.a(pixel)) {
                            bitmap.recycle();
                            C1090d0.this.f();
                            C1090d0.this.d();
                            return;
                        }
                        if (C1090d0.this.j == null) {
                            C1090d0.this.j = Integer.valueOf(pixel);
                        }
                    }
                }
                C1090d0.e(C1090d0.this);
                bitmap.recycle();
                C1090d0.this.d();
            } catch (Exception e2) {
                C1090d0.this.f13777a.E().a("BlackViewDetector", "onScreenshotCaptured", e2);
                C1090d0.this.g();
            }
        }

        @Override // com.applovin.impl.C1090d0.d
        public void a(boolean z3) {
            if (z3) {
                C1090d0.this.g();
            } else {
                C1090d0.this.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        ActivityManager.MemoryInfo memoryInfoA;
        View view = (View) this.f13784h.get();
        if (view == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.k("BlackViewDetector", "Monitored view no longer exists.");
            }
            g();
            return;
        }
        Long l9 = (Long) this.f13777a.a(l4.f14365O5);
        if (l9.longValue() > 0 && (memoryInfoA = a7.a((ActivityManager) com.applovin.impl.sdk.k.o().getSystemService("activity"))) != null && memoryInfoA.availMem < l9.longValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.k("BlackViewDetector", "Cancelling black view detection due to low memory");
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f13778b.a("BlackViewDetector", "Checking for black view: " + view);
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth != 0 && measuredHeight != 0) {
            a(view, new a());
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f13778b.k("BlackViewDetector", AbstractC4549a.f("Monitored view is not visible due to dimensions (width = ", measuredWidth, ", height = ", measuredHeight, ")"));
        }
        f();
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        c cVar = this.f13788n;
        if (cVar != null) {
            cVar.a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(int r9) {
        /*
            r8 = this;
            int r0 = android.graphics.Color.red(r9)
            int r1 = android.graphics.Color.green(r9)
            int r9 = android.graphics.Color.blue(r9)
            java.lang.Integer r2 = r8.j
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L4d
            int r2 = r2.intValue()
            int r2 = android.graphics.Color.red(r2)
            java.lang.Integer r5 = r8.j
            int r5 = r5.intValue()
            int r5 = android.graphics.Color.green(r5)
            java.lang.Integer r6 = r8.j
            int r6 = r6.intValue()
            int r6 = android.graphics.Color.blue(r6)
            int r2 = r0 - r2
            int r2 = java.lang.Math.abs(r2)
            int r7 = r8.f13783g
            if (r2 > r7) goto L4f
            int r2 = r1 - r5
            int r2 = java.lang.Math.abs(r2)
            int r5 = r8.f13783g
            if (r2 > r5) goto L4f
            int r2 = r9 - r6
            int r2 = java.lang.Math.abs(r2)
            int r5 = r8.f13783g
            if (r2 <= r5) goto L4d
            goto L4f
        L4d:
            r2 = r4
            goto L50
        L4f:
            r2 = r3
        L50:
            int r5 = r8.f13782f
            if (r0 > r5) goto L5c
            if (r1 > r5) goto L5c
            if (r9 > r5) goto L5c
            if (r2 == 0) goto L5b
            goto L5c
        L5b:
            r3 = r4
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C1090d0.a(int):boolean");
    }

    private void a(View view, d dVar) {
        Activity activityA = this.f13777a.e().a();
        if (activityA == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.b("BlackViewDetector", "Failed to capture screenshot due to no active activity");
            }
            dVar.a(false);
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i7 = iArr[0];
        int i9 = iArr[1];
        Rect rect = new Rect(i7, i9, i7 + measuredWidth, i9 + measuredHeight);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            PixelCopy.request(activityA.getWindow(), rect, bitmapCreateBitmap, new b(dVar, bitmapCreateBitmap), new Handler());
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f13778b.b("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
            }
            dVar.a(true);
        }
    }
}
