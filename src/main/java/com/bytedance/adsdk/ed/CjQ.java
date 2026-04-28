package com.bytedance.adsdk.ed;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.ed.ys.hjQ;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private static final Map<String, TH<qQ>> ZAy = new HashMap();
    private static final Set<Object> ed = new HashSet();
    private static final byte[] JXf = {80, 75, 3, 4};

    public static QgL<qQ> JXf(Context context, String str) {
        return JXf(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static TH<qQ> ed(Context context, String str) {
        return ed(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static QgL<qQ> JXf(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return ed(context.getAssets().open(str), str2);
            }
            return ZAy(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e2) {
            return new QgL<>((Throwable) e2);
        }
    }

    public static TH<qQ> ZAy(Context context, String str) {
        return ZAy(context, str, "url_".concat(String.valueOf(str)));
    }

    public static TH<qQ> ed(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return ZAy(str2, new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.CjQ.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public QgL<qQ> call() throws Exception {
                return CjQ.JXf(applicationContext, str, str2);
            }
        });
    }

    public static TH<qQ> ZAy(final Context context, final String str, final String str2) {
        return ZAy(str2, new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.CjQ.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public QgL<qQ> call() throws Exception {
                QgL<qQ> qgLZAy = ys.ZAy(context).ZAy(context, str, str2);
                if (str2 != null && qgLZAy.ZAy() != null) {
                    com.bytedance.adsdk.ed.JXf.ys.ZAy().ZAy(str2, qgLZAy.ZAy());
                }
                return qgLZAy;
            }
        });
    }

    public static TH<qQ> ZAy(Context context, int i7) {
        return ZAy(context, i7, JXf(context, i7));
    }

    public static QgL<qQ> ed(Context context, int i7) {
        return ed(context, i7, JXf(context, i7));
    }

    public static TH<qQ> ZAy(Context context, final int i7, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return ZAy(str, new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.CjQ.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public QgL<qQ> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return CjQ.ed(context2, i7, str);
            }
        });
    }

    public static QgL<qQ> ed(Context context, int i7, String str) {
        try {
            return ed(context.getResources().openRawResource(i7), JXf(context, i7));
        } catch (Resources.NotFoundException e2) {
            return new QgL<>((Throwable) e2);
        }
    }

    private static String JXf(Context context, int i7) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append(ZAy(context) ? "_night_" : "_day_");
        sb2.append(i7);
        return sb2.toString();
    }

    public static QgL<qQ> ed(InputStream inputStream, String str) {
        return ZAy(inputStream, str, true);
    }

    private static boolean ZAy(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static QgL<qQ> ed(Context context, ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            qQ qQVarZAy = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    qQVarZAy = ZAy(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).ZAy();
                } else if (!name.endsWith(".png") && !name.endsWith(".webp") && !name.endsWith(".jpg") && !name.endsWith(".jpeg")) {
                    if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                        zipInputStream.closeEntry();
                    } else if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit = name.split("/");
                        String str2 = strArrSplit[strArrSplit.length - 1];
                        String str3 = str2.split("\\.")[0];
                        File file = new File(context.getCacheDir(), str2);
                        new FileOutputStream(file);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i7 = zipInputStream.read(bArr);
                                    if (i7 == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i7);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            file.getAbsolutePath();
                        }
                        map2.put(str3, typefaceCreateFromFile);
                    }
                } else if (name.contains("../")) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    String[] strArrSplit2 = name.split("/");
                    map.put(strArrSplit2[strArrSplit2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (qQVarZAy == null) {
                return new QgL<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                cMH cmhZAy = ZAy(qQVarZAy, (String) entry.getKey());
                if (cmhZAy != null) {
                    cmhZAy.ZAy(com.bytedance.adsdk.ed.HFI.HFI.ZAy((Bitmap) entry.getValue(), cmhZAy.ZAy(), cmhZAy.ed()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z3 = false;
                for (com.bytedance.adsdk.ed.JXf.JXf jXf : qQVarZAy.GEA().values()) {
                    if (jXf.ZAy().equals(entry2.getKey())) {
                        jXf.ZAy((Typeface) entry2.getValue());
                        z3 = true;
                    }
                }
                if (!z3) {
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, cMH>> it = qQVarZAy.NJ().entrySet().iterator();
                while (it.hasNext()) {
                    cMH value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strJEb = value.JEb();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strJEb.startsWith("data:") && strJEb.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strJEb.substring(strJEb.indexOf(44) + 1), 0);
                            value.ZAy(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException unused2) {
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, cMH> entry3 : qQVarZAy.NJ().entrySet()) {
                if (entry3.getValue().par() == null) {
                    return new QgL<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().JEb()));
                }
            }
            if (str != null) {
                com.bytedance.adsdk.ed.JXf.ys.ZAy().ZAy(str, qQVarZAy);
            }
            return new QgL<>(qQVarZAy);
        } catch (IOException e2) {
            return new QgL<>((Throwable) e2);
        }
    }

    public static TH<qQ> ZAy(final InputStream inputStream, final String str) {
        return ZAy(str, new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.CjQ.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public QgL<qQ> call() throws Exception {
                return CjQ.ed(inputStream, str);
            }
        });
    }

    private static QgL<qQ> ZAy(InputStream inputStream, String str, boolean z3) {
        try {
            return ZAy(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z3) {
                com.bytedance.adsdk.ed.HFI.HFI.ZAy(inputStream);
            }
        }
    }

    public static QgL<qQ> ZAy(JsonReader jsonReader, String str) {
        return ZAy(jsonReader, str, true);
    }

    private static QgL<qQ> ZAy(JsonReader jsonReader, String str, boolean z3) {
        try {
            try {
                qQ qQVarZAy = hjQ.ZAy(jsonReader);
                com.bytedance.adsdk.ed.JXf.ys.ZAy().ZAy(str, qQVarZAy);
                QgL<qQ> qgL = new QgL<>(qQVarZAy);
                if (z3) {
                    ZAy(jsonReader);
                }
                return qgL;
            } catch (Exception e2) {
                QgL<qQ> qgL2 = new QgL<>(e2);
                if (z3) {
                    ZAy(jsonReader);
                }
                return qgL2;
            }
        } catch (Throwable th) {
            if (z3) {
                ZAy(jsonReader);
            }
            throw th;
        }
    }

    public static void ZAy(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static QgL<qQ> ZAy(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return ed(context, zipInputStream, str);
        } finally {
            com.bytedance.adsdk.ed.HFI.HFI.ZAy(zipInputStream);
        }
    }

    private static cMH ZAy(qQ qQVar, String str) {
        for (cMH cmh : qQVar.NJ().values()) {
            if (cmh.JEb().equals(str)) {
                return cmh;
            }
        }
        return null;
    }

    private static TH<qQ> ZAy(final String str, Callable<QgL<qQ>> callable) {
        final qQ qQVarZAy = str == null ? null : com.bytedance.adsdk.ed.JXf.ys.ZAy().ZAy(str);
        if (qQVarZAy != null) {
            return new TH<>(new Callable<QgL<qQ>>() { // from class: com.bytedance.adsdk.ed.CjQ.7
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
                public QgL<qQ> call() throws Exception {
                    return new QgL<>(qQVarZAy);
                }
            });
        }
        if (str != null) {
            Map<String, TH<qQ>> map = ZAy;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        TH<qQ> th = new TH<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            th.ZAy(new par<qQ>() { // from class: com.bytedance.adsdk.ed.CjQ.2
                @Override // com.bytedance.adsdk.ed.par
                public void ZAy(qQ qQVar) {
                    CjQ.ZAy.remove(str);
                    atomicBoolean.set(true);
                    if (CjQ.ZAy.size() == 0) {
                        CjQ.ed(true);
                    }
                }
            });
            th.JXf(new par<Throwable>() { // from class: com.bytedance.adsdk.ed.CjQ.3
                @Override // com.bytedance.adsdk.ed.par
                public void ZAy(Throwable th2) {
                    CjQ.ZAy.remove(str);
                    atomicBoolean.set(true);
                    if (CjQ.ZAy.size() == 0) {
                        CjQ.ed(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, TH<qQ>> map2 = ZAy;
                map2.put(str, th);
                if (map2.size() == 1) {
                    ed(false);
                }
            }
        }
        return th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(boolean z3) {
        ArrayList arrayList = new ArrayList(ed);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            arrayList.get(i7);
        }
    }
}
