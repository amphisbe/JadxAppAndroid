package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLDNSParser {
    public static final int AVMDL_DNS_BACKUP_TYPE = 1;
    public static final int AVMDL_DNS_DEFAULT_EXPIRED_TIME = 2;
    public static final int AVMDL_DNS_DISABLE_PARALLEL_FOR_EXPIRED_CACHE = 11;
    public static final int AVMDL_DNS_ENABLE_BACKUP_IP = 5;
    public static final int AVMDL_DNS_ENABLE_DNS_LOG = 7;
    public static final int AVMDL_DNS_ENABLE_PARALLEL = 4;
    public static final int AVMDL_DNS_ENABLE_REFRESH = 6;
    public static final int AVMDL_DNS_FORCE_EXPIRED_TIME = 10;
    public static final int AVMDL_DNS_GOOGLE_PARSE_HOST = 9;
    public static final int AVMDL_DNS_MAIN_DELAYED_USE_BACKUP_FOR_EXPIRED_CACHE_TIME = 12;
    public static final int AVMDL_DNS_MAIN_DELAYED_USE_BACKUP_TIME = 3;
    public static final int AVMDL_DNS_MAIN_TYPE = 0;
    public static final int AVMDL_DNS_OWN_PARSE_HOST = 8;
    public static final int DNS_TYPE_BACKUP_IP = 11;
    public static final int DNS_TYPE_HTTP_ALI = 1;
    public static final int DNS_TYPE_HTTP_CUSTOM = 4;
    public static final int DNS_TYPE_HTTP_GOOGLE = 3;
    public static final int DNS_TYPE_HTTP_OWN = 2;
    public static final int DNS_TYPE_HTTP_SERVER = 10;
    public static final int DNS_TYPE_LOCAL = 0;
    public static final int PARSER_IS_BACKUP = 1;
    public static final int PARSER_IS_MAIN = 0;
    private static final String TAG = "AVMDLDNSParser";
    public static AVMDLCustomHTTPDNSParser mCustomHttpDNSParser = null;
    public static int mGloabalDisableParallelForExpiredCache = 0;
    public static int mGlobalBackType = 2;
    public static int mGlobalBackUpDelayedTime = 0;
    public static int mGlobalBackUpDelayedTimeForExpiredCache = 0;
    public static int mGlobalDefaultExpiredTime = 60;
    public static int mGlobalEnableBackUpIp = 0;
    public static int mGlobalEnableDNSLog = 0;
    public static int mGlobalEnableParallel = 0;
    public static int mGlobalEnableRefresh = 0;
    public static int mGlobalForceExpiredTime = 0;
    public static String mGlobalGoogleDNSParseHost = "";
    public static int mGlobalMainType = 0;
    public static String mGlobalOwnDNSParseHost = "";
    private static volatile AVMDLDNSParser mInstance;
    public static AVMDLNetClientMaker mNetClientMaker;
    private Handler mHandler;
    private int mRefCount;
    private int mState;
    private HandlerThread mThread;
    private int mType;
    private int mTimeOut = 5;
    private Lock mLock = new ReentrantLock();
    private Map<String, AVMDLHostProcessor> mProcessors = new HashMap();

    public AVMDLDNSParser() {
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mThread.getLooper()) { // from class: com.ss.mediakit.net.AVMDLDNSParser.1
            @Override // android.os.Handler
            @SuppressLint({"CI_DefaultLocale"})
            public void handleMessage(Message message) {
                Object obj = message.obj;
                AVMDLDNSInfo aVMDLDNSInfo = obj != null ? (AVMDLDNSInfo) obj : null;
                Locale locale = Locale.US;
                AVMDLLog.d(AVMDLDNSParser.TAG, String.format(locale, "----receive msg what:%d info:%s", Integer.valueOf(message.what), aVMDLDNSInfo));
                int i7 = message.what;
                if (i7 == 2) {
                    AVMDLDNSParser.this.proccessFailMsg(i7, aVMDLDNSInfo);
                } else if (i7 == 3) {
                    AVMDLDNSParser.this.proccessSucMsg(i7, aVMDLDNSInfo);
                } else if (i7 == 4) {
                    AVMDLDNSParser.this.proccessPreParseMsg(i7, aVMDLDNSInfo);
                } else if (i7 == 6) {
                    AVMDLDNSParser.this.processBackupParseMsg(i7, aVMDLDNSInfo);
                } else if (i7 == 7) {
                    AVMDLDNSParser.this.processBatchParseMsg(i7, aVMDLDNSInfo);
                } else if (i7 == 8) {
                    AVMDLDNSParser.this.processDNSTypeChangedParseMsg(i7, aVMDLDNSInfo);
                }
                AVMDLLog.d(AVMDLDNSParser.TAG, String.format(locale, "****end proc msg what:%d info:%s", Integer.valueOf(message.what), aVMDLDNSInfo));
            }
        };
    }

    private void addListenerInternal(String str, AVMDLDNSParserListener aVMDLDNSParserListener, int i7) {
        int i9;
        AVMDLHostProcessor aVMDLHostProcessor;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, String.format(locale, "---add listener:%s for host:%s dnstype:%d", aVMDLDNSParserListener, str, Integer.valueOf(i7)));
        this.mLock.lock();
        try {
            AVMDLHostProcessor aVMDLHostProcessor2 = this.mProcessors.get(str);
            AVMDLLog.d(TAG, String.format(locale, "get processor:%s", aVMDLHostProcessor2));
            int i10 = mGlobalMainType;
            int i11 = mGlobalBackType;
            boolean z3 = false;
            if (i7 == 2 || i7 == 3) {
                i9 = i7;
                i11 = 0;
            } else {
                i9 = i10;
            }
            AVMDLLog.d(TAG, "mainType:" + i9 + " backType:" + i11);
            if (aVMDLHostProcessor2 == null) {
                aVMDLHostProcessor = new AVMDLHostProcessor(str, this.mHandler, i9, i11, mGlobalBackUpDelayedTime, mGlobalEnableParallel, mGlobalBackUpDelayedTimeForExpiredCache);
                AVMDLLog.d(TAG, String.format(locale, "create processor:%s", aVMDLHostProcessor));
                z3 = true;
            } else {
                aVMDLHostProcessor = aVMDLHostProcessor2;
            }
            if (aVMDLDNSParserListener != null && !aVMDLHostProcessor.mListeners.containsKey(aVMDLDNSParserListener)) {
                AVMDLLog.d(TAG, "add listener");
                aVMDLHostProcessor.mListeners.put(aVMDLDNSParserListener, 1);
            }
            this.mProcessors.put(str, aVMDLHostProcessor);
            if (z3) {
                AVMDLLog.d(TAG, "new processor implement parse");
                AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i9, str, (String) null, 0L, (String) null);
                if (mGloabalDisableParallelForExpiredCache <= 0 || aVMDLDNSParserListener != null) {
                    aVMDLHostProcessor.processMsg(5, aVMDLDNSInfo);
                } else {
                    aVMDLHostProcessor.processMsg(9, aVMDLDNSInfo);
                }
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, "****end add listener");
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public static AVMDLDNSParser getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDNSParser.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AVMDLDNSParser();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static int getIntValue(int i7) {
        int i9;
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "----get value for key:" + i7);
        synchronized (AVMDLDNSParser.class) {
            try {
                switch (i7) {
                    case 0:
                        i9 = mGlobalMainType;
                        break;
                    case 1:
                        i9 = mGlobalBackType;
                        break;
                    case 2:
                        i9 = mGlobalDefaultExpiredTime;
                        break;
                    case 3:
                        i9 = mGlobalBackUpDelayedTime;
                        break;
                    case 4:
                        i9 = mGlobalEnableParallel;
                        break;
                    case 5:
                        i9 = mGlobalEnableBackUpIp;
                        break;
                    case 6:
                        i9 = mGlobalEnableRefresh;
                        break;
                    case 7:
                        i9 = mGlobalEnableDNSLog;
                        break;
                    case 8:
                    case 9:
                    default:
                        i9 = Integer.MIN_VALUE;
                        break;
                    case 10:
                        i9 = mGlobalForceExpiredTime;
                        break;
                    case 11:
                        i9 = mGloabalDisableParallelForExpiredCache;
                        break;
                    case 12:
                        i9 = mGlobalBackUpDelayedTimeForExpiredCache;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AVMDLLog.d(TAG, "****get value:" + i9 + " for key:" + i7);
        return i9;
    }

    public static AVMDLNetClient getNetClient() {
        AVMDLNetClient netClient;
        synchronized (AVMDLDNSParser.class) {
            try {
                AVMDLNetClientMaker aVMDLNetClientMaker = mNetClientMaker;
                netClient = aVMDLNetClientMaker != null ? aVMDLNetClientMaker.getNetClient() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return netClient == null ? new AVMDLHTTPNetwork() : netClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void proccessFailMsg(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "proc fail msg  fail, info or host is null");
            return;
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "----proc fail msg what:" + i7 + " host:" + aVMDLDNSInfo.mHost);
        this.mLock.lock();
        try {
            AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
            AVMDLLog.d(TAG, String.format(locale2, "get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost));
            if (aVMDLHostProcessor != null && aVMDLHostProcessor.isValidSourceId(aVMDLDNSInfo.mId)) {
                aVMDLHostProcessor.processResult(i7, aVMDLDNSInfo);
                if (aVMDLHostProcessor.isEnd()) {
                    AVMDLLog.d(TAG, "processor end, notify result");
                    for (AVMDLDNSParserListener aVMDLDNSParserListener : aVMDLHostProcessor.mListeners.keySet()) {
                        if (aVMDLDNSParserListener != null) {
                            AVMDLLog.d(TAG, String.format(Locale.US, "listener:%s oncompletion fail", aVMDLDNSParserListener));
                            aVMDLDNSParserListener.onCompletion(0, aVMDLDNSInfo.mHost, null, 0L, null, aVMDLDNSInfo.mType);
                        }
                    }
                    aVMDLHostProcessor.mListeners.clear();
                    this.mProcessors.remove(aVMDLDNSInfo.mHost);
                } else {
                    AVMDLLog.d(TAG, "processor is not end");
                }
            }
            this.mLock.unlock();
            Locale locale3 = Locale.US;
            AVMDLLog.d(TAG, "****end proc fail msg what");
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void proccessPreParseMsg(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        if (mGlobalEnableRefresh <= 0) {
            AVMDLLog.d(TAG, "not support preparse");
            return;
        }
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "proc pre msg  fail, info or host is null");
            return;
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "----proc pre parse msg what:" + i7 + " host:" + aVMDLDNSInfo.mHost);
        AVMDLDNSInfo aVMDLDNSInfo2 = IPCache.getInstance().get(aVMDLDNSInfo.mHost);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AVMDLLog.d(TAG, String.format(locale2, "cache:%s expiredT:%d", aVMDLDNSInfo2, Long.valueOf(aVMDLDNSInfo2 == null ? -1L : aVMDLDNSInfo2.mExpiredTime)));
        if (aVMDLDNSInfo2 == null || aVMDLDNSInfo2.mExpiredTime < jCurrentTimeMillis) {
            AVMDLLog.d(TAG, "add host for preparse");
            addListenerInternal(aVMDLDNSInfo.mHost, null, aVMDLDNSInfo.mType);
        }
        AVMDLLog.d(TAG, "****proc pre parse msg what:%d host:%s");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public void proccessSucMsg(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        HashMap<AVMDLDNSParserListener, Integer> map;
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "proc suc msg  fail, info or host is null");
            return;
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "----proc suc msg what:" + i7 + " host:" + aVMDLDNSInfo.mHost);
        this.mLock.lock();
        try {
            AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
            AVMDLLog.d(TAG, String.format(locale2, "get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost));
            if (aVMDLHostProcessor != null && (map = aVMDLHostProcessor.mListeners) != null) {
                for (AVMDLDNSParserListener aVMDLDNSParserListener : map.keySet()) {
                    if (aVMDLDNSParserListener != null) {
                        AVMDLLog.d(TAG, String.format(Locale.US, "listener:%s oncompletion suc", aVMDLDNSParserListener));
                        aVMDLDNSParserListener.onCompletion(0, aVMDLDNSInfo.mHost, aVMDLDNSInfo.mIpList, aVMDLDNSInfo.mExpiredTime, null, aVMDLDNSInfo.mType);
                    }
                }
                aVMDLHostProcessor.mListeners.clear();
                this.mProcessors.remove(aVMDLDNSInfo.mHost);
                Locale locale3 = Locale.US;
                AVMDLLog.d(TAG, "remove all listeners and remove host");
            }
            sendPreParseMsg(aVMDLDNSInfo.mHost, aVMDLDNSInfo.mExpiredTime - System.currentTimeMillis());
            reportLog(aVMDLDNSInfo);
            this.mLock.unlock();
            Locale locale4 = Locale.US;
            AVMDLLog.d(TAG, "****end proc suc msg");
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public void processBackupParseMsg(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "proc parser msg  fail, info or host is null");
            return;
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "----proc parser msg what:" + i7 + " host:" + aVMDLDNSInfo.mHost);
        this.mLock.lock();
        try {
            AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
            if (aVMDLHostProcessor != null) {
                AVMDLLog.d(TAG, String.format(locale2, "----get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost));
                aVMDLHostProcessor.processMsg(i7, aVMDLDNSInfo);
            } else {
                AVMDLLog.d(TAG, "****get processor null for host:" + aVMDLDNSInfo.mHost);
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, "****end proc parser msg");
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public void processBatchParseMsg(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        String[] strArr;
        if (aVMDLDNSInfo == null || (strArr = aVMDLDNSInfo.mHosts) == null || strArr.length == 0) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "proc parser msg  fail, info or host is null");
            return;
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "----proc batch parse msg what:" + i7);
        if (mGlobalEnableParallel <= 0 && mGlobalMainType != 2) {
            new LocalDNSHosts(aVMDLDNSInfo.mHosts, this.mHandler).start();
            AVMDLLog.d(TAG, "****end proc batch parser msg");
            return;
        }
        try {
            new HTTPDNSHosts(aVMDLDNSInfo.mHosts, null, 2, this.mHandler).start();
        } catch (Exception e2) {
            AVMDLLog.d(TAG, String.format(Locale.US, "parse end create httpdnshosts fail" + e2, new Object[0]));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public void processDNSTypeChangedParseMsg(int i7, AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "proc main parse msg  fail, info or host is null");
            return;
        }
        Locale locale2 = Locale.US;
        AVMDLLog.d(TAG, "----proc dnstype change parse msg what:" + i7 + " host:" + aVMDLDNSInfo.mHost);
        this.mLock.lock();
        try {
            getInstance().addHost(aVMDLDNSInfo.mHost, null, aVMDLDNSInfo.mType);
            this.mLock.unlock();
            AVMDLLog.d(TAG, "****end proc main parse msg");
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public static void processHijack() {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "----process hijack old dnsmain:" + mGlobalMainType + " back:" + mGlobalBackType);
        int i7 = mGlobalMainType;
        if (i7 == 0) {
            mGlobalMainType = mGlobalBackType;
            mGlobalBackType = i7;
        }
        AVMDLLog.d(TAG, "****process hijack new dnsmain:" + mGlobalMainType + " back:" + mGlobalBackType);
    }

    private void removeListenerInternal(String str, AVMDLDNSParserListener aVMDLDNSParserListener) {
        if (TextUtils.isEmpty(str) || aVMDLDNSParserListener == null) {
            return;
        }
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, String.format(locale, "---remove listener:%s for host:%s", aVMDLDNSParserListener, str));
        this.mLock.lock();
        try {
            AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(str);
            AVMDLLog.d(TAG, String.format(locale, "get processor:%s", aVMDLHostProcessor));
            if (aVMDLHostProcessor != null) {
                AVMDLLog.d(TAG, "remove listener");
                aVMDLHostProcessor.mListeners.remove(aVMDLDNSParserListener);
            }
            if (aVMDLHostProcessor != null && aVMDLHostProcessor.mListeners.size() == 0) {
                AVMDLLog.d(TAG, "listeners empty for processors");
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, "****end remove listener");
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    private void reportLog(AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || TextUtils.isEmpty(aVMDLDNSInfo.mIpList) || mGlobalEnableDNSLog <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_type", "mdl_dns_log");
            jSONObject.put("dns_type", aVMDLDNSInfo.mType);
            jSONObject.put("ip_list", aVMDLDNSInfo.mIpList);
            AVMDLDataLoader.getInstance().onLogInfo(15, 0, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private void sendBatchParseMsg(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.d(TAG, "hosts null not need do batch parse");
            return;
        }
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(mGlobalMainType, strArr, (String) null, 0L, (String) null);
        Message message = new Message();
        message.what = 7;
        message.obj = aVMDLDNSInfo;
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "send msg for batch parse");
        this.mHandler.sendMessage(message);
    }

    private void sendPreParseMsg(String str, long j) {
        if (TextUtils.isEmpty(str) || j <= 0) {
            AVMDLLog.d(TAG, "host is null or delayTimeMs invalid,not support preparse");
            return;
        }
        if (mGlobalEnableRefresh > 0) {
            AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(mGlobalMainType, str, (String) null, 0L, (String) null);
            Message message = new Message();
            message.what = 4;
            message.obj = aVMDLDNSInfo;
            Locale locale = Locale.US;
            long j9 = j + 3000;
            AVMDLLog.d(TAG, "send preparse for host:" + aVMDLDNSInfo.mHost + " delayTime:" + j9);
            this.mHandler.sendMessageDelayed(message, j9);
        }
    }

    public static void setClientMaker(AVMDLNetClientMaker aVMDLNetClientMaker) {
        synchronized (AVMDLDNSParser.class) {
            if (aVMDLNetClientMaker != null) {
                try {
                    mNetClientMaker = aVMDLNetClientMaker;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static void setCustomHttpDNSParser(AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser) {
        synchronized (AVMDLDNSParser.class) {
            try {
                Locale locale = Locale.US;
                AVMDLLog.d(TAG, "set custom http dns parser:" + (aVMDLCustomHTTPDNSParser == null ? 0 : 1));
                if (aVMDLCustomHTTPDNSParser != null) {
                    mCustomHttpDNSParser = aVMDLCustomHTTPDNSParser;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static void setIntValue(int i7, int i9) {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "****set value:" + i9 + " for key:" + i7);
        synchronized (AVMDLDNSParser.class) {
            try {
                switch (i7) {
                    case 0:
                        mGlobalMainType = i9;
                        break;
                    case 1:
                        mGlobalBackType = i9;
                        break;
                    case 2:
                        mGlobalDefaultExpiredTime = i9;
                        break;
                    case 3:
                        mGlobalBackUpDelayedTime = i9;
                        break;
                    case 4:
                        mGlobalEnableParallel = i9;
                        break;
                    case 5:
                        mGlobalEnableBackUpIp = i9;
                        break;
                    case 6:
                        mGlobalEnableRefresh = i9;
                        break;
                    case 7:
                        mGlobalEnableDNSLog = i9;
                        break;
                    case 10:
                        mGlobalForceExpiredTime = i9;
                        break;
                    case 11:
                        mGloabalDisableParallelForExpiredCache = i9;
                        break;
                    case 12:
                        mGlobalBackUpDelayedTimeForExpiredCache = i9;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setStringValue(int i7, String str) {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "****set value:" + str + " for key:" + i7);
        synchronized (AVMDLDNSParser.class) {
            try {
                if (i7 != 8) {
                    if (i7 == 9 && !TextUtils.isEmpty(str)) {
                        mGlobalGoogleDNSParseHost = str;
                    }
                } else if (!TextUtils.isEmpty(str)) {
                    mGlobalOwnDNSParseHost = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateDNSInfo(String str, String str2, long j) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AVMDLLog.d(TAG, "ip direct info invalid");
            return;
        }
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(10, str, str2, (j + ((long) mGlobalDefaultExpiredTime)) * 1000, (String) null);
        AVMDLLog.d(TAG, "server iplist, host = " + str + " type = 10 iplist = " + str2);
        IPCache.getInstance().put(str, aVMDLDNSInfo);
    }

    public void addHost(String str, AVMDLDNSParserListener aVMDLDNSParserListener, int i7) {
        addListenerInternal(str, aVMDLDNSParserListener, i7);
    }

    public void doParseHosts(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.d(TAG, "hosts is null, not need do batch host parse");
            return;
        }
        int length = strArr.length;
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (!TextUtils.isEmpty(strArr[i7])) {
                if (IPCache.getInstance().get(strArr[i7]) != null) {
                    Locale locale = Locale.US;
                    AVMDLLog.d(TAG, "for host:" + strArr[i7] + " has dns info not need do batch parse");
                    strArr[i7] = null;
                    length += -1;
                } else {
                    this.mLock.lock();
                    try {
                        if (this.mProcessors.get(strArr[i7]) != null) {
                            Locale locale2 = Locale.US;
                            AVMDLLog.d(TAG, "for host:" + strArr[i7] + " has processor not need do batch parse");
                            strArr[i7] = null;
                            length--;
                        }
                    } finally {
                        this.mLock.unlock();
                    }
                }
            }
        }
        if (length == 0) {
            AVMDLLog.d(TAG, "has no hosts need do batch parse");
        } else {
            sendBatchParseMsg(strArr);
        }
    }

    public void postDNSInfoRefreshMsg(String str, int i7) {
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i7, str, (String) null, 0L, (String) null);
        Message message = new Message();
        message.what = 8;
        message.obj = aVMDLDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public void postParseHostMsg(String str, int i7) {
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i7, str, (String) null, 0L, (String) null);
        Message message = new Message();
        message.what = 5;
        message.obj = aVMDLDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public void release() {
    }

    public void removeHost(String str, AVMDLDNSParserListener aVMDLDNSParserListener) {
        removeListenerInternal(str, aVMDLDNSParserListener);
    }

    public void setBackUpIP(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        IPCache.getInstance().putBackUpIp(str, new AVMDLDNSInfo(11, str, str2, 0L, (String) null));
    }
}
