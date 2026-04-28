package com.bytedance.adsdk.ed.ys;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class YF implements bE<Integer> {
    public static final YF ZAy = new YF();

    private YF() {
    }

    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public Integer ed(JsonReader jsonReader, float f5) throws IOException {
        return Integer.valueOf(Math.round(blP.ed(jsonReader) * f5));
    }
}
