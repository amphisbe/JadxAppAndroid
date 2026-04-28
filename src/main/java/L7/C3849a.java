package l7;

import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: renamed from: l7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3849a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3849a f34149g = new C3849a(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SC_ABR_STRATEGY, 4096, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C3849a f34150h = new C3849a(1033, 1024, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C3849a f34151i = new C3849a(67, 64, 1);
    public static final C3849a j = new C3849a(19, 16, 1);
    public static final C3849a k = new C3849a(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 256, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C3849a f34152l = new C3849a(301, 256, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f34153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f34154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3850b f34155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34158f;

    public C3849a(int i7, int i9, int i10) {
        this.f34157e = i7;
        this.f34156d = i9;
        this.f34158f = i10;
        this.f34153a = new int[i9];
        this.f34154b = new int[i9];
        int i11 = 1;
        for (int i12 = 0; i12 < i9; i12++) {
            this.f34153a[i12] = i11;
            i11 <<= 1;
            if (i11 >= i9) {
                i11 = (i11 ^ i7) & (i9 - 1);
            }
        }
        for (int i13 = 0; i13 < i9 - 1; i13++) {
            this.f34154b[this.f34153a[i13]] = i13;
        }
        this.f34155c = new C3850b(this, new int[]{0});
    }

    public final int a(int i7, int i9) {
        if (i7 == 0 || i9 == 0) {
            return 0;
        }
        int[] iArr = this.f34154b;
        return this.f34153a[(iArr[i7] + iArr[i9]) % (this.f34156d - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f34157e));
        sb2.append(',');
        return e.h(sb2, this.f34156d, ')');
    }
}
