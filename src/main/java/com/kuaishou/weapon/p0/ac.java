package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class ac {
    private String a(int i7, int i9) {
        if (i9 < 26) {
            return "u:r:untrusted_app";
        }
        if (i7 >= i9) {
            return "u:r:untrusted_app:s0";
        }
        if (i7 < 26) {
            return "u:r:untrusted_app_25:s0";
        }
        if (i9 == 27) {
            if (i7 >= 26) {
                return "u:r:untrusted_app:s0";
            }
        } else if (i9 == 28 || i9 == 29) {
            if (i7 >= 26) {
                return "u:r:untrusted_app_27:s0";
            }
        } else if (i9 == 30) {
            return i7 >= 29 ? "u:r:untrusted_app_29:s0" : "u:r:untrusted_app_27:s0";
        }
        return "u:r:untrusted_app";
    }

    public String b(Context context) {
        try {
            return context.getFilesDir().getParentFile().getAbsolutePath();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String c(Context context) {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = objInvoke.getClass().getDeclaredField("mPackages");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map != null && map.size() > 0) {
                for (Object obj : map.keySet()) {
                    if (obj.toString().length() > 1 && !obj.toString().equals(context.getPackageName())) {
                        File file = new File("/data/data" + File.separator + obj.toString());
                        if (file.exists() && file.canWrite()) {
                            return obj.toString();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public JSONArray d(Context context) {
        BufferedReader bufferedReader;
        int iIndexOf;
        int iIndexOf2;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            try {
                HashSet hashSet = new HashSet();
                String packageName = context.getPackageName();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!line.contains("@Hw") && !line.contains(".apk@classes.dex") && !line.contains("WebViewGoogle") && !line.contains("FeatureFramework") && !line.contains("framework@oppo") && !line.contains("framework@mediatek")) {
                        if (hashSet.size() > 15) {
                            break;
                        }
                        if (!line.contains(packageName) && line.contains("/data/") && line.contains(".so")) {
                            iIndexOf = line.indexOf("/data/");
                            iIndexOf2 = line.indexOf(".so") + 3;
                        } else if (!line.contains(packageName) && line.contains("/data/") && line.contains(".dex")) {
                            iIndexOf = line.indexOf("/data/");
                            iIndexOf2 = line.indexOf(".dex") + 4;
                        }
                        hashSet.add(line.substring(iIndexOf, iIndexOf2));
                    }
                }
                if (hashSet.size() > 0) {
                    JSONArray jSONArray = new JSONArray((Collection) hashSet);
                    try {
                        bufferedReader.close();
                    } catch (IOException unused) {
                    }
                    return jSONArray;
                }
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                }
                return null;
            }
        } catch (Throwable unused3) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return null;
    }

    public int e(Context context) {
        FileOutputStream fileOutputStream;
        try {
            String absolutePath = context.getFilesDir().getParentFile().getAbsolutePath();
            String str = "fk_w_" + System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(absolutePath);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            fileOutputStream = new FileOutputStream(sb2.toString());
            try {
                FileDescriptor fd = fileOutputStream.getFD();
                Field declaredField = fd.getClass().getDeclaredField("descriptor");
                declaredField.setAccessible(true);
                declaredField.get(fd);
                Integer num = (Integer) declaredField.get(fd);
                num.intValue();
                String absolutePath2 = Files.readSymbolicLink(Paths.get(String.format("/proc/self/fd/%d", num), new String[0])).toFile().getAbsolutePath();
                if (!absolutePath2.substring(absolutePath2.lastIndexOf(str2)).equals(str2 + str)) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                    return 1;
                }
                boolean zCanRead = new File(absolutePath2.replace(str, "")).getParentFile().canRead();
                File file = new File(absolutePath2);
                if (file.exists()) {
                    file.delete();
                }
                if (zCanRead) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused2) {
                    }
                    return 1;
                }
                try {
                    fileOutputStream.close();
                } catch (Exception unused3) {
                }
                return 0;
            } catch (Throwable unused4) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused5) {
                    }
                }
                return 0;
            }
        } catch (Throwable unused6) {
            fileOutputStream = null;
        }
    }

    public boolean f(Context context) {
        try {
            int i7 = context.getApplicationInfo().targetSdkVersion;
            Class<?> cls = Class.forName("android.os.SELinux");
            String str = (String) cls.getDeclaredMethod("getContext", null).invoke(cls, null);
            String strA = a(i7, Build.VERSION.SDK_INT);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return !str.startsWith(strA);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a() {
        return Process.myUid() / DefaultOggSeeker.MATCH_BYTE_RANGE != 0;
    }

    public boolean a(Context context) {
        try {
            return new File(context.getFilesDir().getParentFile().getAbsolutePath() + File.separator + "..").canRead();
        } catch (Throwable unused) {
            return false;
        }
    }
}
