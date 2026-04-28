package com.bytedance.sdk.openadsdk.core.ed;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.settings.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.ss.ttvideoengine.log.VideoEventOnePlay;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf implements View.OnClickListener, View.OnTouchListener {
    private static float JXf = 0.0f;
    protected static int RMZ = 8;
    private static float ZAy;
    private static float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static float f18526pc;
    private static long ys;
    protected View ms;
    protected float nZD = -1.0f;
    protected float lw = -1.0f;
    protected float hjQ = -1.0f;
    protected float ycf = -1.0f;
    protected long zJF = -1;
    protected long Vgq = -1;
    protected int uH = -1;
    protected int Ztl = VideoEventOnePlay.EXIT_CODE_BEFORE_FIRST_FRAME_MSG_NOT_REPORT;
    protected int lU = -1;
    protected boolean gp = true;
    public SparseArray<ZAy> uBq = new SparseArray<>();
    private int HFI = 0;
    private int qQ = 0;

    public static class ZAy {
        public double JXf;
        public int ZAy;
        public double ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public long f18527pc;

        public ZAy(int i7, double d9, double d10, long j) {
            this.ZAy = i7;
            this.ed = d9;
            this.JXf = d10;
            this.f18527pc = j;
        }
    }

    static {
        if (uLe.ZAy() != null) {
            RMZ = uLe.ed();
        }
        ZAy = 0.0f;
        ed = 0.0f;
        JXf = 0.0f;
        f18526pc = 0.0f;
        ys = 0L;
    }

    private boolean ZAy(View view, Point point) {
        int i7;
        int i9;
        int i10;
        int i11;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                View childAt = viewGroup.getChildAt(i12);
                if (ed.JXf(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i7 = point.x) >= (i9 = iArr[0]) && i7 <= childAt.getWidth() + i9 && (i10 = point.y) >= (i11 = iArr[1]) && i10 <= childAt.getHeight() + i11;
                }
                if (ZAy(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<ZAy> sparseArray, boolean z3);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (JEb.ZAy()) {
            ZAy(view, this.nZD, this.lw, this.hjQ, this.ycf, this.uBq, this.gp);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ed.JXf.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public boolean qQ() {
        return this.gp;
    }
}
