package B1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f460d;

    public h(int i7, int i9, long j, long j9) {
        this.f457a = i7;
        this.f458b = i9;
        this.f459c = j;
        this.f460d = j9;
    }

    public static h a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            h hVar = new h(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return hVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f457a);
            dataOutputStream.writeInt(this.f458b);
            dataOutputStream.writeLong(this.f459c);
            dataOutputStream.writeLong(this.f460d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f458b == hVar.f458b && this.f459c == hVar.f459c && this.f457a == hVar.f457a && this.f460d == hVar.f460d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f458b), Long.valueOf(this.f459c), Integer.valueOf(this.f457a), Long.valueOf(this.f460d));
    }
}
