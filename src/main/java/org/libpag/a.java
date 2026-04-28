package org.libpag;

import android.hardware.HardwareBuffer;

/* JADX INFO: loaded from: classes4.dex */
abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair a(int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 == 0) goto L3a
            if (r4 != 0) goto L6
            goto L3a
        L6:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 >= r2) goto L12
            if (r5 != 0) goto L2f
            r5 = 29
            if (r1 < r5) goto L2f
        L12:
            android.hardware.HardwareBuffer r5 = a(r3, r4)
            if (r5 == 0) goto L27
            android.graphics.ColorSpace$Named r1 = android.graphics.ColorSpace.Named.SRGB     // Catch: java.lang.Exception -> L23
            android.graphics.ColorSpace r1 = android.graphics.ColorSpace.get(r1)     // Catch: java.lang.Exception -> L23
            android.graphics.Bitmap r1 = com.hjq.bar.a.d(r5, r1)     // Catch: java.lang.Exception -> L23
            goto L28
        L23:
            r1 = move-exception
            r1.printStackTrace()
        L27:
            r1 = r0
        L28:
            if (r1 == 0) goto L2f
            android.util.Pair r3 = android.util.Pair.create(r1, r5)
            return r3
        L2f:
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r4, r5)
            android.util.Pair r3 = android.util.Pair.create(r3, r0)
            return r3
        L3a:
            android.util.Pair r3 = android.util.Pair.create(r0, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.libpag.a.a(int, int, boolean):android.util.Pair");
    }

    private static HardwareBuffer a(int i7, int i9) {
        if (i7 <= 0 || i9 <= 0) {
            return null;
        }
        try {
            return HardwareBuffer.create(i7, i9, 1, 1, 819L);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
