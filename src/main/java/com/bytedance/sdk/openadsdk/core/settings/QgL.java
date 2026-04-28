package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.nZD;
import com.bytedance.sdk.openadsdk.core.settings.ys;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class QgL implements ys {
    private ZAy cMH;
    private final String qQ;
    private final ConcurrentHashMap<String, Object> JXf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Object f18588pc = new Object();
    private final Object ys = new Object();
    private final CountDownLatch HFI = new CountDownLatch(1);
    private Properties CjQ = new Properties();
    private volatile boolean JEb = false;

    public interface ZAy {
        void ZAy();

        void ed();
    }

    public QgL(String str, ZAy zAy) {
        this.qQ = str;
        this.cMH = zAy;
        Dvk.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.QgL.1
            @Override // java.lang.Runnable
            public void run() {
                QgL.this.ZAy(false);
            }
        });
    }

    private File HFI() {
        return new File(uLe.ZAy().getFilesDir(), this.qQ);
    }

    private void ys() {
        if (this.JEb) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.HFI.await(Dvk.HFI() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            VN.ZAy("SdkSettings.Prop", "awaitLoadedLocked: ", e2);
        }
    }

    public void JXf() {
        File fileHFI = HFI();
        if (fileHFI.exists()) {
            fileHFI.delete();
        }
    }

    public void pc() {
        ZAy zAy = this.cMH;
        if (zAy != null) {
            zAy.ed();
        }
    }

    public String ZAy(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        ys();
        return this.CjQ.getProperty(str, str2);
    }

    public boolean ed() {
        return this.JEb;
    }

    public int ZAy(String str, int i7) {
        if (str != null && !str.isEmpty()) {
            ys();
            try {
                return Integer.parseInt(this.CjQ.getProperty(str, String.valueOf(i7)));
            } catch (NumberFormatException e2) {
                VN.ZAy("SdkSettings.Prop", "", e2);
            }
        }
        return i7;
    }

    public long ZAy(String str, long j) {
        if (str != null && !str.isEmpty()) {
            ys();
            try {
                return Long.parseLong(this.CjQ.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e2) {
                VN.ZAy("SdkSettings.Prop", "", e2);
            }
        }
        return j;
    }

    public float ZAy(String str, float f5) {
        if (str != null && !str.isEmpty()) {
            ys();
            try {
                return Float.parseFloat(this.CjQ.getProperty(str, String.valueOf(f5)));
            } catch (NumberFormatException e2) {
                VN.ZAy("SdkSettings.Prop", "", e2);
            }
        }
        return f5;
    }

    public class ed implements ys.ZAy {
        private final Map<String, Object> ed = new HashMap();
        private final Object JXf = new Object();

        public ed() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public void ZAy() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.JXf) {
                try {
                    properties.putAll(QgL.this.CjQ);
                    boolean z3 = false;
                    for (Map.Entry<String, Object> entry : this.ed.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != this && value != null) {
                            if (properties.containsKey(key) && (obj = properties.get(key)) != null && obj.equals(value)) {
                            }
                            properties.put(key, String.valueOf(value));
                            z3 = true;
                        } else if (properties.containsKey(key)) {
                            properties.remove(key);
                            z3 = true;
                        }
                    }
                    this.ed.clear();
                    if (z3) {
                        QgL.this.ZAy(properties);
                        QgL.this.CjQ = properties;
                        QgL.this.JXf.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public ys.ZAy ZAy(String str, String str2) {
            synchronized (this.JXf) {
                this.ed.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public ys.ZAy ZAy(String str, int i7) {
            synchronized (this.JXf) {
                this.ed.put(str, Integer.valueOf(i7));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public ys.ZAy ZAy(String str, long j) {
            synchronized (this.JXf) {
                this.ed.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public ys.ZAy ZAy(String str) {
            synchronized (this.JXf) {
                this.ed.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public ys.ZAy ZAy(String str, float f5) {
            synchronized (this.JXf) {
                this.ed.put(str, Float.valueOf(f5));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.ys.ZAy
        public ys.ZAy ZAy(String str, boolean z3) {
            synchronized (this.JXf) {
                this.ed.put(str, Boolean.valueOf(z3));
            }
            return this;
        }
    }

    public boolean ZAy(String str, boolean z3) {
        if (str != null && !str.isEmpty()) {
            ys();
            try {
                return Boolean.parseBoolean(this.CjQ.getProperty(str, String.valueOf(z3)));
            } catch (Exception e2) {
                VN.ZAy("SdkSettings.Prop", "", e2);
            }
        }
        return z3;
    }

    public void ZAy(boolean z3) {
        ZAy zAy;
        Object obj;
        synchronized (this.f18588pc) {
            try {
                if (!this.JEb || z3) {
                    File fileHFI = HFI();
                    if (fileHFI.exists()) {
                        Properties properties = new Properties();
                        FileInputStream fileInputStream = null;
                        try {
                            try {
                                FileInputStream fileInputStream2 = new FileInputStream(fileHFI);
                                try {
                                    properties.load(fileInputStream2);
                                    properties.size();
                                    new StringBuilder("items from ").append(fileHFI.getAbsolutePath());
                                    if (!properties.isEmpty()) {
                                        this.CjQ = properties;
                                        this.JXf.clear();
                                    }
                                    com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileInputStream2);
                                    obj = this.f18588pc;
                                } catch (OutOfMemoryError unused) {
                                    fileInputStream = fileInputStream2;
                                    try {
                                        com.bytedance.sdk.component.utils.qQ.JXf(fileHFI);
                                    } catch (Throwable th) {
                                        VN.ZAy("SdkSettings.Prop", "delete: ", th);
                                    }
                                    if (fileInputStream != null) {
                                        com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileInputStream);
                                    }
                                    obj = this.f18588pc;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream = fileInputStream2;
                                    VN.ZAy("SdkSettings.Prop", "reload: ", th);
                                    if (fileInputStream != null) {
                                        com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileInputStream);
                                    }
                                    obj = this.f18588pc;
                                }
                            } catch (OutOfMemoryError unused2) {
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            obj.notifyAll();
                        } catch (Throwable th4) {
                            if (fileInputStream != null) {
                                com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileInputStream);
                            }
                            this.f18588pc.notifyAll();
                            throw th4;
                        }
                    } else if (nZD.ZAy(uLe.ZAy()) && "tt_sdk_settings.prop".equals(this.qQ)) {
                        try {
                            boolean z7 = false;
                            SharedPreferences sharedPreferences = uLe.ZAy().getSharedPreferences("tt_sdk_settings", 0);
                            if (!sharedPreferences.getAll().isEmpty()) {
                                ys.ZAy ZAy2 = ZAy();
                                for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (key != null && !key.isEmpty() && value != null) {
                                        ZAy2.ZAy(key, value.toString());
                                        z7 = true;
                                    }
                                }
                                if (z7) {
                                    ZAy2.ZAy();
                                }
                                sharedPreferences.edit().clear().commit();
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    if (!this.JEb && (zAy = this.cMH) != null) {
                        zAy.ZAy();
                    }
                    this.JEb = true;
                    this.HFI.countDown();
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public ys.ZAy ZAy() {
        return new ed();
    }

    public <T> T ZAy(String str, T t10, ys.ed<T> edVar) {
        T tEd;
        if (str != null && !str.isEmpty()) {
            if (this.JXf.containsKey(str)) {
                try {
                    return (T) this.JXf.get(str);
                } catch (Exception e2) {
                    VN.ZAy("SdkSettings.Prop", "", e2);
                    return t10;
                }
            }
            ys();
            String property = this.CjQ.getProperty(str, null);
            if (property != null && edVar != null && (tEd = edVar.ed(property)) != null) {
                this.JXf.put(str, tEd);
                return tEd;
            }
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(Properties properties) {
        synchronized (this.ys) {
            File fileHFI = HFI();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileHFI);
                    try {
                        properties.store(fileOutputStream2, (String) null);
                        fileHFI.getAbsolutePath();
                        com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileOutputStream2);
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        VN.ZAy("SdkSettings.Prop", "saveToLocal: ", e);
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileOutputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.TH.ZAy(fileOutputStream);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
        TH.tnr();
    }
}
