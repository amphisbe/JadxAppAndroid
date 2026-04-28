package j1;

import A0.u;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z0.C4737b;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f33312i;
    public final int j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f33315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f33316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f33317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f33319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f33320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public byte f33321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f33322u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f33324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f33325x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f33308y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f33309z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f33302A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f33303B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, VideoRef.VALUE_VIDEO_REF_FIRST_SUB_VID, 93, VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f33304C = {174, 176, 189, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED, 8482, 162, 163, 9834, 224, 32, VideoRef.VALUE_VIDEO_REF_CATEGORY, 226, VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST, 238, 244, 251};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f33305D = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_COUNT, 201, 211, 218, 220, 252, AVMDLDataLoader.KeyIsLoaderFactoryP2PLevel, 161, 42, 39, 8212, 169, 8480, AVMDLDataLoader.KeyIsSpeedEngineSetting, AVMDLDataLoader.KeyIsEnableSpeedPredict, AVMDLDataLoader.KeyIsP2PConfigStr, 192, MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY, 199, 200, 202, 203, VideoRef.VALUE_VIDEO_REF_AI_BARRAGE_URL, 206, 207, VideoRef.VALUE_VIDEO_REF_SUBTITLE_POSITION_X, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f33306E = {MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 205, 204, VideoRef.VALUE_VIDEO_REF_CONST_DEPTH, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266, 214, 246, 223, 165, 164, 9474, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, VideoRef.VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final boolean[] f33307F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f33310g = new u();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f33313l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C3696b f33314m = new C3696b(0, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f33323v = 0;
    public final long k = 16000000;

    public c(String str, int i7) {
        this.f33311h = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i7 == 1) {
            this.j = 0;
            this.f33312i = 0;
        } else if (i7 == 2) {
            this.j = 1;
            this.f33312i = 0;
        } else if (i7 == 3) {
            this.j = 0;
            this.f33312i = 1;
        } else if (i7 != 4) {
            Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.j = 0;
            this.f33312i = 0;
        } else {
            this.j = 1;
            this.f33312i = 1;
        }
        h(0);
        g();
        this.f33324w = true;
        this.f33325x = -9223372036854775807L;
    }

    @Override // j1.h
    public final Z6.a a() {
        List list = this.f33315n;
        this.f33316o = list;
        list.getClass();
        return new Z6.a(list, 18);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7 A[FALL_THROUGH] */
    @Override // j1.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(j1.g r15) {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.c.c(j1.g):void");
    }

    @Override // j1.h, E0.c
    /* JADX INFO: renamed from: d */
    public final M0.a dequeueOutputBuffer() {
        M0.a aVar;
        M0.a aVarDequeueOutputBuffer = super.dequeueOutputBuffer();
        if (aVarDequeueOutputBuffer != null) {
            return aVarDequeueOutputBuffer;
        }
        long j = this.k;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j9 = this.f33325x;
        if (j9 == -9223372036854775807L || this.f33371e - j9 < j || (aVar = (M0.a) this.f33368b.pollFirst()) == null) {
            return null;
        }
        this.f33315n = Collections.emptyList();
        this.f33325x = -9223372036854775807L;
        aVar.p(this.f33371e, a(), Long.MAX_VALUE);
        return aVar;
    }

    @Override // j1.h
    public final boolean e() {
        return this.f33315n != this.f33316o;
    }

    public final ArrayList f() {
        ArrayList arrayList = this.f33313l;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i7 = 0; i7 < size; i7++) {
            C4737b c4737bC = ((C3696b) arrayList.get(i7)).c(Integer.MIN_VALUE);
            arrayList2.add(c4737bC);
            if (c4737bC != null) {
                iMin = Math.min(iMin, c4737bC.f39872i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            C4737b c4737bC2 = (C4737b) arrayList2.get(i9);
            if (c4737bC2 != null) {
                if (c4737bC2.f39872i != iMin) {
                    c4737bC2 = ((C3696b) arrayList.get(i9)).c(iMin);
                    c4737bC2.getClass();
                }
                arrayList3.add(c4737bC2);
            }
        }
        return arrayList3;
    }

    @Override // j1.h, E0.c
    public final void flush() {
        super.flush();
        this.f33315n = null;
        this.f33316o = null;
        h(0);
        this.f33318q = 4;
        this.f33314m.f33301h = 4;
        g();
        this.f33319r = false;
        this.f33320s = false;
        this.f33321t = (byte) 0;
        this.f33322u = (byte) 0;
        this.f33323v = 0;
        this.f33324w = true;
        this.f33325x = -9223372036854775807L;
    }

    public final void g() {
        C3696b c3696b = this.f33314m;
        c3696b.f33300g = this.f33317p;
        c3696b.f33294a.clear();
        c3696b.f33295b.clear();
        c3696b.f33296c.setLength(0);
        c3696b.f33297d = 15;
        c3696b.f33298e = 0;
        c3696b.f33299f = 0;
        ArrayList arrayList = this.f33313l;
        arrayList.clear();
        arrayList.add(this.f33314m);
    }

    public final void h(int i7) {
        int i9 = this.f33317p;
        if (i9 == i7) {
            return;
        }
        this.f33317p = i7;
        if (i7 != 3) {
            g();
            if (i9 == 3 || i7 == 1 || i7 == 0) {
                this.f33315n = Collections.emptyList();
                return;
            }
            return;
        }
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f33313l;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((C3696b) arrayList.get(i10)).f33300g = i7;
            i10++;
        }
    }

    @Override // j1.h, E0.c
    public final void release() {
    }
}
