package com.mbridge.msdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.OrientationEventListener;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.e1;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MBBaseActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Display f24187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OrientationEventListener f24188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24189c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f24190d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f24191e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MBBaseActivity.this.b();
            } catch (Exception e2) {
                p0.b("MBBaseActivity", e2.getMessage());
            }
        }
    }

    public class b extends OrientationEventListener {
        public b(Context context, int i7) {
            super(context, i7);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i7) {
            int rotation = MBBaseActivity.this.f24187a != null ? MBBaseActivity.this.f24187a.getRotation() : 0;
            if (rotation == 1 && MBBaseActivity.this.f24189c != 1) {
                MBBaseActivity.this.f24189c = 1;
                MBBaseActivity.this.getNotchParams();
                p0.b("MBBaseActivity", "Orientation Left");
                return;
            }
            if (rotation == 3 && MBBaseActivity.this.f24189c != 2) {
                MBBaseActivity.this.f24189c = 2;
                MBBaseActivity.this.getNotchParams();
                p0.b("MBBaseActivity", "Orientation Right");
            } else if (rotation == 0 && MBBaseActivity.this.f24189c != 3) {
                MBBaseActivity.this.f24189c = 3;
                MBBaseActivity.this.getNotchParams();
                p0.b("MBBaseActivity", "Orientation Top");
            } else {
                if (rotation != 2 || MBBaseActivity.this.f24189c == 4) {
                    return;
                }
                MBBaseActivity.this.f24189c = 4;
                MBBaseActivity.this.getNotchParams();
                p0.b("MBBaseActivity", "Orientation Bottom");
            }
        }
    }

    private void d() {
        b bVar = new b(this, 1);
        this.f24188b = bVar;
        if (bVar.canDetectOrientation()) {
            this.f24188b.enable();
        } else {
            this.f24188b.disable();
            this.f24188b = null;
        }
    }

    public void getNotchParams() {
        if (this.f24190d) {
            return;
        }
        this.f24191e = new a();
        getWindow().getDecorView().postDelayed(this.f24191e, 500L);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24190d = false;
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(512);
            c();
            a();
            e1.a(getWindow());
        } catch (Exception e2) {
            p0.b("MBBaseActivity", e2.getMessage());
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f24190d = true;
        super.onDestroy();
        try {
            OrientationEventListener orientationEventListener = this.f24188b;
            if (orientationEventListener != null) {
                orientationEventListener.disable();
                this.f24188b = null;
            }
            if (this.f24191e != null) {
                getWindow().getDecorView().removeCallbacks(this.f24191e);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("MBBaseActivity", e2.getMessage());
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.mbridge.msdk.foundation.feedback.b.f25412f) {
            return;
        }
        getNotchParams();
        c();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        c();
    }

    public abstract void setTopControllerPadding(int i7, int i9, int i10, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int i7;
        int i9;
        int i10;
        int i11;
        int i12;
        DisplayCutout displayCutout;
        int i13 = Build.VERSION.SDK_INT;
        if (this.f24190d) {
            return;
        }
        WindowInsets rootWindowInsets = getWindow().getDecorView().getRootWindowInsets();
        int i14 = -1;
        if (rootWindowInsets == null || i13 < 28 || (displayCutout = rootWindowInsets.getDisplayCutout()) == null) {
            i7 = -1;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        } else {
            int safeInsetLeft = displayCutout.getSafeInsetLeft();
            int safeInsetRight = displayCutout.getSafeInsetRight();
            int safeInsetTop = displayCutout.getSafeInsetTop();
            int safeInsetBottom = displayCutout.getSafeInsetBottom();
            Display display = this.f24187a;
            int rotation = display != null ? display.getRotation() : a();
            if (this.f24189c == -1) {
                this.f24189c = rotation == 0 ? 3 : rotation == 1 ? 1 : rotation == 2 ? 4 : rotation == 3 ? 2 : -1;
                p0.b("MBBaseActivity", this.f24189c + "");
            }
            if (rotation != 0) {
                if (rotation == 1) {
                    i14 = 90;
                } else if (rotation == 2) {
                    i14 = 180;
                } else if (rotation == 3) {
                    i14 = 270;
                }
                i12 = safeInsetBottom;
                i9 = safeInsetLeft;
                i7 = i14;
            } else {
                i12 = safeInsetBottom;
                i9 = safeInsetLeft;
                i7 = 0;
            }
            i10 = safeInsetRight;
            i11 = safeInsetTop;
        }
        setTopControllerPadding(i7, i9, i10, i11, i12);
        if (this.f24188b == null) {
            d();
        }
    }

    private void c() {
        try {
            getWindow().addFlags(67108864);
            getWindow().getDecorView().setSystemUiVisibility(4098);
        } catch (Throwable th) {
            p0.b("MBBaseActivity", th.getMessage());
        }
    }

    private int a() {
        if (this.f24187a == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f24187a = getDisplay();
            } else {
                this.f24187a = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            }
        }
        Display display = this.f24187a;
        if (display != null) {
            return display.getRotation();
        }
        return -1;
    }
}
