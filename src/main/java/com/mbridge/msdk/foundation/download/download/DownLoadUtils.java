package com.mbridge.msdk.foundation.download.download;

import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.z0;

/* JADX INFO: loaded from: classes3.dex */
public class DownLoadUtils {
    private static final int DOWNLOAD_CONNECTION_TIME_OUT = 20000;
    private static final int DOWNLOAD_READ_TIME_OUT = 30000;
    public static final String END_TAG = "<mbridgeloadend></mbridgeloadend>";
    private static final String TAG = "DownLoadUtils";

    public static void getSourceCodeFromNetUrl(final String str, final H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source, final boolean z3) {
        try {
            if (!z0.a(str) && URLUtil.isNetworkUrl(str)) {
                DownloadTask.getInstance().runTask(new a() { // from class: com.mbridge.msdk.foundation.download.download.DownLoadUtils.1
                    @Override // com.mbridge.msdk.foundation.same.task.a
                    public void cancelTask() {
                    }

                    @Override // com.mbridge.msdk.foundation.same.task.a
                    public void pauseTask(boolean z7) {
                    }

                    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|128|3|(1:5)|10|(8:12|13|129|14|(11:112|15|(1:17)(1:131)|34|57|(2:122|59)|(1:63)|66|(3:126|68|(1:(2:86|(1:88))(2:83|(1:85)))(1:73))(0)|125|99)|22|(4:24|124|25|(1:27)(1:31))(1:32)|33)(2:40|41)|110|42|(2:120|44)|(1:48)|51|(0)(0)|125|99|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d0, code lost:
                    
                        r5 = move-exception;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d1, code lost:
                    
                        r11 = r2;
                        r2 = r1;
                        r1 = r5;
                        r5 = r11;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:106:0x017b A[Catch: Exception -> 0x0177, TRY_LEAVE, TryCatch #3 {Exception -> 0x0177, blocks: (B:102:0x0173, B:106:0x017b), top: B:116:0x0173 }] */
                    /* JADX WARN: Removed duplicated region for block: B:116:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:122:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x00fe A[Catch: Exception -> 0x00fa, TRY_LEAVE, TryCatch #10 {Exception -> 0x00fa, blocks: (B:59:0x00f6, B:63:0x00fe), top: B:122:0x00f6 }] */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
                    @Override // com.mbridge.msdk.foundation.same.task.a
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void runTask() throws java.lang.Throwable {
                        /*
                            Method dump skipped, instruction units count: 390
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.download.DownLoadUtils.AnonymousClass1.runTask():void");
                    }
                });
                return;
            }
            if (iOnDownLoadH5Source != null) {
                iOnDownLoadH5Source.onFailed("url is error");
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
