package B8;

import A0.u;
import A4.i;
import Cb.g;
import Cb.m;
import D2.n;
import R0.AbstractC0619b;
import R0.C0624g;
import R0.h;
import R0.k;
import R0.q;
import R0.s;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Shader;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import d4.C3303a;
import h6.AbstractC3622t;
import h6.E;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f578d;

    public /* synthetic */ d(byte b8, int i7) {
        this.f575a = i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f1, code lost:
    
        if (r5 == 1) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f3, code lost:
    
        if (r5 == 2) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f5, code lost:
    
        r1 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f7, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01fa, code lost:
    
        r1 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01fd, code lost:
    
        r1 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0200, code lost:
    
        r1 = 0;
        r3 = new android.graphics.LinearGradient(r11, r27, r26, r25, (int[]) r0.f36529b, (float[]) r0.f36530c, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0217, code lost:
    
        r1 = 0;
        r3 = new android.graphics.SweepGradient(r22, r23, (int[]) r0.f36529b, (float[]) r0.f36530c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x022a, code lost:
    
        r9 = r22;
        r15 = r23;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0232, code lost:
    
        if (r24 <= 0.0f) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0237, code lost:
    
        if (r5 == 1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x023a, code lost:
    
        if (r5 == 2) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x023c, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0241, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0244, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0247, code lost:
    
        r3 = new android.graphics.RadialGradient(r9, r15, r24, (int[]) r0.f36529b, (float[]) r0.f36530c, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0264, code lost:
    
        return new B8.d(r3, null, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x026c, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01cf, code lost:
    
        if (r14.size() <= 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d1, code lost:
    
        r0 = new qc.c(r14, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d7, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d8, code lost:
    
        if (r0 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01dc, code lost:
    
        if (r19 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01de, code lost:
    
        r0 = new qc.c(r6, r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e4, code lost:
    
        r0 = new qc.c(r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ea, code lost:
    
        if (r8 == 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ed, code lost:
    
        if (r8 == 2) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static B8.d e(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: B8.d.e(android.content.res.Resources, int, android.content.res.Resources$Theme):B8.d");
    }

    public A6.a a() {
        if (TextUtils.isEmpty((String) this.f578d)) {
            this.f578d = new File(((Context) this.f577c).getCacheDir(), "video_cache").getAbsolutePath();
        }
        return new A6.a(this);
    }

    public R6.b b() {
        String str = ((Long) this.f577c) == null ? " tokenExpirationTimestamp" : "";
        if (str.isEmpty()) {
            return new R6.b((String) this.f578d, ((Long) this.f577c).longValue(), this.f576b);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0188  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public h6.q0 c() {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: B8.d.c():h6.q0");
    }

    @Override // R0.h
    public C0624g d(k kVar, long j) {
        long j9 = kVar.f6869d;
        long jF = f(kVar);
        long peekPosition = kVar.getPeekPosition();
        kVar.c(Math.max(6, ((s) this.f577c).f6882c), false);
        long jF2 = f(kVar);
        return (jF > j || jF2 <= j) ? jF2 <= j ? new C0624g(-2, jF2, kVar.getPeekPosition()) : new C0624g(-1, jF, j9) : new C0624g(0, -9223372036854775807L, peekPosition);
    }

    public long f(k kVar) {
        long j;
        q qVar;
        s sVar;
        boolean zB;
        int iE;
        while (true) {
            long peekPosition = kVar.getPeekPosition();
            j = kVar.f6868c;
            long j9 = j - 6;
            qVar = (q) this.f578d;
            sVar = (s) this.f577c;
            if (peekPosition >= j9) {
                break;
            }
            long peekPosition2 = kVar.getPeekPosition();
            byte[] bArr = new byte[2];
            kVar.peekFully(bArr, 0, 2, false);
            int i7 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i9 = this.f576b;
            if (i7 != i9) {
                kVar.f6871f = 0;
                kVar.c((int) (peekPosition2 - kVar.f6869d), false);
                zB = false;
            } else {
                u uVar = new u(16);
                System.arraycopy(bArr, 0, uVar.f70c, 0, 2);
                byte[] bArr2 = uVar.f70c;
                int i10 = 0;
                for (int i11 = 2; i10 < 14 && (iE = kVar.e(i11 + i10, 14 - i10, bArr2)) != -1; i11 = 2) {
                    i10 += iE;
                }
                uVar.x(i10);
                kVar.f6871f = 0;
                kVar.c((int) (peekPosition2 - kVar.f6869d), false);
                zB = AbstractC0619b.b(uVar, sVar, i9, qVar);
            }
            if (zB) {
                break;
            }
            kVar.c(1, false);
        }
        if (kVar.getPeekPosition() < j - 6) {
            return qVar.f6876a;
        }
        kVar.c((int) (j - kVar.getPeekPosition()), false);
        return sVar.j;
    }

    public Object h(int i7) {
        SparseArray sparseArray;
        if (this.f576b == -1) {
            this.f576b = 0;
        }
        while (true) {
            int i9 = this.f576b;
            sparseArray = (SparseArray) this.f577c;
            if (i9 <= 0 || i7 >= sparseArray.keyAt(i9)) {
                break;
            }
            this.f576b--;
        }
        while (this.f576b < sparseArray.size() - 1 && i7 >= sparseArray.keyAt(this.f576b + 1)) {
            this.f576b++;
        }
        return sparseArray.valueAt(this.f576b);
    }

    public String i() {
        StringBuilder sb2 = new StringBuilder("$");
        int i7 = this.f576b + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            Object obj = ((Object[]) this.f577c)[i9];
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (!Intrinsics.areEqual(gVar.getKind(), m.f1096d)) {
                    int i10 = ((int[]) this.f578d)[i9];
                    if (i10 >= 0) {
                        sb2.append(".");
                        sb2.append(gVar.e(i10));
                    }
                } else if (((int[]) this.f578d)[i9] != -1) {
                    sb2.append("[");
                    sb2.append(((int[]) this.f578d)[i9]);
                    sb2.append("]");
                }
            } else if (obj != Gb.m.f3432a) {
                sb2.append("['");
                sb2.append(obj);
                sb2.append("']");
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public boolean j() {
        ColorStateList colorStateList;
        return ((Shader) this.f577c) == null && (colorStateList = (ColorStateList) this.f578d) != null && colorStateList.isStateful();
    }

    public void k(Object obj, Object obj2) {
        int i7 = (this.f576b + 1) * 2;
        Object[] objArr = (Object[]) this.f577c;
        if (i7 > objArr.length) {
            this.f577c = Arrays.copyOf(objArr, E.d(objArr.length, i7));
        }
        AbstractC3622t.c(obj, obj2);
        Object[] objArr2 = (Object[]) this.f577c;
        int i9 = this.f576b;
        int i10 = i9 * 2;
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        this.f576b = i9 + 1;
    }

    public List l(CharSequence charSequence) {
        charSequence.getClass();
        C3303a c3303a = (C3303a) this.f578d;
        c3303a.getClass();
        g6.h hVar = new g6.h(c3303a, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (hVar.hasNext()) {
            arrayList.add((String) hVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public String toString() {
        switch (this.f575a) {
            case 3:
                return i();
            default:
                return super.toString();
        }
    }

    public d(B4.b bVar) {
        this.f575a = 4;
        this.f577c = new SparseArray();
        this.f578d = bVar;
        this.f576b = -1;
    }

    public d(Shader shader, ColorStateList colorStateList, int i7) {
        this.f575a = 1;
        this.f577c = shader;
        this.f578d = colorStateList;
        this.f576b = i7;
    }

    public d(Context context) {
        this.f575a = 0;
        this.f577c = context;
        this.f578d = new File(context.getCacheDir(), "video_cache").getAbsolutePath();
        this.f576b = AVMDLDataLoaderConfigure.DEFAULT_MAX_CACHE_SIZE;
    }

    public d(s sVar, int i7) {
        this.f575a = 6;
        this.f577c = sVar;
        this.f576b = i7;
        this.f578d = new q();
    }

    public d(C3303a c3303a) {
        this.f575a = 8;
        this.f578d = c3303a;
        this.f577c = g6.c.f32329c;
        this.f576b = Integer.MAX_VALUE;
    }

    public d(int i7) {
        this.f575a = 9;
        this.f577c = new Object[i7 * 2];
        this.f576b = 0;
    }

    public d(n nVar) {
        this.f575a = 2;
        this.f578d = Y2.d.a(150, new i(this, 4));
        this.f577c = nVar;
    }
}
