package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1584Hz {
    public static String[] A0B = {"nEg82cXZVYZFfZdDmhKyBuPXw98CjCqr", "lWWNRS3KueXb9Tbf73wyUq3w1CVt7zYo", "9i1TifP67Pthfk8s9WN", "2Mfz8aUpVuODbM0LRRY7IzxNE33rrKDp", "lWmgQQDKaNBy8Pu2POQEfpeN2vAsVVBR", "WAUg7lL5KFyy4cAmNpLa1cxU0cT6TIeS", "jMg6XDLnbUHNrmDX3ZR", "RwGxvdCbKX59SF6mGNLLwZG43nCYkk8W"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final List<C1583Hy> A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C1584Hz A02(C4J c4j) {
        long jA0Q = c4j.A0Q();
        boolean z3 = (c4j.A0I() & 128) != 0;
        boolean z7 = false;
        boolean z10 = false;
        ArrayList arrayList = new ArrayList();
        int iA0M = 0;
        int iA0I = 0;
        int iA0I2 = 0;
        boolean z11 = false;
        long jA0Q2 = -9223372036854775807L;
        if (!z3) {
            int iA0I3 = c4j.A0I();
            z7 = (iA0I3 & 128) != 0;
            z10 = (iA0I3 & 64) != 0;
            if (A0B[3].charAt(19) != '7') {
                throw new RuntimeException();
            }
            String[] strArr = A0B;
            strArr[0] = "nLO0WJRxYuU9qthfzcYyP1P8ccIGaxOi";
            strArr[1] = "OIpoqKTSq2Ia2FsBUXzy5KxMNemzaoxr";
            boolean z12 = (iA0I3 & 32) != 0;
            jA0Q = z10 ? c4j.A0Q() : -9223372036854775807L;
            if (!z10) {
                int iA0I4 = c4j.A0I();
                arrayList = new ArrayList(iA0I4);
                for (int i7 = 0; i7 < iA0I4; i7++) {
                    arrayList.add(new C1583Hy(c4j.A0I(), c4j.A0Q(), null));
                }
                if (A0B[3].charAt(19) == '7') {
                    A0B[4] = "ZIJV8CxCO5lc3X0ct1XMotdLhBio9GzL";
                }
            }
            if (z12) {
                long jA0I = c4j.A0I();
                z11 = (128 & jA0I) != 0;
                jA0Q2 = (1000 * (((1 & jA0I) << 32) | c4j.A0Q())) / 90;
            }
            iA0M = c4j.A0M();
            iA0I = c4j.A0I();
            iA0I2 = c4j.A0I();
        }
        return new C1584Hz(jA0Q, z3, z7, z10, arrayList, jA0Q, z11, jA0Q2, iA0M, iA0I, iA0I2);
    }

    public C1584Hz(long j, boolean z3, boolean z7, boolean z10, List<C1583Hy> list, long j9, boolean z11, long j10, int i7, int i9, int i10) {
        this.A04 = j;
        this.A0A = z3;
        this.A08 = z7;
        this.A09 = z10;
        this.A06 = Collections.unmodifiableList(list);
        this.A05 = j9;
        this.A07 = z11;
        this.A03 = j10;
        this.A02 = i7;
        this.A00 = i9;
        this.A01 = i10;
    }

    public C1584Hz(Parcel parcel) {
        this.A04 = parcel.readLong();
        this.A0A = parcel.readByte() == 1;
        this.A08 = parcel.readByte() == 1;
        this.A09 = parcel.readByte() == 1;
        int i7 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            arrayList.add(C1583Hy.A00(parcel));
        }
        this.A06 = Collections.unmodifiableList(arrayList);
        this.A05 = parcel.readLong();
        int componentSpliceListLength = parcel.readByte();
        this.A07 = componentSpliceListLength == 1;
        this.A03 = parcel.readLong();
        int componentSpliceListLength2 = parcel.readInt();
        this.A02 = componentSpliceListLength2;
        int componentSpliceListLength3 = parcel.readInt();
        this.A00 = componentSpliceListLength3;
        int componentSpliceListLength4 = parcel.readInt();
        this.A01 = componentSpliceListLength4;
    }

    public static C1584Hz A00(Parcel parcel) {
        return new C1584Hz(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(Parcel parcel) {
        parcel.writeLong(this.A04);
        parcel.writeByte(this.A0A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A08 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.A09 ? (byte) 1 : (byte) 0);
        int size = this.A06.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            this.A06.get(i7).A02(parcel);
        }
        parcel.writeLong(this.A05);
        parcel.writeByte(this.A07 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
