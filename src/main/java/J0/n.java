package J0;

import A0.A;
import F0.C0460g;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.texturerender.TextureRenderKeys;
import m.AbstractC3879d;
import y0.AbstractC4653o;
import y0.C4655q;
import y0.G;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f4233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4236g;

    public n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z3, boolean z7) {
        str.getClass();
        this.f4230a = str;
        this.f4231b = str2;
        this.f4232c = str3;
        this.f4233d = codecCapabilities;
        this.f4234e = z3;
        this.f4235f = z7;
        this.f4236g = "video".equals(G.d(str2));
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i7, int i9, double d9) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(A.g(i7, widthAlignment) * widthAlignment, A.g(i9, heightAlignment) * heightAlignment);
        int i10 = point.x;
        int i11 = point.y;
        return (d9 == -1.0d || d9 < 1.0d) ? videoCapabilities.isSizeSupported(i10, i11) : videoCapabilities.areSizeAndRateSupported(i10, i11, Math.floor(d9));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static J0.n g(java.lang.String r7, java.lang.String r8, java.lang.String r9, android.media.MediaCodecInfo.CodecCapabilities r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        /*
            J0.n r11 = new J0.n
            r12 = 0
            r13 = 1
            if (r10 == 0) goto L3d
            int r0 = A0.A.f7a
            r1 = 19
            if (r0 < r1) goto L3d
            java.lang.String r1 = "adaptive-playback"
            boolean r1 = r10.isFeatureSupported(r1)
            if (r1 == 0) goto L3d
            r1 = 22
            if (r0 > r1) goto L3b
            java.lang.String r0 = A0.A.f10d
            java.lang.String r1 = "ODROID-XU3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L2a
            java.lang.String r1 = "Nexus 10"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3b
        L2a:
            java.lang.String r0 = "OMX.Exynos.AVC.Decoder"
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto L3d
            java.lang.String r0 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r5 = r13
            goto L3e
        L3d:
            r5 = r12
        L3e:
            r0 = 21
            if (r10 == 0) goto L4c
            int r1 = A0.A.f7a
            if (r1 < r0) goto L4c
            java.lang.String r1 = "tunneled-playback"
            boolean r1 = r10.isFeatureSupported(r1)
        L4c:
            if (r14 != 0) goto L5f
            if (r10 == 0) goto L5d
            int r14 = A0.A.f7a
            if (r14 < r0) goto L5d
            java.lang.String r14 = "secure-playback"
            boolean r14 = r10.isFeatureSupported(r14)
            if (r14 == 0) goto L5d
            goto L5f
        L5d:
            r6 = r12
            goto L60
        L5f:
            r6 = r13
        L60:
            r0 = r11
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.n.g(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):J0.n");
    }

    public final C0460g b(C4655q c4655q, C4655q c4655q2) {
        int i7 = !A.a(c4655q.f39178l, c4655q2.f39178l) ? 8 : 0;
        if (this.f4236g) {
            if (c4655q.f39186t != c4655q2.f39186t) {
                i7 |= 1024;
            }
            if (!this.f4234e && (c4655q.f39183q != c4655q2.f39183q || c4655q.f39184r != c4655q2.f39184r)) {
                i7 |= 512;
            }
            if (!A.a(c4655q.f39190x, c4655q2.f39190x)) {
                i7 |= 2048;
            }
            if (A.f10d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f4230a) && !c4655q.c(c4655q2)) {
                i7 |= 2;
            }
            if (i7 == 0) {
                return new C0460g(this.f4230a, c4655q, c4655q2, c4655q.c(c4655q2) ? 3 : 2, 0);
            }
        } else {
            if (c4655q.f39191y != c4655q2.f39191y) {
                i7 |= 4096;
            }
            if (c4655q.f39192z != c4655q2.f39192z) {
                i7 |= 8192;
            }
            if (c4655q.f39163A != c4655q2.f39163A) {
                i7 |= 16384;
            }
            String str = this.f4231b;
            if (i7 == 0 && MimeTypes.AUDIO_AAC.equals(str)) {
                Pair pairC = w.c(c4655q);
                Pair pairC2 = w.c(c4655q2);
                if (pairC != null && pairC2 != null) {
                    int iIntValue = ((Integer) pairC.first).intValue();
                    int iIntValue2 = ((Integer) pairC2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C0460g(this.f4230a, c4655q, c4655q2, 3, 0);
                    }
                }
            }
            if (!c4655q.c(c4655q2)) {
                i7 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(str)) {
                i7 |= 2;
            }
            if (i7 == 0) {
                return new C0460g(this.f4230a, c4655q, c4655q2, 1, 0);
            }
        }
        return new C0460g(this.f4230a, c4655q, c4655q2, 0, i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x047e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(y0.C4655q r23) {
        /*
            Method dump skipped, instruction units count: 1153
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.n.c(y0.q):boolean");
    }

    public final boolean d(C4655q c4655q) {
        if (this.f4236g) {
            return this.f4234e;
        }
        Pair pairC = w.c(c4655q);
        return pairC != null && ((Integer) pairC.first).intValue() == 42;
    }

    public final boolean e(int i7, int i9, double d9) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4233d;
        if (codecCapabilities == null) {
            f("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            f("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i7, i9, d9)) {
            return true;
        }
        if (i7 < i9) {
            String str = this.f4230a;
            if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(A.f8b)) && a(videoCapabilities, i9, i7, d9)) {
                StringBuilder sb2 = new StringBuilder(69);
                sb2.append("sizeAndRate.rotated, ");
                sb2.append(i7);
                sb2.append(TextureRenderKeys.KEY_IS_X);
                sb2.append(i9);
                sb2.append(TextureRenderKeys.KEY_IS_X);
                sb2.append(d9);
                String string = sb2.toString();
                String str2 = A.f11e;
                int iG = AbstractC3879d.g(AbstractC3879d.g(25, string), str);
                String str3 = this.f4231b;
                StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(iG, str3), str2), "AssumedSupport [", string, "] [", str);
                AbstractC3879d.w(sbB, ", ", str3, "] [", str2);
                sbB.append("]");
                Log.d(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sbB.toString());
                return true;
            }
        }
        StringBuilder sb3 = new StringBuilder(69);
        sb3.append("sizeAndRate.support, ");
        sb3.append(i7);
        sb3.append(TextureRenderKeys.KEY_IS_X);
        sb3.append(i9);
        sb3.append(TextureRenderKeys.KEY_IS_X);
        sb3.append(d9);
        f(sb3.toString());
        return false;
    }

    public final void f(String str) {
        String str2 = A.f11e;
        int iG = AbstractC3879d.g(20, str);
        String str3 = this.f4230a;
        int iG2 = AbstractC3879d.g(iG, str3);
        String str4 = this.f4231b;
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(iG2, str4), str2), "NoSupport [", str, "] [", str3);
        AbstractC3879d.w(sbB, ", ", str4, "] [", str2);
        sbB.append("]");
        Log.d(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, sbB.toString());
    }

    public final String toString() {
        return this.f4230a;
    }
}
