package n7;

import B.I;
import J9.j;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.example.shortsky.ad.model.AdInfoModel;
import com.example.shortsky.model.PointRuleInfoModel;
import com.example.shortsky.modules.help.FeedbackDetailsActivity;
import com.example.shortsky.modules.point.PointRuleActivity;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.reflect.Array;
import java.util.Arrays;
import k7.C3783b;
import kotlin.jvm.internal.Intrinsics;
import x6.InterfaceC4594c;
import y4.u;

/* JADX INFO: renamed from: n7.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C4041c implements e, h7.d, N3.a, InterfaceC4594c {
    public static C3783b e(byte[][] bArr, int i7) {
        int i9 = i7 * 2;
        int length = bArr[0].length + i9;
        int length2 = bArr.length + i9;
        C3783b c3783b = new C3783b(length, length2);
        int[] iArr = c3783b.f33955d;
        int length3 = iArr.length;
        for (int i10 = 0; i10 < length3; i10++) {
            iArr[i10] = 0;
        }
        int i11 = (length2 - i7) - 1;
        int i12 = 0;
        while (i12 < bArr.length) {
            byte[] bArr2 = bArr[i12];
            for (int i13 = 0; i13 < bArr[0].length; i13++) {
                if (bArr2[i13] == 1) {
                    c3783b.b(i13 + i7, i11);
                }
            }
            i12++;
            i11--;
        }
        return c3783b;
    }

    public static u l(int i7, boolean z3) {
        u uVar = new u();
        com.bumptech.glide.d.B0(uVar, new j(TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7)), new j("showBack", Boolean.valueOf(z3)));
        return uVar;
    }

    public static void m(Context context, int i7) {
        Intrinsics.checkNotNullParameter(context, "context");
        j[] jVarArr = (j[]) Arrays.copyOf(new j[]{new j("detailId", Integer.valueOf(i7))}, 1);
        Intent intent = new Intent(context, (Class<?>) FeedbackDetailsActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    public static void n(Context context, int i7, PointRuleInfoModel pointRuleInfoModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        j[] jVarArr = (j[]) Arrays.copyOf(new j[]{new j("type", Integer.valueOf(i7)), new j("model", pointRuleInfoModel)}, 2);
        Intent intent = new Intent(context, (Class<?>) PointRuleActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    public static byte[][] p(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i7 = 0; i7 < bArr.length; i7++) {
            int length = (bArr.length - i7) - 1;
            for (int i9 = 0; i9 < bArr[0].length; i9++) {
                bArr2[i9][length] = bArr[i7][i9];
            }
        }
        return bArr2;
    }

    public static void s(I i7, StringBuilder sb2) {
        int iCharAt = (sb2.charAt(1) * '(') + (sb2.charAt(0) * 1600) + sb2.charAt(2) + 1;
        ((StringBuilder) i7.f352f).append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb2.delete(0, 3);
    }

    @Override // x6.InterfaceC4594c
    public void a() {
    }

    @Override // n7.e
    public void b(I i7) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!i7.b()) {
                break;
            }
            char cA = i7.a();
            i7.f348b++;
            int iG = g(cA, sb2);
            int length = ((StringBuilder) i7.f352f).length() + ((sb2.length() / 3) << 1);
            i7.d(length);
            int i9 = ((g) i7.f353g).f35023b - length;
            if (!i7.b()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && (i9 < 2 || i9 > 2)) {
                    int length2 = sb2.length();
                    sb2.delete(length2 - iG, length2);
                    i7.f348b--;
                    iG = g(i7.a(), sb3);
                    i7.f353g = null;
                }
                while (sb2.length() % 3 == 1 && ((iG <= 3 && i9 != 1) || iG > 3)) {
                    int length3 = sb2.length();
                    sb2.delete(length3 - iG, length3);
                    i7.f348b--;
                    iG = g(i7.a(), sb3);
                    i7.f353g = null;
                }
            } else if (sb2.length() % 3 == 0) {
                if (J4.i.s(i7.f347a, i7.f348b, h()) != h()) {
                    i7.f349c = 0;
                    break;
                }
            }
        }
        k(i7, sb2);
    }

    @Override // x6.InterfaceC4594c
    public String c() {
        return null;
    }

    @Override // x6.InterfaceC4594c
    public void d(long j, String str) {
    }

    @Override // N3.a
    public void f(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.n0(adInfoModel);
    }

    public int g(char c5, StringBuilder sb2) {
        if (c5 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c5 >= '0' && c5 <= '9') {
            sb2.append((char) (c5 - ','));
            return 1;
        }
        if (c5 >= 'A' && c5 <= 'Z') {
            sb2.append((char) (c5 - '3'));
            return 1;
        }
        if (c5 < ' ') {
            sb2.append((char) 0);
            sb2.append(c5);
            return 2;
        }
        if (c5 >= '!' && c5 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c5 - '!'));
            return 2;
        }
        if (c5 >= ':' && c5 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c5 - '+'));
            return 2;
        }
        if (c5 >= '[' && c5 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c5 - 'E'));
            return 2;
        }
        if (c5 < '`' || c5 > 127) {
            sb2.append("\u0001\u001e");
            return g((char) (c5 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c5 - '`'));
        return 2;
    }

    public int h() {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0423 A[LOOP:12: B:219:0x0421->B:220:0x0423, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    @Override // h7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public k7.C3783b i(java.lang.String r25, int r26, java.util.EnumMap r27) throws h7.e {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.C4041c.i(java.lang.String, int, java.util.EnumMap):k7.b");
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public void k(I i7, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int length3 = ((StringBuilder) i7.f352f).length() + length;
        i7.d(length3);
        int i9 = ((g) i7.f353g).f35023b - length3;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                s(i7, sb2);
            }
            if (i7.b()) {
                i7.e((char) 254);
            }
        } else if (i9 == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                s(i7, sb2);
            }
            if (i7.b()) {
                i7.e((char) 254);
            }
            i7.f348b--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb2.length() >= 3) {
                s(i7, sb2);
            }
            if (i9 > 0 || i7.b()) {
                i7.e((char) 254);
            }
        }
        i7.f349c = 0;
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // N3.a
    public void q(AdInfoModel adInfoModel, String str) {
        com.bumptech.glide.d.k0(adInfoModel, str);
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // N3.a
    public void t(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.h0(adInfoModel);
    }

    @Override // N3.a
    public void v(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.m0(adInfoModel);
    }

    @Override // N3.a
    public void w(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.g0(adInfoModel);
    }
}
