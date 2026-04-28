package com.ss.mediakit.net;

import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLDNSParserBridge implements AVMDLDNSParserListener {
    private static final String TAG = "AVMDLDNSParserBridge";
    private static boolean v2Usable = true;
    public String host;
    String ipList = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    private static native void _notifyParserResult(long j, String str, String str2, long j9, String str3);

    private static native void _notifyParserResultV2(long j, String str, String str2, long j9, String str3, int i7);

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6 A[Catch: all -> 0x008a, UnsatisfiedLinkError -> 0x00e0, TryCatch #0 {UnsatisfiedLinkError -> 0x00e0, blocks: (B:23:0x009e, B:25:0x00a6, B:27:0x00cf, B:30:0x00e4), top: B:46:0x009e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int parserResult(long r18, java.lang.String r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLDNSParserBridge.parserResult(long, java.lang.String, int, int):int");
    }

    public String getBackUp(String str) {
        AVMDLDNSInfo backUpIp;
        String str2 = (AVMDLDNSParser.getIntValue(5) != 1 || (backUpIp = IPCache.getInstance().getBackUpIp(str)) == null) ? null : backUpIp.mIpList;
        AVMDLLog.d(TAG, "****get backup ip result:" + str2);
        return str2;
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.ipList;
            this.lock.unlock();
            AVMDLLog.d(TAG, "****get result:" + str);
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public boolean isFinish() {
        return this.isFinish;
    }

    @Override // com.ss.mediakit.net.AVMDLDNSParserListener
    public void onCompletion(int i7, String str, String str2, long j, String str3, int i9) {
        if (!this.isFinish && v2Usable) {
            parserResult(i7, str, str2, j, str3, i9, 2);
        }
        if (this.isFinish) {
            return;
        }
        parserResult(i7, str, str2, j, str3, i9, 1);
    }

    public void release() {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, String.format(locale, "----start release:%s", this));
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d(TAG, "remove host:" + this.host);
            AVMDLDNSParser.getInstance().removeHost(this.host, this);
            AVMDLLog.d(TAG, String.format(locale, "****end call release:%s", this));
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str) {
        int i7 = v2Usable ? parserResult(j, str, 2, -1) : 0;
        return i7 <= 0 ? parserResult(j, str, 1, -1) : i7;
    }

    public void triggerRefresh(long j, String str, int i7) {
        AVMDLDNSParser.getInstance().postDNSInfoRefreshMsg(str, i7);
    }

    public int start(long j, String str, int i7) {
        int i9 = v2Usable ? parserResult(j, str, 2, i7) : 0;
        return i9 <= 0 ? parserResult(j, str, 1, i7) : i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parserResult(int r19, java.lang.String r20, java.lang.String r21, long r22, java.lang.String r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLDNSParserBridge.parserResult(int, java.lang.String, java.lang.String, long, java.lang.String, int, int):void");
    }
}
