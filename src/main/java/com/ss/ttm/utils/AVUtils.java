package com.ss.ttm.utils;

/* JADX INFO: loaded from: classes3.dex */
public class AVUtils {

    public static class ScaleInfo {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30753h;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f30754w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f30755x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f30756y;
    }

    public static final ScaleInfo getScaleInfoFromSize(float f5, float f10, float f11, float f12) {
        ScaleInfo scaleInfo = new ScaleInfo();
        float f13 = f5 / f10;
        scaleInfo.f30754w = (int) f11;
        int i7 = (int) (f11 / f13);
        scaleInfo.f30753h = i7;
        if (i7 < f12) {
            scaleInfo.f30753h = (int) f12;
            scaleInfo.f30754w = (int) (f13 * f12);
        }
        int i9 = scaleInfo.f30753h;
        int i10 = ((int) (i9 - f12)) >> 1;
        scaleInfo.f30756y = i10;
        int i11 = scaleInfo.f30754w;
        int i12 = ((int) (i11 - f11)) >> 1;
        scaleInfo.f30755x = i12;
        if (i9 > f12) {
            scaleInfo.f30756y = 0 - i10;
        }
        if (i11 > f11) {
            scaleInfo.f30755x = 0 - i12;
        }
        return scaleInfo;
    }
}
