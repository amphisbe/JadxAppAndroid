package P0;

import A0.A;
import F0.C0459f;
import F0.C0460g;
import F0.C0464k;
import F0.F;
import F0.Q;
import F0.T;
import F0.U;
import H0.RunnableC0487h;
import J0.p;
import J0.q;
import J0.r;
import J0.t;
import J0.w;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import y0.C4646h;
import y0.C4654p;
import y0.C4655q;
import y0.G;
import y0.h0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p {

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final int[] f6205m1 = {1920, 1600, 1440, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 960, 854, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 540, 480};

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static boolean f6206n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static boolean f6207o1;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final Context f6208D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final m f6209E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final H0.l f6210F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final long f6211G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final int f6212H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final boolean f6213I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public f f6214J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f6215K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f6216L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public Surface f6217M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public b f6218N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f6219O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f6220P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f6221Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f6222R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public boolean f6223S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public long f6224T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public long f6225U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public long f6226V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f6227W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public int f6228X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public int f6229Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public long f6230Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public long f6231a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public long f6232b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f6233c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f6234d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f6235e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public int f6236f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public float f6237g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public h0 f6238h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f6239i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public int f6240j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public g f6241k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public U f6242l1;

    public h(Context context, J0.k kVar, Handler handler, T t10) {
        super(2, kVar, 30.0f);
        this.f6211G0 = 5000L;
        this.f6212H0 = 50;
        Context applicationContext = context.getApplicationContext();
        this.f6208D0 = applicationContext;
        this.f6209E0 = new m(applicationContext);
        this.f6210F0 = new H0.l(handler, t10);
        this.f6213I0 = "NVIDIA".equals(A.f9c);
        this.f6225U0 = -9223372036854775807L;
        this.f6234d1 = -1;
        this.f6235e1 = -1;
        this.f6237g1 = -1.0f;
        this.f6220P0 = 1;
        this.f6240j1 = 0;
        this.f6238h1 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0080 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1060)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean l0(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 3070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.l0(java.lang.String):boolean");
    }

    public static int m0(J0.n nVar, C4655q c4655q) {
        int i7;
        int iG;
        int iIntValue;
        int i9 = 4;
        int i10 = c4655q.f39183q;
        if (i10 == -1 || (i7 = c4655q.f39184r) == -1) {
            return -1;
        }
        String str = c4655q.f39178l;
        if ("video/dolby-vision".equals(str)) {
            Pair pairC = w.c(c4655q);
            str = (pairC == null || !((iIntValue = ((Integer) pairC.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iG = i10 * i7;
                i9 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iG = i10 * i7;
                break;
            case "video/avc":
                String str2 = A.f10d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(A.f9c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !nVar.f4235f)))) {
                    iG = A.g(i7, 16) * A.g(i10, 16) * 256;
                    i9 = 2;
                    break;
                }
                break;
        }
        return -1;
    }

    public static List n0(q qVar, C4655q c4655q, boolean z3, boolean z7) {
        Pair pairC;
        String str = c4655q.f39178l;
        if (str == null) {
            return Collections.emptyList();
        }
        qVar.getClass();
        ArrayList arrayList = new ArrayList(w.d(str, z3, z7));
        Collections.sort(arrayList, new r(new F0.r(c4655q, 3), 0));
        if ("video/dolby-vision".equals(str) && (pairC = w.c(c4655q)) != null) {
            int iIntValue = ((Integer) pairC.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                arrayList.addAll(w.d("video/hevc", z3, z7));
            } else if (iIntValue == 512) {
                arrayList.addAll(w.d("video/avc", z3, z7));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static int o0(J0.n nVar, C4655q c4655q) {
        if (c4655q.f39179m == -1) {
            return m0(nVar, c4655q);
        }
        List list = c4655q.f39180n;
        int size = list.size();
        int length = 0;
        for (int i7 = 0; i7 < size; i7++) {
            length += ((byte[]) list.get(i7)).length;
        }
        return c4655q.f39179m + length;
    }

    @Override // J0.p
    public final boolean F() {
        return this.f6239i1 && A.f7a < 23;
    }

    @Override // J0.p
    public final float G(float f5, C4655q[] c4655qArr) {
        float fMax = -1.0f;
        for (C4655q c4655q : c4655qArr) {
            float f10 = c4655q.f39185s;
            if (f10 != -1.0f) {
                fMax = Math.max(fMax, f10);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f5;
    }

    @Override // J0.p
    public final List H(q qVar, C4655q c4655q, boolean z3) {
        return n0(qVar, c4655q, z3, this.f6239i1);
    }

    @Override // J0.p
    public final A5.e J(J0.n nVar, C4655q c4655q, MediaCrypto mediaCrypto, float f5) {
        int i7;
        C4646h c4646h;
        int i9;
        f fVar;
        int i10;
        Point point;
        float f10;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Point point2;
        int i11;
        byte b8;
        boolean z3;
        Pair pairC;
        int iM0;
        b bVar = this.f6218N0;
        if (bVar != null && bVar.f6184a != nVar.f4235f) {
            if (this.f6217M0 == bVar) {
                this.f6217M0 = null;
            }
            bVar.release();
            this.f6218N0 = null;
        }
        String str = nVar.f4232c;
        C4655q[] c4655qArr = this.f2766g;
        c4655qArr.getClass();
        int iMax = c4655q.f39183q;
        int iO0 = o0(nVar, c4655q);
        int length = c4655qArr.length;
        float f11 = c4655q.f39185s;
        int i12 = c4655q.f39183q;
        C4646h c4646h2 = c4655q.f39190x;
        int i13 = c4655q.f39184r;
        if (length == 1) {
            if (iO0 != -1 && (iM0 = m0(nVar, c4655q)) != -1) {
                iO0 = Math.min((int) (iO0 * 1.5f), iM0);
            }
            fVar = new f(iMax, i13, iO0);
            i7 = i12;
            c4646h = c4646h2;
            i9 = i13;
        } else {
            int length2 = c4655qArr.length;
            int iMax2 = i13;
            int i14 = 0;
            boolean z7 = false;
            while (i14 < length2) {
                C4655q c4655q2 = c4655qArr[i14];
                C4655q[] c4655qArr2 = c4655qArr;
                if (c4646h2 != null && c4655q2.f39190x == null) {
                    C4654p c4654pA = c4655q2.a();
                    c4654pA.f39158w = c4646h2;
                    c4655q2 = new C4655q(c4654pA);
                }
                if (nVar.b(c4655q, c4655q2).f2773d != 0) {
                    int i15 = c4655q2.f39184r;
                    i11 = length2;
                    int i16 = c4655q2.f39183q;
                    b8 = -1;
                    z7 |= i16 == -1 || i15 == -1;
                    iMax = Math.max(iMax, i16);
                    iMax2 = Math.max(iMax2, i15);
                    iO0 = Math.max(iO0, o0(nVar, c4655q2));
                } else {
                    i11 = length2;
                    b8 = -1;
                }
                i14++;
                c4655qArr = c4655qArr2;
                length2 = i11;
            }
            if (z7) {
                StringBuilder sb2 = new StringBuilder(66);
                sb2.append("Resolutions unknown. Codec max resolution: ");
                sb2.append(iMax);
                sb2.append(TextureRenderKeys.KEY_IS_X);
                sb2.append(iMax2);
                Log.w("MediaCodecVideoRenderer", sb2.toString());
                boolean z10 = i13 > i12;
                int i17 = z10 ? i13 : i12;
                if (z10) {
                    i10 = i12;
                    c4646h = c4646h2;
                } else {
                    c4646h = c4646h2;
                    i10 = i13;
                }
                float f12 = i10 / i17;
                int[] iArr = f6205m1;
                i7 = i12;
                i9 = i13;
                int i18 = 0;
                while (i18 < 9) {
                    int i19 = iArr[i18];
                    int[] iArr2 = iArr;
                    int i20 = (int) (i19 * f12);
                    if (i19 <= i17 || i20 <= i10) {
                        break;
                    }
                    int i21 = i17;
                    int i22 = i10;
                    if (A.f7a >= 21) {
                        int i23 = z10 ? i20 : i19;
                        if (!z10) {
                            i19 = i20;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.f4233d;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            f10 = f12;
                            point2 = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            f10 = f12;
                            point2 = new Point(A.g(i23, widthAlignment) * widthAlignment, A.g(i19, heightAlignment) * heightAlignment);
                        }
                        Point point3 = point2;
                        if (nVar.e(point2.x, point2.y, f11)) {
                            point = point3;
                            break;
                        }
                        i18++;
                        iArr = iArr2;
                        i17 = i21;
                        i10 = i22;
                        f12 = f10;
                    } else {
                        f10 = f12;
                        try {
                            int iG = A.g(i19, 16) * 16;
                            int iG2 = A.g(i20, 16) * 16;
                            if (iG * iG2 <= w.h()) {
                                int i24 = z10 ? iG2 : iG;
                                if (!z10) {
                                    iG = iG2;
                                }
                                point = new Point(i24, iG);
                            } else {
                                i18++;
                                iArr = iArr2;
                                i17 = i21;
                                i10 = i22;
                                f12 = f10;
                            }
                        } catch (t unused) {
                            point = null;
                        }
                    }
                }
                point = null;
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    C4654p c4654pA2 = c4655q.a();
                    c4654pA2.f39151p = iMax;
                    c4654pA2.f39152q = iMax2;
                    iO0 = Math.max(iO0, m0(nVar, new C4655q(c4654pA2)));
                    StringBuilder sb3 = new StringBuilder(57);
                    sb3.append("Codec max resolution adjusted to: ");
                    sb3.append(iMax);
                    sb3.append(TextureRenderKeys.KEY_IS_X);
                    sb3.append(iMax2);
                    Log.w("MediaCodecVideoRenderer", sb3.toString());
                }
            } else {
                i7 = i12;
                c4646h = c4646h2;
                i9 = i13;
            }
            fVar = new f(iMax, iMax2, iO0);
        }
        this.f6214J0 = fVar;
        int i25 = this.f6239i1 ? this.f6240j1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i7);
        mediaFormat.setInteger("height", i9);
        A0.b.r(mediaFormat, c4655q.f39180n);
        if (f11 != -1.0f) {
            mediaFormat.setFloat(com.ss.ttm.player.MediaFormat.KEY_FRAME_RATE, f11);
        }
        A0.b.q(mediaFormat, "rotation-degrees", c4655q.f39186t);
        if (c4646h != null) {
            C4646h c4646h3 = c4646h;
            A0.b.q(mediaFormat, "color-transfer", c4646h3.f39113c);
            A0.b.q(mediaFormat, "color-standard", c4646h3.f39111a);
            A0.b.q(mediaFormat, "color-range", c4646h3.f39112b);
            byte[] bArr = c4646h3.f39114d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(c4655q.f39178l) && (pairC = w.c(c4655q)) != null) {
            A0.b.q(mediaFormat, Scopes.PROFILE, ((Integer) pairC.first).intValue());
        }
        mediaFormat.setInteger("max-width", fVar.f6200a);
        mediaFormat.setInteger("max-height", fVar.f6201b);
        A0.b.q(mediaFormat, "max-input-size", fVar.f6202c);
        if (A.f7a >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f5 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f5);
            }
        }
        if (this.f6213I0) {
            z3 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z3 = true;
        }
        if (i25 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z3);
            mediaFormat.setInteger("audio-session-id", i25);
        }
        if (this.f6217M0 == null) {
            if (!u0(nVar)) {
                throw new IllegalStateException();
            }
            if (this.f6218N0 == null) {
                this.f6218N0 = b.c(this.f6208D0, nVar.f4235f);
            }
            this.f6217M0 = this.f6218N0;
        }
        return new A5.e(nVar, mediaFormat, c4655q, this.f6217M0, mediaCrypto, 4);
    }

    @Override // J0.p
    public final void K(E0.f fVar) {
        if (this.f6216L0) {
            ByteBuffer byteBuffer = fVar.f2062g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b8 = byteBuffer.get();
                short s3 = byteBuffer.getShort();
                short s5 = byteBuffer.getShort();
                byte b10 = byteBuffer.get();
                byte b11 = byteBuffer.get();
                byteBuffer.position(0);
                if (b8 == -75 && s3 == 60 && s5 == 1 && b10 == 4 && b11 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    J0.l lVar = this.H;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    lVar.h(bundle);
                }
            }
        }
    }

    @Override // J0.p
    public final void O(Exception exc) {
        A0.b.j("MediaCodecVideoRenderer", "Video codec error", exc);
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new A0.p(16, lVar, exc));
        }
    }

    @Override // J0.p
    public final void P(String str, long j, long j9) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new RunnableC0487h(lVar, str, j, j9, 1));
        }
        this.f6215K0 = l0(str);
        J0.n nVar = this.f4257O;
        nVar.getClass();
        boolean z3 = false;
        if (A.f7a >= 29 && MimeTypes.VIDEO_VP9.equals(nVar.f4231b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.f4233d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i7].profile == 16384) {
                    z3 = true;
                    break;
                }
                i7++;
            }
        }
        this.f6216L0 = z3;
        if (A.f7a < 23 || !this.f6239i1) {
            return;
        }
        J0.l lVar2 = this.H;
        lVar2.getClass();
        this.f6241k1 = new g(this, lVar2);
    }

    @Override // J0.p
    public final void Q(String str) {
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new A0.p(17, lVar, str));
        }
    }

    @Override // J0.p
    public final C0460g R(qc.c cVar) throws C0464k {
        C0460g c0460gR = super.R(cVar);
        C4655q c4655q = (C4655q) cVar.f36530c;
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new F(3, lVar, c4655q, c0460gR));
        }
        return c0460gR;
    }

    @Override // J0.p
    public final void S(C4655q c4655q, MediaFormat mediaFormat) {
        J0.l lVar = this.H;
        if (lVar != null) {
            lVar.setVideoScalingMode(this.f6220P0);
        }
        if (this.f6239i1) {
            this.f6234d1 = c4655q.f39183q;
            this.f6235e1 = c4655q.f39184r;
        } else {
            mediaFormat.getClass();
            boolean z3 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f6234d1 = z3 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f6235e1 = z3 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f5 = c4655q.f39187u;
        this.f6237g1 = f5;
        int i7 = A.f7a;
        int i9 = c4655q.f39186t;
        if (i7 < 21) {
            this.f6236f1 = i9;
        } else if (i9 == 90 || i9 == 270) {
            int i10 = this.f6234d1;
            this.f6234d1 = this.f6235e1;
            this.f6235e1 = i10;
            this.f6237g1 = 1.0f / f5;
        }
        float f10 = c4655q.f39185s;
        m mVar = this.f6209E0;
        mVar.f6255f = f10;
        d dVar = mVar.f6250a;
        dVar.f6195a.c();
        dVar.f6196b.c();
        dVar.f6197c = false;
        dVar.f6198d = -9223372036854775807L;
        dVar.f6199e = 0;
        mVar.b();
    }

    @Override // J0.p
    public final void T(long j) {
        super.T(j);
        if (this.f6239i1) {
            return;
        }
        this.f6229Y0--;
    }

    @Override // J0.p
    public final void U() {
        k0();
    }

    @Override // J0.p
    public final void V(E0.f fVar) {
        boolean z3 = this.f6239i1;
        if (!z3) {
            this.f6229Y0++;
        }
        if (A.f7a >= 23 || !z3) {
            return;
        }
        long j = fVar.f2061f;
        j0(j);
        r0();
        this.f4306y0.getClass();
        q0();
        T(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    @Override // J0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean X(long r25, long r27, J0.l r29, java.nio.ByteBuffer r30, int r31, int r32, int r33, long r34, boolean r36, boolean r37, y0.C4655q r38) throws F0.C0464k {
        /*
            Method dump skipped, instruction units count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.h.X(long, long, J0.l, java.nio.ByteBuffer, int, int, int, long, boolean, boolean, y0.q):boolean");
    }

    @Override // J0.p
    public final void b0() {
        super.b0();
        this.f6229Y0 = 0;
    }

    @Override // F0.AbstractC0458e
    public final String d() {
        return "MediaCodecVideoRenderer";
    }

    @Override // J0.p
    public final boolean e0(J0.n nVar) {
        return this.f6217M0 != null || u0(nVar);
    }

    @Override // J0.p, F0.AbstractC0458e
    public final boolean g() {
        b bVar;
        if (super.g() && (this.f6221Q0 || (((bVar = this.f6218N0) != null && this.f6217M0 == bVar) || this.H == null || this.f6239i1))) {
            this.f6225U0 = -9223372036854775807L;
            return true;
        }
        if (this.f6225U0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f6225U0) {
            return true;
        }
        this.f6225U0 = -9223372036854775807L;
        return false;
    }

    @Override // J0.p
    public final int g0(q qVar, C4655q c4655q) {
        int i7 = 0;
        if (!"video".equals(G.d(c4655q.f39178l))) {
            return 0;
        }
        boolean z3 = c4655q.f39181o != null;
        List listN0 = n0(qVar, c4655q, z3, false);
        if (z3 && listN0.isEmpty()) {
            listN0 = n0(qVar, c4655q, false, false);
        }
        if (listN0.isEmpty()) {
            return 1;
        }
        int i9 = c4655q.f39167E;
        if (i9 != 0 && i9 != 2) {
            return 2;
        }
        J0.n nVar = (J0.n) listN0.get(0);
        boolean zC = nVar.c(c4655q);
        int i10 = nVar.d(c4655q) ? 16 : 8;
        if (zC) {
            List listN02 = n0(qVar, c4655q, z3, true);
            if (!listN02.isEmpty()) {
                J0.n nVar2 = (J0.n) listN02.get(0);
                if (nVar2.c(c4655q) && nVar2.d(c4655q)) {
                    i7 = 32;
                }
            }
        }
        return (zC ? 4 : 3) | i10 | i7;
    }

    @Override // F0.AbstractC0458e
    public final void h() {
        H0.l lVar = this.f6210F0;
        this.f6238h1 = null;
        k0();
        this.f6219O0 = false;
        m mVar = this.f6209E0;
        j jVar = mVar.f6251b;
        if (jVar != null) {
            jVar.x();
            l lVar2 = mVar.f6252c;
            lVar2.getClass();
            lVar2.f6247b.sendEmptyMessage(2);
        }
        this.f6241k1 = null;
        try {
            this.f4305y = null;
            this.f4308z0 = -9223372036854775807L;
            this.f4243A0 = -9223372036854775807L;
            this.f4245B0 = 0;
            D();
            C0459f c0459f = this.f4306y0;
            lVar.getClass();
            synchronized (c0459f) {
            }
            Handler handler = lVar.f3627a;
            if (handler != null) {
                handler.post(new o(lVar, c0459f, 1));
            }
        } catch (Throwable th) {
            C0459f c0459f2 = this.f4306y0;
            lVar.getClass();
            synchronized (c0459f2) {
                Handler handler2 = lVar.f3627a;
                if (handler2 != null) {
                    handler2.post(new o(lVar, c0459f2, 1));
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [J0.l] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r11v9, types: [P0.b] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // F0.AbstractC0458e, F0.N
    public final void handleMessage(int i7, Object obj) throws C0464k {
        Handler handler;
        Handler handler2;
        int iIntValue;
        m mVar = this.f6209E0;
        if (i7 != 1) {
            if (i7 == 7) {
                this.f6242l1 = (U) obj;
                return;
            }
            if (i7 == 10) {
                int iIntValue2 = ((Integer) obj).intValue();
                if (this.f6240j1 != iIntValue2) {
                    this.f6240j1 = iIntValue2;
                    if (this.f6239i1) {
                        Z();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i7 != 4) {
                if (i7 == 5 && mVar.j != (iIntValue = ((Integer) obj).intValue())) {
                    mVar.j = iIntValue;
                    mVar.c(true);
                    return;
                }
                return;
            }
            int iIntValue3 = ((Integer) obj).intValue();
            this.f6220P0 = iIntValue3;
            J0.l lVar = this.H;
            if (lVar != null) {
                lVar.setVideoScalingMode(iIntValue3);
                return;
            }
            return;
        }
        ?? C10 = obj instanceof Surface ? (Surface) obj : 0;
        if (C10 == 0) {
            b bVar = this.f6218N0;
            if (bVar != null) {
                C10 = bVar;
            } else {
                J0.n nVar = this.f4257O;
                if (nVar != null && u0(nVar)) {
                    C10 = b.c(this.f6208D0, nVar.f4235f);
                    this.f6218N0 = C10;
                }
            }
        }
        Surface surface = this.f6217M0;
        H0.l lVar2 = this.f6210F0;
        if (surface == C10) {
            if (C10 == 0 || C10 == this.f6218N0) {
                return;
            }
            h0 h0Var = this.f6238h1;
            if (h0Var != null && (handler = lVar2.f3627a) != null) {
                handler.post(new A0.p(15, lVar2, h0Var));
            }
            if (this.f6219O0) {
                Surface surface2 = this.f6217M0;
                Handler handler3 = lVar2.f3627a;
                if (handler3 != null) {
                    handler3.post(new O4.a(lVar2, surface2, SystemClock.elapsedRealtime(), 1));
                    return;
                }
                return;
            }
            return;
        }
        this.f6217M0 = C10;
        mVar.getClass();
        ?? r10 = C10 instanceof b ? 0 : C10;
        if (mVar.f6254e != r10) {
            mVar.a();
            mVar.f6254e = r10;
            mVar.c(true);
        }
        this.f6219O0 = false;
        int i9 = this.f2764e;
        ?? r02 = this.H;
        if (r02 != 0) {
            if (A.f7a < 23 || C10 == 0 || this.f6215K0) {
                Z();
                M();
            } else {
                r02.e(C10);
            }
        }
        if (C10 == 0 || C10 == this.f6218N0) {
            this.f6238h1 = null;
            k0();
            return;
        }
        h0 h0Var2 = this.f6238h1;
        if (h0Var2 != null && (handler2 = lVar2.f3627a) != null) {
            handler2.post(new A0.p(15, lVar2, h0Var2));
        }
        k0();
        if (i9 == 2) {
            long j = this.f6211G0;
            this.f6225U0 = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
        }
    }

    @Override // F0.AbstractC0458e
    public final void i(boolean z3, boolean z7) {
        this.f4306y0 = new C0459f();
        Q q10 = this.f2762c;
        q10.getClass();
        boolean z10 = q10.f2702a;
        A0.b.g((z10 && this.f6240j1 == 0) ? false : true);
        if (this.f6239i1 != z10) {
            this.f6239i1 = z10;
            Z();
        }
        C0459f c0459f = this.f4306y0;
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new o(lVar, c0459f, 0));
        }
        m mVar = this.f6209E0;
        j jVar = mVar.f6251b;
        if (jVar != null) {
            l lVar2 = mVar.f6252c;
            lVar2.getClass();
            lVar2.f6247b.sendEmptyMessage(1);
            jVar.a(new F0.r(mVar, 6));
        }
        this.f6222R0 = z7;
        this.f6223S0 = false;
    }

    @Override // J0.p, F0.AbstractC0458e
    public final void j(long j, boolean z3) throws C0464k {
        super.j(j, z3);
        k0();
        m mVar = this.f6209E0;
        mVar.f6260m = 0L;
        mVar.f6263p = -1L;
        mVar.f6261n = -1L;
        this.f6230Z0 = -9223372036854775807L;
        this.f6224T0 = -9223372036854775807L;
        this.f6228X0 = 0;
        if (!z3) {
            this.f6225U0 = -9223372036854775807L;
        } else {
            long j9 = this.f6211G0;
            this.f6225U0 = j9 > 0 ? SystemClock.elapsedRealtime() + j9 : -9223372036854775807L;
        }
    }

    @Override // F0.AbstractC0458e
    public final void k() {
        try {
            try {
                y();
                Z();
                V6.c cVar = this.f4244B;
                if (cVar != null) {
                    cVar.D(null);
                }
                this.f4244B = null;
            } catch (Throwable th) {
                V6.c cVar2 = this.f4244B;
                if (cVar2 != null) {
                    cVar2.D(null);
                }
                this.f4244B = null;
                throw th;
            }
        } finally {
            b bVar = this.f6218N0;
            if (bVar != null) {
                if (this.f6217M0 == bVar) {
                    this.f6217M0 = null;
                }
                bVar.release();
                this.f6218N0 = null;
            }
        }
    }

    public final void k0() {
        J0.l lVar;
        this.f6221Q0 = false;
        if (A.f7a < 23 || !this.f6239i1 || (lVar = this.H) == null) {
            return;
        }
        this.f6241k1 = new g(this, lVar);
    }

    @Override // F0.AbstractC0458e
    public final void l() {
        this.f6227W0 = 0;
        this.f6226V0 = SystemClock.elapsedRealtime();
        this.f6231a1 = SystemClock.elapsedRealtime() * 1000;
        this.f6232b1 = 0L;
        this.f6233c1 = 0;
        m mVar = this.f6209E0;
        mVar.f6253d = true;
        mVar.f6260m = 0L;
        mVar.f6263p = -1L;
        mVar.f6261n = -1L;
        mVar.c(false);
    }

    @Override // F0.AbstractC0458e
    public final void m() {
        this.f6225U0 = -9223372036854775807L;
        p0();
        int i7 = this.f6233c1;
        if (i7 != 0) {
            long j = this.f6232b1;
            H0.l lVar = this.f6210F0;
            Handler handler = lVar.f3627a;
            if (handler != null) {
                handler.post(new n(lVar, j, i7));
            }
            this.f6232b1 = 0L;
            this.f6233c1 = 0;
        }
        m mVar = this.f6209E0;
        mVar.f6253d = false;
        mVar.a();
    }

    public final void p0() {
        if (this.f6227W0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f6226V0;
            int i7 = this.f6227W0;
            H0.l lVar = this.f6210F0;
            Handler handler = lVar.f3627a;
            if (handler != null) {
                handler.post(new n(lVar, i7, j));
            }
            this.f6227W0 = 0;
            this.f6226V0 = jElapsedRealtime;
        }
    }

    public final void q0() {
        this.f6223S0 = true;
        if (this.f6221Q0) {
            return;
        }
        this.f6221Q0 = true;
        Surface surface = this.f6217M0;
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new O4.a(lVar, surface, SystemClock.elapsedRealtime(), 1));
        }
        this.f6219O0 = true;
    }

    public final void r0() {
        int i7 = this.f6234d1;
        if (i7 == -1 && this.f6235e1 == -1) {
            return;
        }
        h0 h0Var = this.f6238h1;
        if (h0Var != null && h0Var.f39117a == i7 && h0Var.f39118b == this.f6235e1 && h0Var.f39119c == this.f6236f1 && h0Var.f39120d == this.f6237g1) {
            return;
        }
        h0 h0Var2 = new h0(i7, this.f6237g1, this.f6235e1, this.f6236f1);
        this.f6238h1 = h0Var2;
        H0.l lVar = this.f6210F0;
        Handler handler = lVar.f3627a;
        if (handler != null) {
            handler.post(new A0.p(15, lVar, h0Var2));
        }
    }

    @Override // J0.p, F0.AbstractC0458e
    public final void s(float f5, float f10) throws C0464k {
        super.s(f5, f10);
        m mVar = this.f6209E0;
        mVar.f6258i = f5;
        mVar.f6260m = 0L;
        mVar.f6263p = -1L;
        mVar.f6261n = -1L;
        mVar.c(false);
    }

    public final void s0(J0.l lVar, int i7) {
        r0();
        A0.b.b("releaseOutputBuffer");
        lVar.n(i7, true);
        A0.b.k();
        this.f6231a1 = SystemClock.elapsedRealtime() * 1000;
        this.f4306y0.getClass();
        this.f6228X0 = 0;
        q0();
    }

    public final void t0(J0.l lVar, int i7, long j) {
        r0();
        A0.b.b("releaseOutputBuffer");
        lVar.i(i7, j);
        A0.b.k();
        this.f6231a1 = SystemClock.elapsedRealtime() * 1000;
        this.f4306y0.getClass();
        this.f6228X0 = 0;
        q0();
    }

    public final boolean u0(J0.n nVar) {
        return A.f7a >= 23 && !this.f6239i1 && !l0(nVar.f4230a) && (!nVar.f4235f || b.b(this.f6208D0));
    }

    public final void v0(J0.l lVar, int i7) {
        A0.b.b("skipVideoBuffer");
        lVar.n(i7, false);
        A0.b.k();
        this.f4306y0.getClass();
    }

    @Override // J0.p
    public final C0460g w(J0.n nVar, C4655q c4655q, C4655q c4655q2) {
        C0460g c0460gB = nVar.b(c4655q, c4655q2);
        f fVar = this.f6214J0;
        int i7 = fVar.f6200a;
        int i9 = c0460gB.f2774e;
        if (c4655q2.f39183q > i7 || c4655q2.f39184r > fVar.f6201b) {
            i9 |= 256;
        }
        if (o0(nVar, c4655q2) > this.f6214J0.f6202c) {
            i9 |= 64;
        }
        int i10 = i9;
        return new C0460g(nVar.f4230a, c4655q, c4655q2, i10 != 0 ? 0 : c0460gB.f2773d, i10);
    }

    public final void w0(int i7) {
        C0459f c0459f = this.f4306y0;
        c0459f.getClass();
        this.f6227W0 += i7;
        int i9 = this.f6228X0 + i7;
        this.f6228X0 = i9;
        c0459f.f2769a = Math.max(i9, c0459f.f2769a);
        int i10 = this.f6212H0;
        if (i10 <= 0 || this.f6227W0 < i10) {
            return;
        }
        p0();
    }

    @Override // J0.p
    public final J0.m x(IllegalStateException illegalStateException, J0.n nVar) {
        Surface surface = this.f6217M0;
        e eVar = new e(illegalStateException, nVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return eVar;
    }

    public final void x0(long j) {
        this.f4306y0.getClass();
        this.f6232b1 += j;
        this.f6233c1++;
    }
}
