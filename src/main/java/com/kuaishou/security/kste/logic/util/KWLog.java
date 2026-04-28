package com.kuaishou.security.kste.logic.util;

import Z1.a;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class KWLog {
    public static final String EMPTY = "";
    public static final String TAG = "storm";
    public static boolean flag = true;
    public static final String path = "ksvideo_play_tiktok_runtime.txt";
    public static PrintWriter ps;

    static {
        setFlag(true);
        setFlag(false);
    }

    public static int d(String str, String str2, Throwable th) {
        return Log.d(str, str2, th);
    }

    public static void debug(String str) {
        if (flag) {
            d(TAG, a.l("[*] Debug : ", str), new Object[0]);
        }
    }

    public static int e(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }

    public static void error(String str) {
        if (flag) {
            e(TAG, a.l("[-] Error : ", str), new Object[0]);
        }
    }

    public static String format(String str, Object... objArr) {
        try {
            return String.format(str == null ? "" : str, objArr);
        } catch (RuntimeException e2) {
            w(TAG, "format error. reason=%s, format=%s", e2.getMessage(), str);
            return "";
        }
    }

    public static void handleNuLException(Throwable th) {
        try {
            if (!flag || th == null) {
                return;
            }
            th.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int i(String str, String str2, Throwable th) {
        return Log.i(str, str2, th);
    }

    public static void info(String str) {
        if (flag) {
            i(TAG, a.l("[*] Info : ", str), new Object[0]);
        }
    }

    public static void log(Class cls, Throwable th) {
        if (flag && cls != null) {
            logInternal(cls.getName().concat(" Exception "));
            if (th == null) {
                return;
            }
            logInternal(th);
        }
    }

    public static void logInternal(String str) {
        if (ps != null) {
            String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
            try {
                ps.println(str2 + " Pid(): " + Process.myPid() + " T" + Thread.currentThread().getId() + " " + str);
                ps.flush();
            } catch (Exception unused) {
            }
        }
    }

    public static void setFlag(boolean z3) {
        flag = z3;
    }

    public static void setPath() throws Throwable {
        Throwable th;
        OutputStreamWriter outputStreamWriter;
        BufferedWriter bufferedWriter;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(Environment.getExternalStorageDirectory() + "/ksvideo_play_tiktok_runtime.txt", true);
            try {
                outputStreamWriter = new OutputStreamWriter(fileOutputStream);
                try {
                    bufferedWriter = new BufferedWriter(outputStreamWriter);
                } catch (IOException unused) {
                    bufferedWriter = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = null;
                }
            } catch (IOException unused2) {
                outputStreamWriter = null;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter = null;
                bufferedWriter = null;
            }
        } catch (IOException unused3) {
            outputStreamWriter = null;
            bufferedWriter = null;
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = null;
            bufferedWriter = null;
        }
        try {
            ps = new PrintWriter((Writer) bufferedWriter, true);
            try {
                fileOutputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                outputStreamWriter.close();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } catch (IOException unused4) {
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (outputStreamWriter != null) {
                try {
                    outputStreamWriter.close();
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            if (bufferedWriter == null) {
                return;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            if (outputStreamWriter != null) {
                try {
                    outputStreamWriter.close();
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
            }
            if (bufferedWriter == null) {
                throw th;
            }
            try {
                bufferedWriter.close();
                throw th;
            } catch (Exception e15) {
                e15.printStackTrace();
                throw th;
            }
        }
        try {
            bufferedWriter.close();
        } catch (Exception e16) {
            e16.printStackTrace();
        }
    }

    public static int v(String str, String str2, Throwable th) {
        return Log.v(str, str2, th);
    }

    public static void verbose(String str) {
        if (flag) {
            v(TAG, a.l("[*] Verbose : ", str), new Object[0]);
        }
    }

    public static int w(String str, String str2, Throwable th) {
        return Log.w(str, str2, th);
    }

    public static void warning(String str) {
        if (flag) {
            w(TAG, a.l("[-] Warn : ", str), new Object[0]);
        }
    }

    public static int d(String str, String str2, Throwable th, Object... objArr) {
        return Log.d(str, format(str2, objArr), th);
    }

    public static int e(String str, String str2, Throwable th, Object... objArr) {
        return Log.e(str, format(str2, objArr), th);
    }

    public static int i(String str, String str2, Throwable th, Object... objArr) {
        return Log.i(str, format(str2, objArr), th);
    }

    public static void logInternal(Throwable th) {
        PrintWriter printWriter = ps;
        if (printWriter != null) {
            th.printStackTrace(printWriter);
        }
    }

    public static int v(String str, String str2, Throwable th, Object... objArr) {
        return Log.v(str, format(str2, objArr), th);
    }

    public static int w(String str, String str2, Throwable th, Object... objArr) {
        return Log.w(str, format(str2, objArr), th);
    }

    public static int d(String str, String str2, Object... objArr) {
        String str3 = format(str2, objArr);
        int i7 = 0;
        while (i7 <= str3.length() / 2000) {
            int i9 = i7 * 2000;
            i7++;
            int length = i7 * 2000;
            if (length > str3.length()) {
                length = str3.length();
            }
            str3.substring(i9, length);
        }
        return 0;
    }

    public static int e(String str, String str2, Object... objArr) {
        return Log.e(str, format(str2, objArr));
    }

    public static int i(String str, String str2, Object... objArr) {
        return Log.i(str, format(str2, objArr));
    }

    public static int v(String str, String str2, Object... objArr) {
        return Log.v(str, format(str2, objArr));
    }

    public static int w(String str, String str2, Object... objArr) {
        return Log.w(str, format(str2, objArr));
    }

    public static void info(String str, Object... objArr) {
        if (flag) {
            i(TAG, str, objArr);
        }
    }
}
