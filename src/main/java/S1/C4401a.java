package s1;

import A0.A;
import A0.u;
import L0.K;
import R0.E;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import y0.C4654p;
import y0.C4655q;
import y0.H;

/* JADX INFO: renamed from: s1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4401a implements InterfaceC4402b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f37198m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f37199n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS, 307, 337, 371, 408, 449, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR, 544, 598, 658, 724, 796, 876, 963, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_INTERVAL, DataLoaderHelper.DATALOADER_KEY_ENABLE_LOADER_LOG_EXTRACT_URLS, 1282, TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SELECT_USE_OBJECT, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f37200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f37201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4405e f37202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f37204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f37205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4655q f37207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37208i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f37209l;

    public C4401a(K k, E e2, C4405e c4405e) throws H {
        this.f37200a = k;
        this.f37201b = e2;
        this.f37202c = c4405e;
        int i7 = c4405e.f37225c;
        int iMax = Math.max(1, i7 / 10);
        this.f37206g = iMax;
        byte[] bArr = c4405e.f37228f;
        int length = bArr.length;
        byte b8 = bArr[0];
        byte b10 = bArr[1];
        int i9 = ((bArr[3] & 255) << 8) | (bArr[2] & 255);
        this.f37203d = i9;
        int i10 = c4405e.f37224b;
        int i11 = c4405e.f37226d;
        int i12 = (((i11 - (i10 * 4)) * 8) / (c4405e.f37227e * i10)) + 1;
        if (i9 != i12) {
            StringBuilder sb2 = new StringBuilder(56);
            sb2.append("Expected frames per block: ");
            sb2.append(i12);
            sb2.append("; got: ");
            sb2.append(i9);
            throw H.a(sb2.toString(), null);
        }
        int iG = A.g(iMax, i9);
        this.f37204e = new byte[iG * i11];
        this.f37205f = new u(i9 * 2 * i10 * iG);
        int i13 = ((i11 * i7) * 8) / i9;
        C4654p c4654p = new C4654p();
        c4654p.k = MimeTypes.AUDIO_RAW;
        c4654p.f39143f = i13;
        c4654p.f39144g = i13;
        c4654p.f39147l = iMax * 2 * i10;
        c4654p.f39159x = i10;
        c4654p.f39160y = i7;
        c4654p.f39161z = 2;
        this.f37207h = new C4655q(c4654p);
    }

    @Override // s1.InterfaceC4402b
    public final void a(int i7, long j) {
        this.f37200a.h(new C4406f(this.f37202c, this.f37203d, i7, j));
        this.f37201b.a(this.f37207h);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0045 A[ADDED_TO_REGION, EDGE_INSN: B:44:0x0045->B:14:0x0045 BREAK  A[LOOP:0: B:6:0x0023->B:13:0x003f], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // s1.InterfaceC4402b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(R0.k r26, long r27) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s1.C4401a.b(R0.k, long):boolean");
    }

    @Override // s1.InterfaceC4402b
    public final void c(long j) {
        this.f37208i = 0;
        this.j = j;
        this.k = 0;
        this.f37209l = 0L;
    }

    public final void d(int i7) {
        long j = this.j;
        long j9 = this.f37209l;
        C4405e c4405e = this.f37202c;
        long jZ = j + A.z(j9, 1000000L, c4405e.f37225c);
        int i9 = i7 * 2 * c4405e.f37224b;
        this.f37201b.d(jZ, 1, i9, this.k - i9, null);
        this.f37209l += (long) i7;
        this.k -= i9;
    }
}
