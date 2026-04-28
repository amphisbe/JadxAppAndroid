package com.ss.ttvideoengine.utils;

import android.view.View;
import com.kwai.network.a.B;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayMode {
    private static final String TAG = "DisplayMode";
    private View mDisplayView;
    private int mVideoHeight;
    private int mVideoWidth;
    private int mDisplayMode = 0;
    private boolean mEnable = true;
    private final Runnable applyDisplayMode = new B(this, 15);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void applyDisplayMode() {
        /*
            r10 = this;
            boolean r0 = r10.mEnable
            if (r0 != 0) goto L5
            return
        L5:
            android.view.View r0 = r10.mDisplayView
            if (r0 != 0) goto La
            return
        La:
            android.view.ViewParent r1 = r0.getParent()
            boolean r2 = r1 instanceof android.view.View
            java.lang.String r3 = "DisplayMode"
            if (r2 != 0) goto L26
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "containerView error "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r3, r0)
            return
        L26:
            android.view.View r1 = (android.view.View) r1
            int r2 = r1.getWidth()
            int r1 = r1.getHeight()
            int r4 = r10.mDisplayMode
            int r5 = r10.mVideoWidth
            int r6 = r10.mVideoHeight
            if (r5 <= 0) goto La6
            if (r6 <= 0) goto La6
            if (r2 <= 0) goto La6
            if (r1 > 0) goto L3f
            goto La6
        L3f:
            float r5 = (float) r5
            float r6 = (float) r6
            float r5 = r5 / r6
            float r6 = (float) r2
            float r7 = (float) r1
            float r8 = r6 / r7
            if (r4 == 0) goto L6b
            r9 = 1
            if (r4 == r9) goto L70
            r9 = 2
            if (r4 == r9) goto L66
            r8 = 3
            if (r4 == r8) goto L63
            r2 = 4
            if (r4 != r2) goto L57
        L54:
            float r7 = r7 * r5
            int r2 = (int) r7
            goto L70
        L57:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "unknown displayMode = "
            java.lang.String r1 = m.AbstractC3879d.k(r4, r1)
            r0.<init>(r1)
            throw r0
        L63:
            float r6 = r6 / r5
            int r1 = (int) r6
            goto L70
        L66:
            int r4 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r4 < 0) goto L63
            goto L54
        L6b:
            int r4 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r4 < 0) goto L54
            goto L63
        L70:
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r4 = (android.widget.FrameLayout.LayoutParams) r4
            if (r4 != 0) goto L79
            return
        L79:
            int r5 = r4.height
            r6 = 17
            if (r5 != r1) goto L87
            int r5 = r4.width
            if (r5 != r2) goto L87
            int r5 = r4.gravity
            if (r5 == r6) goto La6
        L87:
            r4.gravity = r6
            r4.width = r2
            r4.height = r1
            r0.setLayoutParams(r4)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "applyDisplayMode width:"
            r0.<init>(r1)
            int r1 = r4.width
            r0.append(r1)
            java.lang.String r1 = ", height:"
            r0.append(r1)
            int r1 = r4.height
            com.mbridge.msdk.video.bt.component.e.u(r0, r1, r3)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.utils.DisplayMode.applyDisplayMode():void");
    }

    public void apply() {
        View view = this.mDisplayView;
        if (view == null || !this.mEnable) {
            return;
        }
        view.removeCallbacks(this.applyDisplayMode);
        this.mDisplayView.postOnAnimation(this.applyDisplayMode);
    }

    public void setDisplayMode(int i7) {
        this.mDisplayMode = i7;
        apply();
    }

    public void setDisplayView(View view) {
        TTVideoEngineLog.d(TAG, "setDisplayView " + view);
        this.mDisplayView = view;
        if (view == null) {
            return;
        }
        apply();
    }

    public void setEnable(boolean z3) {
        this.mEnable = z3;
    }

    public void setVideoSize(int i7, int i9) {
        TTVideoEngineLog.d(TAG, "setVideoSize videoWidth:" + i7 + ", videoHeight:" + i9);
        this.mVideoWidth = i7;
        this.mVideoHeight = i9;
        apply();
    }
}
