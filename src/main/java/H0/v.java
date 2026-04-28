package H0;

import Ja.AbstractC0495b;
import Ja.AbstractC0498e;
import Ja.AbstractC0509p;
import Ja.C0500g;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.jvm.internal.ByteCompanionObject;
import y0.C4641c;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3691i;

    public v(InputStream inputStream) {
        this.f3688f = Integer.MAX_VALUE;
        this.f3690h = new byte[4096];
        this.f3683a = 0;
        this.f3685c = 0;
        this.f3687e = 0;
        this.f3691i = inputStream;
    }

    public AudioTrack a(boolean z3, C4641c c4641c, int i7) {
        int i9 = this.f3684b;
        try {
            AudioTrack audioTrackC = c(z3, c4641c, i7);
            int state = audioTrackC.getState();
            if (state == 1) {
                return audioTrackC;
            }
            try {
                audioTrackC.release();
            } catch (Exception unused) {
            }
            throw new n(state, this.f3686d, this.f3687e, this.f3689g, (C4655q) this.f3690h, i9 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            throw new n(0, this.f3686d, this.f3687e, this.f3689g, (C4655q) this.f3690h, i9 == 1, e2);
        }
    }

    public void b(int i7) throws Ja.q {
        if (this.f3686d != i7) {
            throw new Ja.q("Protocol message end-group tag did not match expected tag.");
        }
    }

    public AudioTrack c(boolean z3, C4641c c4641c, int i7) {
        int i9 = A0.A.f7a;
        int i10 = this.f3688f;
        int i11 = this.f3687e;
        int i12 = this.f3686d;
        if (i9 >= 29) {
            return new AudioTrack.Builder().setAudioAttributes(z3 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c4641c.a()).setAudioFormat(A.e(i12, i11, i10)).setTransferMode(1).setBufferSizeInBytes(this.f3689g).setSessionId(i7).setOffloadedPlayback(this.f3684b == 1).build();
        }
        if (i9 >= 21) {
            return new AudioTrack(z3 ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c4641c.a(), A.e(i12, i11, i10), this.f3689g, 1, i7);
        }
        int iQ = A0.A.q(c4641c.f39058c);
        if (i7 == 0) {
            return new AudioTrack(iQ, this.f3686d, this.f3687e, this.f3688f, this.f3689g, 1);
        }
        return new AudioTrack(iQ, this.f3686d, this.f3687e, this.f3688f, this.f3689g, 1, i7);
    }

    public int d() {
        int i7 = this.f3688f;
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7 - (this.f3687e + this.f3685c);
    }

    public int e(long j) {
        int i7;
        int i9 = this.f3688f;
        switch (i9) {
            case 5:
                i7 = DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START;
                break;
            case 6:
            case 18:
                i7 = 768000;
                break;
            case 7:
                i7 = 192000;
                break;
            case 8:
                i7 = 2250000;
                break;
            case 9:
                i7 = TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN;
                break;
            case 10:
                i7 = DefaultOggSeeker.MATCH_BYTE_RANGE;
                break;
            case 11:
                i7 = 16000;
                break;
            case 12:
                i7 = 7000;
                break;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                i7 = 3062500;
                break;
            case 15:
                i7 = 8000;
                break;
            case 16:
                i7 = 256000;
                break;
            case 17:
                i7 = 336000;
                break;
        }
        if (i9 == 5) {
            i7 *= 2;
        }
        return (int) ((j * ((long) i7)) / 1000000);
    }

    public void f(int i7) {
        this.f3688f = i7;
        r();
    }

    public int g(int i7) throws Ja.q {
        if (i7 < 0) {
            throw new Ja.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i9 = this.f3687e + this.f3685c + i7;
        int i10 = this.f3688f;
        if (i9 > i10) {
            throw Ja.q.a();
        }
        this.f3688f = i9;
        r();
        return i10;
    }

    public Ja.u h() {
        int iN = n();
        int i7 = this.f3683a;
        int i9 = this.f3685c;
        if (iN > i7 - i9 || iN <= 0) {
            return iN == 0 ? AbstractC0498e.f4544a : new Ja.u(k(iN));
        }
        byte[] bArr = new byte[iN];
        System.arraycopy((byte[]) this.f3690h, i9, bArr, 0, iN);
        Ja.u uVar = new Ja.u(bArr);
        this.f3685c += iN;
        return uVar;
    }

    public int i() {
        return n();
    }

    public AbstractC0495b j(Ja.w wVar, C0500g c0500g) throws Ja.q {
        int iN = n();
        if (this.f3689g >= 64) {
            throw new Ja.q("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iG = g(iN);
        this.f3689g++;
        AbstractC0495b abstractC0495b = (AbstractC0495b) wVar.a(this, c0500g);
        b(0);
        this.f3689g--;
        f(iG);
        return abstractC0495b;
    }

    public byte[] k(int i7) throws IOException {
        if (i7 <= 0) {
            if (i7 == 0) {
                return AbstractC0509p.f4564a;
            }
            throw new Ja.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i9 = this.f3687e;
        int i10 = this.f3685c;
        int i11 = i9 + i10 + i7;
        int i12 = this.f3688f;
        if (i11 > i12) {
            u((i12 - i9) - i10);
            throw Ja.q.a();
        }
        byte[] bArr = (byte[]) this.f3690h;
        if (i7 < 4096) {
            byte[] bArr2 = new byte[i7];
            int i13 = this.f3683a - i10;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            this.f3685c = this.f3683a;
            int i14 = i7 - i13;
            if (i14 > 0) {
                s(i14);
            }
            System.arraycopy(bArr, 0, bArr2, i13, i14);
            this.f3685c = i14;
            return bArr2;
        }
        int i15 = this.f3683a;
        this.f3687e = i9 + i15;
        this.f3685c = 0;
        this.f3683a = 0;
        int length = i15 - i10;
        int i16 = i7 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i16 > 0) {
            int iMin = Math.min(i16, 4096);
            byte[] bArr3 = new byte[iMin];
            int i17 = 0;
            while (i17 < iMin) {
                int i18 = ((InputStream) this.f3691i).read(bArr3, i17, iMin - i17);
                if (i18 == -1) {
                    throw Ja.q.a();
                }
                this.f3687e += i18;
                i17 += i18;
            }
            i16 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i7];
        System.arraycopy(bArr, i10, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    public int l() throws Ja.q {
        int i7 = this.f3685c;
        if (this.f3683a - i7 < 4) {
            s(4);
            i7 = this.f3685c;
        }
        this.f3685c = i7 + 4;
        byte[] bArr = (byte[]) this.f3690h;
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    public long m() throws Ja.q {
        int i7 = this.f3685c;
        if (this.f3683a - i7 < 8) {
            s(8);
            i7 = this.f3685c;
        }
        this.f3685c = i7 + 8;
        byte[] bArr = (byte[]) this.f3690h;
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    public int n() {
        int i7;
        int i9 = this.f3685c;
        int i10 = this.f3683a;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = (byte[]) this.f3690h;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.f3685c = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                long j = i13;
                if (j < 0) {
                    i7 = (int) ((-128) ^ j);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    long j9 = i15;
                    if (j9 >= 0) {
                        i7 = (int) (16256 ^ j9);
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        long j10 = i17;
                        if (j10 < 0) {
                            i7 = (int) ((-2080896) ^ j10);
                        } else {
                            i14 = i9 + 5;
                            byte b10 = bArr[i16];
                            int i18 = (int) (((long) (i17 ^ (b10 << 28))) ^ 266354560);
                            if (b10 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i7 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i18;
                            }
                            i7 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.f3685c = i12;
                return i7;
            }
        }
        return (int) p();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long o() {
        /*
            r12 = this;
            int r0 = r12.f3685c
            int r1 = r12.f3683a
            if (r1 != r0) goto L8
            goto Lba
        L8:
            int r2 = r0 + 1
            java.lang.Object r3 = r12.f3690h
            byte[] r3 = (byte[]) r3
            r4 = r3[r0]
            if (r4 < 0) goto L16
            r12.f3685c = r2
            long r0 = (long) r4
            return r0
        L16:
            int r1 = r1 - r2
            r5 = 9
            if (r1 >= r5) goto L1d
            goto Lba
        L1d:
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r2 = r2 ^ r4
            long r4 = (long) r2
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L30
            r2 = -128(0xffffffffffffff80, double:NaN)
        L2d:
            long r2 = r2 ^ r4
            goto Lc3
        L30:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            long r8 = (long) r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L44
            r0 = 16256(0x3f80, double:8.0315E-320)
        L3e:
            long r0 = r0 ^ r4
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lc3
        L44:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            long r8 = (long) r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L54
            r2 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L2d
        L54:
            int r2 = r0 + 5
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 28
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L65
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
            goto L3e
        L65:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L78
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
            goto L2d
        L78:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L8b
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L3e
        L8b:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L9e
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L2d
        L9e:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lc1
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lbf
        Lba:
            long r0 = r12.p()
            return r0
        Lbf:
            r2 = r4
            goto Lc3
        Lc1:
            r1 = r2
            goto Lbf
        Lc3:
            r12.f3685c = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.v.o():long");
    }

    public long p() throws Ja.q {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            if (this.f3685c == this.f3683a) {
                s(1);
            }
            int i9 = this.f3685c;
            this.f3685c = i9 + 1;
            byte b8 = ((byte[]) this.f3690h)[i9];
            j |= ((long) (b8 & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((b8 & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new Ja.q("CodedInputStream encountered a malformed varint.");
    }

    public int q() throws Ja.q {
        if (this.f3685c == this.f3683a && !v(1)) {
            this.f3686d = 0;
            return 0;
        }
        int iN = n();
        this.f3686d = iN;
        if ((iN >>> 3) != 0) {
            return iN;
        }
        throw new Ja.q("Protocol message contained an invalid tag (zero).");
    }

    public void r() {
        int i7 = this.f3683a + this.f3684b;
        this.f3683a = i7;
        int i9 = this.f3687e + i7;
        int i10 = this.f3688f;
        if (i9 <= i10) {
            this.f3684b = 0;
            return;
        }
        int i11 = i9 - i10;
        this.f3684b = i11;
        this.f3683a = i7 - i11;
    }

    public void s(int i7) throws Ja.q {
        if (!v(i7)) {
            throw Ja.q.a();
        }
    }

    public boolean t(int i7, A0.x xVar) throws IOException {
        int iQ;
        int i9 = i7 & 7;
        if (i9 == 0) {
            long jO = o();
            xVar.B(i7);
            xVar.C(jO);
            return true;
        }
        if (i9 == 1) {
            long jM = m();
            xVar.B(i7);
            xVar.A(jM);
            return true;
        }
        if (i9 == 2) {
            Ja.u uVarH = h();
            xVar.B(i7);
            xVar.B(uVarH.size());
            xVar.x(uVarH);
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw new Ja.q("Protocol message tag had invalid wire type.");
            }
            int iL = l();
            xVar.B(i7);
            xVar.z(iL);
            return true;
        }
        xVar.B(i7);
        do {
            iQ = q();
            if (iQ == 0) {
                break;
            }
        } while (t(iQ, xVar));
        int i10 = ((i7 >>> 3) << 3) | 4;
        b(i10);
        xVar.B(i10);
        return true;
    }

    public void u(int i7) throws Ja.q {
        int i9 = this.f3683a;
        int i10 = this.f3685c;
        int i11 = i9 - i10;
        if (i7 <= i11 && i7 >= 0) {
            this.f3685c = i10 + i7;
            return;
        }
        if (i7 < 0) {
            throw new Ja.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i12 = this.f3687e;
        int i13 = i12 + i10 + i7;
        int i14 = this.f3688f;
        if (i13 > i14) {
            u((i14 - i12) - i10);
            throw Ja.q.a();
        }
        this.f3685c = i9;
        s(1);
        while (true) {
            int i15 = i7 - i11;
            int i16 = this.f3683a;
            if (i15 <= i16) {
                this.f3685c = i15;
                return;
            } else {
                i11 += i16;
                this.f3685c = i16;
                s(1);
            }
        }
    }

    public boolean v(int i7) throws IOException {
        InputStream inputStream;
        int i9 = this.f3685c;
        int i10 = i9 + i7;
        int i11 = this.f3683a;
        if (i10 <= i11) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i7);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f3687e + i9 + i7 <= this.f3688f && (inputStream = (InputStream) this.f3691i) != null) {
            byte[] bArr = (byte[]) this.f3690h;
            if (i9 > 0) {
                if (i11 > i9) {
                    System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
                }
                this.f3687e += i9;
                this.f3683a -= i9;
                this.f3685c = 0;
            }
            int i12 = this.f3683a;
            int i13 = inputStream.read(bArr, i12, bArr.length - i12);
            if (i13 == 0 || i13 < -1 || i13 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i13);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i13 > 0) {
                this.f3683a += i13;
                if ((this.f3687e + i7) - 67108864 > 0) {
                    throw new Ja.q("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                r();
                if (this.f3683a >= i7) {
                    return true;
                }
                return v(i7);
            }
        }
        return false;
    }

    public v(C4655q c4655q, int i7, int i9, int i10, int i11, int i12, int i13, boolean z3, InterfaceC0484e[] interfaceC0484eArr) {
        int iJ;
        this.f3690h = c4655q;
        this.f3683a = i7;
        this.f3684b = i9;
        this.f3685c = i10;
        this.f3686d = i11;
        this.f3687e = i12;
        this.f3688f = i13;
        this.f3691i = interfaceC0484eArr;
        if (i9 == 0) {
            float f5 = z3 ? 8.0f : 1.0f;
            int minBufferSize = AudioTrack.getMinBufferSize(i11, i12, i13);
            A0.b.g(minBufferSize != -2);
            iJ = A0.A.j(minBufferSize * 4, ((int) ((250000 * ((long) i11)) / 1000000)) * i10, Math.max(minBufferSize, ((int) ((750000 * ((long) i11)) / 1000000)) * i10));
            if (f5 != 1.0f) {
                iJ = Math.round(iJ * f5);
            }
        } else if (i9 == 1) {
            iJ = e(50000000L);
        } else if (i9 == 2) {
            iJ = e(250000L);
        } else {
            throw new IllegalStateException();
        }
        this.f3689g = iJ;
    }
}
