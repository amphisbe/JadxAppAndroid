package com.bytedance.adsdk.ed.pc;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private final ys ZAy;

    public qQ(ys ysVar) {
        this.ZAy = ysVar;
    }

    private File ed(String str) throws FileNotFoundException {
        File file = new File(ZAy(), ZAy(str, JXf.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(ZAy(), ZAy(str, JXf.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    public Pair<JXf, InputStream> ZAy(String str) {
        try {
            File fileEd = ed(str);
            if (fileEd == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileEd);
            JXf jXf = fileEd.getAbsolutePath().endsWith(".zip") ? JXf.ZIP : JXf.JSON;
            fileEd.getAbsolutePath();
            return new Pair<>(jXf, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public File ZAy(String str, InputStream inputStream, JXf jXf) throws IOException {
        File file = new File(ZAy(), ZAy(str, jXf, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 != -1) {
                        fileOutputStream.write(bArr, 0, i7);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    public void ZAy(String str, JXf jXf) {
        File file = new File(ZAy(), ZAy(str, jXf, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        file2.toString();
        if (zRenameTo) {
            return;
        }
        file.getAbsolutePath();
        file2.getAbsolutePath();
    }

    private File ZAy() {
        File fileZAy = this.ZAy.ZAy();
        if (fileZAy.isFile()) {
            fileZAy.delete();
        }
        if (!fileZAy.exists()) {
            fileZAy.mkdirs();
        }
        return fileZAy;
    }

    private static String ZAy(String str, JXf jXf, boolean z3) {
        StringBuilder sb2 = new StringBuilder("lottie_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        sb2.append(z3 ? jXf.ZAy() : jXf.JXf);
        return sb2.toString();
    }
}
