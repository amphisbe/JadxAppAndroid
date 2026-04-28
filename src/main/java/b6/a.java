package B6;

import N0.j;
import O0.k;
import com.applovin.impl.o7;
import com.applovin.impl.p7;
import java.io.File;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import q1.C4237c;
import q1.C4238d;
import y0.C4655q;
import y6.F;
import y6.r0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f534a;

    public /* synthetic */ a(int i7) {
        this.f534a = i7;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = -1;
        switch (this.f534a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                int i7 = c.f537f;
                return name.substring(0, i7).compareTo(((File) obj2).getName().substring(0, i7));
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i9 = 0; i9 < bArr.length; i9++) {
                    byte b8 = bArr[i9];
                    byte b10 = bArr2[i9];
                    if (b8 != b10) {
                        return b8 - b10;
                    }
                }
                return 0;
            case 3:
                return ((C4655q) obj2).f39176h - ((C4655q) obj).f39176h;
            case 4:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 5:
                int[] iArr = j.f5910d;
                return 0;
            case 6:
                return ((k) obj).f6044a - ((k) obj2).f6044a;
            case 7:
                return Float.compare(((k) obj).f6046c, ((k) obj2).f6046c);
            case 8:
                V4.d dVar = (V4.d) obj;
                V4.d data = (V4.d) obj2;
                if (Y4.a.b(W4.c.class)) {
                    return 0;
                }
                try {
                    Intrinsics.checkNotNullExpressionValue(data, "o2");
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    Long l9 = dVar.f7942g;
                    if (l9 != null) {
                        long jLongValue = l9.longValue();
                        Long l10 = data.f7942g;
                        iCompare = l10 != null ? Intrinsics.compare(l10.longValue(), jLongValue) : 1;
                        break;
                    }
                    return iCompare;
                } catch (Throwable th) {
                    Y4.a.a(W4.c.class, th);
                    return 0;
                }
            case 9:
                V4.d dVar2 = (V4.d) obj;
                V4.d data2 = (V4.d) obj2;
                Intrinsics.checkNotNullExpressionValue(data2, "o2");
                dVar2.getClass();
                Intrinsics.checkNotNullParameter(data2, "data");
                Long l11 = dVar2.f7942g;
                if (l11 == null) {
                    return -1;
                }
                long jLongValue2 = l11.longValue();
                Long l12 = data2.f7942g;
                if (l12 == null) {
                    return 1;
                }
                return Intrinsics.compare(l12.longValue(), jLongValue2);
            case 10:
                Z4.a aVar = (Z4.a) obj;
                Z4.a data3 = (Z4.a) obj2;
                Intrinsics.checkNotNullExpressionValue(data3, "o2");
                aVar.getClass();
                Intrinsics.checkNotNullParameter(data3, "data");
                Long l13 = aVar.f8763c;
                if (l13 == null) {
                    return -1;
                }
                long jLongValue3 = l13.longValue();
                Long l14 = data3.f8763c;
                if (l14 == null) {
                    return 1;
                }
                return Intrinsics.compare(l14.longValue(), jLongValue3);
            case 11:
                return o7.a((p7) obj, (p7) obj2);
            case 12:
                return Integer.compare(((j1.d) obj2).f33328b, ((j1.d) obj).f33328b);
            case 13:
                return Integer.compare(((C4238d) obj).f36144a.f36147b, ((C4238d) obj2).f36144a.f36147b);
            case 14:
                return Long.compare(((C4237c) obj).f36141b, ((C4237c) obj2).f36141b);
            case 15:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            default:
                return ((F) ((r0) obj)).f39458a.compareTo(((F) ((r0) obj2)).f39458a);
        }
    }
}
