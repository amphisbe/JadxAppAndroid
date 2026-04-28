package com.bytedance.adsdk.ed.ys;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SEt implements bE<com.bytedance.adsdk.ed.JXf.ed.bzE> {
    public static final SEt ZAy = new SEt();

    private SEt() {
    }

    @Override // com.bytedance.adsdk.ed.ys.bE
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ed.JXf.ed.bzE ed(JsonReader jsonReader, float f5) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listZAy = null;
        boolean zNextBoolean = false;
        List<PointF> listZAy2 = null;
        List<PointF> listZAy3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listZAy2 = blP.ZAy(jsonReader, f5);
                    break;
                case "o":
                    listZAy3 = blP.ZAy(jsonReader, f5);
                    break;
                case "v":
                    listZAy = blP.ZAy(jsonReader, f5);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listZAy == null || listZAy2 == null || listZAy3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listZAy.isEmpty()) {
            return new com.bytedance.adsdk.ed.JXf.ed.bzE(new PointF(), false, Collections.emptyList());
        }
        int size = listZAy.size();
        PointF pointF = listZAy.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 1; i7 < size; i7++) {
            PointF pointF2 = listZAy.get(i7);
            int i9 = i7 - 1;
            arrayList.add(new com.bytedance.adsdk.ed.JXf.ZAy(com.bytedance.adsdk.ed.HFI.ys.ZAy(listZAy.get(i9), listZAy3.get(i9)), com.bytedance.adsdk.ed.HFI.ys.ZAy(pointF2, listZAy2.get(i7)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listZAy.get(0);
            int i10 = size - 1;
            arrayList.add(new com.bytedance.adsdk.ed.JXf.ZAy(com.bytedance.adsdk.ed.HFI.ys.ZAy(listZAy.get(i10), listZAy3.get(i10)), com.bytedance.adsdk.ed.HFI.ys.ZAy(pointF3, listZAy2.get(0)), pointF3));
        }
        return new com.bytedance.adsdk.ed.JXf.ed.bzE(pointF, zNextBoolean, arrayList);
    }
}
