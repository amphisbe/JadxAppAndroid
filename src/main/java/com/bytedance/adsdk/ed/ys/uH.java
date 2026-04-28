package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class uH implements bE<PointF> {
    public static final uH ZAy = new uH();

    private uH() {
    }

    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public PointF ed(JsonReader jsonReader, float f5) throws IOException {
        return blP.ed(jsonReader, f5);
    }
}
