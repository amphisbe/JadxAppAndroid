package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static ArrayMap<String, File> QgL = null;
    private static ArrayMap<File, ZAy> TH = null;
    protected static InterfaceC0076ZAy ZAy = null;
    private static boolean ed = false;
    private long CjQ;
    private volatile boolean HFI;
    private long JEb;
    private final Object JXf;
    private final File cMH;
    private final File par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Object f18146pc;
    private int qQ;
    private Properties ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.ZAy$ZAy, reason: collision with other inner class name */
    public interface InterfaceC0076ZAy {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i7);
    }

    public static class ed {
        final CountDownLatch JXf;
        final long ZAy;
        final Properties ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        volatile boolean f18148pc;
        boolean ys;

        public void ZAy(boolean z3, boolean z7) {
            this.ys = z3;
            this.f18148pc = z7;
            this.JXf.countDown();
        }

        private ed(long j, Properties properties) {
            this.JXf = new CountDownLatch(1);
            this.f18148pc = false;
            this.ys = false;
            this.ZAy = j;
            this.ed = properties;
        }
    }

    private ZAy(File file) {
        Object obj = new Object();
        this.JXf = obj;
        this.f18146pc = new Object();
        this.ys = new Properties();
        this.HFI = false;
        this.qQ = 0;
        this.cMH = file;
        this.par = ZAy(file);
        synchronized (obj) {
            this.HFI = false;
        }
        InterfaceC0076ZAy interfaceC0076ZAy = ZAy;
        if (interfaceC0076ZAy == null || interfaceC0076ZAy.getExecutorService() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.ZAy.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    ZAy.this.ZAy();
                }
            }.start();
        } else {
            ZAy.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.ZAy.2
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ZAy();
                }
            });
        }
    }

    public static /* synthetic */ long HFI(ZAy zAy) {
        long j = zAy.CjQ;
        zAy.CjQ = 1 + j;
        return j;
    }

    public static /* synthetic */ int JEb(ZAy zAy) {
        int i7 = zAy.qQ;
        zAy.qQ = i7 - 1;
        return i7;
    }

    public static /* synthetic */ int ys(ZAy zAy) {
        int i7 = zAy.qQ;
        zAy.qQ = i7 + 1;
        return i7;
    }

    private void pc() {
        while (!this.HFI) {
            try {
                this.JXf.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public JXf ed() {
        return new JXf();
    }

    public class JXf implements SharedPreferences.Editor {
        private final Object ed = new Object();
        private final Map<String, Object> JXf = new HashMap();

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private boolean f18147pc = false;

        public JXf() {
        }

        private ed ed() {
            Properties properties;
            long j;
            Object obj;
            boolean z3;
            synchronized (ZAy.this.JXf) {
                try {
                    if (ZAy.this.qQ > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(ZAy.this.ys);
                        ZAy.this.ys = properties2;
                    }
                    properties = ZAy.this.ys;
                    ZAy.ys(ZAy.this);
                    synchronized (this.ed) {
                        try {
                            boolean z7 = false;
                            if (this.f18147pc) {
                                if (properties.isEmpty()) {
                                    z3 = false;
                                } else {
                                    properties.clear();
                                    z3 = true;
                                }
                                this.f18147pc = false;
                                z7 = z3;
                            }
                            for (Map.Entry<String, Object> entry : this.JXf.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z7 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z7 = true;
                                }
                            }
                            this.JXf.clear();
                            if (z7) {
                                ZAy.HFI(ZAy.this);
                            }
                            j = ZAy.this.CjQ;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new ed(j, properties);
        }

        public JXf ZAy(String str, Set<String> set) {
            synchronized (this.ed) {
                this.JXf.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            ZAy.this.ZAy(ed(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = ZAy.ed ? System.currentTimeMillis() : 0L;
            ed edVarEd = ed();
            ZAy.this.ZAy(edVarEd, true);
            try {
                edVarEd.JXf.await();
                if (ZAy.ed) {
                    Log.d("TTPropHelper", ZAy.this.cMH.getName() + ":" + edVarEd.ZAy + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                return edVarEd.f18148pc;
            } catch (InterruptedException unused) {
                if (!ZAy.ed) {
                    return false;
                }
                Log.d("TTPropHelper", ZAy.this.cMH.getName() + ":" + edVarEd.ZAy + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (ZAy.ed) {
                    Log.d("TTPropHelper", ZAy.this.cMH.getName() + ":" + edVarEd.ZAy + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return ZAy(str, (Set<String>) set);
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf putInt(String str, int i7) {
            synchronized (this.ed) {
                this.JXf.put(str, Integer.valueOf(i7));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf putLong(String str, long j) {
            synchronized (this.ed) {
                this.JXf.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf putFloat(String str, float f5) {
            synchronized (this.ed) {
                this.JXf.put(str, Float.valueOf(f5));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf putString(String str, String str2) {
            synchronized (this.ed) {
                this.JXf.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf putBoolean(String str, boolean z3) {
            synchronized (this.ed) {
                this.JXf.put(str, Boolean.valueOf(z3));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf remove(String str) {
            synchronized (this.ed) {
                this.JXf.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public JXf clear() {
            synchronized (this.ed) {
                this.f18147pc = true;
            }
            return this;
        }
    }

    public static void ZAy(InterfaceC0076ZAy interfaceC0076ZAy) {
        ZAy = interfaceC0076ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0128 A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013a A[Catch: all -> 0x012d, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #9 {all -> 0x012d, blocks: (B:39:0x0090, B:40:0x0092, B:80:0x0124, B:82:0x0128, B:86:0x0131, B:88:0x013a, B:90:0x0142, B:92:0x014e, B:101:0x019a, B:102:0x019b, B:79:0x0123, B:63:0x00f6, B:64:0x00fc, B:78:0x011c, B:100:0x0199, B:99:0x0190, B:59:0x00f0, B:74:0x0116, B:95:0x018a), top: B:123:0x0090, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ed(com.bytedance.sdk.component.ZAy.ed r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ZAy.ed(com.bytedance.sdk.component.ZAy$ed, boolean):void");
    }

    public static ZAy ZAy(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (ZAy.class) {
            try {
                if (QgL == null) {
                    QgL = new ArrayMap<>();
                }
                File file = QgL.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    QgL.put(str, file);
                }
                if (TH == null) {
                    TH = new ArrayMap<>();
                }
                ZAy zAy = TH.get(file);
                if (zAy != null) {
                    return zAy;
                }
                ZAy zAy2 = new ZAy(file);
                TH.put(file, zAy2);
                return zAy2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File ZAy(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a1 -> B:62:0x00bb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy() {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ZAy.ZAy():void");
    }

    public String ZAy(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.JXf) {
            pc();
            property = this.ys.getProperty(str, str2);
        }
        return property;
    }

    public int ZAy(String str, int i7) {
        int i9;
        if (TextUtils.isEmpty(str)) {
            return i7;
        }
        synchronized (this.JXf) {
            try {
                try {
                    pc();
                    i9 = Integer.parseInt(this.ys.getProperty(str, String.valueOf(i7)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return i7;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i9;
    }

    public long ZAy(String str, long j) {
        long j9;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        synchronized (this.JXf) {
            try {
                try {
                    pc();
                    j9 = Long.parseLong(this.ys.getProperty(str, String.valueOf(j)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return j;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j9;
    }

    public float ZAy(String str, float f5) {
        float f10;
        if (TextUtils.isEmpty(str)) {
            return f5;
        }
        synchronized (this.JXf) {
            try {
                try {
                    pc();
                    f10 = Float.parseFloat(this.ys.getProperty(str, String.valueOf(f5)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return f5;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10;
    }

    public boolean ZAy(String str, boolean z3) {
        boolean z7;
        if (TextUtils.isEmpty(str)) {
            return z3;
        }
        synchronized (this.JXf) {
            try {
                try {
                    pc();
                    z7 = Boolean.parseBoolean(this.ys.getProperty(str, String.valueOf(z3)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return z3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z7;
    }

    public boolean ZAy(String str) {
        boolean zContainsKey;
        synchronized (this.JXf) {
            try {
                try {
                    pc();
                    zContainsKey = this.ys.containsKey(str);
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final ed edVar, final boolean z3) {
        boolean z7;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ZAy.this.f18146pc) {
                    try {
                        ZAy.this.ed(edVar, z3);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (ZAy.this.JXf) {
                    ZAy.JEb(ZAy.this);
                }
            }
        };
        if (z3) {
            synchronized (this.JXf) {
                z7 = this.qQ == 1;
            }
            if (z7) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.ed.ZAy(runnable, true ^ z3);
    }
}
