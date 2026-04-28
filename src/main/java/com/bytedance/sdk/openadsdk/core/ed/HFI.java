package com.bytedance.sdk.openadsdk.core.ed;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.ss.ttvideoengine.log.VideoEventOnePlay;

/* JADX INFO: loaded from: classes.dex */
public class HFI {
    private static float GEA = 0.0f;
    private static float NJ = 0.0f;
    private static float TH = 0.0f;
    private static float bzE = 0.0f;
    public static int cMH = 8;
    private static long uLe;
    public float ZAy = -1.0f;
    public float ed = -1.0f;
    public float JXf = -1.0f;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public float f18525pc = -1.0f;
    public long ys = -1;
    public long HFI = -1;
    public int qQ = -1;
    public int CjQ = VideoEventOnePlay.EXIT_CODE_BEFORE_FIRST_FRAME_MSG_NOT_REPORT;
    public int JEb = -1;
    public boolean par = true;
    public SparseArray<JXf.ZAy> QgL = new SparseArray<>();
    private int YF = 0;
    private int blP = 0;

    static {
        if (uLe.ZAy() != null) {
            cMH = uLe.ed();
        }
        TH = 0.0f;
        bzE = 0.0f;
        GEA = 0.0f;
        NJ = 0.0f;
        uLe = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ed.HFI.ZAy(android.view.MotionEvent):void");
    }
}
