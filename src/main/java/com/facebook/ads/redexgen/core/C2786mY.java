package com.facebook.ads.redexgen.core;

import android.os.Handler;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2786mY extends Thread implements InterfaceC1410Be {
    public static String[] A09 = {"WULC9DYlvQgZjojDU2bdZ9xs7wQbeGsA", "0RzPpdpgLbDOZ8gUAj9sr", "fywSSsB8oN823aa6hQ2avodpE9Fj6EUo", "rQ4mhJZFramri", "thNzrz2pgMkLR", "sKcdOZc1ZRugYqEHWVRtFgFPdRxve1CE", "006dlWDsgbMi7GTsUIBgGpVxQZYkiOjN", "1EnGqdZRllbwfzBFLuDlK"};
    public long A00;
    public Exception A01;
    public final int A02;
    public final BU A03;
    public final DownloadRequest A04;
    public final InterfaceC1411Bf A05;
    public final boolean A06;
    public volatile BQ A07;
    public volatile boolean A08;

    public C2786mY(DownloadRequest downloadRequest, InterfaceC1411Bf interfaceC1411Bf, BU bu, boolean z3, int i7, BQ bq) {
        this.A04 = downloadRequest;
        this.A05 = interfaceC1411Bf;
        this.A03 = bu;
        this.A06 = z3;
        this.A02 = i7;
        this.A07 = bq;
        this.A00 = -1L;
    }

    public static int A00(int i7) {
        return Math.min((i7 - 1) * 1000, 5000);
    }

    public final void A05(boolean z3) {
        if (z3) {
            this.A07 = null;
        }
        if (!this.A08) {
            this.A08 = true;
            this.A05.cancel();
            if (A09[5].charAt(29) == 'B') {
                throw new RuntimeException();
            }
            A09[5] = "eeNE7Qy6MuAlBYtV44JqSUiJf46fCooo";
            interrupt();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1410Be
    public final void AEo(long j, long j9, float f5) {
        this.A03.A01 = j9;
        this.A03.A00 = f5;
        if (j != this.A00) {
            this.A00 = j;
            BQ bq = this.A07;
            if (bq != null) {
                bq.obtainMessage(10, (int) (j >> 32), (int) j, this).sendToTarget();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC1928Vl.A02(this)) {
            return;
        }
        try {
            try {
                if (this.A06) {
                    this.A05.remove();
                } else {
                    int i7 = 0;
                    long j = -1;
                    while (!this.A08) {
                        try {
                            this.A05.A5v(this);
                            break;
                        } catch (IOException e2) {
                            if (!this.A08) {
                                long j9 = this.A03.A01;
                                int errorCount = A09[2].charAt(8);
                                if (errorCount != 71) {
                                    String[] strArr = A09;
                                    strArr[0] = "VpOvMV7lY4vr3Fu5UlYiKKcH9ACGqt7g";
                                    strArr[6] = "gAlRMyi1pPzVqBLwURYLCrt7UwpliGsz";
                                    if (j9 != j) {
                                        j = j9;
                                        i7 = 0;
                                    }
                                    i7++;
                                    if (i7 <= this.A02) {
                                        Thread.sleep(A00(i7));
                                    } else {
                                        throw e2;
                                    }
                                } else {
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e10) {
                this.A01 = e10;
            }
            Handler internalHandler = this.A07;
            if (internalHandler != null) {
                internalHandler.obtainMessage(9, this).sendToTarget();
            }
        } catch (Throwable th) {
            AbstractC1928Vl.A00(th, this);
            if (A09[5].charAt(29) == 'B') {
                throw new RuntimeException();
            }
            String[] strArr2 = A09;
            strArr2[0] = "35cAsSHzLcpGFjLAU34RIcGdZnNZcSm1";
            strArr2[6] = "9oN8QLA5AyCkKiMzUX6AKpAi6mTPSF3S";
        }
    }
}
