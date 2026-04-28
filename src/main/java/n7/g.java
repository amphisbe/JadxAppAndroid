package n7;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g[] f35021i = {new g(3, 5, 8, 8, 1, 3, 5, false), new g(5, 7, 10, 10, 1, 5, 7, false), new g(5, 7, 16, 6, 1, 5, 7, true), new g(8, 10, 12, 12, 1, 8, 10, false), new g(10, 11, 14, 6, 2, 10, 11, true), new g(12, 12, 14, 14, 1, 12, 12, false), new g(16, 14, 24, 10, 1, 16, 14, true), new g(18, 14, 16, 16, 1, 18, 14, false), new g(22, 18, 18, 18, 1, 22, 18, false), new g(22, 18, 16, 10, 2, 22, 18, true), new g(30, 20, 20, 20, 1, 30, 20, false), new g(32, 24, 16, 14, 2, 32, 24, true), new g(36, 24, 22, 22, 1, 36, 24, false), new g(44, 28, 24, 24, 1, 44, 28, false), new g(49, 28, 22, 14, 2, 49, 28, true), new g(62, 36, 14, 14, 4, 62, 36, false), new g(86, 42, 16, 16, 4, 86, 42, false), new g(114, 48, 18, 18, 4, 114, 48, false), new g(144, 56, 20, 20, 4, 144, 56, false), new g(174, 68, 22, 22, 4, 174, 68, false), new g(204, 84, 24, 24, 4, 102, 42, false), new g(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, 112, 14, 14, 16, 140, 56, false), new g(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION, 144, 16, 16, 16, 92, 36, false), new g(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 192, 18, 18, 16, 114, 48, false), new g(576, 224, 20, 20, 16, 144, 56, false), new g(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_LIVE_PACKET_READ_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME, 22, 22, 16, 174, 68, false), new g(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_EARLY_INIT_RENDER, 336, 24, 24, 16, 136, 56, false), new g(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FAST_STOP, 408, 18, 18, 36, 175, 68, false), new g(1304, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_TIMEOUT, 20, 20, 36, 163, 62, false), new d(1558, 620, 22, 22, 36, -1, 62, false)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f35029h;

    public g(int i7, int i9, int i10, int i11, int i12, int i13, int i14, boolean z3) {
        this.f35022a = z3;
        this.f35023b = i7;
        this.f35024c = i9;
        this.f35025d = i10;
        this.f35026e = i11;
        this.f35027f = i12;
        this.f35028g = i13;
        this.f35029h = i14;
    }

    public static g e(int i7, h hVar) {
        g[] gVarArr = f35021i;
        for (int i9 = 0; i9 < 30; i9++) {
            g gVar = gVarArr[i9];
            if (!(hVar == h.f35031b && gVar.f35022a) && ((hVar != h.f35032c || gVar.f35022a) && i7 <= gVar.f35023b)) {
                return gVar;
            }
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i7)));
    }

    public int a(int i7) {
        return this.f35028g;
    }

    public final int b() {
        int i7 = 1;
        int i9 = this.f35027f;
        if (i9 != 1) {
            i7 = 2;
            if (i9 != 2 && i9 != 4) {
                if (i9 == 16) {
                    return 4;
                }
                if (i9 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i7;
    }

    public int c() {
        return this.f35023b / this.f35028g;
    }

    public final int d() {
        int i7 = this.f35027f;
        if (i7 == 1 || i7 == 2) {
            return 1;
        }
        if (i7 == 4) {
            return 2;
        }
        if (i7 == 16) {
            return 4;
        }
        if (i7 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35022a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        int i7 = this.f35025d;
        sb2.append(i7);
        sb2.append('x');
        int i9 = this.f35026e;
        sb2.append(i9);
        sb2.append(", symbol size ");
        sb2.append((b() * i7) + (b() << 1));
        sb2.append('x');
        sb2.append((d() * i9) + (d() << 1));
        sb2.append(", symbol data size ");
        sb2.append(b() * i7);
        sb2.append('x');
        sb2.append(d() * i9);
        sb2.append(", codewords ");
        sb2.append(this.f35023b);
        sb2.append('+');
        sb2.append(this.f35024c);
        return sb2.toString();
    }
}
