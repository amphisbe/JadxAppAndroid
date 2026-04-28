package com.ss.ttvideoengine.playermetrcis;

import android.os.Process;
import android.text.TextUtils;
import com.ss.ttvideoengine.NativeThreadInterface;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadCPU {
    private static final int INDEX_S_TIME = 13;
    private static final int INDEX_U_TIME = 12;
    private static final String MEDIA_LOAD_TAG = "MediaLoad";
    private static final String PROC_PATH = "/proc/self/stat";
    private static final String TAG = "ThreadCPU";
    private static final String TASK_PATH_PREFIX = "/proc/self/task/";
    private static final String TASK_PATH_SUFFIX = "/stat";
    public static NativeThreadInterface gNativeThreadInterface = null;
    private static final int kClockTicksMs = 10;
    public static boolean sCpuRefreshFix = false;
    public static boolean sUseNativeThread = false;
    private final ConcurrentHashMap<String, Object> mCpuMap = new ConcurrentHashMap<>();
    private CopyOnWriteArrayList<ThreadInfo> mStaticThreads = null;
    private CopyOnWriteArrayList<ThreadInfo> mSingleThreads = null;
    private CopyOnWriteArrayList<Integer> mNativeTids = null;
    private ThreadInfo total = null;
    private int mMdlCpuOverZero = 0;

    private ThreadInfo getMultiCpuTime(String str, ThreadInfo threadInfo, String str2) {
        Object obj;
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        long time = parseTime(str);
        if (time != -1) {
            HashMap<String, Object> map = threadInfo.mMutiThreadUsage;
            if (map != null) {
                if (map.containsKey(str2) && (obj = threadInfo.mMutiThreadUsage.get(str2)) != null && time - ((Long) obj).longValue() > 0) {
                    this.mMdlCpuOverZero++;
                }
                threadInfo.mMutiThreadUsage.put(str2, Long.valueOf(time));
            }
            threadInfo.cpuTime += time;
        }
        return threadInfo;
    }

    private ThreadInfo getSingleCpuTime(String str, ThreadInfo threadInfo) {
        NativeThreadInterface nativeThreadInterface;
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        if (!sUseNativeThread || (nativeThreadInterface = gNativeThreadInterface) == null) {
            long time = parseTime(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (threadInfo.currentTime == 0 || time == -1) {
                threadInfo.cpuUsage = -1.0f;
            } else {
                threadInfo.cpuUsage = (time - threadInfo.cpuTime) / (jCurrentTimeMillis - r4);
            }
            threadInfo.cpuTime = time;
            threadInfo.currentTime = jCurrentTimeMillis;
        } else {
            try {
                threadInfo.cpuUsage = nativeThreadInterface.getThreadCpuUsage(Integer.parseInt(threadInfo.pid));
            } catch (Exception unused) {
            }
        }
        return threadInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refresh$0() throws Throwable {
        HashSet<String> hashSet;
        String str;
        NativeThreadInterface nativeThreadInterface;
        if (sUseNativeThread && (nativeThreadInterface = gNativeThreadInterface) != null) {
            nativeThreadInterface.carethreadList(this.mNativeTids);
        }
        for (int i7 = 0; i7 < this.mStaticThreads.size(); i7++) {
            ThreadInfo threadInfo = this.mStaticThreads.get(i7);
            if (!sCpuRefreshFix || i7 != 0) {
                if (threadInfo.type == 2 && (hashSet = threadInfo.pids) != null && hashSet.size() > 0 && (str = threadInfo.pidName) != null && str.contains(MEDIA_LOAD_TAG)) {
                    this.mCpuMap.put("mdl_cpu_rate", Float.valueOf((float) (((double) this.mMdlCpuOverZero) / (((double) threadInfo.pids.size()) * 1.0d))));
                }
                refreshInternal(threadInfo);
            }
        }
        for (int i9 = 0; i9 < this.mSingleThreads.size(); i9++) {
            refreshInternal(this.mSingleThreads.get(i9));
        }
        ThreadInfo threadInfo2 = this.total;
        if (threadInfo2 == null || !sCpuRefreshFix) {
            return;
        }
        getProcInfo(threadInfo2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshForVV$1() throws Throwable {
        for (int i7 = 0; i7 < this.mSingleThreads.size(); i7++) {
            refreshInternal(this.mSingleThreads.get(i7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshStaticThreads$2() {
        File[] fileArrListFiles;
        try {
            File file = new File("/proc/" + Process.myPid() + "/task/");
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                String file3 = readFile(file2.getPath() + TASK_PATH_SUFFIX);
                if (!file3.isEmpty()) {
                    try {
                        transStaticThread(parseStat(file3));
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private ThreadInfo refreshCpu(ThreadInfo threadInfo) throws Throwable {
        if (threadInfo == null) {
            return null;
        }
        ThreadInfo threadInfo2 = this.total;
        if (threadInfo2 != null && !sCpuRefreshFix) {
            getProcInfo(threadInfo2);
        }
        int i7 = threadInfo.type;
        if (i7 == 1) {
            getSingleThreadInfoByID(threadInfo.pid, threadInfo);
        } else {
            if (i7 != 2 || threadInfo.pids == null) {
                return threadInfo;
            }
            threadInfo.cpuTime = 0L;
            if (threadInfo.currentTime == 0) {
                threadInfo.currentTime = System.currentTimeMillis();
            }
            getMultiThreadInfoByID(threadInfo.pids, threadInfo);
            if (threadInfo.cpuTimeStart == 0) {
                threadInfo.cpuTimeStart = threadInfo.cpuTime;
            } else {
                threadInfo.cpuUsage = (threadInfo.cpuTime - r2) / (System.currentTimeMillis() - threadInfo.currentTime);
            }
        }
        return threadInfo;
    }

    private void refreshForVV() {
        CopyOnWriteArrayList<ThreadInfo> copyOnWriteArrayList = this.mSingleThreads;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        if (this.mSingleThreads.size() <= 0 || this.mSingleThreads.get(0).cpuTime != -1) {
            EngineThreadPool.addExecuteTask(new a(this, 0));
        }
    }

    private void refreshInternal(ThreadInfo threadInfo) throws Throwable {
        String str;
        String lowerCase;
        refreshCpu(threadInfo);
        if (threadInfo == null || (str = threadInfo.pidName) == null) {
            return;
        }
        if (str.contains("-")) {
            int iIndexOf = threadInfo.pidName.indexOf("-");
            if (iIndexOf > 0) {
                lowerCase = threadInfo.pidName.substring(0, iIndexOf);
                if (lowerCase != null) {
                    lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                }
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = threadInfo.pidName.toLowerCase(Locale.ROOT);
        }
        if (lowerCase != null) {
            if (!sCpuRefreshFix) {
                this.mCpuMap.put(lowerCase, Float.valueOf(threadInfo.cpuUsage));
                return;
            }
            float f5 = threadInfo.cpuUsage;
            if (f5 != -1.0f) {
                this.mCpuMap.put(lowerCase, Float.valueOf(f5));
            }
        }
    }

    public ThreadInfo getMultiThreadInfoByID(HashSet<String> hashSet, ThreadInfo threadInfo) throws Throwable {
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        this.mMdlCpuOverZero = 0;
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String file = readFile(TASK_PATH_PREFIX + next + TASK_PATH_SUFFIX);
            if (file == null || file.isEmpty()) {
                it.remove();
            } else {
                getMultiCpuTime(file, threadInfo, next);
            }
        }
        return threadInfo;
    }

    public Map<String, Object> getPlayerThreads() {
        return new HashMap(this.mCpuMap);
    }

    public ThreadInfo getProcInfo(ThreadInfo threadInfo) {
        if (!sUseNativeThread || gNativeThreadInterface == null) {
            getSingleCpuTime(readFile("/proc/self/stat"), threadInfo);
        } else {
            getSingleCpuTime(null, threadInfo);
        }
        float f5 = threadInfo.cpuUsage;
        if (f5 > 0.0f) {
            this.mCpuMap.put("proc", Float.valueOf(f5));
        }
        return threadInfo;
    }

    public ThreadInfo getSingleThreadInfoByID(String str, ThreadInfo threadInfo) {
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        if (str == null) {
            return threadInfo;
        }
        getSingleCpuTime(readFile(TASK_PATH_PREFIX + str + TASK_PATH_SUFFIX), threadInfo);
        return threadInfo;
    }

    public void initProc(String str, int i7) {
        ThreadInfo threadInfo = new ThreadInfo();
        threadInfo.pidName = str;
        if (str == null || !str.equals(MEDIA_LOAD_TAG)) {
            threadInfo.type = 1;
        } else {
            threadInfo.type = 2;
        }
        this.mStaticThreads.add(threadInfo);
    }

    public boolean initThreadMonitor(ArrayList<String> arrayList) {
        int i7 = 0;
        if (arrayList == null) {
            return false;
        }
        this.mStaticThreads = new CopyOnWriteArrayList<>();
        this.mSingleThreads = new CopyOnWriteArrayList<>();
        this.mNativeTids = new CopyOnWriteArrayList<>();
        ThreadInfo threadInfo = new ThreadInfo();
        threadInfo.pidName = "proc";
        threadInfo.type = 1;
        this.total = threadInfo;
        ThreadInfo threadInfo2 = new ThreadInfo();
        threadInfo2.pidName = "self";
        threadInfo2.pid = Process.myPid() + "";
        threadInfo2.type = 1;
        this.mStaticThreads.add(threadInfo2);
        while (i7 < arrayList.size()) {
            String str = arrayList.get(i7);
            i7++;
            initProc(str, i7);
        }
        return true;
    }

    public String[] parseStat(String str) {
        char[] charArray = str.toCharArray();
        String str2 = null;
        String str3 = null;
        int i7 = 0;
        int i9 = 0;
        while (true) {
            if (i7 >= charArray.length) {
                break;
            }
            char c5 = charArray[i7];
            if (c5 == ' ' && str3 == null) {
                str3 = new String(charArray, 0, i7);
            }
            if (c5 == '(') {
                i9 = i7 + 1;
            }
            if (c5 == ')') {
                str2 = new String(charArray, i9, i7 - i9);
                break;
            }
            i7++;
        }
        return new String[]{str3, str2};
    }

    public long parseTime(String str) {
        if (str == null || str.isEmpty()) {
            return -1L;
        }
        char[] charArray = str.toCharArray();
        String str2 = null;
        int i7 = 0;
        String str3 = null;
        int i9 = 0;
        int i10 = 0;
        boolean z3 = false;
        while (true) {
            if (i7 >= charArray.length) {
                break;
            }
            char c5 = charArray[i7];
            if (c5 == ' ') {
                if (i9 != 12) {
                    if (i9 == 13) {
                        str2 = new String(charArray, i10, i7 - i10);
                        break;
                    }
                } else {
                    str3 = new String(charArray, i10, i7 - i10);
                }
                if (z3) {
                    i9++;
                    i10 = i7 + 1;
                }
            }
            if (c5 == ')') {
                z3 = true;
            }
            i7++;
        }
        if (str3 == null || str2 == null) {
            return -1L;
        }
        try {
            return (Integer.parseInt(str3) + Integer.parseInt(str2)) * 10;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public String readFile(String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                bufferedInputStream = new BufferedInputStream(fileInputStream);
            } catch (Exception unused) {
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i7 = bufferedInputStream.read(bArr);
                    if (i7 == -1) {
                        break;
                    }
                    sb2.append(new String(bArr, 0, i7));
                }
                String string = sb2.toString();
                try {
                    bufferedInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                try {
                    fileInputStream.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
                return string;
            } catch (Exception unused2) {
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                return "";
            } catch (Throwable th3) {
                th = th3;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                if (fileInputStream == null) {
                    throw th;
                }
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e14) {
                    e14.printStackTrace();
                    throw th;
                }
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            bufferedInputStream = null;
        }
    }

    public void refresh() {
        EngineThreadPool.addExecuteTask(new a(this, 1));
    }

    public void refreshSingleThreads(String str) {
        if (TextUtils.isEmpty(str) || this.mSingleThreads == null) {
            return;
        }
        String[] strArrSplit = str.split("=|;");
        this.mSingleThreads.clear();
        this.mNativeTids.clear();
        for (int i7 = 0; i7 < strArrSplit.length - 1; i7 += 2) {
            ThreadInfo threadInfo = new ThreadInfo();
            threadInfo.type = 1;
            threadInfo.pidName = strArrSplit[i7];
            int i9 = i7 + 1;
            threadInfo.pid = strArrSplit[i9];
            this.mSingleThreads.add(threadInfo);
            if (sUseNativeThread) {
                try {
                    this.mNativeTids.add(Integer.valueOf(Integer.parseInt(strArrSplit[i9])));
                } catch (Exception unused) {
                }
            }
        }
    }

    public void refreshStaticThreads() {
        EngineThreadPool.addExecuteTask(new a(this, 2));
    }

    public void refreshWhenBegin() {
        refreshForVV();
    }

    public void refreshWhenEnd() {
        refreshForVV();
    }

    public boolean transMulti(String[] strArr, int i7) {
        HashSet<String> hashSet;
        if (this.mStaticThreads.get(i7).pids == null) {
            this.mStaticThreads.get(i7).pids = new HashSet<>();
        }
        if (this.mStaticThreads.get(i7).mMutiThreadUsage == null) {
            this.mStaticThreads.get(i7).mMutiThreadUsage = new HashMap<>();
        }
        if (this.mStaticThreads.get(i7).pids == null || (hashSet = this.mStaticThreads.get(i7).pids) == null || hashSet.contains(strArr[0])) {
            return true;
        }
        hashSet.add(strArr[0]);
        return true;
    }

    public void transStaticThread(String[] strArr) {
        for (int i7 = 1; i7 < this.mStaticThreads.size() + 1; i7++) {
            if (strArr.length == 2 && strArr[1].startsWith(this.mStaticThreads.get(i7).pidName)) {
                if (this.mStaticThreads.get(i7).type == 2) {
                    transMulti(strArr, i7);
                    return;
                }
                ThreadInfo threadInfo = this.mStaticThreads.get(i7);
                threadInfo.reset();
                threadInfo.pid = strArr[0];
                threadInfo.currentTime = System.currentTimeMillis();
                return;
            }
        }
    }
}
