package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class IPCache {
    private static final String TAG = "AVMDLIPCache";
    private static volatile IPCache mInstance = null;
    private static String mNetExtraInfo = null;
    private static int mNetType = -1;
    private ConcurrentHashMap<String, AVMDLDNSInfo> mDNSRecord = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, AVMDLDNSInfo> mBackUps = new ConcurrentHashMap<>();
    private Lock lock = new ReentrantLock();
    private Lock backUplock = new ReentrantLock();

    private IPCache() {
    }

    public static IPCache getInstance() {
        if (mInstance == null) {
            synchronized (IPCache.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new IPCache();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static void setCurNetExtraInfo(String str) {
        mNetExtraInfo = str;
    }

    public void clear() {
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public AVMDLDNSInfo get(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            AVMDLDNSInfo aVMDLDNSInfo = concurrentHashMap != null ? concurrentHashMap.get(str) : null;
            if (aVMDLDNSInfo != null && !TextUtils.isEmpty(aVMDLDNSInfo.mIpList) && AVMDLDNSParser.mGlobalEnableBackUpIp > 0) {
                Locale locale = Locale.US;
                AVMDLLog.d(TAG, "enable backup try get backup ip for:" + str);
                AVMDLDNSInfo backUpIp = getBackUpIp(str);
                if (backUpIp != null && !TextUtils.isEmpty(backUpIp.mIpList)) {
                    AVMDLLog.d(TAG, "succ get backup ip:" + backUpIp.mIpList);
                    aVMDLDNSInfo.mIpList += "," + backUpIp.mIpList;
                }
            }
            this.lock.unlock();
            return aVMDLDNSInfo;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public AVMDLDNSInfo getBackUpIp(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.backUplock.lock();
        try {
            return this.mBackUps.get(str);
        } finally {
            this.backUplock.unlock();
        }
    }

    public String getCurNetExtraInfo() {
        return mNetExtraInfo;
    }

    public int getCurNetType() {
        return mNetType;
    }

    public int getRecordSize() {
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            return concurrentHashMap != null ? concurrentHashMap.size() : -1;
        } finally {
            this.lock.unlock();
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void put(String str, AVMDLDNSInfo aVMDLDNSInfo) {
        int i7;
        if (aVMDLDNSInfo == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null) {
                AVMDLDNSInfo aVMDLDNSInfo2 = concurrentHashMap.get(str);
                if (AVMDLDNSParser.mGlobalEnableParallel > 0 && aVMDLDNSInfo2 != null && (i7 = aVMDLDNSInfo.mType) == 0 && aVMDLDNSInfo2.mType > i7 && aVMDLDNSInfo2.mExpiredTime > System.currentTimeMillis()) {
                    Locale locale = Locale.US;
                    AVMDLLog.d(TAG, "put for host:" + str + " enable parallel info.type:" + aVMDLDNSInfo.mType + " info.expiredT:" + aVMDLDNSInfo.mExpiredTime + " cache.type:" + aVMDLDNSInfo2.mType + " cache.expiredT:" + aVMDLDNSInfo2.mExpiredTime + " curT:" + System.currentTimeMillis() + " info can not replace cache");
                    return;
                }
                Locale locale2 = Locale.US;
                AVMDLLog.d(TAG, "put for host:" + aVMDLDNSInfo.mHost + " type:" + aVMDLDNSInfo.mType + " ip:" + aVMDLDNSInfo.mIpList);
                this.mDNSRecord.put(str, aVMDLDNSInfo);
            }
            this.lock.unlock();
            AVMDLLog.d(TAG, "update dns info to native");
            AVMDLDataLoader.getInstance().updateDNSInfo(str, aVMDLDNSInfo.mIpList, aVMDLDNSInfo.mExpiredTime, null, aVMDLDNSInfo.mType);
        } finally {
            this.lock.unlock();
        }
    }

    public void putBackUpIp(String str, AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.backUplock.lock();
        try {
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "put backupip for host:" + aVMDLDNSInfo.mHost + " type:" + aVMDLDNSInfo.mType + " ip:" + aVMDLDNSInfo.mIpList);
            this.mBackUps.put(str, aVMDLDNSInfo);
        } finally {
            this.backUplock.unlock();
        }
    }

    public void setCurNetType(int i7) {
        mNetType = i7;
    }
}
