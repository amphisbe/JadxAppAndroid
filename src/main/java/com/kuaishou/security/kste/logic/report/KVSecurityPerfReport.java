package com.kuaishou.security.kste.logic.report;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.base.InitCommonKSTEParams;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class KVSecurityPerfReport {
    public static final float CUSTOM_EVENT_RATIO_RANDOM = new Random().nextFloat();
    public static final String KWAI_LOGGER_KSGUARD = "ksguard_custom_perf_key";
    public static final String KWAI_LOGGER_KSGUARD_APPEND = "append";
    public static final String KWAI_LOGGER_KSGUARD_APPKEY = "appkey";
    public static final String KWAI_LOGGER_KSGUARD_DID = "did";
    public static final String KWAI_LOGGER_KSGUARD_DINFO = "dinfo";
    public static final String KWAI_LOGGER_KSGUARD_EGID = "egid";
    public static final String KWAI_LOGGER_KSGUARD_ERRORCODE = "errorCode";
    public static final String KWAI_LOGGER_KSGUARD_ERRPRTRACK = "errorTrack";
    public static final String KWAI_LOGGER_KSGUARD_FAILRECORDS = "failRecord";
    public static final String KWAI_LOGGER_KSGUARD_FEATURE = "feature";
    public static final String KWAI_LOGGER_KSGUARD_FIRSTRUNAPP = "firstRunApp";
    public static final String KWAI_LOGGER_KSGUARD_INITMODE = "initMode";
    public static final String KWAI_LOGGER_KSGUARD_ISCOLDSTART = "isColdStart";
    public static final String KWAI_LOGGER_KSGUARD_ISFOREGROUND = "isForeground";
    public static final String KWAI_LOGGER_KSGUARD_KGUNIQUEUUID = "kgUniqueUUID";
    public static final String KWAI_LOGGER_KSGUARD_KWAIGUNIQUEUUID = "kwaigUniqueUUID";
    public static final String KWAI_LOGGER_KSGUARD_MEMINFO = "memInfo";
    public static final String KWAI_LOGGER_KSGUARD_MSG = "msg";
    public static final String KWAI_LOGGER_KSGUARD_OCCURTIME = "occurTime";
    public static final String KWAI_LOGGER_KSGUARD_OSAPIVERSION = "osVersion";
    public static final String KWAI_LOGGER_KSGUARD_PID = "pid";
    public static final String KWAI_LOGGER_KSGUARD_PKGNAME = "pkgname";
    public static final String KWAI_LOGGER_KSGUARD_PROCESSNAME = "processName";
    public static final String KWAI_LOGGER_KSGUARD_PRODUCTNAME = "productName";
    public static final String KWAI_LOGGER_KSGUARD_REPORTTAG = "reportTag";
    public static final String KWAI_LOGGER_KSGUARD_REPORTTYPE = "reportType";
    public static final String KWAI_LOGGER_KSGUARD_SBEOLOAD = "beo";
    public static final String KWAI_LOGGER_KSGUARD_SDKVERSION = "sdkversion";
    public static final String KWAI_LOGGER_KSGUARD_SPFAILDETAIL = "spFailDetail";
    public static final String KWAI_LOGGER_KSGUARD_SPFAILTIMES = "spFailTimes";
    public static final String KWAI_LOGGER_KSGUARD_THREADID = "threadId";
    public static final String KWAI_LOGGER_KSGUARD_THREADNASME = "threadName";
    public static final String KWAI_LOGGER_KSGUARD_WBINDEX = "wbindex";
    public static String ksSessionId = "";

    public enum REPORTTYPE {
        RATIO(0),
        FULL(1),
        IGNORE(2);

        public final int value;

        REPORTTYPE(int i7) {
            this.value = i7;
        }

        public int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'KSG_INITFAILURE' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public final class TAG {
        public static final /* synthetic */ TAG[] $VALUES;
        public static final TAG KSG_EXCEPTION;
        public static final TAG KSG_INITFAILURE;
        public static final TAG KSG_INITSUCCESS;
        public static final TAG KSG_LITE;
        public static final TAG KSG_LOADSOFAIL;
        public static final TAG KSG_PREFWATCH;
        public final REPORTTYPE reportType;
        public final int value;

        static {
            REPORTTYPE reporttype = REPORTTYPE.FULL;
            TAG tag = new TAG("KSG_INITFAILURE", 0, 0, reporttype);
            KSG_INITFAILURE = tag;
            TAG tag2 = new TAG("KSG_INITSUCCESS", 1, 1);
            KSG_INITSUCCESS = tag2;
            TAG tag3 = new TAG("KSG_PREFWATCH", 2, 2, REPORTTYPE.RATIO);
            KSG_PREFWATCH = tag3;
            TAG tag4 = new TAG("KSG_EXCEPTION", 3, 3, reporttype);
            KSG_EXCEPTION = tag4;
            TAG tag5 = new TAG("KSG_LOADSOFAIL", 4, 4, reporttype);
            KSG_LOADSOFAIL = tag5;
            TAG tag6 = new TAG("KSG_LITE", 5, 5, reporttype);
            KSG_LITE = tag6;
            $VALUES = new TAG[]{tag, tag2, tag3, tag4, tag5, tag6};
        }

        public TAG(String str, int i7, int i9) {
            this.value = i9;
            this.reportType = REPORTTYPE.IGNORE;
        }

        public static TAG valueOf(String str) {
            return (TAG) Enum.valueOf(TAG.class, str);
        }

        public static TAG[] values() {
            return (TAG[]) $VALUES.clone();
        }

        public REPORTTYPE getReportType() {
            return this.reportType;
        }

        public int getValue() {
            return this.value;
        }

        public TAG(String str, int i7, int i9, REPORTTYPE reporttype) {
            this.value = i9;
            this.reportType = reporttype;
        }
    }

    public static String getKgSessionId() {
        if (TextUtils.isEmpty(ksSessionId)) {
            ksSessionId = String.format("%d-%d-%d", Long.valueOf(System.currentTimeMillis()), Long.valueOf(new Random().nextLong()), Long.valueOf(new Random().nextLong()));
        }
        return ksSessionId;
    }

    public static void report(TAG tag, InitCommonKSTEParams initCommonKSTEParams, String str, int i7) {
        reportImpl(tag, initCommonKSTEParams, str, i7, null);
    }

    public static void reportImpl(TAG tag, InitCommonKSTEParams initCommonKSTEParams, String str, int i7, JSONObject jSONObject) {
        if (initCommonKSTEParams.context() == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (tag.getReportType() == REPORTTYPE.FULL || (tag.getReportType() == REPORTTYPE.RATIO && CUSTOM_EVENT_RATIO_RANDOM < 0.001f)) {
            try {
                jSONObject2.put(KWAI_LOGGER_KSGUARD_OSAPIVERSION, String.valueOf(Build.VERSION.SDK_INT));
                jSONObject2.put(KWAI_LOGGER_KSGUARD_MEMINFO, String.format("use/total[%d/%d]", Long.valueOf(Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()), Long.valueOf(Runtime.getRuntime().totalMemory())));
                jSONObject2.put(KWAI_LOGGER_KSGUARD_DID, initCommonKSTEParams.did());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_PRODUCTNAME, initCommonKSTEParams.appKPN());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_APPKEY, initCommonKSTEParams.appkey());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_INITMODE, initCommonKSTEParams.initMode().getIntValue());
                jSONObject2.put("errorCode", i7);
                if (str == null) {
                    str = "";
                }
                jSONObject2.put("msg", str);
                jSONObject2.put(KWAI_LOGGER_KSGUARD_PKGNAME, initCommonKSTEParams.context().getPackageName());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_ERRPRTRACK, KVGTrace.shuffleE());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_KGUNIQUEUUID, getKgSessionId());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_REPORTTAG, tag.getValue());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_PID, String.valueOf(Process.myPid()));
                jSONObject2.put(KWAI_LOGGER_KSGUARD_THREADNASME, String.valueOf(Thread.currentThread().getName()));
                jSONObject2.put(KWAI_LOGGER_KSGUARD_THREADID, String.valueOf(Thread.currentThread().getId()));
                String strValueOf = "UNKNOWN";
                jSONObject2.put(KWAI_LOGGER_KSGUARD_KWAIGUNIQUEUUID, KVSecurityTrack.getDelegateCb() == null ? "UNKNOWN" : KVSecurityTrack.getDelegateCb().getSessionId());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_ISFOREGROUND, KVSecurityTrack.getDelegateCb() == null ? "UNKNOWN" : String.valueOf(KVSecurityTrack.getDelegateCb().isAppOnForeground()));
                if (KVSecurityTrack.getDelegateCb() != null) {
                    strValueOf = String.valueOf(KVSecurityTrack.getDelegateCb().isColdStart());
                }
                jSONObject2.put(KWAI_LOGGER_KSGUARD_ISCOLDSTART, strValueOf);
                jSONObject2.put(KWAI_LOGGER_KSGUARD_OCCURTIME, System.currentTimeMillis());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_FIRSTRUNAPP, KVSecurityUtility.get(initCommonKSTEParams.context()).isFirstRunHostApp());
                if (jSONObject != null) {
                    jSONObject2.put(KWAI_LOGGER_KSGUARD_APPEND, jSONObject);
                }
                jSONObject2.put(KWAI_LOGGER_KSGUARD_REPORTTYPE, tag.getReportType().getValue());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ua", System.getProperty("http.agent"));
                jSONObject3.put("model", Build.MODEL);
                jSONObject3.put("abi", Build.CPU_ABI + "," + Build.CPU_ABI2);
                jSONObject3.put("board", Build.BOARD);
                jSONObject3.put("device", Build.DEVICE);
                jSONObject3.put("manufacturer", Build.MANUFACTURER);
                jSONObject3.put("fp", Build.FINGERPRINT);
                KVSecurityUtility.get(initCommonKSTEParams.context());
                jSONObject3.put("signmd5", KVSecurityUtility.getSignatureMd5(initCommonKSTEParams.context()));
                jSONObject3.put(KWAI_LOGGER_KSGUARD_PKGNAME, initCommonKSTEParams.context().getPackageName());
                jSONObject3.put("apkpath", initCommonKSTEParams.context().getPackageCodePath());
                jSONObject3.put("udid", Settings.Secure.getString(initCommonKSTEParams.context().getContentResolver(), "android_id"));
                jSONObject3.put("apkmd5", KVSecurityUtility.get(initCommonKSTEParams.context()).getHostApkMd5());
                jSONObject3.put("startuptime", System.currentTimeMillis() - SystemClock.elapsedRealtime());
                jSONObject2.put(KWAI_LOGGER_KSGUARD_DINFO, jSONObject3);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void reportSchedule() {
    }
}
