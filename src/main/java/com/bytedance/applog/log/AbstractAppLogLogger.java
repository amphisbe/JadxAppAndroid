package com.bytedance.applog.log;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAppLogLogger implements IAppLogLogger {
    private static final char CHAR_PLACEHOLDER = ' ';
    private static final Map<String, IAppLogLogger> loggerMap = new ConcurrentHashMap();
    private String appId;
    private final List<String> loggerTags;

    public AbstractAppLogLogger() {
        ArrayList arrayList = new ArrayList();
        this.loggerTags = arrayList;
        arrayList.add("logger@" + hashCode());
    }

    public static IAppLogLogger getLogger(String str) {
        return loggerMap.get(str);
    }

    private String toString(Object obj) {
        return obj != null ? obj.toString() : "";
    }

    public String format(String str, Object... objArr) {
        try {
            StringBuilder sb2 = new StringBuilder();
            if (objArr == null || objArr.length == 0 || !str.contains(JsonUtils.EMPTY_JSON)) {
                sb2.append(str);
            } else {
                int length = str.length();
                int i7 = 0;
                int i9 = 0;
                while (i7 < length) {
                    char cCharAt = str.charAt(i7);
                    char cCharAt2 = i7 < length + (-1) ? str.charAt(i7 + 1) : CHAR_PLACEHOLDER;
                    if (cCharAt == '{' && cCharAt2 == '}') {
                        if (i9 < objArr.length) {
                            sb2.append(toString(objArr[i9]));
                            i9++;
                        }
                        i7++;
                    } else {
                        sb2.append(cCharAt);
                    }
                    i7++;
                }
            }
            return sb2.toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public List<String> getTags(List<String> list) {
        if (list == null || list.size() <= 0) {
            return this.loggerTags;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.loggerTags);
        arrayList.addAll(list);
        return arrayList;
    }

    public void process(int i7, int i9, List<String> list, Throwable th, String str, Object... objArr) {
        if (LogProcessorHolder.noAnyProcessor()) {
            return;
        }
        LogInfo logInfoBuild = LogInfo.builder().appId(this.appId).category(i7).level(i9).thread(Thread.currentThread().getName()).throwable(th).tags(getTags(list)).message(format(str, objArr)).build();
        LogProcessorHolder.commonProcess(logInfoBuild);
        ILogProcessor appProcessor = LogProcessorHolder.getAppProcessor(this.appId);
        if (appProcessor != null) {
            appProcessor.onLog(logInfoBuild);
        }
    }

    @Override // com.bytedance.applog.log.IAppLogLogger
    public void setAppId(String str) {
        this.appId = str;
        loggerMap.put(str, this);
        debug("Current logger bind to appId {}", str);
    }
}
