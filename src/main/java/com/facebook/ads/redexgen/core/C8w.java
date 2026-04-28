package com.facebook.ads.redexgen.core;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8w, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8w {
    public static String[] A0M = {"T7VAgrMlNjunoCY92EX", "RGUT9owbnhx8phDbzrCYMg", "CVNC8QX", "fBdqcrRV46KfIZmPA23V4p", "8FvZMHzhr", "kMgSgwu", "1eJdCrNjGcKHTUWf60z", "EzFxZEW8JHF4ThmiFQVxs9z"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public short[] A0A;
    public short[] A0B;
    public short[] A0C;
    public final float A0D;
    public final float A0E;
    public final float A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final short[] A0L;

    public C8w(int i7, int i9, float f5, float f10, int i10) {
        this.A0H = i7;
        this.A0G = i9;
        this.A0F = f5;
        this.A0D = f10;
        this.A0E = i7 / i10;
        this.A0K = i7 / 400;
        this.A0I = i7 / 65;
        this.A0J = this.A0I * 2;
        this.A0L = new short[this.A0J];
        this.A0A = new short[this.A0J * i9];
        this.A0B = new short[this.A0J * i9];
        this.A0C = new short[this.A0J * i9];
    }

    private int A00(int i7) {
        int iMin = Math.min(this.A0J, this.A09);
        A0D(this.A0A, i7, iMin);
        int frameCount = this.A09;
        this.A09 = frameCount - iMin;
        return iMin;
    }

    private int A01(short[] sArr, int i7) {
        int minP;
        int maxP;
        int i9 = this.A0H > 4000 ? this.A0H / 4000 : 1;
        int i10 = this.A0G;
        if (A0M[4].length() != 9) {
            throw new RuntimeException();
        }
        A0M[5] = "ihqHcMR";
        if (i10 == 1 && i9 == 1) {
            int i11 = this.A0K;
            int skip = this.A0I;
            minP = A04(sArr, i7, i11, skip);
        } else {
            A0E(sArr, i7, i9);
            short[] sArr2 = this.A0L;
            int i12 = this.A0K / i9;
            int skip2 = this.A0I;
            minP = A04(sArr2, 0, i12, skip2 / i9);
            if (i9 != 1) {
                int minP2 = minP * i9;
                int skip3 = i9 * 4;
                int period = minP2 - skip3;
                int i13 = (i9 * 4) + minP2;
                int skip4 = this.A0K;
                if (period < skip4) {
                    period = this.A0K;
                }
                int skip5 = this.A0I;
                if (i13 > skip5) {
                    i13 = this.A0I;
                }
                int skip6 = this.A0G;
                if (skip6 == 1) {
                    minP = A04(sArr, i7, period, i13);
                } else {
                    A0E(sArr, i7, 1);
                    minP = A04(this.A0L, 0, period, i13);
                }
            }
        }
        int period2 = this.A02;
        int skip7 = this.A01;
        if (A0F(period2, skip7)) {
            maxP = this.A08;
        } else {
            maxP = minP;
        }
        int skip8 = this.A02;
        this.A07 = skip8;
        if (A0M[5].length() != 7) {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[6] = "cTOoGT7MMdDrVmklJ8r";
        strArr[0] = "keLDEQoIXNVpWb6w58r";
        this.A08 = minP;
        return maxP;
    }

    private int A02(short[] sArr, int i7, float f5, int i9) {
        int i10;
        if (f5 < 0.5f) {
            i10 = (int) ((i9 * f5) / (1.0f - f5));
        } else {
            i10 = i9;
            int newFrameCount = (int) ((i9 * ((2.0f * f5) - 1.0f)) / (1.0f - f5));
            this.A09 = newFrameCount;
        }
        int newFrameCount2 = i9 + i10;
        this.A0B = A0G(this.A0B, this.A05, newFrameCount2);
        int i11 = this.A0G * i7;
        short[] sArr2 = this.A0B;
        int i12 = this.A05;
        int newFrameCount3 = this.A0G;
        int i13 = i12 * newFrameCount3;
        int newFrameCount4 = this.A0G;
        System.arraycopy(sArr, i11, sArr2, i13, newFrameCount4 * i9);
        A0C(i10, this.A0G, this.A0B, this.A05 + i9, sArr, i7 + i9, sArr, i7);
        int newFrameCount5 = this.A05;
        this.A05 = newFrameCount5 + i9 + i10;
        return i10;
    }

    private int A03(short[] sArr, int i7, float f5, int i9) {
        int newFrameCount;
        if (f5 >= 2.0f) {
            newFrameCount = (int) (i9 / (f5 - 1.0f));
        } else {
            this.A09 = (int) ((i9 * (2.0f - f5)) / (f5 - 1.0f));
            newFrameCount = i9;
        }
        short[] sArr2 = this.A0B;
        int newFrameCount2 = this.A05;
        this.A0B = A0G(sArr2, newFrameCount2, newFrameCount);
        A0C(newFrameCount, this.A0G, this.A0B, this.A05, sArr, i7, sArr, i7 + i9);
        int newFrameCount3 = this.A05;
        this.A05 = newFrameCount3 + newFrameCount;
        return newFrameCount;
    }

    private int A04(short[] sArr, int i7, int i9, int i10) {
        int i11 = 0;
        int i12 = 255;
        int period = 1;
        int maxDiff = 0;
        int bestPeriod = this.A0G;
        int i13 = i7 * bestPeriod;
        while (i9 <= i10) {
            int diff = 0;
            for (int minDiff = 0; minDiff < i9; minDiff++) {
                int bestPeriod2 = i13 + minDiff;
                short s3 = sArr[bestPeriod2];
                int bestPeriod3 = i13 + i9;
                int worstPeriod = s3 - sArr[bestPeriod3 + minDiff];
                int bestPeriod4 = Math.abs(worstPeriod);
                diff += bestPeriod4;
            }
            int worstPeriod2 = diff * i11;
            int bestPeriod5 = period * i9;
            if (worstPeriod2 < bestPeriod5) {
                period = diff;
                i11 = i9;
            }
            int worstPeriod3 = diff * i12;
            int bestPeriod6 = maxDiff * i9;
            if (worstPeriod3 > bestPeriod6) {
                maxDiff = diff;
                i12 = i9;
            }
            i9++;
        }
        this.A02 = period / i11;
        this.A01 = maxDiff / i12;
        return i11;
    }

    private short A05(short[] sArr, int i7, int i9, int i10) {
        short s3 = sArr[i7];
        short s5 = sArr[this.A0G + i7];
        int leftPosition = this.A03 * i9;
        int i11 = this.A04 * i10;
        int position = (this.A04 + 1) * i10;
        int i12 = position - leftPosition;
        int position2 = position - i11;
        short left = (short) (((i12 * s3) + ((position2 - i12) * s5)) / position2);
        return left;
    }

    private void A06() {
        int i7 = this.A05;
        float f5 = this.A0F / this.A0D;
        float f10 = this.A0E * this.A0D;
        if (f5 > 1.00001d || f5 < 0.99999d) {
            A07(f5);
        } else {
            A0D(this.A0A, 0, this.A00);
            this.A00 = 0;
        }
        if (f10 != 1.0f) {
            A08(f10, i7);
        }
    }

    private void A07(float f5) {
        int frameCount;
        if (this.A00 < this.A0J) {
            return;
        }
        int i7 = this.A00;
        if (A0M[4].length() != 9) {
            throw new RuntimeException();
        }
        A0M[4] = "1EAucAhfj";
        int i9 = 0;
        do {
            int frameCount2 = this.A09;
            if (frameCount2 > 0) {
                int frameCount3 = A00(i9);
                i9 += frameCount3;
            } else {
                int iA01 = A01(this.A0A, i9);
                if (f5 > 1.0d) {
                    int frameCount4 = A03(this.A0A, i9, f5, iA01);
                    i9 += frameCount4 + iA01;
                } else {
                    int iA02 = A02(this.A0A, i9, f5, iA01);
                    int positionFrames = A0M[4].length();
                    if (positionFrames != 9) {
                        i9 += iA02;
                    } else {
                        String[] strArr = A0M;
                        strArr[7] = "LI3iTvxeiLHfC3eQqEyHhGd";
                        strArr[2] = "DQqtHf8";
                        i9 += iA02;
                    }
                }
            }
            frameCount = this.A0J;
        } while (frameCount + i9 <= i7);
        A0B(i9);
    }

    /* JADX WARN: Incorrect condition in loop: B:24:0x0070 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void A08(float r10, int r11) {
        /*
            r9 = this;
            int r0 = r9.A05
            if (r0 != r11) goto L5
            return
        L5:
            int r0 = r9.A0H
            float r0 = (float) r0
            float r0 = r0 / r10
            int r4 = (int) r0
            int r3 = r9.A0H
        Lc:
            r0 = 16384(0x4000, float:2.2959E-41)
            if (r4 > r0) goto L12
            if (r3 <= r0) goto L31
        L12:
            int r4 = r4 / 2
            java.lang.String[] r1 = com.facebook.ads.redexgen.core.C8w.A0M
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 9
            if (r1 == r0) goto L27
        L21:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L27:
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.C8w.A0M
            java.lang.String r1 = "8yLWj9SnB"
            r0 = 4
            r2[r0] = r1
            int r3 = r3 / 2
            goto Lc
        L31:
            r9.A09(r11)
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.C8w.A0M
            r0 = 3
            r1 = r2[r0]
            r0 = 1
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L47
            goto L21
        L47:
            java.lang.String[] r2 = com.facebook.ads.redexgen.core.C8w.A0M
            java.lang.String r1 = "6iwvuS4pXw8rJ8Q1q7RXek"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "P2j6LGlMYimVuvOXYheyMm"
            r0 = 1
            r2[r0] = r1
            r0 = 0
        L54:
            int r1 = r9.A06
            r5 = 1
            int r1 = r1 - r5
            if (r0 >= r1) goto Lae
        L5a:
            int r2 = r9.A04
            int r2 = r2 + r5
            int r2 = r2 * r4
            int r1 = r9.A03
            int r1 = r1 * r3
            if (r2 <= r1) goto L94
            short[] r2 = r9.A0B
            int r1 = r9.A05
            short[] r1 = r9.A0G(r2, r1, r5)
            r9.A0B = r1
            r8 = 0
        L6e:
            int r1 = r9.A0G
            if (r8 >= r1) goto L89
            short[] r7 = r9.A0B
            int r6 = r9.A05
            int r1 = r9.A0G
            int r6 = r6 * r1
            int r6 = r6 + r8
            short[] r2 = r9.A0C
            int r1 = r9.A0G
            int r1 = r1 * r0
            int r1 = r1 + r8
            short r1 = r9.A05(r2, r1, r3, r4)
            r7[r6] = r1
            int r8 = r8 + 1
            goto L6e
        L89:
            int r1 = r9.A03
            int r1 = r1 + r5
            r9.A03 = r1
            int r1 = r9.A05
            int r1 = r1 + r5
            r9.A05 = r1
            goto L5a
        L94:
            int r1 = r9.A04
            int r1 = r1 + r5
            r9.A04 = r1
            int r1 = r9.A04
            if (r1 != r3) goto La9
            r2 = 0
            r9.A04 = r2
            int r1 = r9.A03
            if (r1 != r4) goto Lac
        La4:
            com.facebook.ads.redexgen.core.C3M.A08(r5)
            r9.A03 = r2
        La9:
            int r0 = r0 + 1
            goto L54
        Lac:
            r5 = 0
            goto La4
        Lae:
            int r0 = r9.A06
            int r0 = r0 - r5
            r9.A0A(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C8w.A08(float, int):void");
    }

    private void A09(int i7) {
        int i9 = this.A05 - i7;
        short[] sArr = this.A0C;
        int frameCount = this.A06;
        this.A0C = A0G(sArr, frameCount, i9);
        short[] sArr2 = this.A0B;
        int i10 = this.A0G * i7;
        short[] sArr3 = this.A0C;
        int i11 = this.A06;
        int frameCount2 = this.A0G;
        int i12 = i11 * frameCount2;
        int frameCount3 = this.A0G;
        System.arraycopy(sArr2, i10, sArr3, i12, frameCount3 * i9);
        this.A05 = i7;
        int frameCount4 = this.A06;
        this.A06 = frameCount4 + i9;
    }

    private void A0A(int i7) {
        if (i7 == 0) {
            return;
        }
        System.arraycopy(this.A0C, this.A0G * i7, this.A0C, 0, (this.A06 - i7) * this.A0G);
        this.A06 -= i7;
    }

    private void A0B(int i7) {
        int i9 = this.A00 - i7;
        System.arraycopy(this.A0A, this.A0G * i7, this.A0A, 0, this.A0G * i9);
        this.A00 = i9;
    }

    public static void A0C(int i7, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = (i10 * i9) + i13;
            int t10 = (i12 * i9) + i13;
            int d9 = (i11 * i9) + i13;
            for (int u10 = 0; u10 < i7; u10++) {
                int i15 = i7 - u10;
                int o9 = sArr2[d9] * i15;
                int i16 = sArr3[t10] * u10;
                sArr[i14] = (short) ((o9 + i16) / i7);
                i14 += i9;
                d9 += i9;
                t10 += i9;
            }
        }
    }

    private void A0D(short[] sArr, int i7, int i9) {
        this.A0B = A0G(this.A0B, this.A05, i9);
        System.arraycopy(sArr, this.A0G * i7, this.A0B, this.A05 * this.A0G, this.A0G * i9);
        this.A05 += i9;
    }

    private void A0E(short[] sArr, int i7, int i9) {
        int i10 = this.A0J / i9;
        int value = this.A0G * i9;
        int frameCount = this.A0G;
        int i11 = i7 * frameCount;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            for (int samplesPerValue = 0; samplesPerValue < value; samplesPerValue++) {
                int frameCount2 = i12 * value;
                i13 += sArr[frameCount2 + i11 + samplesPerValue];
            }
            int i14 = i13 / value;
            String[] strArr = A0M;
            String str = strArr[6];
            String str2 = strArr[0];
            int samplesPerValue2 = str.length();
            int frameCount3 = str2.length();
            if (samplesPerValue2 != frameCount3) {
                throw new RuntimeException();
            }
            A0M[4] = "fFYg0yxzP";
            this.A0L[i12] = (short) i14;
        }
    }

    private boolean A0F(int i7, int i9) {
        if (i7 == 0 || this.A08 == 0 || i9 > i7 * 3 || i7 * 2 <= this.A07 * 3) {
            return false;
        }
        return true;
    }

    private short[] A0G(short[] sArr, int i7, int i9) {
        int length = sArr.length / this.A0G;
        if (i7 + i9 <= length) {
            return sArr;
        }
        int currentCapacityFrames = length * 3;
        int newCapacityFrames = (currentCapacityFrames / 2) + i9;
        int currentCapacityFrames2 = this.A0G;
        return Arrays.copyOf(sArr, currentCapacityFrames2 * newCapacityFrames);
    }

    public final int A0H() {
        return this.A05 * this.A0G * 2;
    }

    public final int A0I() {
        return this.A00 * this.A0G * 2;
    }

    public final void A0J() {
        this.A00 = 0;
        this.A05 = 0;
        this.A06 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A09 = 0;
        this.A08 = 0;
        this.A07 = 0;
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0K() {
        int i7 = this.A00;
        float f5 = this.A0F / this.A0D;
        float r7 = this.A0E * this.A0D;
        int i9 = this.A05;
        float s3 = i7;
        int remainingFrameCount = this.A06;
        int i10 = i9 + ((int) ((((s3 / f5) + remainingFrameCount) / r7) + 0.5f));
        short[] sArr = this.A0A;
        int i11 = this.A00;
        int remainingFrameCount2 = this.A0J;
        this.A0A = A0G(sArr, i11, (remainingFrameCount2 * 2) + i7);
        int expectedOutputFrames = 0;
        while (true) {
            int remainingFrameCount3 = this.A0J;
            int i12 = remainingFrameCount3 * 2;
            int remainingFrameCount4 = this.A0G;
            if (expectedOutputFrames >= i12 * remainingFrameCount4) {
                break;
            }
            short[] sArr2 = this.A0A;
            int remainingFrameCount5 = this.A0G;
            sArr2[(remainingFrameCount5 * i7) + expectedOutputFrames] = 0;
            expectedOutputFrames++;
        }
        int i13 = this.A00;
        int remainingFrameCount6 = this.A0J;
        this.A00 = i13 + (remainingFrameCount6 * 2);
        A06();
        int remainingFrameCount7 = this.A05;
        if (remainingFrameCount7 > i10) {
            this.A05 = i10;
        }
        this.A00 = 0;
        this.A09 = 0;
        this.A06 = 0;
    }

    public final void A0L(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.A0G, this.A05);
        short[] sArr = this.A0B;
        int framesToRead = this.A0G;
        shortBuffer.put(sArr, 0, framesToRead * iMin);
        int framesToRead2 = this.A05;
        this.A05 = framesToRead2 - iMin;
        short[] sArr2 = this.A0B;
        int i7 = this.A0G * iMin;
        short[] sArr3 = this.A0B;
        int i9 = this.A05;
        int framesToRead3 = this.A0G;
        System.arraycopy(sArr2, i7, sArr3, 0, i9 * framesToRead3);
    }

    public final void A0M(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining() / this.A0G;
        int framesToWrite = this.A0G;
        int i7 = framesToWrite * iRemaining * 2;
        short[] sArr = this.A0A;
        int framesToWrite2 = this.A00;
        this.A0A = A0G(sArr, framesToWrite2, iRemaining);
        short[] sArr2 = this.A0A;
        int bytesToWrite = this.A00;
        int framesToWrite3 = this.A0G;
        int bytesToWrite2 = bytesToWrite * framesToWrite3;
        int framesToWrite4 = i7 / 2;
        shortBuffer.get(sArr2, bytesToWrite2, framesToWrite4);
        int framesToWrite5 = this.A00;
        this.A00 = framesToWrite5 + iRemaining;
        A06();
    }
}
