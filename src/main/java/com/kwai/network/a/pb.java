package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class pb implements qb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22986a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f22988b;

        public a() {
            this.f22987a = 0;
            this.f22988b = false;
        }

        public a(int i7, boolean z3) {
            this.f22987a = i7;
            this.f22988b = z3;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ib f22989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f22990b;

        public b(ib ibVar, a aVar) {
            this.f22989a = ibVar;
            this.f22990b = aVar;
        }
    }

    public pb(boolean z3) {
        this.f22986a = z3;
    }

    public ga a(rb rbVar) {
        ga gaVar = new ga();
        InputStream inputStreamA = rbVar.f23188f.a(rbVar.f23184b, rbVar.f23189g);
        if (inputStreamA == null) {
            cc.b("No stream for image [%s]", rbVar.f23183a);
            return null;
        }
        try {
            ha haVar = rbVar.j;
            if (haVar != null && haVar.a(rbVar.f23184b, inputStreamA, gaVar)) {
                return gaVar;
            }
            b bVarA = a(inputStreamA, rbVar);
            if (inputStreamA.markSupported()) {
                try {
                    inputStreamA.reset();
                } catch (IOException unused) {
                    C3139f.a(inputStreamA);
                    inputStreamA = rbVar.f23188f.a(rbVar.f23184b, rbVar.f23189g);
                }
            } else {
                C3139f.a(inputStreamA);
                inputStreamA = rbVar.f23188f.a(rbVar.f23184b, rbVar.f23189g);
            }
            gaVar.f22155a = BitmapFactory.decodeStream(inputStreamA, null, a(bVarA.f22989a, rbVar));
            C3139f.a(inputStreamA);
            Bitmap bitmap = gaVar.f22155a;
            if (bitmap == null) {
                cc.b("Image can't be decoded [%s]", rbVar.f23183a);
            } else {
                a aVar = bVarA.f22990b;
                int i7 = aVar.f22987a;
                boolean z3 = aVar.f22988b;
                Matrix matrix = new Matrix();
                hb hbVar = rbVar.f23186d;
                if (hbVar == hb.EXACTLY || hbVar == hb.EXACTLY_STRETCHED) {
                    ib ibVar = new ib(bitmap.getWidth(), bitmap.getHeight(), i7);
                    float fB = bc.b(ibVar, rbVar.f23185c, rbVar.f23187e, hbVar == hb.EXACTLY_STRETCHED);
                    if (Float.compare(fB, 1.0f) != 0) {
                        matrix.setScale(fB, fB);
                        if (this.f22986a) {
                            cc.a("Scale subsampled image (%1$s) to %2$s (scale = %3$.5f) [%4$s]", ibVar, new ib((int) (ibVar.f22343a * fB), (int) (ibVar.f22344b * fB)), Float.valueOf(fB), rbVar.f23183a);
                        }
                    }
                }
                if (z3) {
                    matrix.postScale(-1.0f, 1.0f);
                    if (this.f22986a) {
                        cc.a("Flip image horizontally [%s]", rbVar.f23183a);
                    }
                }
                if (i7 != 0) {
                    matrix.postRotate(i7);
                    if (this.f22986a) {
                        cc.a("Rotate image on %1$d° [%2$s]", Integer.valueOf(i7), rbVar.f23183a);
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                if (bitmapCreateBitmap != bitmap) {
                    bitmap.recycle();
                }
                gaVar.f22155a = bitmapCreateBitmap;
            }
            return gaVar;
        } finally {
            C3139f.a(inputStreamA);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.kwai.network.a.pb.b a(java.io.InputStream r5, com.kwai.network.a.rb r6) {
        /*
            r4 = this;
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 1
            r0.inJustDecodeBounds = r1
            r2 = 0
            android.graphics.BitmapFactory.decodeStream(r5, r2, r0)
            java.lang.String r5 = r6.f23184b
            boolean r6 = r6.f23190h
            if (r6 == 0) goto L55
            java.lang.String r6 = r0.outMimeType
            java.lang.String r2 = "image/jpeg"
            boolean r6 = r2.equalsIgnoreCase(r6)
            if (r6 == 0) goto L55
            com.kwai.network.a.ub$a r6 = com.kwai.network.a.ub.a.c(r5)
            com.kwai.network.a.ub$a r2 = com.kwai.network.a.ub.a.FILE
            if (r6 != r2) goto L55
            r6 = 0
            android.media.ExifInterface r3 = new android.media.ExifInterface     // Catch: java.io.IOException -> L45
            java.lang.String r2 = r2.a(r5)     // Catch: java.io.IOException -> L45
            r3.<init>(r2)     // Catch: java.io.IOException -> L45
            java.lang.String r2 = "Orientation"
            int r5 = r3.getAttributeInt(r2, r1)     // Catch: java.io.IOException -> L45
            switch(r5) {
                case 1: goto L4e;
                case 2: goto L4f;
                case 3: goto L41;
                case 4: goto L42;
                case 5: goto L3e;
                case 6: goto L3a;
                case 7: goto L3b;
                case 8: goto L38;
                default: goto L37;
            }
        L37:
            goto L4e
        L38:
            r1 = r6
            goto L3e
        L3a:
            r1 = r6
        L3b:
            r6 = 90
            goto L4f
        L3e:
            r6 = 270(0x10e, float:3.78E-43)
            goto L4f
        L41:
            r1 = r6
        L42:
            r6 = 180(0xb4, float:2.52E-43)
            goto L4f
        L45:
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r1 = "Can't read EXIF tags from file [%s]"
            com.kwai.network.a.cc.c(r1, r5)
        L4e:
            r1 = r6
        L4f:
            com.kwai.network.a.pb$a r5 = new com.kwai.network.a.pb$a
            r5.<init>(r6, r1)
            goto L5a
        L55:
            com.kwai.network.a.pb$a r5 = new com.kwai.network.a.pb$a
            r5.<init>()
        L5a:
            com.kwai.network.a.pb$b r6 = new com.kwai.network.a.pb$b
            com.kwai.network.a.ib r1 = new com.kwai.network.a.ib
            int r2 = r0.outWidth
            int r0 = r0.outHeight
            int r3 = r5.f22987a
            r1.<init>(r2, r0, r3)
            r6.<init>(r1, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.pb.a(java.io.InputStream, com.kwai.network.a.rb):com.kwai.network.a.pb$b");
    }

    public BitmapFactory.Options a(ib ibVar, rb rbVar) {
        int iA;
        hb hbVar = rbVar.f23186d;
        if (hbVar == hb.NONE) {
            iA = 1;
        } else if (hbVar == hb.NONE_SAFE) {
            iA = bc.a(ibVar);
        } else {
            iA = bc.a(ibVar, rbVar.f23185c, rbVar.f23187e, hbVar == hb.IN_SAMPLE_POWER_OF_2);
        }
        if (iA > 1 && this.f22986a) {
            cc.a("Subsample original image (%1$s) to %2$s (scale = %3$d) [%4$s]", ibVar, new ib(ibVar.f22343a / iA, ibVar.f22344b / iA), Integer.valueOf(iA), rbVar.f23183a);
        }
        BitmapFactory.Options options = rbVar.f23191i;
        options.inSampleSize = iA;
        return options;
    }
}
