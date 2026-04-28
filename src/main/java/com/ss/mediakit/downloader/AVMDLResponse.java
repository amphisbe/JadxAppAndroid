package com.ss.mediakit.downloader;

import Pb.InterfaceC0602j;
import Pb.X;
import Pb.b0;
import Tb.j;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.io.IOException;
import java.util.Locale;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLResponse {
    private static final String TAG = "AVMDLResponse";
    public InterfaceC0602j call;
    public long readOff;
    public AVMDLRequest request;
    public X response;
    public long contentlength = -1;
    public int statusCode = -1;
    public boolean isReadErr = false;

    public AVMDLResponse(AVMDLRequest aVMDLRequest, X x3, InterfaceC0602j interfaceC0602j) {
        this.request = aVMDLRequest;
        this.response = x3;
        this.call = interfaceC0602j;
        this.readOff = aVMDLRequest.reqOff;
        parseResponse();
    }

    private void parseResponse() {
        int iLastIndexOf;
        X x3 = this.response;
        if (x3 == null) {
            return;
        }
        int i7 = x3.f6531d;
        this.statusCode = i7;
        if (i7 == 200) {
            this.contentlength = toInt(x3.e("Content-Length"));
            return;
        }
        if (i7 == 206) {
            String strE = x3.e("Content-Range");
            if (TextUtils.isEmpty(strE) || (iLastIndexOf = strE.lastIndexOf("/")) < 0 || iLastIndexOf >= strE.length() - 1) {
                return;
            }
            this.contentlength = toInt(strE.substring(iLastIndexOf + 1), -1);
        }
    }

    public static int toInt(String str) {
        return toInt(str, 0);
    }

    public void cancel() {
        InterfaceC0602j interfaceC0602j = this.call;
        if (interfaceC0602j != null) {
            ((j) interfaceC0602j).cancel();
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public boolean isFinish() {
        AVMDLRequest aVMDLRequest = this.request;
        long j = aVMDLRequest.size;
        long j9 = j >= 0 ? aVMDLRequest.reqOff + j : this.contentlength;
        long j10 = this.contentlength;
        if (j9 > j10) {
            j9 = j10;
        }
        Locale locale = Locale.US;
        long j11 = this.readOff;
        long j12 = this.request.reqOff;
        long j13 = this.request.size;
        long j14 = this.contentlength;
        StringBuilder sbR = AbstractC3879d.r(j11, "check readoff:", " reqoff:");
        sbR.append(j12);
        AbstractC4549a.p(sbR, " reqsize:", j13, " contentlen:");
        sbR.append(j14);
        sbR.append(" endoff:");
        sbR.append(j9);
        AVMDLLog.d(TAG, sbR.toString());
        return this.readOff >= j9;
    }

    public boolean isOpenSuccessful() {
        int i7 = this.statusCode;
        return i7 >= 200 && i7 < 300;
    }

    public boolean isReadSuccessful() {
        return !this.isReadErr;
    }

    @SuppressLint({"CI_DefaultLocale"})
    public int readData(byte[] bArr) {
        b0 b0Var = this.response.f6534g;
        if (b0Var == null) {
            return 0;
        }
        try {
            int i7 = b0Var.byteStream().read(bArr);
            if (i7 <= 0) {
                return -1;
            }
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "before read off:" + this.readOff + " reqoff:" + this.request.reqOff + " req size:" + this.request.size);
            long j = (long) i7;
            this.readOff = this.readOff + j;
            AVMDLRequest aVMDLRequest = this.request;
            aVMDLRequest.reqOff = aVMDLRequest.reqOff + j;
            long j9 = aVMDLRequest.size;
            if (j9 > 0) {
                aVMDLRequest.size = j9 - j;
            }
            AVMDLLog.d(TAG, "after read,ret:" + i7 + " off:" + this.readOff + " reqoff:" + this.request.reqOff + " req size:" + this.request.size);
            return i7;
        } catch (IOException e2) {
            this.isReadErr = true;
            AVMDLLog.e(TAG, "read data exception:" + e2.getLocalizedMessage());
            return -1;
        }
    }

    public void reset() {
        this.response = null;
        this.call = null;
        this.contentlength = -1L;
        this.statusCode = -1;
        this.isReadErr = false;
    }

    public static int toInt(String str, int i7) {
        if (TextUtils.isEmpty(str)) {
            return i7;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i7;
        }
    }
}
