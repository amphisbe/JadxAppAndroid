package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f22255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f22256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f22257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f22258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f22259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f22260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final char f22261g;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        f22255a = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        f22256b = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        f22257c = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        f22258d = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        f22259e = bigIntegerMultiply4;
        bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        f22260f = bigIntegerMultiply5;
        bigIntegerValueOf.multiply(bigIntegerMultiply5);
        Character.toString('.');
        f22261g = File.separatorChar;
    }

    public static void a(File file) throws IOException {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(file + " is not a directory");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("Failed to list contents of " + file);
        }
        IOException e2 = null;
        for (File file2 : fileArrListFiles) {
            try {
                e(file2);
            } catch (IOException e10) {
                e2 = e10;
            }
        }
        if (e2 != null) {
            throw e2;
        }
    }

    public static boolean b(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                a(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    public static void c(@NonNull File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    c(file2);
                }
                file2.delete();
            }
        }
    }

    public static void d(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IOException("Could not find parent directory");
        }
        if (parentFile.mkdirs() || parentFile.isDirectory()) {
            file.createNewFile();
            return;
        }
        throw new IOException("Directory '" + parentFile + "' could not be created");
    }

    public static void e(File file) throws IOException {
        boolean z3;
        if (!file.isDirectory()) {
            boolean zExists = file.exists();
            if (file.delete()) {
                return;
            }
            if (zExists) {
                throw new IOException("Unable to delete file: " + file);
            }
            throw new FileNotFoundException("File does not exist: " + file);
        }
        if (file.exists()) {
            C3139f.a(file, "");
            if (f22261g == '\\') {
                z3 = false;
            } else {
                File file2 = file.getParent() == null ? file : new File(file.getParentFile().getCanonicalFile(), file.getName());
                z3 = !file2.getCanonicalFile().equals(file2.getAbsoluteFile());
            }
            if (!z3) {
                a(file);
            }
            if (file.delete()) {
                return;
            }
            throw new IOException("Unable to delete directory " + file + ".");
        }
    }

    public static FileInputStream f(File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("File '" + file + "' exists but is a directory");
        }
        if (file.canRead()) {
            return new FileInputStream(file);
        }
        throw new IOException("File '" + file + "' cannot be read");
    }

    public static String g(File file) throws Throwable {
        FileInputStream fileInputStreamF;
        Charset charsetDefaultCharset = Charset.defaultCharset();
        try {
            fileInputStreamF = f(file);
        } catch (Throwable th) {
            th = th;
            fileInputStreamF = null;
        }
        try {
            String strA = i7.a(fileInputStreamF, e7.a(charsetDefaultCharset));
            C3139f.a(fileInputStreamF);
            return strA;
        } catch (Throwable th2) {
            th = th2;
            C3139f.a(fileInputStreamF);
            throw th;
        }
    }

    public static void a(File file, File file2, FileFilter fileFilter, boolean z3, List<String> list) throws Throwable {
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        if (fileArrListFiles == null) {
            throw new IOException("Failed to list contents of " + file);
        }
        if (file2.exists()) {
            if (!file2.isDirectory()) {
                throw new IOException("Destination '" + file2 + "' exists but is not a directory");
            }
        } else if (!file2.mkdirs() && !file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' directory cannot be created");
        }
        if (!file2.canWrite()) {
            throw new IOException("Destination '" + file2 + "' cannot be written to");
        }
        for (File file3 : fileArrListFiles) {
            File file4 = new File(file2, file3.getName());
            if (list == null || !list.contains(file3.getCanonicalPath())) {
                if (file3.isDirectory()) {
                    a(file3, file4, fileFilter, z3, list);
                } else {
                    a(file3, file4, z3);
                }
            }
        }
        if (z3) {
            file2.setLastModified(file.lastModified());
        }
    }

    public static void b(File file, File file2) throws Throwable {
        C3139f.a(file, "Source");
        C3139f.a(file2, "Destination");
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException("Destination '" + parentFile + "' directory cannot be created");
        }
        if (!file2.exists() || file2.canWrite()) {
            a(file, file2, true);
            return;
        }
        throw new IOException("Destination '" + file2 + "' exists but is read-only");
    }

    public static void a(File file, File file2, boolean z3) throws Throwable {
        Throwable th;
        FileChannel fileChannel;
        FileChannel fileChannel2;
        FileOutputStream fileOutputStream;
        FileChannel fileChannel3;
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = null;
        FileChannel channel = null;
        FileChannel fileChannel4 = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileInputStream2.getChannel();
                    try {
                        channel = fileOutputStream.getChannel();
                        long size = channel2.size();
                        long jTransferFrom = 0;
                        while (jTransferFrom < size) {
                            long j = size - jTransferFrom;
                            jTransferFrom += channel.transferFrom(channel2, jTransferFrom, j > 31457280 ? 31457280L : j);
                        }
                        C3139f.a(channel);
                        C3139f.a(fileOutputStream);
                        C3139f.a(channel2);
                        C3139f.a(fileInputStream2);
                        if (file.length() == file2.length()) {
                            if (z3) {
                                file2.setLastModified(file.lastModified());
                            }
                        } else {
                            throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "'");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileChannel3 = channel;
                        fileChannel4 = channel2;
                        fileChannel2 = fileChannel3;
                        fileChannel = fileChannel4;
                        fileInputStream = fileInputStream2;
                        C3139f.a(fileChannel2);
                        C3139f.a(fileOutputStream);
                        C3139f.a(fileChannel);
                        C3139f.a(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel3 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileChannel = null;
                fileOutputStream = null;
                fileInputStream = fileInputStream2;
                fileChannel2 = null;
            }
        } catch (Throwable th5) {
            th = th5;
            fileChannel = null;
            fileChannel2 = null;
            fileOutputStream = null;
        }
    }

    public static boolean a(String str) {
        return b(new File(str));
    }

    public static void a(File file, File file2) throws Throwable {
        ArrayList arrayList;
        File[] fileArrListFiles;
        C3139f.a(file, "Source");
        C3139f.a(file2, "Destination");
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (!file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is not a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath()) || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(fileArrListFiles.length);
            for (File file3 : fileArrListFiles) {
                arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
            }
        }
        a(file, file2, null, true, arrayList);
    }
}
