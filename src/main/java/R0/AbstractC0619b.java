package R0;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import w1.AbstractC4549a;
import y0.AbstractC4653o;
import y0.H;

/* JADX INFO: renamed from: R0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0619b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f6808a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, AVMDLDataLoader.KeyIsEnableByteMediaNetLoader};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6809b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f6810c = {1, 2, 3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f6811d = {48000, 44100, 32000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f6812e = {24000, 22050, 16000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f6813f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f6814g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500, 448, 512, 576, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f6815h = {69, 87, 104, 121, 139, 174, 208, 243, MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, 348, 417, TTVideoEngineInterface.PLAYER_OPTION_SET_NETSPEED_LEVEL, 557, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_LIVE_PACKET_READ_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_RTM_SIGNAL_OFFER_CREATED_TIME, 975, 1114, MediaPlayer.MEDIA_PLAYER_OPTION_CACHE_OPEN_END_TIME, 1393};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f6816i = {2002, 2000, 1920, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_SENSE_BUFFERING, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final int[] j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f6817l = {64, 112, 128, 192, 224, 256, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500, 448, 512, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 768, 896, 1024, 1152, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f6818m = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f6819n = {44100, 48000, 32000};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f6820o = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f6821p = {32000, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f6822q = {32000, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f6823r = {32000, TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f6824s = {8000, 16000, 24000, 32000, TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN, 48000, 56000, 64000, DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f6825t = {0, 0, 0, 1};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final float[] f6826u = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object f6827v = new Object();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int[] f6828w = new int[10];

    public static ArrayList a(byte[] bArr) {
        long j9 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j9).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(A0.u r20, R0.s r21, int r22, R0.q r23) {
        /*
            r0 = r20
            r1 = r21
            r2 = 10
            r3 = 1
            int r4 = r0.f68a
            long r5 = r20.p()
            r7 = 16
            long r7 = r5 >>> r7
            r9 = r22
            long r9 = (long) r9
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L1a
            return r10
        L1a:
            r11 = 1
            long r7 = r7 & r11
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L23
            r7 = r3
            goto L24
        L23:
            r7 = r10
        L24:
            r8 = 12
            long r13 = r5 >> r8
            r15 = 15
            long r13 = r13 & r15
            int r9 = (int) r13
            r13 = 8
            long r13 = r5 >> r13
            long r13 = r13 & r15
            int r13 = (int) r13
            r14 = 4
            long r17 = r5 >> r14
            long r14 = r17 & r15
            int r14 = (int) r14
            long r15 = r5 >> r3
            r17 = 7
            r19 = r9
            long r8 = r15 & r17
            int r8 = (int) r8
            long r5 = r5 & r11
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 != 0) goto L48
            r5 = r3
            goto L49
        L48:
            r5 = r10
        L49:
            r6 = 7
            if (r14 > r6) goto L52
            int r6 = r1.f6886g
            int r6 = r6 - r3
            if (r14 != r6) goto Lc3
            goto L59
        L52:
            if (r14 > r2) goto Lc3
            int r6 = r1.f6886g
            r9 = 2
            if (r6 != r9) goto Lc3
        L59:
            if (r8 != 0) goto L5c
            goto L60
        L5c:
            int r6 = r1.f6888i
            if (r8 != r6) goto Lc3
        L60:
            if (r5 != 0) goto Lc3
            long r5 = r20.u()     // Catch: java.lang.NumberFormatException -> Lc3
            if (r7 == 0) goto L6b
        L68:
            r7 = r23
            goto L70
        L6b:
            int r7 = r1.f6881b
            long r7 = (long) r7
            long r5 = r5 * r7
            goto L68
        L70:
            r7.f6876a = r5
            r5 = r19
            int r5 = r(r5, r0)
            r6 = -1
            if (r5 == r6) goto Lc3
            int r6 = r1.f6881b
            if (r5 > r6) goto Lc3
            if (r13 != 0) goto L82
            goto La7
        L82:
            r5 = 11
            if (r13 > r5) goto L8b
            int r1 = r1.f6885f
            if (r13 != r1) goto Lc3
            goto La7
        L8b:
            int r1 = r1.f6884e
            r5 = 12
            if (r13 != r5) goto L9a
            int r2 = r20.o()
            int r2 = r2 * 1000
            if (r2 != r1) goto Lc3
            goto La7
        L9a:
            r5 = 14
            if (r13 > r5) goto Lc3
            int r6 = r20.t()
            if (r13 != r5) goto La5
            int r6 = r6 * r2
        La5:
            if (r6 != r1) goto Lc3
        La7:
            int r1 = r20.o()
            int r2 = r0.f68a
            byte[] r0 = r0.f70c
            int r2 = r2 - r3
            int r5 = A0.A.f7a
            r5 = r10
        Lb3:
            if (r4 >= r2) goto Lc0
            r6 = r0[r4]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r5 = r5 ^ r6
            int[] r6 = A0.A.f17m
            r5 = r6[r5]
            int r4 = r4 + r3
            goto Lb3
        Lc0:
            if (r1 != r5) goto Lc3
            goto Lc4
        Lc3:
            r3 = r10
        Lc4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: R0.AbstractC0619b.b(A0.u, R0.s, int, R0.q):boolean");
    }

    public static void c(String str, boolean z3) throws H {
        if (!z3) {
            throw H.a(str, null);
        }
    }

    public static void d(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void e(long j9, A0.u uVar, E[] eArr) {
        int i7;
        while (true) {
            if (uVar.a() <= 1) {
                return;
            }
            int i9 = 0;
            while (true) {
                if (uVar.a() == 0) {
                    i7 = -1;
                    break;
                }
                int iO = uVar.o();
                i9 += iO;
                if (iO != 255) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = 0;
            while (true) {
                if (uVar.a() == 0) {
                    i10 = -1;
                    break;
                }
                int iO2 = uVar.o();
                i10 += iO2;
                if (iO2 != 255) {
                    break;
                }
            }
            int i11 = uVar.f68a + i10;
            if (i10 == -1 || i10 > uVar.a()) {
                Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i11 = uVar.f69b;
            } else if (i7 == 4 && i10 >= 8) {
                int iO3 = uVar.o();
                int iT = uVar.t();
                int iD = iT == 49 ? uVar.d() : 0;
                int iO4 = uVar.o();
                if (iT == 47) {
                    uVar.z(1);
                }
                boolean z3 = iO3 == 181 && (iT == 49 || iT == 47) && iO4 == 3;
                if (iT == 49) {
                    z3 &= iD == 1195456820;
                }
                if (z3) {
                    f(j9, uVar, eArr);
                }
            }
            uVar.y(i11);
        }
    }

    public static void f(long j9, A0.u uVar, E[] eArr) {
        int iO = uVar.o();
        if ((iO & 64) != 0) {
            uVar.z(1);
            int i7 = (iO & 31) * 3;
            int i9 = uVar.f68a;
            for (E e2 : eArr) {
                uVar.y(i9);
                e2.c(i7, uVar);
                if (j9 != -9223372036854775807L) {
                    e2.d(j9, 1, i7, 0, null);
                }
            }
        }
    }

    public static int g(byte[] bArr, int i7, int i9, boolean[] zArr) {
        int i10 = i9 - i7;
        A0.b.g(i10 >= 0);
        if (i10 == 0) {
            return i9;
        }
        if (zArr[0]) {
            d(zArr);
            return i7 - 3;
        }
        if (i10 > 1 && zArr[1] && bArr[i7] == 1) {
            d(zArr);
            return i7 - 2;
        }
        if (i10 > 2 && zArr[2] && bArr[i7] == 0 && bArr[i7 + 1] == 1) {
            d(zArr);
            return i7 - 1;
        }
        int i11 = i9 - 1;
        int i12 = i7 + 2;
        while (i12 < i11) {
            byte b8 = bArr[i12];
            if ((b8 & 254) == 0) {
                int i13 = i12 - 2;
                if (bArr[i13] == 0 && bArr[i12 - 1] == 0 && b8 == 1) {
                    d(zArr);
                    return i13;
                }
                i12 -= 2;
            }
            i12 += 3;
        }
        zArr[0] = i10 <= 2 ? !(i10 != 2 ? !(zArr[1] && bArr[i11] == 1) : !(zArr[2] && bArr[i9 + (-2)] == 0 && bArr[i11] == 1)) : bArr[i9 + (-3)] == 0 && bArr[i9 + (-2)] == 0 && bArr[i11] == 1;
        zArr[1] = i10 <= 1 ? zArr[2] && bArr[i11] == 0 : bArr[i9 + (-2)] == 0 && bArr[i11] == 0;
        zArr[2] = bArr[i11] == 0;
        return i9;
    }

    public static int h(int i7, int i9) {
        int i10 = i9 / 2;
        if (i7 < 0 || i7 >= 3 || i9 < 0 || i10 >= 19) {
            return -1;
        }
        int i11 = f6811d[i7];
        if (i11 == 44100) {
            return ((i9 % 2) + f6815h[i10]) * 2;
        }
        int i12 = f6814g[i10];
        return i11 == 32000 ? i12 * 6 : i12 * 4;
    }

    public static void i(int i7, A0.u uVar) {
        uVar.v(7);
        byte[] bArr = uVar.f70c;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i7 >> 16) & 255);
        bArr[5] = (byte) ((i7 >> 8) & 255);
        bArr[6] = (byte) (i7 & 255);
    }

    public static int j(int i7) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (!((i7 & (-2097152)) == -2097152) || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0 || (i11 = (i7 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i7 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = f6819n[i12];
        if (i9 == 2) {
            i13 /= 2;
        } else if (i9 == 0) {
            i13 /= 4;
        }
        int i14 = (i7 >>> 9) & 1;
        if (i10 == 3) {
            return ((((i9 == 3 ? f6820o[i11 - 1] : f6821p[i11 - 1]) * 12) / i13) + i14) * 4;
        }
        int i15 = i9 == 3 ? i10 == 2 ? f6822q[i11 - 1] : f6823r[i11 - 1] : f6824s[i11 - 1];
        if (i9 == 3) {
            return Z1.a.A(i15, 144, i13, i14);
        }
        return Z1.a.A(i10 == 1 ? 72 : 144, i15, i13, i14);
    }

    public static int k(A0.t tVar) throws H {
        int iH = tVar.h(4);
        if (iH == 15) {
            return tVar.h(24);
        }
        if (iH < 13) {
            return f6808a[iH];
        }
        throw H.a(null, null);
    }

    public static int l(int i7) {
        int i9 = 0;
        while (i7 > 0) {
            i9++;
            i7 >>>= 1;
        }
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static P0.f m(A0.t r9) {
        /*
            r0 = 16
            int r1 = r9.h(r0)
            int r0 = r9.h(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.h(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.h(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.h(r1)
            boolean r2 = r9.g()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.h(r2)
            boolean r5 = r9.g()
            if (r5 == 0) goto L47
            int r5 = r9.h(r4)
            if (r5 <= 0) goto L47
            r9.q(r1)
        L47:
            boolean r5 = r9.g()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.h(r3)
            int[] r8 = R0.AbstractC0619b.f6816i
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 1
            r8 = 8
            if (r2 == r7) goto L8b
            r7 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r8) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            P0.f r1 = new P0.f
            r1.<init>(r5, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: R0.AbstractC0619b.m(A0.t):P0.f");
    }

    public static C0618a n(A0.t tVar, boolean z3) throws H {
        int iH = tVar.h(5);
        if (iH == 31) {
            iH = tVar.h(6) + 32;
        }
        int iK = k(tVar);
        int iH2 = tVar.h(4);
        String strA = AbstractC4653o.a(19, iH, "mp4a.40.");
        if (iH == 5 || iH == 29) {
            iK = k(tVar);
            int iH3 = tVar.h(5);
            if (iH3 == 31) {
                iH3 = tVar.h(6) + 32;
            }
            iH = iH3;
            if (iH == 22) {
                iH2 = tVar.h(4);
            }
        }
        if (z3) {
            if (iH != 1 && iH != 2 && iH != 3 && iH != 4 && iH != 6 && iH != 7 && iH != 17) {
                switch (iH) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(42);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iH);
                        throw H.b(sb2.toString());
                }
            }
            if (tVar.g()) {
                Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (tVar.g()) {
                tVar.q(14);
            }
            boolean zG = tVar.g();
            if (iH2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iH == 6 || iH == 20) {
                tVar.q(3);
            }
            if (zG) {
                if (iH == 22) {
                    tVar.q(16);
                }
                if (iH == 17 || iH == 19 || iH == 20 || iH == 23) {
                    tVar.q(3);
                }
                tVar.q(1);
            }
            switch (iH) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH4 = tVar.h(2);
                    if (iH4 == 2 || iH4 == 3) {
                        StringBuilder sb3 = new StringBuilder(33);
                        sb3.append("Unsupported epConfig: ");
                        sb3.append(iH4);
                        throw H.b(sb3.toString());
                    }
                    break;
            }
        }
        int i7 = f6809b[iH2];
        if (i7 != -1) {
            return new C0618a(iK, i7, 0, strA);
        }
        throw H.a(null, null);
    }

    public static x o(int i7, int i9, byte[] bArr) {
        A0.t tVar = new A0.t(bArr, i7 + 2, i9);
        int i10 = 4;
        tVar.q(4);
        int iH = tVar.h(3);
        tVar.p();
        int iH2 = tVar.h(2);
        boolean zG = tVar.g();
        int iH3 = tVar.h(5);
        int i11 = 0;
        for (int i12 = 0; i12 < 32; i12++) {
            if (tVar.g()) {
                i11 |= 1 << i12;
            }
        }
        int i13 = 6;
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = tVar.h(8);
        }
        int iH4 = tVar.h(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iH; i16++) {
            if (tVar.g()) {
                i15 += 89;
            }
            if (tVar.g()) {
                i15 += 8;
            }
        }
        tVar.q(i15);
        if (iH > 0) {
            tVar.q((8 - iH) * 2);
        }
        tVar.k();
        int iK = tVar.k();
        if (iK == 3) {
            tVar.p();
        }
        int iK2 = tVar.k();
        int iK3 = tVar.k();
        if (tVar.g()) {
            int iK4 = tVar.k();
            int iK5 = tVar.k();
            int iK6 = tVar.k();
            int iK7 = tVar.k();
            iK2 -= (iK4 + iK5) * ((iK == 1 || iK == 2) ? 2 : 1);
            iK3 -= (iK6 + iK7) * (iK == 1 ? 2 : 1);
        }
        int i17 = iK3;
        int i18 = iK2;
        tVar.k();
        tVar.k();
        int iK8 = tVar.k();
        for (int i19 = tVar.g() ? 0 : iH; i19 <= iH; i19++) {
            tVar.k();
            tVar.k();
            tVar.k();
        }
        tVar.k();
        tVar.k();
        tVar.k();
        tVar.k();
        tVar.k();
        tVar.k();
        if (tVar.g() && tVar.g()) {
            int i20 = 0;
            while (i20 < i10) {
                int i21 = 0;
                while (i21 < i13) {
                    if (tVar.g()) {
                        int iMin = Math.min(64, 1 << ((i20 << 1) + 4));
                        if (i20 > 1) {
                            tVar.l();
                        }
                        for (int i22 = 0; i22 < iMin; i22++) {
                            tVar.l();
                        }
                    } else {
                        tVar.k();
                    }
                    i21 += i20 == 3 ? 3 : 1;
                    i13 = 6;
                }
                i20++;
                i10 = 4;
                i13 = 6;
            }
        }
        tVar.q(2);
        if (tVar.g()) {
            tVar.q(8);
            tVar.k();
            tVar.k();
            tVar.p();
        }
        int iK9 = tVar.k();
        boolean zG2 = false;
        int i23 = 0;
        for (int i24 = 0; i24 < iK9; i24++) {
            if (i24 != 0) {
                zG2 = tVar.g();
            }
            if (zG2) {
                tVar.p();
                tVar.k();
                for (int i25 = 0; i25 <= i23; i25++) {
                    if (tVar.g()) {
                        tVar.p();
                    }
                }
            } else {
                int iK10 = tVar.k();
                int iK11 = tVar.k();
                int i26 = iK10 + iK11;
                for (int i27 = 0; i27 < iK10; i27++) {
                    tVar.k();
                    tVar.p();
                }
                for (int i28 = 0; i28 < iK11; i28++) {
                    tVar.k();
                    tVar.p();
                }
                i23 = i26;
            }
        }
        if (tVar.g()) {
            for (int i29 = 0; i29 < tVar.k(); i29++) {
                tVar.q(iK8 + 5);
            }
        }
        tVar.q(2);
        float f5 = 1.0f;
        if (tVar.g()) {
            if (tVar.g()) {
                int iH5 = tVar.h(8);
                if (iH5 == 255) {
                    int iH6 = tVar.h(16);
                    int iH7 = tVar.h(16);
                    if (iH6 != 0 && iH7 != 0) {
                        f5 = iH6 / iH7;
                    }
                } else if (iH5 < 17) {
                    f5 = f6826u[iH5];
                } else {
                    AbstractC4549a.m(46, iH5, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (tVar.g()) {
                tVar.p();
            }
            if (tVar.g()) {
                tVar.q(4);
                if (tVar.g()) {
                    tVar.q(24);
                }
            }
            if (tVar.g()) {
                tVar.k();
                tVar.k();
            }
            tVar.p();
            if (tVar.g()) {
                i17 *= 2;
            }
        }
        return new x(iH2, zG, iH3, i11, iArr, iH4, i18, i17, f5);
    }

    public static int p(int i7) {
        int i9;
        int i10;
        if (!((i7 & (-2097152)) == -2097152) || (i9 = (i7 >>> 19) & 3) == 1 || (i10 = (i7 >>> 17) & 3) == 0) {
            return -1;
        }
        int i11 = (i7 >>> 12) & 15;
        int i12 = (i7 >>> 10) & 3;
        if (i11 == 0 || i11 == 15 || i12 == 3) {
            return -1;
        }
        if (i10 == 1) {
            return i9 == 3 ? 1152 : 576;
        }
        if (i10 == 2) {
            return 1152;
        }
        if (i10 == 3) {
            return MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static R0.z q(int r22, int r23, byte[] r24) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: R0.AbstractC0619b.q(int, int, byte[]):R0.z");
    }

    public static int r(int i7, A0.u uVar) {
        switch (i7) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i7 - 2);
            case 6:
                return uVar.o() + 1;
            case 7:
                return uVar.t() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i7 - 8);
            default:
                return -1;
        }
    }

    public static qc.c s(A0.u uVar) {
        uVar.z(1);
        int iQ = uVar.q();
        long j9 = ((long) uVar.f68a) + ((long) iQ);
        int i7 = iQ / 18;
        long[] jArrCopyOf = new long[i7];
        long[] jArrCopyOf2 = new long[i7];
        int i9 = 0;
        while (true) {
            if (i9 >= i7) {
                break;
            }
            long j10 = uVar.j();
            if (j10 == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i9);
                break;
            }
            jArrCopyOf[i9] = j10;
            jArrCopyOf2[i9] = uVar.j();
            uVar.z(2);
            i9++;
        }
        uVar.z((int) (j9 - ((long) uVar.f68a)));
        return new qc.c(19, jArrCopyOf, jArrCopyOf2);
    }

    public static G t(A0.u uVar, boolean z3, boolean z7) throws H {
        if (z3) {
            v(3, uVar, false);
        }
        uVar.m((int) uVar.g(), g6.d.f32332c);
        long jG = uVar.g();
        String[] strArr = new String[(int) jG];
        for (int i7 = 0; i7 < jG; i7++) {
            strArr[i7] = uVar.m((int) uVar.g(), g6.d.f32332c);
        }
        if (z7 && (uVar.o() & 1) == 0) {
            throw H.a("framing bit expected to be set", null);
        }
        return new G(strArr, 0);
    }

    public static int u(byte[] bArr, int i7) {
        int i9;
        synchronized (f6827v) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < i7) {
                while (true) {
                    if (i10 >= i7 - 2) {
                        i10 = i7;
                        break;
                    }
                    try {
                        if (bArr[i10] == 0 && bArr[i10 + 1] == 0 && bArr[i10 + 2] == 3) {
                            break;
                        }
                        i10++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i10 < i7) {
                    int[] iArr = f6828w;
                    if (iArr.length <= i11) {
                        f6828w = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f6828w[i11] = i10;
                    i10 += 3;
                    i11++;
                }
            }
            i9 = i7 - i11;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = f6828w[i14] - i13;
                System.arraycopy(bArr, i13, bArr, i12, i15);
                int i16 = i12 + i15;
                int i17 = i16 + 1;
                bArr[i16] = 0;
                i12 = i16 + 2;
                bArr[i17] = 0;
                i13 += i15 + 3;
            }
            System.arraycopy(bArr, i13, bArr, i12, i9 - i12);
        }
        return i9;
    }

    public static boolean v(int i7, A0.u uVar, boolean z3) throws H {
        if (uVar.a() < 7) {
            if (z3) {
                return false;
            }
            int iA = uVar.a();
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("too short header: ");
            sb2.append(iA);
            throw H.a(sb2.toString(), null);
        }
        if (uVar.o() != i7) {
            if (z3) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(i7));
            throw H.a(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (uVar.o() == 118 && uVar.o() == 111 && uVar.o() == 114 && uVar.o() == 98 && uVar.o() == 105 && uVar.o() == 115) {
            return true;
        }
        if (z3) {
            return false;
        }
        throw H.a("expected characters 'vorbis'", null);
    }
}
