package y0;

import com.facebook.ads.AdError;
import java.util.UUID;

/* JADX INFO: renamed from: y0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4645g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f39107a = new UUID(0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final UUID f39108b;

    static {
        new UUID(1186680826959645954L, -5988876978535335093L);
        new UUID(-2129748144642739255L, 8654423357094679310L);
        new UUID(-1301668207276963122L, -6645017420763422227L);
        f39108b = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    public static int a(int i7) {
        int i9 = A0.A.f7a;
        if (i7 != 2 && i7 != 4) {
            if (i7 != 10) {
                if (i7 != 7) {
                    if (i7 != 8) {
                        switch (i7) {
                            case 15:
                                break;
                            case 16:
                            case 18:
                                break;
                            case 17:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                                break;
                            default:
                                switch (i7) {
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case 28:
                                        return AdError.ICONVIEW_MISSING_ERROR_CODE;
                                    default:
                                        return 6006;
                                }
                        }
                    }
                    return AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE;
                }
            }
            return 6004;
        }
        return 6005;
    }

    public static long b(long j) {
        return A0.A.v(j);
    }

    public static long c(long j) {
        int i7 = A0.A.f7a;
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }
}
