package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class QgL implements bE<Float> {
    public static final QgL ZAy = new QgL();

    private QgL() {
    }

    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public Float ed(JsonReader jsonReader, float f5) throws IOException {
        return Float.valueOf(blP.ed(jsonReader) * f5);
    }
}
