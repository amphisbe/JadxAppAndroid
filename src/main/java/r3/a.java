package R3;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import s2.InterfaceC4409c;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements InterfaceC4409c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6956b;

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6955a = context;
        double d9 = 10.0f;
        if (0.0d > d9 || d9 > 25.0d) {
            throw new IllegalArgumentException("radius must be in [0, 25].");
        }
        this.f6956b = a.class.getName().concat("-10.0-3.0");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    @Override // s2.InterfaceC4409c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap a(android.graphics.Bitmap r7, q2.C4249f r8) throws java.lang.Throwable {
        /*
            r6 = this;
            android.graphics.Paint r8 = new android.graphics.Paint
            r0 = 3
            r8.<init>(r0)
            int r0 = r7.getWidth()
            float r0 = (float) r0
            r1 = 1077936128(0x40400000, float:3.0)
            float r0 = r0 / r1
            int r0 = (int) r0
            int r2 = r7.getHeight()
            float r2 = (float) r2
            float r2 = r2 / r1
            int r2 = (int) r2
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            android.graphics.Bitmap$Config r3 = r7.getConfig()
            if (r3 != 0) goto L23
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L23:
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r2, r3)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r0)
            r3 = 1
            float r4 = (float) r3
            float r4 = r4 / r1
            r2.scale(r4, r4)
            r1 = 0
            r2.drawBitmap(r7, r1, r1, r8)
            r7 = 0
            android.content.Context r8 = r6.f6955a     // Catch: java.lang.Throwable -> L7e
            android.renderscript.RenderScript r8 = android.renderscript.RenderScript.create(r8)     // Catch: java.lang.Throwable -> L7e
            android.renderscript.Allocation$MipmapControl r1 = android.renderscript.Allocation.MipmapControl.MIPMAP_NONE     // Catch: java.lang.Throwable -> L7a
            android.renderscript.Allocation r1 = android.renderscript.Allocation.createFromBitmap(r8, r0, r1, r3)     // Catch: java.lang.Throwable -> L7a
            android.renderscript.Type r2 = r1.getType()     // Catch: java.lang.Throwable -> L75
            android.renderscript.Allocation r2 = android.renderscript.Allocation.createTyped(r8, r2)     // Catch: java.lang.Throwable -> L75
            android.renderscript.Element r3 = android.renderscript.Element.U8_4(r8)     // Catch: java.lang.Throwable -> L70
            android.renderscript.ScriptIntrinsicBlur r7 = android.renderscript.ScriptIntrinsicBlur.create(r8, r3)     // Catch: java.lang.Throwable -> L70
            r3 = 1092616192(0x41200000, float:10.0)
            r7.setRadius(r3)     // Catch: java.lang.Throwable -> L70
            r7.setInput(r1)     // Catch: java.lang.Throwable -> L70
            r7.forEach(r2)     // Catch: java.lang.Throwable -> L70
            r2.copyTo(r0)     // Catch: java.lang.Throwable -> L70
            if (r8 == 0) goto L66
            r8.destroy()
        L66:
            r1.destroy()
            r2.destroy()
            r7.destroy()
            return r0
        L70:
            r0 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
            goto L82
        L75:
            r0 = move-exception
            r2 = r7
        L77:
            r7 = r8
            r8 = r2
            goto L82
        L7a:
            r0 = move-exception
            r1 = r7
            r2 = r1
            goto L77
        L7e:
            r0 = move-exception
            r8 = r7
            r1 = r8
            r2 = r1
        L82:
            if (r7 == 0) goto L87
            r7.destroy()
        L87:
            if (r1 == 0) goto L8c
            r1.destroy()
        L8c:
            if (r2 == 0) goto L91
            r2.destroy()
        L91:
            if (r8 == 0) goto L96
            r8.destroy()
        L96:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.a.a(android.graphics.Bitmap, q2.f):android.graphics.Bitmap");
    }

    @Override // s2.InterfaceC4409c
    public final String b() {
        return this.f6956b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            if (Intrinsics.areEqual(this.f6955a, ((a) obj).f6955a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(3.0f) + ((Float.hashCode(10.0f) + (this.f6955a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BlurTransformation(context=" + this.f6955a + ", radius=10.0, sampling=3.0)";
    }
}
