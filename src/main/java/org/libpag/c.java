package org.libpag;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes4.dex */
abstract class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f35753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f35754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PAGDecoder f35755d;

        public synchronized boolean a() {
            return this.f35755d != null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean b() {
            /*
                r1 = this;
                monitor-enter(r1)
                int r0 = r1.f35752a     // Catch: java.lang.Throwable -> Lb
                if (r0 <= 0) goto Ld
                int r0 = r1.f35753b     // Catch: java.lang.Throwable -> Lb
                if (r0 <= 0) goto Ld
                r0 = 1
                goto Le
            Lb:
                r0 = move-exception
                goto L10
            Ld:
                r0 = 0
            Le:
                monitor-exit(r1)
                return r0
            L10:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.b():boolean");
        }

        public synchronized int c() {
            PAGDecoder pAGDecoder;
            pAGDecoder = this.f35755d;
            return pAGDecoder == null ? 0 : pAGDecoder.numFrames();
        }

        public synchronized void d() {
            PAGDecoder pAGDecoder = this.f35755d;
            if (pAGDecoder != null) {
                pAGDecoder.release();
                this.f35755d = null;
            }
        }

        public synchronized void e() {
            d();
            this.f35752a = 0;
            this.f35753b = 0;
            this.f35754c = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean a(int r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                org.libpag.PAGDecoder r0 = r1.f35755d     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto Lf
                boolean r2 = r0.checkFrameChanged(r2)     // Catch: java.lang.Throwable -> Ld
                if (r2 == 0) goto Lf
                r2 = 1
                goto L10
            Ld:
                r2 = move-exception
                goto L12
            Lf:
                r2 = 0
            L10:
                monitor-exit(r1)
                return r2
            L12:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(int):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean a(int r2, android.hardware.HardwareBuffer r3) {
            /*
                r1 = this;
                monitor-enter(r1)
                org.libpag.PAGDecoder r0 = r1.f35755d     // Catch: java.lang.Throwable -> Lf
                if (r0 == 0) goto L11
                if (r3 == 0) goto L11
                boolean r2 = r0.readFrame(r2, r3)     // Catch: java.lang.Throwable -> Lf
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            Lf:
                r2 = move-exception
                goto L14
            L11:
                r2 = 0
            L12:
                monitor-exit(r1)
                return r2
            L14:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(int, android.hardware.HardwareBuffer):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public synchronized boolean a(android.graphics.Bitmap r2, int r3) {
            /*
                r1 = this;
                monitor-enter(r1)
                org.libpag.PAGDecoder r0 = r1.f35755d     // Catch: java.lang.Throwable -> Lf
                if (r0 == 0) goto L11
                if (r2 == 0) goto L11
                boolean r2 = r0.copyFrameTo(r2, r3)     // Catch: java.lang.Throwable -> Lf
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            Lf:
                r2 = move-exception
                goto L14
            L11:
                r2 = 0
            L12:
                monitor-exit(r1)
                return r2
            L14:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(android.graphics.Bitmap, int):boolean");
        }

        public synchronized boolean a(PAGComposition pAGComposition, int i7, int i9, float f5) {
            float f10;
            int iHeight;
            if (pAGComposition == null || i7 <= 0 || i9 <= 0 || f5 <= 0.0f) {
                return false;
            }
            try {
                if (pAGComposition.width() >= pAGComposition.height()) {
                    f10 = i7 * 1.0f;
                    iHeight = pAGComposition.width();
                } else {
                    f10 = i9 * 1.0f;
                    iHeight = pAGComposition.height();
                }
                PAGDecoder pAGDecoderMake = PAGDecoder.Make(pAGComposition, f5, f10 / iHeight);
                this.f35755d = pAGDecoderMake;
                this.f35752a = pAGDecoderMake.width();
                this.f35753b = this.f35755d.height();
                this.f35754c = pAGComposition.duration();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static double a(int i7, int i9) {
        if (i9 <= 1 || i7 < 0) {
            return 0.0d;
        }
        if (i7 >= i9 - 1) {
            return 1.0d;
        }
        return ((((double) i7) * 1.0d) + 0.1d) / ((double) i9);
    }

    public static Matrix a(int i7, int i9, int i10, int i11, int i12) {
        Matrix matrix = new Matrix();
        if (i7 != 0 && i9 > 0 && i10 > 0 && i11 > 0 && i12 > 0) {
            float f5 = i11;
            float f10 = i9;
            float f11 = (f5 * 1.0f) / f10;
            float f12 = i12;
            float f13 = i10;
            float f14 = (1.0f * f12) / f13;
            if (i7 == 1) {
                matrix.setScale(f11, f14);
            } else if (i7 != 3) {
                float fMin = Math.min(f11, f14);
                matrix.setScale(fMin, fMin);
                if (f11 < f14) {
                    matrix.postTranslate(0.0f, (f12 - (f13 * fMin)) * 0.5f);
                } else {
                    matrix.postTranslate((f5 - (f10 * fMin)) * 0.5f, 0.0f);
                }
            } else {
                float fMax = Math.max(f11, f14);
                matrix.setScale(fMax, fMax);
                if (f11 > f14) {
                    matrix.postTranslate(0.0f, (f12 - (f13 * fMax)) * 0.5f);
                } else {
                    matrix.postTranslate((f5 - (f10 * fMax)) * 0.5f, 0.0f);
                }
            }
        }
        return matrix;
    }

    private static double a(double d9, double d10) {
        return d9 - (((double) ((int) Math.floor(d9 / d10))) * d10);
    }

    public static int a(double d9, int i7) {
        if (i7 <= 1) {
            return 0;
        }
        double dA = a(d9, 1.0d);
        if (dA <= 0.0d && d9 != 0.0d) {
            dA += 1.0d;
        }
        int iFloor = (int) Math.floor(dA * ((double) i7));
        return iFloor == i7 ? i7 - 1 : iFloor;
    }
}
