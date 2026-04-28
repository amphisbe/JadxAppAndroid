package com.ss.ttm.player;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class TTCrashUtil {
    public static void addDebugTrackInfo(long j, String str, String str2, boolean z3) throws Throwable {
        appendTrackInfo(getDebugTrackFilePath(j, str), z3, str2);
    }

    public static void addTrackInfo(long j, String str, String str2) throws Throwable {
        appendTrackInfo(getTrackFilePath(j, str), true, str2);
    }

    private static void appendTrackInfo(String str, boolean z3, String str2) throws Throwable {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(str, z3);
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileWriter.write(str2);
                fileWriter.close();
            } catch (Exception unused2) {
                fileWriter2 = fileWriter;
                fileWriter2.close();
            } catch (Throwable th2) {
                th = th2;
                fileWriter2 = fileWriter;
                try {
                    fileWriter2.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static void checkLogDir(String str) {
        File file = new File(AbstractC3879d.m(str, "/ttplayer_logs"));
        if (!file.exists()) {
            boolean zMkdir = file.mkdir();
            if (zMkdir) {
                return;
            }
            Log.d("ttmp", "mkdir:" + file.getName() + "," + zMkdir);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    boolean zDelete = file2.delete();
                    if (!zDelete) {
                        Log.d("ttmp", "delete file:" + file2.getName() + "," + zDelete);
                    }
                }
            }
            boolean zDelete2 = file.delete();
            if (zDelete2) {
                return;
            }
            Log.d("ttmp", "delete dir file:" + file.getName() + "," + zDelete2);
        }
    }

    public static void checkTrackDir(String str) {
        File file = new File(AbstractC3879d.m(str, "/ttplayer_logs"));
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    public static void compress(InputStream inputStream, OutputStream outputStream) throws Exception {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        byte[] bArr = new byte[10240];
        while (true) {
            int i7 = inputStream.read(bArr, 0, 10240);
            if (i7 == -1) {
                gZIPOutputStream.flush();
                gZIPOutputStream.finish();
                gZIPOutputStream.close();
                return;
            }
            gZIPOutputStream.write(bArr, 0, i7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0087 A[Catch: IOException -> 0x0083, TRY_LEAVE, TryCatch #10 {IOException -> 0x0083, blocks: (B:45:0x007f, B:49:0x0087), top: B:79:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean copyFile(java.lang.String r4, java.lang.String r5, boolean r6, boolean r7) throws java.lang.Throwable {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r5)
            boolean r5 = r0.exists()
            r1 = 0
            if (r5 != 0) goto Ld
            return r1
        Ld:
            boolean r5 = r0.isFile()
            if (r5 != 0) goto L14
            return r1
        L14:
            java.io.File r5 = new java.io.File
            r5.<init>(r4)
            boolean r2 = r5.exists()
            if (r2 == 0) goto L2a
            if (r6 == 0) goto L3f
            java.io.File r6 = new java.io.File
            r6.<init>(r4)
            r6.delete()
            goto L3f
        L2a:
            java.io.File r4 = r5.getParentFile()
            boolean r4 = r4.exists()
            if (r4 != 0) goto L3f
            java.io.File r4 = r5.getParentFile()
            boolean r4 = r4.mkdirs()
            if (r4 != 0) goto L3f
            return r1
        L3f:
            r4 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L79 java.io.FileNotFoundException -> L7b
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L75 java.io.IOException -> L79 java.io.FileNotFoundException -> L7b
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L8f java.io.FileNotFoundException -> La1
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L71 java.io.IOException -> L8f java.io.FileNotFoundException -> La1
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b java.io.FileNotFoundException -> L5d
        L4e:
            int r5 = r6.read(r4)     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b java.io.FileNotFoundException -> L5d
            r3 = -1
            if (r5 == r3) goto L5f
            r2.write(r4, r1, r5)     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b java.io.FileNotFoundException -> L5d
            goto L4e
        L59:
            r4 = move-exception
            goto L7d
        L5b:
            r4 = r2
            goto L8f
        L5d:
            r4 = r2
            goto La1
        L5f:
            if (r7 == 0) goto L64
            r0.delete()     // Catch: java.lang.Throwable -> L59 java.io.IOException -> L5b java.io.FileNotFoundException -> L5d
        L64:
            r2.close()     // Catch: java.io.IOException -> L6b
            r6.close()     // Catch: java.io.IOException -> L6b
            goto L6f
        L6b:
            r4 = move-exception
            r4.printStackTrace()
        L6f:
            r4 = 1
            return r4
        L71:
            r5 = move-exception
            r2 = r4
        L73:
            r4 = r5
            goto L7d
        L75:
            r5 = move-exception
            r6 = r4
            r2 = r6
            goto L73
        L79:
            r6 = r4
            goto L8f
        L7b:
            r6 = r4
            goto La1
        L7d:
            if (r2 == 0) goto L85
            r2.close()     // Catch: java.io.IOException -> L83
            goto L85
        L83:
            r5 = move-exception
            goto L8b
        L85:
            if (r6 == 0) goto L8e
            r6.close()     // Catch: java.io.IOException -> L83
            goto L8e
        L8b:
            r5.printStackTrace()
        L8e:
            throw r4
        L8f:
            if (r4 == 0) goto L97
            r4.close()     // Catch: java.io.IOException -> L95
            goto L97
        L95:
            r4 = move-exception
            goto L9d
        L97:
            if (r6 == 0) goto La0
            r6.close()     // Catch: java.io.IOException -> L95
            goto La0
        L9d:
            r4.printStackTrace()
        La0:
            return r1
        La1:
            if (r4 == 0) goto La9
            r4.close()     // Catch: java.io.IOException -> La7
            goto La9
        La7:
            r4 = move-exception
            goto Laf
        La9:
            if (r6 == 0) goto Lb2
            r6.close()     // Catch: java.io.IOException -> La7
            goto Lb2
        Laf:
            r4.printStackTrace()
        Lb2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.TTCrashUtil.copyFile(java.lang.String, java.lang.String, boolean, boolean):boolean");
    }

    public static void deleteCrashFile(Context context, String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static void deleteDebugTrackFile(long j, String str) {
        deleteTrackFile(getDebugTrackFilePath(j, str));
    }

    private static void deleteTrackFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean existLogsFile(long j, String str) {
        File[] fileArrListFiles;
        String strValueOf = String.valueOf(j);
        File file = new File(AbstractC3879d.m(str, "/ttplayer_logs"));
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            Log.i("ttmp", "<TTCrashUtils,existLogsFile,375>file:" + name + ",pname:" + strValueOf);
            if (name != null && !name.startsWith(strValueOf)) {
                return true;
            }
        }
        return false;
    }

    public static boolean existsCrashFile(Context context, String str) {
        if (context == null && str == null) {
            return false;
        }
        return new File(str).exists();
    }

    public static final String existsCrashFilePath(Context context) {
        if (TTPlayerConfiger.getValue(18, 1) == 1) {
            String appCrashFilePath = TTPlayerConfiger.getAppCrashFilePath(context);
            if (appCrashFilePath == null || !new File(appCrashFilePath).exists()) {
                return null;
            }
            return appCrashFilePath;
        }
        String appCrashFilePath2 = TTPlayerConfiger.getAppCrashFilePath2(context);
        if (appCrashFilePath2 != null && new File(appCrashFilePath2).exists()) {
            return appCrashFilePath2;
        }
        String plugerCrashFilePath = TTPlayerConfiger.getPlugerCrashFilePath(context);
        if (plugerCrashFilePath != null && new File(plugerCrashFilePath).exists()) {
            return plugerCrashFilePath;
        }
        String externalStorageDirectoryCrashFilePath = TTPlayerConfiger.getExternalStorageDirectoryCrashFilePath(context);
        if (externalStorageDirectoryCrashFilePath == null || new File(externalStorageDirectoryCrashFilePath).exists()) {
            return externalStorageDirectoryCrashFilePath;
        }
        return null;
    }

    public static boolean existsTrackFile(long j, String str) {
        return new File(getTrackFilePath(j, str)).exists();
    }

    public static String getBase64SampleCrash(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }

    public static String getCrashFileContext(Context context, String str, StringBuilder sb2) {
        FileInputStream fileInputStream;
        if (context == null && str == null) {
            sb2.append("context or path is null.\r\n");
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            AbstractC3879d.v(sb2, "file not exist.path:", str, "\r\n");
            return null;
        }
        if (file.length() == 0) {
            sb2.append("file size is zore.");
            sb2.append("\r\n");
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fileInputStream = new FileInputStream(file);
            try {
                compress(fileInputStream, byteArrayOutputStream);
                fileInputStream.close();
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                byteArrayOutputStream.close();
                return strEncodeToString;
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                sb2.append("gzip file is error.error:");
                sb2.append(e.getMessage());
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        }
    }

    private static String getDebugTrackFilePath(long j, String str) {
        Locale locale = Locale.US;
        return str + "/ttplayer_logs/" + j + "_d.log";
    }

    private static boolean getTrackFileInfos(File file, StringBuilder sb2) {
        int i7;
        FileReader fileReader = null;
        try {
            if (!file.exists()) {
                return false;
            }
            char[] cArr = new char[1024];
            FileReader fileReader2 = new FileReader(file);
            do {
                try {
                    i7 = fileReader2.read(cArr);
                    if (i7 <= 0) {
                        break;
                    }
                    sb2.append(cArr, 0, i7);
                } catch (Throwable th) {
                    th = th;
                    fileReader = fileReader2;
                }
            } while (i7 >= 1024);
            fileReader2.close();
            return true;
        } catch (Throwable th2) {
            th = th2;
        }
        if (fileReader != null) {
            try {
                fileReader.close();
            } catch (Exception unused) {
            }
        }
        sb2.append("track message:");
        sb2.append(th.getMessage());
        sb2.append("\r\n");
        return true;
    }

    public static String getTrackFilePath(long j, String str) {
        Locale locale = Locale.US;
        return str + "/ttplayer_logs/" + j + ".log";
    }

    public static final boolean moveFile(String str, String str2, boolean z3) {
        return copyFile(str, str2, z3, true);
    }

    public static boolean moveTrackFile(long j, long j9, String str) {
        return new File(getTrackFilePath(j, str)).renameTo(new File(getTrackFilePath(j9, str)));
    }

    public static boolean readDebugTrackInfos(long j, String str, StringBuilder sb2) {
        return getTrackFileInfos(getDebugTrackFilePath(j, str), sb2);
    }

    public static boolean readLogsInfo(long j, String str, StringBuilder sb2) {
        File[] fileArrListFiles;
        String strValueOf = String.valueOf(j);
        File file = new File(AbstractC3879d.m(str, "/ttplayer_logs"));
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name != null && !name.startsWith(strValueOf) && getTrackFileInfos(file2, sb2)) {
                boolean zDelete = file2.delete();
                if (!zDelete) {
                    Log.d("ttmp", "delete file:" + file2.getName() + "," + zDelete);
                }
                return zDelete;
            }
        }
        return false;
    }

    public static boolean readTrackInfos(long j, String str, StringBuilder sb2) {
        return getTrackFileInfos(getTrackFilePath(j, str), sb2);
    }

    public static final void saveException(Throwable th, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        PrintStream printStream;
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        PrintStream printStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    printStream = new PrintStream(fileOutputStream);
                } catch (Exception unused) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception unused2) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            try {
                printStream.write("EXCE".getBytes());
                th.printStackTrace(printStream);
                printStream.close();
                fileOutputStream.close();
            } catch (Exception unused3) {
                printStream2 = printStream;
                if (printStream2 != null) {
                    printStream2.close();
                }
                if (fileOutputStream == null) {
                } else {
                    fileOutputStream.close();
                }
            } catch (Throwable th4) {
                th = th4;
                printStream2 = printStream;
                if (printStream2 != null) {
                    printStream2.close();
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static void saveLowMemoryInfo(int i7, String str) throws Throwable {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        ?? r42 = 0;
        r42 = 0;
        r42 = 0;
        try {
            try {
                try {
                    FileWriter fileWriter = new FileWriter(file);
                    try {
                        StringBuilder sb2 = new StringBuilder("LOWM\r\nrecv low memory warring info.level:");
                        sb2.append(i7);
                        fileWriter.write(sb2.toString());
                        fileWriter.close();
                        r42 = sb2;
                    } catch (IOException e2) {
                        e = e2;
                        r42 = fileWriter;
                        e.printStackTrace();
                        if (r42 != 0) {
                            r42.close();
                            r42 = r42;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r42 = fileWriter;
                        if (r42 != 0) {
                            try {
                                r42.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void saveStopInfo(java.lang.String r3, java.lang.String r4) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "STOP recv stop info:"
            java.io.File r1 = new java.io.File
            r1.<init>(r3)
            boolean r3 = r1.exists()
            if (r3 == 0) goto Le
            return
        Le:
            r3 = 0
            java.io.FileWriter r2 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L45
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L45
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r3.append(r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r4 = ".time:"
            r3.append(r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r4 = com.ss.ttm.utils.AVTime.getFormatNow()     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r3.append(r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r4 = "\r\n"
            r3.append(r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r2.write(r3)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r2.close()     // Catch: java.io.IOException -> L38
            goto L50
        L38:
            r3 = move-exception
            r3.printStackTrace()
            goto L50
        L3d:
            r3 = move-exception
            goto L51
        L3f:
            r3 = move-exception
            goto L48
        L41:
            r4 = move-exception
            r2 = r3
            r3 = r4
            goto L51
        L45:
            r4 = move-exception
            r2 = r3
            r3 = r4
        L48:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L50
            r2.close()     // Catch: java.io.IOException -> L38
        L50:
            return
        L51:
            if (r2 == 0) goto L5b
            r2.close()     // Catch: java.io.IOException -> L57
            goto L5b
        L57:
            r4 = move-exception
            r4.printStackTrace()
        L5b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.TTCrashUtil.saveStopInfo(java.lang.String, java.lang.String):void");
    }

    public static void addTrackInfo(long j, String str, String str2, boolean z3) throws Throwable {
        appendTrackInfo(getTrackFilePath(j, str), z3, str2);
    }

    public static void deleteTrackFile(long j, String str) {
        deleteTrackFile(getTrackFilePath(j, str));
    }

    private static boolean getTrackFileInfos(String str, StringBuilder sb2) {
        int i7;
        FileReader fileReader = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                sb2.append(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                sb2.append(str);
                sb2.append(" not exists.\r\n");
                return false;
            }
            char[] cArr = new char[1024];
            FileReader fileReader2 = new FileReader(file);
            do {
                try {
                    i7 = fileReader2.read(cArr);
                    if (i7 <= 0) {
                        break;
                    }
                    sb2.append(cArr, 0, i7);
                } catch (Throwable th) {
                    th = th;
                    fileReader = fileReader2;
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception unused) {
                        }
                    }
                    sb2.append("track message:");
                    sb2.append(th.getMessage());
                    sb2.append("\r\n");
                    return true;
                }
            } while (i7 >= 1024);
            fileReader2.close();
            return true;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
