package com.kuaishou.security.kste.logic.report;

import com.kuaishou.security.kste.logic.base.XRay;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class KVGTrace {
    public static final ConcurrentHashMap errorTrace = new ConcurrentHashMap();
    public static final ConcurrentHashMap methodTrace = new ConcurrentHashMap();

    public static void pushE(int i7) {
        errorTrace.put(Long.valueOf(System.currentTimeMillis()), String.format(Locale.getDefault(), "%d", Integer.valueOf(i7)));
    }

    public static void pushS(int i7) {
        methodTrace.put(Long.valueOf(System.currentTimeMillis()), String.format(Locale.getDefault(), "%d", Integer.valueOf(i7)));
    }

    public static void pushSTime(int i7, long j) {
        methodTrace.put(Long.valueOf(j), String.format(Locale.getDefault(), "%d", Integer.valueOf(i7)));
    }

    public static String shuffleE() {
        StringBuffer stringBuffer = new StringBuffer();
        ConcurrentHashMap concurrentHashMap = errorTrace;
        if (concurrentHashMap.size() != 0) {
            TreeMap treeMap = new TreeMap(concurrentHashMap);
            stringBuffer.append("***errorbt***");
            for (Map.Entry entry : treeMap.entrySet()) {
                stringBuffer.append(String.format(Locale.getDefault(), "{%s:%s}", entry.getKey(), entry.getValue()));
            }
        }
        ConcurrentHashMap concurrentHashMap2 = methodTrace;
        if (concurrentHashMap2.size() != 0) {
            TreeMap treeMap2 = new TreeMap(concurrentHashMap2);
            stringBuffer.append("****commonbt****");
            for (Map.Entry entry2 : treeMap2.entrySet()) {
                stringBuffer.append(String.format(Locale.getDefault(), "{%s:%s}", entry2.getKey(), entry2.getValue()));
            }
        }
        XRay.get().getMInitParams();
        stringBuffer.append(">>>>>sostatus[unknown] preparestate[unknown]<<<<<<<<<<<<");
        stringBuffer.insert(0, String.format("initbegintime[%d]%s->", 0, "unknown"));
        return stringBuffer.toString();
    }
}
