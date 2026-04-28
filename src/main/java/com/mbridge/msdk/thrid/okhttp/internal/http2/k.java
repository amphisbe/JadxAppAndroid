package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.ss.ttm.player.MediaPlayer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f28520b = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, MediaPlayer.MEDIA_PLAYER_OPTION_GS_GLOBAL_MUTE, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_DECISION_INFO_CALLBACK, 4090, 8185, 21, 248, 2042, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_DECISION_INFO_RECORD_MAX_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_STRATEGY_PARAMS_CALLBACK, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, MediaPlayer.MEDIA_PLAYER_OPTION_ONLY_PLAY_AUDIO_FOR_BOTH_STREAM, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f28521c = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f28522d = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f28523a = new a();

    private k() {
        a();
    }

    public static k b() {
        return f28522d;
    }

    public void a(com.mbridge.msdk.thrid.okio.f fVar, com.mbridge.msdk.thrid.okio.d dVar) throws IOException {
        long j = 0;
        int i7 = 0;
        for (int i9 = 0; i9 < fVar.e(); i9++) {
            int iA = fVar.a(i9) & 255;
            int i10 = f28520b[iA];
            byte b8 = f28521c[iA];
            j = (j << b8) | ((long) i10);
            i7 += b8;
            while (i7 >= 8) {
                i7 -= 8;
                dVar.writeByte((int) (j >> i7));
            }
        }
        if (i7 > 0) {
            dVar.writeByte((int) ((j << (8 - i7)) | ((long) (255 >>> i7))));
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a[] f28524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f28525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f28526c;

        public a() {
            this.f28524a = new a[256];
            this.f28525b = 0;
            this.f28526c = 0;
        }

        public a(int i7, int i9) {
            this.f28524a = null;
            this.f28525b = i7;
            int i10 = i9 & 7;
            this.f28526c = i10 == 0 ? 8 : i10;
        }
    }

    public int a(com.mbridge.msdk.thrid.okio.f fVar) {
        long j = 0;
        for (int i7 = 0; i7 < fVar.e(); i7++) {
            j += (long) f28521c[fVar.a(i7) & 255];
        }
        return (int) ((j + 7) >> 3);
    }

    public byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a aVar = this.f28523a;
        int i7 = 0;
        int i9 = 0;
        for (byte b8 : bArr) {
            i7 = (i7 << 8) | (b8 & 255);
            i9 += 8;
            while (i9 >= 8) {
                aVar = aVar.f28524a[(i7 >>> (i9 - 8)) & 255];
                if (aVar.f28524a == null) {
                    byteArrayOutputStream.write(aVar.f28525b);
                    i9 -= aVar.f28526c;
                    aVar = this.f28523a;
                } else {
                    i9 -= 8;
                }
            }
        }
        while (i9 > 0) {
            a aVar2 = aVar.f28524a[(i7 << (8 - i9)) & 255];
            if (aVar2.f28524a != null || aVar2.f28526c > i9) {
                break;
            }
            byteArrayOutputStream.write(aVar2.f28525b);
            i9 -= aVar2.f28526c;
            aVar = this.f28523a;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void a() {
        int i7 = 0;
        while (true) {
            byte[] bArr = f28521c;
            if (i7 >= bArr.length) {
                return;
            }
            a(i7, f28520b[i7], bArr[i7]);
            i7++;
        }
    }

    private void a(int i7, int i9, byte b8) {
        a aVar = new a(i7, b8);
        a aVar2 = this.f28523a;
        while (b8 > 8) {
            b8 = (byte) (b8 - 8);
            int i10 = (i9 >>> b8) & 255;
            a[] aVarArr = aVar2.f28524a;
            if (aVarArr != null) {
                if (aVarArr[i10] == null) {
                    aVarArr[i10] = new a();
                }
                aVar2 = aVar2.f28524a[i10];
            } else {
                throw new IllegalStateException("invalid dictionary: prefix not unique");
            }
        }
        int i11 = 8 - b8;
        int i12 = (i9 << i11) & 255;
        int i13 = 1 << i11;
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            aVar2.f28524a[i14] = aVar;
        }
    }
}
