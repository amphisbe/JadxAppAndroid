package com.bytedance.sdk.component.ys.pc.JXf.ZAy.ZAy;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.cMH;
import com.bytedance.sdk.component.utils.qQ;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private int ZAy;
    private File ed;

    private ZAy(int i7, File file) {
        this.ZAy = i7;
        this.ed = file;
    }

    private void JXf(File file) {
        if (file == null) {
            return;
        }
        try {
            qQ.ed(file);
        } catch (Throwable unused) {
        }
    }

    public static ZAy ZAy(int i7, File file) {
        try {
            ZAy zAy = new ZAy(i7, file);
            if (file != null) {
                file.mkdirs();
            }
            return zAy;
        } catch (Throwable unused) {
            return null;
        }
    }

    private List<File> ed(File file) {
        List<File> listZAy = ZAy(file);
        if (listZAy == null || listZAy.isEmpty()) {
            return null;
        }
        final HashMap map = new HashMap();
        for (File file2 : listZAy) {
            map.put(file2, Long.valueOf(file2.lastModified()));
        }
        Collections.sort(listZAy, new Comparator<File>() { // from class: com.bytedance.sdk.component.ys.pc.JXf.ZAy.ZAy.ZAy.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public int compare(File file3, File file4) {
                if (file3 == null && file4 == null) {
                    return 0;
                }
                if (file3 == null) {
                    return 1;
                }
                if (file4 == null) {
                    return -1;
                }
                return Long.compare(((Long) map.get(file4)).longValue(), ((Long) map.get(file3)).longValue());
            }
        });
        return listZAy;
    }

    private static void pc(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private File JXf(String str) {
        return new File(this.ed, AbstractC3879d.m(str, ".temp"));
    }

    public synchronized InputStream ZAy(String str) {
        FileInputStream fileInputStream;
        if (this.ZAy <= 0) {
            return null;
        }
        File fileEd = ed(str);
        try {
            try {
                fileInputStream = new FileInputStream(fileEd);
                try {
                    JXf(fileEd);
                    return fileInputStream;
                } catch (FileNotFoundException unused) {
                    cMH.ZAy(fileInputStream);
                    return null;
                }
            } catch (FileNotFoundException unused2) {
                fileInputStream = null;
            }
        } catch (Throwable unused3) {
            return null;
        }
    }

    private File ed(String str) {
        return new File(this.ed, str);
    }

    public synchronized boolean ZAy(String str, byte[] bArr) {
        if (this.ZAy > 0 && str != null && bArr != null) {
            File fileJXf = JXf(str);
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileJXf);
                try {
                    fileOutputStream2.write(bArr);
                    if (fileJXf.exists()) {
                        ZAy(fileJXf, ed(str), true);
                    }
                    cMH.ZAy(fileOutputStream2);
                    List<File> listZAy = ZAy(this.ed);
                    if (listZAy != null) {
                        int size = listZAy.size();
                        int i7 = this.ZAy;
                        if (size > i7) {
                            ZAy((int) (((double) i7) * 0.7d));
                        }
                    }
                    return true;
                } catch (FileNotFoundException unused) {
                    fileOutputStream = fileOutputStream2;
                    try {
                        File file = this.ed;
                        if (file != null) {
                            file.mkdirs();
                        }
                        cMH.ZAy(fileOutputStream);
                        List<File> listZAy2 = ZAy(this.ed);
                        if (listZAy2 != null) {
                            int size2 = listZAy2.size();
                            int i9 = this.ZAy;
                            if (size2 > i9) {
                                ZAy((int) (((double) i9) * 0.7d));
                            }
                        }
                        return false;
                    } finally {
                        cMH.ZAy(fileOutputStream);
                        List<File> listZAy3 = ZAy(this.ed);
                        if (listZAy3 != null) {
                            int size3 = listZAy3.size();
                            int i10 = this.ZAy;
                            if (size3 > i10) {
                                ZAy((int) (((double) i10) * 0.7d));
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    fileOutputStream = fileOutputStream2;
                    return false;
                }
            } catch (FileNotFoundException unused3) {
            } catch (Throwable unused4) {
            }
        }
        return false;
    }

    private List<File> ZAy(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                    List<File> listAsList = Arrays.asList(fileArrListFiles);
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listAsList) {
                        if (file2 != null && file2.isFile() && !TextUtils.isEmpty(file2.getName()) && !file2.getName().endsWith(".temp")) {
                            arrayList.add(file2);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public synchronized void ZAy(int i7) {
        try {
            if (i7 > this.ZAy) {
                return;
            }
            List<File> listEd = ed(this.ed);
            if (listEd != null && listEd.size() > i7) {
                while (i7 < listEd.size()) {
                    File file = listEd.get(i7);
                    if (file != null && file.exists()) {
                        file.delete();
                    }
                    i7++;
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void ZAy(File file, File file2, boolean z3) throws IOException {
        if (z3) {
            pc(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }
}
