package com.kwai.network.a;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class sg implements tg<pf> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg f23252a = new sg();

    @Override // com.kwai.network.a.tg
    public pf a(JsonReader jsonReader, float f5) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listB = null;
        boolean zNextBoolean = false;
        List<PointF> listB2 = null;
        List<PointF> listB3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "c":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "i":
                    listB2 = u8.b(jsonReader, f5);
                    break;
                case "o":
                    listB3 = u8.b(jsonReader, f5);
                    break;
                case "v":
                    listB = u8.b(jsonReader, f5);
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (listB == null || listB2 == null || listB3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listB.isEmpty()) {
            return new pf(new PointF(), false, Collections.emptyList());
        }
        int size = listB.size();
        PointF pointF = listB.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 1; i7 < size; i7++) {
            PointF pointF2 = listB.get(i7);
            int i9 = i7 - 1;
            arrayList.add(new ie(u8.a(listB.get(i9), listB3.get(i9)), u8.a(pointF2, listB2.get(i7)), pointF2));
        }
        if (zNextBoolean) {
            PointF pointF3 = listB.get(0);
            int i10 = size - 1;
            arrayList.add(new ie(u8.a(listB.get(i10), listB3.get(i10)), u8.a(pointF3, listB2.get(0)), pointF3));
        }
        return new pf(pointF, zNextBoolean, arrayList);
    }
}
