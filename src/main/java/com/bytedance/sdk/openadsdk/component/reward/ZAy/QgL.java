package com.bytedance.sdk.openadsdk.component.reward.ZAy;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    protected int ZAy;
    private final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy ed;

    public static abstract class ZAy implements View.OnLayoutChangeListener {
        private int ZAy;
        private int ed;

        private ZAy() {
        }

        public abstract void ZAy(int i7, int i9);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            int i16 = i10 - i7;
            int i17 = i11 - i9;
            if (i16 == this.ZAy && i17 == this.ed) {
                return;
            }
            this.ZAy = i16;
            this.ed = i17;
            ZAy(i16, i17);
        }
    }

    public QgL(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.ZAy = 0;
        this.ed = zAy;
        ed();
        try {
            this.ZAy = DZJ.JXf(zAy.DZJ, DZJ.ZAy());
            if (!zAy.DZJ.getWindow().hasFeature(1)) {
                zAy.DZJ.requestWindowFeature(1);
            }
            zAy.DZJ.getWindow().addFlags(16777344);
            if (zAy.Al == 2 || !DZJ.JXf(zAy.DZJ)) {
                zAy.DZJ.getWindow().addFlags(1024);
            }
        } catch (Throwable th) {
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    private void JXf() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        if (zAy.Al != 2) {
            ZAy(zAy.DZJ, 1);
        } else if (zAy.Zei) {
            ZAy(zAy.DZJ, 8);
        } else {
            ZAy(zAy.DZJ, 0);
        }
    }

    private void ed() {
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.ed;
        zAy.iXK = zAy.ed.zy();
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy2 = this.ed;
        zAy2.Al = ZAy(zAy2.DZJ, zAy2.ed);
    }

    private float pc() {
        return DZJ.JXf(this.ed.DZJ, DZJ.TH(this.ed.DZJ));
    }

    private float ys() {
        return DZJ.JXf(this.ed.DZJ, DZJ.QgL(this.ed.DZJ));
    }

    public void ZAy(uH uHVar) {
        if (uHVar == null) {
            return;
        }
        uHVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = QgL.this.ed.DZJ.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public static int ZAy(Activity activity, hjQ hjq) {
        if (26 == Build.VERSION.SDK_INT) {
            return activity.getResources().getConfiguration().orientation == 1 ? 1 : 2;
        }
        return hjq.lAz();
    }

    private float[] ed(int i7) {
        float fYs = ys();
        float fPc = pc();
        int i9 = this.ed.Al;
        if ((i9 == 1) != (fYs > fPc)) {
            float f5 = fYs + fPc;
            fPc = f5 - fPc;
            fYs = f5 - fPc;
        }
        if (i9 == 1) {
            fYs -= i7;
        } else {
            fPc -= i7;
        }
        return new float[]{fPc, fYs};
    }

    public static class ed {
        private ZAy ZAy;

        public void ZAy(Activity activity) {
            Window window;
            if (this.ZAy == null || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.getDecorView().removeOnLayoutChangeListener(this.ZAy);
            this.ZAy = null;
        }

        public void ZAy(final Activity activity, final int i7, final float f5) {
            if (this.ZAy != null) {
                return;
            }
            try {
                final boolean z3 = com.bytedance.sdk.openadsdk.core.uLe.pc().ms() == 1;
                final boolean zJXf = DZJ.JXf(activity);
                if (zJXf || z3) {
                    this.ZAy = new ZAy() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.ed.1
                        boolean ZAy;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:28:0x00a7 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x0013, B:8:0x0046, B:10:0x005e, B:12:0x0067, B:14:0x0075, B:15:0x0079, B:26:0x00a1, B:28:0x00a7, B:29:0x00ac, B:31:0x00b4, B:16:0x007c, B:18:0x0080, B:20:0x008e, B:22:0x0092, B:23:0x0098, B:25:0x009c, B:33:0x00ba, B:35:0x00be, B:7:0x002d), top: B:38:0x0000 }] */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x00b4 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x0013, B:8:0x0046, B:10:0x005e, B:12:0x0067, B:14:0x0075, B:15:0x0079, B:26:0x00a1, B:28:0x00a7, B:29:0x00ac, B:31:0x00b4, B:16:0x007c, B:18:0x0080, B:20:0x008e, B:22:0x0092, B:23:0x0098, B:25:0x009c, B:33:0x00ba, B:35:0x00be, B:7:0x002d), top: B:38:0x0000 }] */
                        /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                        @Override // com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.ZAy
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public void ZAy(int r7, int r8) {
                            /*
                                r6 = this;
                                int r7 = r2     // Catch: java.lang.Throwable -> Lc4
                                r8 = 2
                                if (r7 != r8) goto L2d
                                android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Throwable -> Lc4
                                android.content.res.Configuration r7 = r7.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                int r7 = r7.orientation     // Catch: java.lang.Throwable -> Lc4
                                if (r7 != r8) goto L2d
                                android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                int r7 = r7.getWidth()     // Catch: java.lang.Throwable -> Lc4
                                android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                int r0 = com.bytedance.sdk.openadsdk.utils.DZJ.TH(r0)     // Catch: java.lang.Throwable -> Lc4
                                int r0 = r0 - r7
                                int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                                goto L46
                            L2d:
                                android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                int r7 = r7.getHeight()     // Catch: java.lang.Throwable -> Lc4
                                android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                int r0 = com.bytedance.sdk.openadsdk.utils.DZJ.QgL(r0)     // Catch: java.lang.Throwable -> Lc4
                                int r0 = r0 - r7
                                int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                            L46:
                                android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                int r1 = r0.getPaddingLeft()     // Catch: java.lang.Throwable -> Lc4
                                int r2 = r0.getPaddingRight()     // Catch: java.lang.Throwable -> Lc4
                                int r3 = r0.getPaddingBottom()     // Catch: java.lang.Throwable -> Lc4
                                if (r7 != 0) goto Lba
                                int r7 = r0.getPaddingTop()     // Catch: java.lang.Throwable -> Lc4
                                int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                                r5 = 1
                                if (r4 != r5) goto L7c
                                android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                                android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                                android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                                if (r4 != r5) goto L7c
                                float r8 = com.bytedance.sdk.openadsdk.utils.DZJ.ZAy()     // Catch: java.lang.Throwable -> Lc4
                            L79:
                                int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                                int r7 = r7 + r8
                                goto La1
                            L7c:
                                int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                                if (r4 != r8) goto La1
                                android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                                android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                                android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                                if (r4 != r8) goto La1
                                boolean r8 = r4     // Catch: java.lang.Throwable -> Lc4
                                if (r8 == 0) goto L98
                                float r8 = com.bytedance.sdk.openadsdk.utils.DZJ.ZAy()     // Catch: java.lang.Throwable -> Lc4
                                int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                                int r1 = r1 + r8
                            L98:
                                boolean r8 = r5     // Catch: java.lang.Throwable -> Lc4
                                if (r8 == 0) goto La1
                                float r8 = com.bytedance.sdk.openadsdk.utils.DZJ.ZAy()     // Catch: java.lang.Throwable -> Lc4
                                goto L79
                            La1:
                                boolean r8 = r0.isAttachedToWindow()     // Catch: java.lang.Throwable -> Lc4
                                if (r8 == 0) goto Lac
                                r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                                r6.ZAy = r5     // Catch: java.lang.Throwable -> Lc4
                            Lac:
                                float r7 = r6     // Catch: java.lang.Throwable -> Lc4
                                r8 = 1120403456(0x42c80000, float:100.0)
                                int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                                if (r7 != 0) goto Lb9
                                r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                                r0.setBackgroundColor(r7)     // Catch: java.lang.Throwable -> Lc4
                            Lb9:
                                return
                            Lba:
                                boolean r7 = r6.ZAy     // Catch: java.lang.Throwable -> Lc4
                                if (r7 == 0) goto Lc4
                                r7 = 0
                                r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                                r6.ZAy = r7     // Catch: java.lang.Throwable -> Lc4
                            Lc4:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.ed.AnonymousClass1.ZAy(int, int):void");
                        }
                    };
                    activity.getWindow().getDecorView().addOnLayoutChangeListener(this.ZAy);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(boolean r11) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.ZAy(boolean):void");
    }

    public float[] ZAy(int i7) {
        float[] fArrEd = new float[2];
        Activity activity = this.ed.DZJ;
        View decorView = activity.getWindow().getDecorView();
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 35 && this.ed.ed.zy() == 100.0f) {
            fArrEd[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArrEd[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArrEd[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArrEd[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArrEd[0] = DZJ.JXf(activity, fArrEd[0]);
        float fJXf = DZJ.JXf(activity, fArrEd[1]);
        fArrEd[1] = fJXf;
        if (fArrEd[0] < 10.0f || fJXf < 10.0f) {
            fArrEd = ed(this.ZAy);
        }
        if (i9 != 26 && i9 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i7) {
                if (i7 == 2) {
                    float f5 = fArrEd[0];
                    float f10 = fArrEd[1];
                    if (f5 < f10) {
                        fArrEd[1] = f5;
                        fArrEd[0] = f10;
                    }
                } else {
                    float f11 = fArrEd[0];
                    float f12 = fArrEd[1];
                    if (f11 > f12) {
                        fArrEd[1] = f11;
                        fArrEd[0] = f12;
                    }
                }
            }
        }
        return fArrEd;
    }

    public void ZAy() {
        DZJ.ZAy(this.ed.DZJ);
        this.ed.DZJ.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.2
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i7) {
                if (i7 == 0) {
                    try {
                        if (QgL.this.ed.DZJ.isFinishing()) {
                            return;
                        }
                        QgL.this.ed.DZJ.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DZJ.ZAy(QgL.this.ed.DZJ);
                            }
                        }, 2500L);
                    } catch (Exception e2) {
                        VN.JXf("TTAD.RFSM", e2.getMessage());
                    }
                }
            }
        });
    }

    private static void ZAy(Activity activity, int i7) {
        if (activity.getRequestedOrientation() == i7) {
            return;
        }
        activity.setRequestedOrientation(i7);
    }
}
