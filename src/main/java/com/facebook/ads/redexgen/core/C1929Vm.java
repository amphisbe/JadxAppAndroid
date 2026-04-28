package com.facebook.ads.redexgen.core;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1929Vm<T> implements InterfaceC1886Tu<T> {
    public static byte[] A06;
    public static String[] A07 = {"EKA8QeB4steRJ5RPBpFUjw3mjvi5", "fve4ITv79qbm2xvzEK1yqXI", "ABPapESs8CyLRtVNwfFPA7A05iROvZsV", "0Lyphf8QRYP2FOEDF4CKVyWqrMlG", "sjHSRvprFPL1Hzs2shXil", "0UuY0i89chpuUt8804PTKlfzEuvvqf4a", "FkeetCIpWmPLoPieiedf1X3IWnyHYH7Q", "bw9eqk6z"};
    public C1878Tm A00;
    public C1878Tm A01;
    public List<C1929Vm<T>.RecordFileBasedFetch> A02 = new ArrayList();
    public boolean A03;
    public final C1877Tl A04;
    public final U1 A05;

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {68, 102, 105, 39, 104, 105, 107, 126, 39, 99, 98, 107, 98, 115, 98, 39, 100, 114, 117, 116, 104, 117, 116, 39, 119, 104, 110, 105, 115, 110, 105, 96, 39, 102, 115, 39, 115, 111, 98, 39, 99, 102, 115, 102, 101, 102, 116, 98, 39, 116, 115, 102, 117, 115, 87, 97, 102, 103, 123, 102, 52, 100, 123, 103, 125, 96, 125, 123, 122, 52, 125, 103, 52, 117, 96, 52, 60, 49, 112, 56, 49, 112, 61, 56, 52, 117, 122, 112, 52, 102, 113, 119, 123, 102, 112, 52, 114, 125, 120, 113, 52, 103, 113, 101, 97, 113, 122, 119, 113, 52, 103, 96, 117, 102, 96, 103, 52, 117, 96, 52, 60, 49, 112, 56, 49, 112, 61, 46, 52, 112, 117, 96, 117, 52, 124, 117, 103, 52, 100, 102, 123, 118, 117, 118, 120, 109, 52, 118, 113, 113, 122, 52, 120, 123, 103, 96, 28, 42, 45, 44, 48, 45, ByteCompanionObject.MAX_VALUE, 47, 48, 44, 54, 43, 54, 48, 49, ByteCompanionObject.MAX_VALUE, 54, 44, ByteCompanionObject.MAX_VALUE, 62, 43, ByteCompanionObject.MAX_VALUE, 119, 122, 59, 115, 122, 59, 118, 115, ByteCompanionObject.MAX_VALUE, 61, 42, 43, ByteCompanionObject.MAX_VALUE, 45, 58, 60, 48, 45, 59, ByteCompanionObject.MAX_VALUE, 57, 54, 51, 58, ByteCompanionObject.MAX_VALUE, 44, 58, 46, 42, 58, 49, 60, 58, ByteCompanionObject.MAX_VALUE, 48, 49, 51, 38, ByteCompanionObject.MAX_VALUE, 55, 62, 44, ByteCompanionObject.MAX_VALUE, 57, 54, 51, 58, ByteCompanionObject.MAX_VALUE, 122, 59, 101, ByteCompanionObject.MAX_VALUE, 59, 62, 43, 62, ByteCompanionObject.MAX_VALUE, 55, 62, 44, ByteCompanionObject.MAX_VALUE, 47, 45, 48, 61, 62, 61, 51, 38, ByteCompanionObject.MAX_VALUE, 61, 58, 58, 49, ByteCompanionObject.MAX_VALUE, 51, 48, 44, 43, 97, 70, 78, 75, 66, 67, 7, 83, 72, 7, 70, 67, 67, 7, 67, 70, 83, 70, 7, 83, 72, 7, 75, 72, 64, 8, 47, 39, 34, 43, 42, 110, 58, 33, 110, 45, 34, 43, 47, 60, 110, 42, 47, 58, 47, 44, 47, 61, 43, 11, 44, 36, 33, 40, 41, 109, 57, 34, 109, 43, 40, 57, 46, 37, 109, 41, 44, 57, 44, 109, 43, 63, 34, 32, 109, 33, 34, 42, 102, 65, 73, 76, 69, 68, 0, 84, 79, 0, 71, 69, 84, 0, 82, 69, 67, 79, 82, 68, 0, 67, 79, 85, 78, 84, 73, 110, 102, 99, 106, 107, 47, 123, 96, 47, 122, ByteCompanionObject.MAX_VALUE, 107, 110, 123, 106, 47, 105, 102, 99, 106, 47, 124, 106, 126, 122, 106, 97, 108, 106, 48, 7, 1, 13, 16, 6, 36, 11, 14, 7, 32, 3, 17, 7, 6, 48, 7, 1, 13, 16, 6, 38, 3, 22, 3, 0, 3, 17, 7, 66, 1, 14, 13, 17, 7, 6, 119, 64, 70, 74, 87, 65, 99, 76, 73, 64, 103, 68, 86, 64, 65, 119, 64, 70, 74, 87, 65, 97, 68, 81, 68, 71, 68, 86, 64, 5, 76, 86, 5, 70, 73, 74, 86, 64, 65, 119, 76, 73, 76, 77, 85, 76, 2, 112, 71, 65, 77, 80, 70, 100, 75, 78, 71, 96, 67, 81, 71, 70, 112, 71, 65, 77, 80, 70, 102, 67, 86, 67, 64, 67, 81, 71, 2, 68, 71, 86, 65, 74, 70, 80, 87, 86, 74, 87, 26, 31, 10, 31};
        if (A07[6].charAt(28) == 'd') {
            throw new RuntimeException();
        }
        String[] strArr = A07;
        strArr[5] = "G0nCZJj0prSQWtMWq2fjymNjpmI3wJ1o";
        strArr[2] = "hmxAaa3VGXWJOtMylrC9mnhyviZ0JnjG";
        A06 = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/Vm<TT;>.RecordFileBasedFetch;)Z */
    public synchronized boolean A06(C1930Vn c1930Vn) {
        if (!this.A02.remove(c1930Vn)) {
            return false;
        }
        if (c1930Vn.A6P() > 0 && c1930Vn.A01().A02.A05(c1930Vn.A01().A01).equals(this.A01)) {
            this.A01 = c1930Vn.A00().A02;
        }
        return true;
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    public C1929Vm(C1883Tr c1883Tr, InterfaceC1891Tz interfaceC1891Tz) throws IOException {
        this.A05 = new U1(c1883Tr.A04(A00(515, 4, 103)), interfaceC1891Tz);
        this.A04 = new C1877Tl(new File(c1883Tr.A05(), A00(509, 6, 60)));
        this.A00 = this.A04.A03();
        A05(interfaceC1891Tz);
        this.A01 = this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A02(int i7, int i9) throws IOException {
        this.A00 = new C1878Tm(i7, i9);
        this.A04.A04(this.A00);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vn != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/Vm<TT;>.RecordFileBasedFetch;)V */
    public synchronized void A03(C1930Vn c1930Vn) throws U3 {
        if (!this.A03) {
            if (A06(c1930Vn)) {
                if (c1930Vn.A6P() == 0) {
                    return;
                }
                if (this.A00.A04(c1930Vn.A00().A02) == 0) {
                    try {
                        Iterator<C1890Ty> it = c1930Vn.A00.iterator();
                        while (it.hasNext()) {
                            if (it.next().A00 == this.A05.A07() && this.A05.A0D()) {
                                A02(this.A05.A06(), 0);
                            } else {
                                A02(this.A05.A06(), c1930Vn.A00().A00);
                                break;
                            }
                        }
                        if (this.A01.A04(this.A00) < 0) {
                            this.A01 = this.A00;
                        }
                        return;
                    } catch (IOException e2) {
                        throw new U3(A00(361, 30, 22), e2);
                    }
                }
                throw new U3(A00(0, 54, 30));
            }
            throw new U3(A00(MediaPlayer.MEDIA_PLAYER_OPTION_SOCKET_ERR_CODE, 43, 59));
        }
        throw new U3(A00(TTVideoEngineInterface.PLAYER_OPTION_HIJACK_RETRY, 39, 60));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Incorrect condition in loop: B:7:0x0066 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void A05(com.facebook.ads.redexgen.core.InterfaceC1891Tz r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C1929Vm.A05(com.facebook.ads.redexgen.X.Tz):void");
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vn != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.core.InterfaceC1886Tu
    public final synchronized InterfaceC1885Tt A6O(byte[] bArr, int[] iArr) throws U3 {
        C1929Vm<T>.RecordFileBasedFetch c1930Vn;
        if (!this.A03) {
            int i7 = 0;
            int i9 = 0;
            try {
                ArrayList arrayList = new ArrayList();
                boolean mayHaveMoreData = true;
                while (true) {
                    C1881Tp c1881TpA0A = this.A05.A0A(this.A01.A02(), this.A01.A03(), bArr, i7, iArr, i9);
                    int iA00 = c1881TpA0A.A01().A00();
                    int storageOffset = c1881TpA0A.A01().A01();
                    int i10 = iA00 - storageOffset;
                    int storageOffset2 = c1881TpA0A.A01().A02();
                    i7 += storageOffset2;
                    i9 += i10;
                    if (c1881TpA0A.A01().A03() == EnumC1879Tn.A03) {
                        arrayList.add(c1881TpA0A);
                    }
                    if (c1881TpA0A.A01().A03() == EnumC1879Tn.A04) {
                        break;
                    }
                    if (c1881TpA0A.A01().A03() == EnumC1879Tn.A05) {
                        int countsOffset = this.A05.A06();
                        int storageOffset3 = this.A05.A08();
                        int countsOffset2 = countsOffset + storageOffset3;
                        int storageOffset4 = this.A01.A02();
                        if (countsOffset2 == storageOffset4 + 1) {
                            mayHaveMoreData = false;
                            break;
                        }
                        int storageOffset5 = this.A01.A02();
                        this.A01 = new C1878Tm(storageOffset5 + 1, 0);
                    } else {
                        this.A01 = this.A01.A05(i10);
                    }
                }
                c1930Vn = new C1930Vn(this, arrayList, mayHaveMoreData);
                this.A02.add(c1930Vn);
                if (!arrayList.isEmpty()) {
                    C1878Tm c1878Tm = c1930Vn.A01().A02;
                    int storageOffset6 = c1930Vn.A01().A01;
                    this.A01 = c1878Tm.A05(storageOffset6);
                }
            } catch (IOException e2) {
                throw new U3(A00(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY, 29, 84), e2);
            }
        } else {
            throw new U3(A00(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS, 36, 123));
        }
        return c1930Vn;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC1886Tu
    public final synchronized int A8k() throws U3 {
        int iA09;
        if (!this.A03) {
            try {
                iA09 = this.A05.A09();
                int iA02 = this.A00.A02();
                int count = this.A05.A06();
                if (iA02 == count) {
                    int count2 = this.A00.A03();
                    iA09 -= count2;
                }
            } catch (IOException e2) {
                throw new U3(A00(335, 26, 57), e2);
            }
        } else {
            throw new U3(A00(TTVideoEngineInterface.PLAYER_OPTION_HIJACK_RETRY, 39, 60));
        }
        return iA09;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC1886Tu
    public final synchronized void AJW(byte[] bArr) throws U3 {
        if (!this.A03) {
            try {
                this.A05.A0C(bArr);
            } catch (IOException e2) {
                throw new U3(A00(257, 25, 62), e2);
            }
        } else {
            throw new U3(A00(TTVideoEngineInterface.PLAYER_OPTION_HIJACK_RETRY, 39, 60));
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.core.InterfaceC1886Tu
    public final synchronized void clear() throws U3 {
        try {
            this.A05.A0B();
            A02(this.A05.A06(), 0);
            this.A02.clear();
        } catch (IOException e2) {
            throw new U3(A00(MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS, 24, 87), e2);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vm != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A03) {
            return;
        }
        this.A03 = true;
        this.A02.clear();
        this.A04.close();
        this.A05.close();
    }
}
