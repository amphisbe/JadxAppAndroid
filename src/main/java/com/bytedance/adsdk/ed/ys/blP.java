package com.bytedance.adsdk.ed.ys;

import android.graphics.Color;
import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class blP {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ed.ys.blP$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[JsonToken.values().length];
            ZAy = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ZAy[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF JXf(JsonReader jsonReader, float f5) throws IOException {
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        return new PointF(fNextDouble * f5, fNextDouble2 * f5);
    }

    public static int ZAy(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        int iNextDouble = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (jsonReader.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (jsonReader.nextDouble() * 255.0d);
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return Color.argb(255, iNextDouble, iNextDouble2, iNextDouble3);
    }

    public static PointF ed(JsonReader jsonReader, float f5) throws IOException {
        int i7 = AnonymousClass1.ZAy[jsonReader.peek().ordinal()];
        if (i7 == 1) {
            return JXf(jsonReader, f5);
        }
        if (i7 == 2) {
            return pc(jsonReader, f5);
        }
        if (i7 == 3) {
            return ys(jsonReader, f5);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.peek());
    }

    private static PointF pc(JsonReader jsonReader, float f5) throws IOException {
        jsonReader.beginArray();
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.peek() != JsonToken.END_ARRAY) {
            jsonReader.skipValue();
        }
        jsonReader.endArray();
        return new PointF(fNextDouble * f5, fNextDouble2 * f5);
    }

    private static PointF ys(JsonReader jsonReader, float f5) throws IOException {
        jsonReader.beginObject();
        float fEd = 0.0f;
        float fEd2 = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(TextureRenderKeys.KEY_IS_X)) {
                fEd = ed(jsonReader);
            } else if (strNextName.equals(TextureRenderKeys.KEY_IS_Y)) {
                fEd2 = ed(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new PointF(fEd * f5, fEd2 * f5);
    }

    public static float ed(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i7 = AnonymousClass1.ZAy[jsonTokenPeek.ordinal()];
        if (i7 == 1) {
            return (float) jsonReader.nextDouble();
        }
        if (i7 == 2) {
            jsonReader.beginArray();
            float fNextDouble = (float) jsonReader.nextDouble();
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            jsonReader.endArray();
            return fNextDouble;
        }
        throw new IllegalArgumentException("Unknown value for token of type ".concat(String.valueOf(jsonTokenPeek)));
    }

    public static List<PointF> ZAy(JsonReader jsonReader, float f5) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            arrayList.add(ed(jsonReader, f5));
            jsonReader.endArray();
        }
        jsonReader.endArray();
        return arrayList;
    }
}
