package I1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f3889e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f3891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f3892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f3893d;

    public a(File file, String name, boolean z3) {
        Lock lock;
        Intrinsics.checkNotNullParameter(name, "name");
        this.f3890a = z3;
        this.f3891b = file != null ? new File(file, AbstractC3879d.m(name, ".lck")) : null;
        HashMap map = f3889e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(name);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(name, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3892c = lock;
    }

    public final void a(boolean z3) {
        this.f3892c.lock();
        if (z3) {
            File file = this.f3891b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f3893d = channel;
            } catch (IOException e2) {
                this.f3893d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e2);
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f3893d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f3892c.unlock();
    }
}
