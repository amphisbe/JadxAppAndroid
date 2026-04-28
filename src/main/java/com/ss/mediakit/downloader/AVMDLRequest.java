package com.ss.mediakit.downloader;

import Pb.X;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLRequest {
    public static final int UrlStateIsForbidden = 1;
    public static final int UrlStateIsNormal = 0;
    public HashMap<String, String> headers;
    public int mCurlUrlIndex;
    public int mMaxTryCout;
    public int mOpenTimeOut;
    public int mRWTimeOut;
    public int[] mUrlErrCount;
    public int[] mUrlState;
    public long reqOff;
    public X response;
    public long size;
    public String[] urls;

    public AVMDLRequest() {
        this.urls = null;
        this.headers = new HashMap<>();
        this.reqOff = -1L;
        this.size = 0L;
        this.response = null;
        this.mCurlUrlIndex = 0;
        this.mMaxTryCout = 0;
        this.mOpenTimeOut = 10;
        this.mRWTimeOut = 10;
    }

    public AVMDLRequest(long j, long j9, String[] strArr, Object obj, int i7, int i9, int i10) {
        this.urls = strArr;
        this.headers = (HashMap) obj;
        this.reqOff = j;
        this.size = j9;
        this.response = null;
        this.mUrlState = null;
        this.mCurlUrlIndex = 0;
        this.mMaxTryCout = i7;
        this.mOpenTimeOut = i9;
        this.mRWTimeOut = i10;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.mUrlState = new int[strArr.length];
        int i11 = 0;
        while (true) {
            int[] iArr = this.mUrlState;
            if (i11 >= iArr.length) {
                break;
            }
            iArr[i11] = 0;
            i11++;
        }
        this.mUrlErrCount = new int[this.urls.length];
        int i12 = 0;
        while (true) {
            int[] iArr2 = this.mUrlErrCount;
            if (i12 >= iArr2.length) {
                return;
            }
            iArr2[i12] = 0;
            i12++;
        }
    }

    public AVMDLRequest(long j, long j9, String[] strArr, HashMap<String, String> map) {
        this.urls = strArr;
        this.headers = map;
        this.reqOff = j;
        this.size = j9;
        this.response = null;
        this.mUrlState = null;
        this.mCurlUrlIndex = 0;
        this.mMaxTryCout = 0;
        this.mOpenTimeOut = 10;
        this.mRWTimeOut = 10;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.mUrlState = new int[strArr.length];
        int i7 = 0;
        while (true) {
            int[] iArr = this.mUrlState;
            if (i7 >= iArr.length) {
                return;
            }
            iArr[i7] = 0;
            i7++;
        }
    }
}
