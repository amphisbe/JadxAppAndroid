package com.ss.mediakit.net;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLDNSManager {
    public static Map<Integer, CreateConstructor> dnsMap;
    private static volatile AVMDLDNSManager mInstance;

    private AVMDLDNSManager() throws Exception {
        dnsMap = new HashMap();
        initDnsMap();
    }

    public static AVMDLDNSManager getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDNSManager.class) {
                if (mInstance == null) {
                    try {
                        mInstance = new AVMDLDNSManager();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        mInstance = null;
                    }
                }
            }
        }
        return mInstance;
    }

    private void initDnsMap() throws Exception {
        DefaultConstructor defaultConstructor = new DefaultConstructor();
        dnsMap.put(1, defaultConstructor);
        dnsMap.put(2, defaultConstructor);
        dnsMap.put(3, defaultConstructor);
    }

    public synchronized CreateConstructor getCreateConstructor(int i7) throws Exception {
        if (!dnsMap.containsKey(Integer.valueOf(i7))) {
            return null;
        }
        return dnsMap.get(Integer.valueOf(i7));
    }

    public synchronized void registerDnsConstructor(int i7, CreateConstructor createConstructor) {
        try {
            dnsMap.put(Integer.valueOf(i7), createConstructor);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
