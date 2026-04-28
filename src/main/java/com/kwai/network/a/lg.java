package com.kwai.network.a;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class lg implements tg<gf> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22640a;

    public lg(int i7) {
        this.f22640a = i7;
    }

    @Override // com.kwai.network.a.tg
    public gf a(JsonReader jsonReader, float f5) throws IOException {
        double d9;
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        boolean z3 = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z3) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (z3) {
            jsonReader.endArray();
        }
        if (this.f22640a == -1) {
            this.f22640a = arrayList.size() / 4;
        }
        int i9 = this.f22640a;
        float[] fArr = new float[i9];
        int[] iArr = new int[i9];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f22640a * 4; i12++) {
            int i13 = i12 / 4;
            double dFloatValue = ((Float) arrayList.get(i12)).floatValue();
            int i14 = i12 % 4;
            if (i14 == 0) {
                fArr[i13] = (float) dFloatValue;
            } else if (i14 == 1) {
                i10 = (int) (dFloatValue * 255.0d);
            } else if (i14 == 2) {
                i11 = (int) (dFloatValue * 255.0d);
            } else if (i14 == 3) {
                iArr[i13] = Color.argb(255, i10, i11, (int) (dFloatValue * 255.0d));
            }
        }
        gf gfVar = new gf(fArr, iArr);
        int i15 = this.f22640a * 4;
        if (arrayList.size() > i15) {
            int size = (arrayList.size() - i15) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i16 = 0;
            while (i15 < arrayList.size()) {
                if (i15 % 2 == 0) {
                    dArr[i16] = ((Float) arrayList.get(i15)).floatValue();
                } else {
                    dArr2[i16] = ((Float) arrayList.get(i15)).floatValue();
                    i16++;
                }
                i15++;
            }
            while (true) {
                int[] iArr2 = gfVar.f22175b;
                if (i7 >= iArr2.length) {
                    break;
                }
                int i17 = iArr2[i7];
                double d10 = gfVar.f22174a[i7];
                int i18 = 1;
                while (true) {
                    if (i18 >= size) {
                        d9 = dArr2[size - 1] * 255.0d;
                        break;
                    }
                    int i19 = i18 - 1;
                    double d11 = dArr[i19];
                    double d12 = dArr[i18];
                    if (d12 >= d10) {
                        double d13 = dArr2[i19];
                        d9 = (((dArr2[i18] - d13) * ((d10 - d11) / (d12 - d11))) + d13) * 255.0d;
                        break;
                    }
                    i18++;
                }
                gfVar.f22175b[i7] = Color.argb((int) d9, Color.red(i17), Color.green(i17), Color.blue(i17));
                i7++;
            }
        }
        return gfVar;
    }
}
