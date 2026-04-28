package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class Y implements InterfaceC4644f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4652n f39026d = new C4652n(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4655q[] f39028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39029c;

    public Y(C4655q... c4655qArr) {
        A0.b.e(c4655qArr.length > 0);
        this.f39028b = c4655qArr;
        this.f39027a = c4655qArr.length;
        String str = c4655qArr[0].f39171c;
        str = (str == null || str.equals(com.mbridge.msdk.playercommon.exoplayer2.C.LANGUAGE_UNDETERMINED)) ? "" : str;
        int i7 = c4655qArr[0].f39173e | 16384;
        for (int i9 = 1; i9 < c4655qArr.length; i9++) {
            String str2 = c4655qArr[i9].f39171c;
            if (!str.equals((str2 == null || str2.equals(com.mbridge.msdk.playercommon.exoplayer2.C.LANGUAGE_UNDETERMINED)) ? "" : str2)) {
                a(i9, "languages", c4655qArr[0].f39171c, c4655qArr[i9].f39171c);
                return;
            } else {
                if (i7 != (c4655qArr[i9].f39173e | 16384)) {
                    a(i9, "role flags", Integer.toBinaryString(c4655qArr[0].f39173e), Integer.toBinaryString(c4655qArr[i9].f39173e));
                    return;
                }
            }
        }
    }

    public static void a(int i7, String str, String str2, String str3) {
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(str.length() + 78, str2), str3), "Different ", str, " combined in one TrackGroup: '", str2);
        sbB.append("' (track 0) and '");
        sbB.append(str3);
        sbB.append("' (track ");
        sbB.append(i7);
        sbB.append(")");
        A0.b.j("TrackGroup", "", new IllegalStateException(sbB.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Y.class != obj.getClass()) {
            return false;
        }
        Y y10 = (Y) obj;
        return this.f39027a == y10.f39027a && Arrays.equals(this.f39028b, y10.f39028b);
    }

    public final int hashCode() {
        if (this.f39029c == 0) {
            this.f39029c = TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + Arrays.hashCode(this.f39028b);
        }
        return this.f39029c;
    }
}
