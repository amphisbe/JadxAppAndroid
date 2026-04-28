package R0;

import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f6907g;

    public boolean a(int i7) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (!((i7 & (-2097152)) == -2097152) || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0 || (i11 = (i7 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i7 >>> 10) & 3) == 3) {
            return false;
        }
        this.f6901a = i9;
        this.f6907g = AbstractC0619b.f6818m[3 - i10];
        int i13 = AbstractC0619b.f6819n[i12];
        this.f6903c = i13;
        if (i9 == 2) {
            this.f6903c = i13 / 2;
        } else if (i9 == 0) {
            this.f6903c = i13 / 4;
        }
        int i14 = (i7 >>> 9) & 1;
        int i15 = 1152;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalArgumentException();
                }
                i15 = MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500;
            }
        } else if (i9 != 3) {
            i15 = 576;
        }
        this.f6906f = i15;
        if (i10 == 3) {
            int i16 = i9 == 3 ? AbstractC0619b.f6820o[i11 - 1] : AbstractC0619b.f6821p[i11 - 1];
            this.f6905e = i16;
            this.f6902b = (((i16 * 12) / this.f6903c) + i14) * 4;
        } else {
            if (i9 == 3) {
                int i17 = i10 == 2 ? AbstractC0619b.f6822q[i11 - 1] : AbstractC0619b.f6823r[i11 - 1];
                this.f6905e = i17;
                this.f6902b = ((i17 * 144) / this.f6903c) + i14;
            } else {
                int i18 = AbstractC0619b.f6824s[i11 - 1];
                this.f6905e = i18;
                this.f6902b = (((i10 == 1 ? 72 : 144) * i18) / this.f6903c) + i14;
            }
        }
        this.f6904d = ((i7 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
