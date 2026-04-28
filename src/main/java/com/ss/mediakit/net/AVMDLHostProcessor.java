package com.ss.mediakit.net;

import Z1.a;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.HashMap;
import java.util.Locale;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLHostProcessor {
    private static final int BACKUP_DNS = 1;
    private static final int MAIN_DNS = 0;
    public static final int STATE_IS_IDLE = 0;
    public static final int STATE_IS_PARSE_END_ERROR = 2;
    public static final int STATE_IS_PARSE_END_SUC = 3;
    public static final int STATE_IS_WAIT_RESULT = 1;
    private static final String TAG = "AVMDLHostProcessor";
    private int mBackUpDelayedTime;
    private int mBackUpDelayedTimeForExpiredCache;
    private int mBackUpType;
    private int mEnableParallel;
    private Handler mHandler;
    public String mHost;
    public HashMap<AVMDLDNSParserListener, Integer> mListeners;
    private int mMainType;
    private BaseDNS[] mParsers;
    private int[] mStates;

    public AVMDLHostProcessor(String str, Handler handler, int i7, int i9, int i10, int i11) {
        this.mMainType = i7;
        this.mBackUpType = i9;
        this.mHandler = handler;
        this.mHost = str;
        this.mBackUpDelayedTime = i10;
        this.mEnableParallel = i11;
        this.mStates = new int[2];
        this.mParsers = new BaseDNS[2];
        for (int i12 = 0; i12 < 2; i12++) {
            this.mParsers[i12] = null;
        }
        for (int i13 = 0; i13 < 2; i13++) {
            this.mStates[i13] = 0;
        }
        this.mListeners = new HashMap<>();
    }

    @SuppressLint({"CI_DefaultLocale"})
    private BaseDNS createDNSParser(String str, int i7, int i9) {
        CreateConstructor createConstructor;
        try {
            createConstructor = AVMDLDNSManager.getInstance().getCreateConstructor(i7);
        } catch (Exception e2) {
            e2.printStackTrace();
            createConstructor = null;
        }
        if (createConstructor != null) {
            return createConstructor.createDns(str, null, i7, this.mHandler);
        }
        if (i7 != 4 || AVMDLDNSParser.mCustomHttpDNSParser == null) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "create local dns parser for host:" + str + " type:" + i7);
            return new LocalDNS(str, this.mHandler);
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "create custom httpdns parser for host:" + str + " type:" + i7);
        return new CustomHTTPDNS(str, this.mHandler);
    }

    private void doParseInternal(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        AVMDLLog.d(TAG, String.format(Locale.US, "----do parse internal what:%d info:%s", Integer.valueOf(i7), aVMDLDNSInfo));
        if (aVMDLDNSInfo == null) {
            return;
        }
        if ((i7 == 5 || i7 == 9) && this.mParsers[0] == null) {
            AVMDLLog.d(TAG, "create main dns type:" + this.mMainType + " host:" + aVMDLDNSInfo.mHost);
            this.mStates[0] = 1;
            this.mParsers[0] = createDNSParser(aVMDLDNSInfo.mHost, this.mMainType, 0);
            this.mParsers[0].start();
            if (AVMDLDNSParser.mGloabalDisableParallelForExpiredCache <= 0) {
                Message message = new Message();
                message.what = 6;
                message.obj = aVMDLDNSInfo;
                int i9 = this.mBackUpDelayedTime;
                if (i9 > 0 || this.mEnableParallel > 0) {
                    AVMDLLog.d(TAG, AbstractC4549a.f("BackUpDelayedTime:", i9, " enableparallel:", this.mEnableParallel, " send backup delay first"));
                    this.mHandler.sendMessageDelayed(message, this.mBackUpDelayedTime * 1000);
                }
            } else if (i7 == 9) {
                Message message2 = new Message();
                message2.what = 6;
                message2.obj = aVMDLDNSInfo;
                int i10 = this.mBackUpDelayedTimeForExpiredCache;
                if (i10 > 0) {
                    AVMDLLog.d(TAG, "mBackUpDelayedTimeForExpiredCache:" + i10 + " send backup delay first");
                    this.mHandler.sendMessageDelayed(message2, (long) (this.mBackUpDelayedTimeForExpiredCache * 1000));
                }
            } else {
                Message message3 = new Message();
                message3.what = 6;
                message3.obj = aVMDLDNSInfo;
                int i11 = this.mBackUpDelayedTime;
                if (i11 > 0 || this.mEnableParallel > 0) {
                    AVMDLLog.d(TAG, AbstractC4549a.f("BackUpDelayedTime:", i11, " enableparallel:", this.mEnableParallel, " send backup delay first"));
                    this.mHandler.sendMessageDelayed(message3, this.mBackUpDelayedTime * 1000);
                }
            }
        } else if (i7 == 6 && this.mParsers[1] == null) {
            AVMDLLog.d(TAG, "create backup dns type:" + this.mBackUpType + " host:" + aVMDLDNSInfo.mHost);
            this.mStates[1] = 1;
            this.mParsers[1] = createDNSParser(aVMDLDNSInfo.mHost, this.mBackUpType, 1);
            this.mParsers[1].start();
        }
        AVMDLLog.d(TAG, "****do parse internal end");
    }

    public boolean isEnd() {
        int i7;
        for (int i9 = 0; i9 < 2; i9++) {
            if (this.mParsers[i9] != null && (i7 = this.mStates[i9]) != 3 && i7 != 2) {
                return false;
            }
        }
        AVMDLLog.d(TAG, "all dns parse is end");
        return true;
    }

    public boolean isValidSourceId(String str) {
        if (TextUtils.isEmpty(str)) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "id: " + str + " is empty");
            return false;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            BaseDNS baseDNS = this.mParsers[i7];
            if (baseDNS != null && str.equals(baseDNS.mId)) {
                Locale locale2 = Locale.US;
                AVMDLLog.d(TAG, "id: " + str + " is valid index: " + i7);
                return true;
            }
        }
        Locale locale3 = Locale.US;
        AVMDLLog.d(TAG, "id: " + str + " is valid");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void processMsg(int r7, com.ss.mediakit.net.AVMDLDNSInfo r8) {
        /*
            r6 = this;
            java.util.Locale r0 = java.util.Locale.US
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.String r2 = r8.mHost
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r8}
            java.lang.String r2 = "----processor pro msg what:%d host:%s info:%s"
            java.lang.String r1 = java.lang.String.format(r0, r2, r1)
            java.lang.String r2 = "AVMDLHostProcessor"
            com.ss.mediakit.medialoader.AVMDLLog.d(r2, r1)
            r1 = 5
            r3 = 0
            if (r7 == r1) goto L41
            r1 = 6
            if (r7 == r1) goto L23
            r1 = 9
            if (r7 == r1) goto L41
            goto L4f
        L23:
            int[] r1 = r6.mStates
            r3 = r1[r3]
            r4 = 1
            if (r3 == r4) goto L34
            r5 = 2
            if (r3 == r5) goto L34
            r5 = 3
            if (r3 == r5) goto L34
            int r3 = r6.mEnableParallel
            if (r3 <= 0) goto L4f
        L34:
            r1 = r1[r4]
            if (r1 != 0) goto L4f
            java.lang.String r1 = "main dns is not end or enable parrallel and backup dns is idle call backup dns"
            com.ss.mediakit.medialoader.AVMDLLog.d(r2, r1)
            r6.doParseInternal(r7, r8)
            goto L4f
        L41:
            int[] r1 = r6.mStates
            r1 = r1[r3]
            if (r1 != 0) goto L4f
            java.lang.String r1 = "main dns is idle call main dns"
            com.ss.mediakit.medialoader.AVMDLLog.d(r2, r1)
            r6.doParseInternal(r7, r8)
        L4f:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r1 = r8.mHost
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r1, r8}
            java.lang.String r8 = "****end processor pro msg what:%d host:%s info:%s"
            java.lang.String r7 = java.lang.String.format(r0, r8, r7)
            com.ss.mediakit.medialoader.AVMDLLog.d(r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLHostProcessor.processMsg(int, com.ss.mediakit.net.AVMDLDNSInfo):void");
    }

    public void processResult(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        Locale locale = Locale.US;
        String str = aVMDLDNSInfo.mId;
        String str2 = aVMDLDNSInfo.mHost;
        StringBuilder sbP = a.p(i7, "----process result what:", " id:", str, " host:");
        sbP.append(str2);
        AVMDLLog.d(TAG, sbP.toString());
        String str3 = (i7 == 2 || i7 == 3) ? aVMDLDNSInfo.mId : null;
        if (TextUtils.isEmpty(str3)) {
            AVMDLLog.d(TAG, "****process result err id is empty");
            return;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= 2) {
                break;
            }
            BaseDNS baseDNS = this.mParsers[i9];
            if (baseDNS == null || !str3.equals(baseDNS.mId)) {
                i9++;
            } else {
                this.mParsers[i9].close();
                this.mParsers[i9] = null;
                if (i7 == 3) {
                    this.mStates[i9] = 3;
                } else if (i7 == 2) {
                    this.mStates[i9] = 2;
                }
                Locale locale2 = Locale.US;
                AVMDLLog.d(TAG, "****process result parser index:" + i9 + " is end, be close");
            }
        }
        if (i9 == 0 && i7 == 2) {
            Locale locale3 = Locale.US;
            AVMDLLog.d(TAG, "mian dns parse error, try back up dns");
            processMsg(6, new AVMDLDNSInfo(this.mBackUpType, aVMDLDNSInfo.mHost, (String) null, 0L, (String) null));
        }
        Locale locale4 = Locale.US;
        String str4 = aVMDLDNSInfo.mId;
        String str5 = aVMDLDNSInfo.mHost;
        StringBuilder sbP2 = a.p(i7, "****end process result what:", " id:", str4, " host:");
        sbP2.append(str5);
        AVMDLLog.d(TAG, sbP2.toString());
    }

    public AVMDLHostProcessor(String str, Handler handler, int i7, int i9, int i10, int i11, int i12) {
        this.mMainType = i7;
        this.mBackUpType = i9;
        this.mHandler = handler;
        this.mHost = str;
        this.mBackUpDelayedTime = i10;
        this.mBackUpDelayedTimeForExpiredCache = i12;
        this.mEnableParallel = i11;
        this.mStates = new int[2];
        this.mParsers = new BaseDNS[2];
        for (int i13 = 0; i13 < 2; i13++) {
            this.mParsers[i13] = null;
        }
        for (int i14 = 0; i14 < 2; i14++) {
            this.mStates[i14] = 0;
        }
        this.mListeners = new HashMap<>();
    }
}
