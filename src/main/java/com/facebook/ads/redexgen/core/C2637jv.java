package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2637jv implements GX {
    public static byte[] A0C;
    public static String[] A0D = {"Jp9jYTsvX0byW8PsTh8WCsi4kS5THTDZ", "u9JmQf2RUpXkbwKGcH1ldYLO1OaAnoG0", "zVRI5h7vLNN08I5W1BFePAuDidXDjkLB", "GupX0AjjIH906l5opBlPCY0Mrv7mkKOY", "YLyM9aD6SKjNKerJ1EloHyT", "oAaNr5RuznTKLecZmpLN", "Q5WjYzMQ2NaCiwYPtyRn68zXUmvTXGHf", "bi8dQH0GL9bk2fQxVP7KQMQdOg6RbrhP"};
    public static final InterfaceC1535Gb A0E;
    public int A00;
    public long A01;
    public long A02;
    public GY A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final int A07;
    public final C4I A08;
    public final C4J A09;
    public final C4J A0A;
    public final C2636ju A0B;

    public static String A03(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0C = new byte[]{39, 11, 6, 12, 5, 24, 7, 15, 14, 74, 43, 46, 62, 57, 74, 25, 30, 24, 15, 11, 7};
    }

    static {
        A04();
        A0E = new InterfaceC1535Gb() { // from class: com.facebook.ads.redexgen.X.jw
            @Override // com.facebook.ads.redexgen.core.InterfaceC1535Gb
            public final GX[] A5F() {
                return C2637jv.A07();
            }

            @Override // com.facebook.ads.redexgen.core.InterfaceC1535Gb
            public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
                return AbstractC1534Ga.A01(this, uri, map);
            }
        };
    }

    public C2637jv() {
        this(0);
    }

    public C2637jv(int i7) {
        this.A07 = (i7 & 2) != 0 ? i7 | 1 : i7;
        this.A0B = new C2636ju(true);
        this.A09 = new C4J(2048);
        this.A00 = -1;
        this.A01 = -1L;
        this.A0A = new C4J(10);
        this.A08 = new C4I(this.A0A.A0l());
    }

    public static int A00(int i7, long j) {
        return (int) (((((long) i7) * 8) * 1000000) / j);
    }

    private int A01(InterfaceC2715lN interfaceC2715lN) throws IOException {
        int i7 = 0;
        while (true) {
            interfaceC2715lN.AG9(this.A0A.A0l(), 0, 10);
            this.A0A.A0f(0);
            if (this.A0A.A0K() != 4801587) {
                break;
            }
            this.A0A.A0g(3);
            int length = this.A0A.A0H();
            int firstFramePosition = length + 10;
            i7 += firstFramePosition;
            interfaceC2715lN.A3z(length);
        }
        interfaceC2715lN.AI1();
        interfaceC2715lN.A3z(i7);
        if (this.A01 == -1) {
            this.A01 = i7;
        }
        return i7;
    }

    private C2719lS A02(long j, boolean z3) {
        return new C2719lS(j, this.A01, A00(this.A00, this.A0B.A0J()), this.A00, z3);
    }

    @RequiresNonNull({"extractorOutput"})
    private void A05(long j, boolean z3) {
        if (this.A05) {
            return;
        }
        boolean z7 = (this.A07 & 1) != 0 && this.A00 > 0;
        String[] strArr = A0D;
        if (strArr[2].charAt(14) != strArr[3].charAt(14)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[0] = "wRCLGMQDqXZHrYOEljE7cvu367IJP6qz";
        strArr2[1] = "FofxBB8LpAk5nYyyotl0uMBanfu6Lq1A";
        if (z7 && this.A0B.A0J() == -9223372036854775807L && !z3) {
            return;
        }
        if (!z7 || this.A0B.A0J() == -9223372036854775807L) {
            this.A03.AIN(new C2710lI(-9223372036854775807L));
        } else {
            this.A03.AIN(A02(j, (this.A07 & 2) != 0));
        }
        this.A05 = true;
    }

    private void A06(InterfaceC2715lN interfaceC2715lN) throws IOException {
        if (this.A04) {
            return;
        }
        this.A00 = -1;
        interfaceC2715lN.AI1();
        if (interfaceC2715lN.A8f() == 0) {
            A01(interfaceC2715lN);
        }
        int currentFrameSize = 0;
        long j = 0;
        while (true) {
            try {
                if (!interfaceC2715lN.AGA(this.A0A.A0l(), 0, 2, true)) {
                    break;
                }
                this.A0A.A0f(0);
                if (C2636ju.A0F(this.A0A.A0M())) {
                    if (!interfaceC2715lN.AGA(this.A0A.A0l(), 0, 4, true)) {
                        break;
                    }
                    this.A08.A08(14);
                    int iA04 = this.A08.A04(13);
                    int numValidFrames = A0D[7].charAt(7);
                    if (numValidFrames != 114) {
                        A0D[4] = "EiGF";
                        if (iA04 > 6) {
                            j += (long) iA04;
                            currentFrameSize++;
                            if (currentFrameSize == 1000 || !interfaceC2715lN.A40(iA04 - 6, true)) {
                                break;
                            }
                        } else {
                            this.A04 = true;
                            throw C11942i.A01(A03(0, 21, 88), null);
                        }
                    } else {
                        throw new RuntimeException();
                    }
                } else {
                    currentFrameSize = 0;
                    break;
                }
            } catch (EOFException unused) {
            }
        }
        interfaceC2715lN.AI1();
        if (currentFrameSize > 0) {
            this.A00 = (int) (j / ((long) currentFrameSize));
        } else {
            this.A00 = -1;
        }
        this.A04 = true;
    }

    public static /* synthetic */ GX[] A07() {
        return new GX[]{new C2637jv()};
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final void AA4(GY gy) {
        this.A03 = gy;
        this.A0B.A5U(gy, new C1641Ke(0, 1));
        gy.A6G();
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final int AGb(InterfaceC2715lN interfaceC2715lN, C1553Gt c1553Gt) throws IOException {
        C3M.A02(this.A03);
        long jA8G = interfaceC2715lN.A8G();
        if (((this.A07 & 2) == 0 && ((this.A07 & 1) == 0 || jA8G == -1)) ? false : true) {
            A06(interfaceC2715lN);
        }
        int bytesRead = interfaceC2715lN.read(this.A09.A0l(), 0, 2048);
        boolean z3 = bytesRead == -1;
        A05(jA8G, z3);
        if (z3) {
            return -1;
        }
        this.A09.A0f(0);
        this.A09.A0e(bytesRead);
        if (!this.A06) {
            this.A0B.AG6(this.A02, 4);
            this.A06 = true;
        }
        this.A0B.A52(this.A09);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final void AGr() {
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final void AIM(long j, long j9) {
        this.A06 = false;
        this.A0B.AIL();
        this.A02 = j9;
    }

    @Override // com.facebook.ads.redexgen.core.GX
    public final boolean AJL(InterfaceC2715lN interfaceC2715lN) throws IOException {
        int headerPosition;
        int iA01 = A01(interfaceC2715lN);
        int i7 = iA01;
        int frameSize = 0;
        int syncBytes = 0;
        do {
            interfaceC2715lN.AG9(this.A0A.A0l(), 0, 2);
            this.A0A.A0f(0);
            int startPosition = this.A0A.A0M();
            if (!C2636ju.A0F(startPosition)) {
                syncBytes = 0;
                frameSize = 0;
                i7++;
                interfaceC2715lN.AI1();
                interfaceC2715lN.A3z(i7);
            } else {
                syncBytes++;
                String[] strArr = A0D;
                String str = strArr[2];
                String str2 = strArr[3];
                int headerPosition2 = str.charAt(14);
                int startPosition2 = str2.charAt(14);
                if (headerPosition2 != startPosition2) {
                    throw new RuntimeException();
                }
                A0D[7] = "vlF0iwwjiK26GT4HTqGcAOiXXpcsHbpg";
                if (syncBytes >= 4 && frameSize > 188) {
                    return true;
                }
                interfaceC2715lN.AG9(this.A0A.A0l(), 0, 4);
                this.A08.A08(14);
                C4I c4i = this.A08;
                int headerPosition3 = A0D[5].length();
                if (headerPosition3 == 4) {
                    throw new RuntimeException();
                }
                A0D[4] = "LrBCAcAc8FKB1NeW";
                int headerPosition4 = c4i.A04(13);
                if (headerPosition4 <= 6) {
                    syncBytes = 0;
                    frameSize = 0;
                    i7++;
                    interfaceC2715lN.AI1();
                    interfaceC2715lN.A3z(i7);
                } else {
                    int startPosition3 = headerPosition4 - 6;
                    interfaceC2715lN.A3z(startPosition3);
                    frameSize += headerPosition4;
                }
            }
            headerPosition = i7 - iA01;
        } while (headerPosition < 8192);
        return false;
    }
}
