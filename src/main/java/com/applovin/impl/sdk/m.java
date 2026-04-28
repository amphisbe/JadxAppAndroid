package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f15790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f15791c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f15794f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15789a = "FileManager";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f15792d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f15793e = new HashSet();

    public m(k kVar) {
        this.f15790b = kVar;
        this.f15791c = kVar.O();
        this.f15794f = ((Boolean) kVar.a(l4.f14381R0)).booleanValue();
    }

    private boolean e(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f15792d) {
            try {
                if (this.f15793e.contains(absolutePath)) {
                    return false;
                }
                d(file);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean g(File file) {
        if (o.a()) {
            this.f15791c.a("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            d(file);
            boolean zDelete = file.delete();
            if (!zDelete) {
                HashMap<String, String> mapHashMap = CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath());
                mapHashMap.put("details", b(file));
                this.f15790b.E().a(y1.f16355v0, "removeFile", mapHashMap);
            }
            h(file);
            return zDelete;
        } catch (Throwable th) {
            try {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.f15790b.E().a("FileManager", "removeFile", th);
                h(file);
                return false;
            } catch (Throwable th2) {
                h(file);
                throw th2;
            }
        }
    }

    private void h(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f15792d) {
            try {
                if (!this.f15793e.remove(absolutePath)) {
                    this.f15790b.E().a(y1.f16355v0, "unlockFile", CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, absolutePath));
                }
                this.f15792d.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(com.applovin.impl.sdk.ad.b bVar, Context context) {
        this.f15790b.q0().a((w4) new f6(this.f15790b, false, "removeCachedResourcesForAd", new y(this, bVar, context, 0)), r5.b.CACHING);
    }

    public void d(com.applovin.impl.sdk.ad.b bVar, Context context) {
        this.f15790b.q0().a((w4) new f6(this.f15790b, false, "removeCachedVideoResourceForAd", new y(this, bVar, context, 1)), r5.b.CACHING);
    }

    public String f(File file) throws Throwable {
        if (file == null) {
            return null;
        }
        if (o.a()) {
            this.f15791c.a("FileManager", "Reading resource from filesystem: " + file.getName());
        }
        boolean z3 = true;
        try {
        } catch (Throwable th) {
            th = th;
            z3 = false;
        }
        try {
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            d(file);
                            String strA = a(fileInputStream);
                            boolean z7 = strA == null;
                            fileInputStream.close();
                            if (z7 && ((Boolean) this.f15790b.a(l4.f14330J0)).booleanValue()) {
                                a(file, "removeFileAfterReadFail");
                            }
                            h(file);
                            return strA;
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (FileNotFoundException e2) {
                        if (o.a()) {
                            this.f15791c.d("FileManager", "File not found. " + e2);
                        }
                        this.f15791c.a("FileManager", e2);
                        this.f15790b.E().a("FileManager", "readFileNotFound", e2);
                        if (0 != 0 && ((Boolean) this.f15790b.a(l4.f14330J0)).booleanValue()) {
                            a(file, "removeFileAfterReadFail");
                        }
                        h(file);
                        return null;
                    }
                } catch (Throwable th4) {
                    if (o.a()) {
                        this.f15791c.a("FileManager", "Unknown failure to read file.", th4);
                    }
                    this.f15791c.a("FileManager", th4);
                    this.f15790b.E().a("FileManager", "readFile", th4);
                    if (((Boolean) this.f15790b.a(l4.f14330J0)).booleanValue()) {
                        a(file, "removeFileAfterReadFail");
                    }
                    h(file);
                    return null;
                }
            } catch (IOException e10) {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Failed to read file: " + file.getName() + e10);
                }
                this.f15791c.a("FileManager", e10);
                this.f15790b.E().a("FileManager", "readFileIO", e10);
                if (((Boolean) this.f15790b.a(l4.f14330J0)).booleanValue()) {
                    a(file, "removeFileAfterReadFail");
                }
                h(file);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            if (z3 && ((Boolean) this.f15790b.a(l4.f14330J0)).booleanValue()) {
                a(file, "removeFileAfterReadFail");
            }
            h(file);
            throw th;
        }
    }

    private boolean c(File file) {
        boolean zContains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f15792d) {
            zContains = this.f15793e.contains(absolutePath);
        }
        return zContains;
    }

    private void d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f15792d) {
            boolean zAdd = this.f15793e.add(absolutePath);
            while (!zAdd) {
                try {
                    this.f15792d.wait();
                    zAdd = this.f15793e.add(absolutePath);
                } catch (InterruptedException e2) {
                    if (o.a()) {
                        this.f15791c.a("FileManager", "Lock '" + absolutePath + "' interrupted", e2);
                    }
                    throw new RuntimeException(e2);
                }
            }
        }
    }

    public File a(String str, Context context) {
        return a(str, true, context);
    }

    public void b(Context context) {
        if (this.f15790b.E0()) {
            if (o.a()) {
                this.f15791c.a("FileManager", "Compacting cache...");
            }
            a(a(context), context);
        }
    }

    private File a(String str, boolean z3, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (o.a()) {
                this.f15791c.a("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (o.a()) {
            Z1.a.y("Looking up cached resource: ", str, this.f15791c, "FileManager");
        }
        if (str.contains(RewardPlus.ICON)) {
            str = str.replace("/", "_").replace(".", "_");
        }
        File fileD = d(context);
        File file = new File(fileD, str);
        if (z3) {
            try {
                fileD.mkdirs();
            } catch (Throwable th) {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Unable to make cache directory at " + fileD, th);
                }
                this.f15790b.E().a("FileManager", "createCacheDir", th);
                return null;
            }
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.applovin.impl.sdk.ad.b bVar, Context context) {
        if (bVar.w0() == null) {
            return;
        }
        g(a(bVar.w0().getLastPathSegment(), context));
    }

    private List c(Context context) {
        File[] fileArrListFiles;
        File fileD = d(context);
        if (fileD.isDirectory() && (fileArrListFiles = fileD.listFiles()) != null) {
            return Arrays.asList(fileArrListFiles);
        }
        return Collections.emptyList();
    }

    public void e(Context context) {
        try {
            a(".nomedia", context);
            File file = new File(d(context), ".nomedia");
            if (a(file)) {
                return;
            }
            if (o.a()) {
                this.f15791c.a("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (o.a()) {
                this.f15791c.b("FileManager", "Failed to create .nomedia file");
            }
            this.f15790b.E().a(y1.f16355v0, "createNoMediaFile");
        } catch (IOException e2) {
            if (o.a()) {
                this.f15791c.a("FileManager", "Failed to create .nomedia file", e2);
            }
        }
    }

    private String b(File file) {
        try {
            boolean zExists = file.exists();
            boolean zIsDirectory = file.isDirectory();
            String[] list = file.list();
            boolean z3 = false;
            boolean z7 = zIsDirectory && list != null && list.length == 0;
            File parentFile = file.getParentFile();
            boolean z10 = parentFile != null && parentFile.exists();
            if (z10 && parentFile.canWrite()) {
                z3 = true;
            }
            return "fileExists: " + zExists + "\nisDirectory: " + zIsDirectory + "\nisEmptyDirectory: " + z7 + "\nparentDirectoryExists: " + z10 + "\nisParentDirectoryWritable: " + z3;
        } catch (Throwable th) {
            return "Error retrieving file deletion failure reason: " + th;
        }
    }

    private File d(Context context) {
        return new File(context.getFilesDir(), CampaignEx.JSON_KEY_AD_AL);
    }

    public boolean c(String str, Context context) {
        if (this.f15794f) {
            return b(str, context);
        }
        boolean z3 = false;
        File fileA = a(str, false, context);
        if (!e(fileA)) {
            return false;
        }
        if (fileA.exists() && !fileA.isDirectory()) {
            z3 = true;
        }
        h(fileA);
        return z3;
    }

    public boolean b(String str, Context context) {
        return a(a(str, false, context));
    }

    public String a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bArr = new byte[8192];
            } finally {
            }
        } catch (Throwable th) {
            this.f15791c.a("FileManager", th);
            this.f15790b.E().a("FileManager", "readInputStreamAsString", th);
            return null;
        }
        while (true) {
            int i7 = inputStream.read(bArr, 0, 8192);
            if (i7 >= 0) {
                byteArrayOutputStream.write(bArr, 0, i7);
            } else {
                String string = byteArrayOutputStream.toString("UTF-8");
                byteArrayOutputStream.close();
                return string;
            }
            this.f15791c.a("FileManager", th);
            this.f15790b.E().a("FileManager", "readInputStreamAsString", th);
            return null;
        }
    }

    public boolean a(InputStream inputStream, File file, boolean z3) {
        return a(inputStream, file, z3, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01b2 A[EDGE_INSN: B:171:0x01b2->B:115:0x01b2 BREAK  A[LOOP:1: B:95:0x0180->B:172:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ed A[Catch: all -> 0x00f3, TryCatch #12 {all -> 0x00f3, blocks: (B:58:0x00e7, B:60:0x00ed, B:63:0x00f6), top: B:164:0x00e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(java.io.InputStream r18, java.io.File r19, boolean r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.m.a(java.io.InputStream, java.io.File, boolean, boolean):boolean");
    }

    public boolean a(File file, String str, List list, int i7, String str2, Map map) {
        return a(file, str, list, true, i7, str2, map);
    }

    private boolean a(File file, String str, List list, boolean z3, int i7, String str2, Map map) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", str);
        mapHashMap.putAll(map);
        this.f15790b.g().d(y1.f16358x, mapHashMap);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 1; i9 <= i7; i9++) {
            if (a(file, str, list, z3, str2, map)) {
                a(true, str, i9, jElapsedRealtime, map);
                return true;
            }
        }
        a(false, str, i7, jElapsedRealtime, map);
        return false;
    }

    private boolean a(File file, String str, List list, boolean z3, String str2, Map map) {
        Boolean bool = (Boolean) this.f15790b.a(l4.f14387S0);
        if (bool.booleanValue()) {
            d(file);
        }
        if (a(file)) {
            if (o.a()) {
                Z1.a.y("File exists for ", str, this.f15791c, "FileManager");
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", str);
            mapHashMap.putAll(map);
            this.f15790b.g().d(y1.f16360y, mapHashMap);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            InputStream inputStreamA = a(str, list, z3, map);
            try {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Caching " + file.getAbsolutePath() + "...");
                }
                boolean zA = a(inputStreamA, file, false, bool.booleanValue());
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (zA) {
                    if (o.a()) {
                        this.f15791c.a("FileManager", "Caching completed for " + file);
                    }
                    double d9 = a7.d(jElapsedRealtime2);
                    double dC = a7.c(file.length());
                    long j = (long) (dC / d9);
                    Map mapA = a(file, str, jElapsedRealtime2, map);
                    CollectionUtils.putObjectToStringIfValid("network_throughput_kbps", Long.valueOf(j), mapA);
                    CollectionUtils.putObjectToStringIfValid("details", Double.valueOf(dC), mapA);
                    this.f15790b.g().d(y1.f16290C, mapA);
                    if (StringUtils.isValidString(str2) && str.endsWith(str2)) {
                        this.f15790b.B().a(Long.valueOf(j));
                    }
                } else {
                    if (o.a()) {
                        this.f15791c.b("FileManager", "Unable to cache " + file.getAbsolutePath());
                    }
                    this.f15790b.g().d(y1.f16292D, a(file, str, jElapsedRealtime2, map));
                }
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                if (bool.booleanValue()) {
                    h(file);
                }
                return zA;
            } finally {
            }
        } catch (Throwable th) {
            try {
                this.f15791c.a("FileManager", th);
                this.f15790b.E().a("FileManager", "loadAndCacheResource", th);
                if (bool.booleanValue()) {
                    h(file);
                }
                return false;
            } finally {
                if (bool.booleanValue()) {
                    h(file);
                }
            }
        }
    }

    private Map a(File file, String str, long j, Map map) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath());
        CollectionUtils.putStringIfValid("url", str, mapHashMap);
        CollectionUtils.putObjectToStringIfValid("duration_ms", Long.valueOf(j), mapHashMap);
        mapHashMap.putAll(map);
        return mapHashMap;
    }

    private void a(boolean z3, String str, int i7, long j, Map map) {
        y1 y1Var = z3 ? y1.f16362z : y1.f16286A;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap map2 = new HashMap(3);
        map2.put("attempt_number", Integer.toString(i7));
        map2.put("url", str);
        map2.put("duration_ms", String.valueOf(jElapsedRealtime));
        map2.putAll(map);
        this.f15790b.g().d(y1Var, map2);
    }

    public InputStream a(String str, List list, boolean z3, Map map) {
        HttpURLConnection httpURLConnection;
        if (z3 && !a7.a(str, list)) {
            if (o.a()) {
                Z1.a.y("Domain is not whitelisted, skipping precache for url: ", str, this.f15791c, "FileManager");
            }
            return null;
        }
        String httpsString = StringUtils.toHttpsString(str);
        if (o.a()) {
            this.f15791c.a("FileManager", "Loading " + httpsString + "...");
        }
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", httpsString);
        mapHashMap.putAll(map);
        this.f15790b.g().d(y1.f16288B, mapHashMap);
        try {
            httpURLConnection = (HttpURLConnection) new URL(httpsString).openConnection();
        } catch (Throwable th) {
            th = th;
            httpURLConnection = null;
        }
        try {
            httpURLConnection.setConnectTimeout(((Integer) this.f15790b.a(l4.f14344L2)).intValue());
            httpURLConnection.setReadTimeout(((Integer) this.f15790b.a(l4.f14351M2)).intValue());
            httpURLConnection.setDefaultUseCaches(true);
            httpURLConnection.setUseCaches(true);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            int responseCode = httpURLConnection.getResponseCode();
            this.f15790b.E().a("loadResource", httpsString, responseCode, httpURLConnection.getResponseMessage());
            if (responseCode >= 200 && responseCode < 300) {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Opened stream to resource " + httpsString);
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                if (((Boolean) this.f15790b.a(l4.f14509j3)).booleanValue()) {
                    a7.a(httpURLConnection, this.f15790b);
                }
                return inputStream;
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            try {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Error loading " + httpsString, th);
                }
                this.f15790b.E().a("FileManager", "loadResource", th, CollectionUtils.hashMap("url", httpsString));
                if (((Boolean) this.f15790b.a(l4.f14509j3)).booleanValue()) {
                    a7.a(httpURLConnection, this.f15790b);
                }
                return null;
            } finally {
                if (((Boolean) this.f15790b.a(l4.f14509j3)).booleanValue()) {
                    a7.a(httpURLConnection, this.f15790b);
                }
            }
        }
    }

    public int a(String str, com.applovin.impl.sdk.ad.b bVar) {
        List listD0 = bVar.d0();
        if (bVar.Y0() || listD0.contains(str)) {
            return bVar.K();
        }
        return 1;
    }

    public String a(Context context, String str, String str2, List list, boolean z3, int i7, String str3, Map map) {
        return a(context, str, str2, list, z3, false, i7, str3, map);
    }

    public String a(Context context, String str, String str2, List list, boolean z3, boolean z7, int i7, String str3, Map map) {
        if (!StringUtils.isValidString(str)) {
            if (o.a()) {
                this.f15791c.a("FileManager", "Nothing to cache, skipping...");
            }
            this.f15790b.E().a(y1.f16355v0, "cacheResource");
            return null;
        }
        String strA = a7.a(Uri.parse(str), str2, this.f15790b);
        File fileA = a(strA, context);
        if (!a(fileA, str, list, z3, i7, str3, map)) {
            return null;
        }
        if (o.a()) {
            Z1.a.y("Caching succeeded for file ", strA, this.f15791c, "FileManager");
        }
        return z7 ? Uri.fromFile(fileA).toString() : strA;
    }

    private long a(Context context) {
        boolean zG;
        long jA = a();
        boolean z3 = jA != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List listC = this.f15790b.c(l4.f14315H0);
        long length = 0;
        for (File file : c(context)) {
            if (!z3 || listC.contains(file.getName()) || c(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= jA) {
                zG = false;
            } else {
                if (o.a()) {
                    this.f15791c.a("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                zG = g(file);
            }
            if (!zG) {
                length += file.length();
            }
        }
        return length;
    }

    private void a(long j, Context context) {
        long jIntValue = ((Integer) this.f15790b.a(l4.f14285D0)).intValue();
        if (jIntValue == -1) {
            if (o.a()) {
                this.f15791c.a("FileManager", "Cache has no maximum size set; skipping drop...");
            }
        } else {
            if (a(j) > jIntValue) {
                if (o.a()) {
                    this.f15791c.a("FileManager", "Cache has exceeded maximum size; dropping...");
                }
                Iterator it = c(context).iterator();
                while (it.hasNext()) {
                    g((File) it.next());
                }
                return;
            }
            if (o.a()) {
                this.f15791c.a("FileManager", "Cache is present but under size limit; not dropping...");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.ad.b bVar, Context context) {
        ArrayList arrayList = new ArrayList(bVar.l());
        CollectionUtils.addObjectIfExists(bVar.w0(), arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g(a(((Uri) it.next()).getLastPathSegment(), context));
        }
    }

    public void a(File file, String str) {
        if (o.a()) {
            this.f15791c.a("FileManager", "Removing file " + file.getName() + " for source " + str + ".");
        }
        try {
            if (file.delete()) {
                return;
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, file.getAbsolutePath());
            mapHashMap.put("details", b(file));
            this.f15790b.E().a(y1.f16355v0, str, mapHashMap);
        } catch (Throwable th) {
            if (o.a()) {
                this.f15791c.a("FileManager", "Failed to remove file " + file.getName() + " from filesystem after failed operation.", th);
            }
            this.f15790b.E().a("FileManager", str, th);
        }
    }

    private long a() {
        long jLongValue = ((Long) this.f15790b.a(l4.f14277C0)).longValue();
        if (jLongValue >= 0) {
            return jLongValue;
        }
        return -1L;
    }

    private long a(long j) {
        return j / 1048576;
    }

    public boolean a(File file) {
        return (file == null || !file.exists() || file.isDirectory()) ? false : true;
    }
}
