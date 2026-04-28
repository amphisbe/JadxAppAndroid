package com.bytedance.sdk.openadsdk.ed;

import com.bytedance.sdk.component.utils.qQ;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy {
    protected boolean ZAy = false;
    private final ExecutorService ed = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ed.ZAy$ZAy, reason: collision with other inner class name */
    public class CallableC0141ZAy implements Callable<Void> {
        private final File ed;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            ZAy.this.ed(this.ed);
            return null;
        }

        private CallableC0141ZAy(File file) {
            this.ed = file;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(File file) throws IOException {
        if (!this.ZAy) {
            try {
                qQ.ed(file);
            } catch (Throwable unused) {
            }
            ZAy(qQ.ZAy(file.getParentFile()));
        } else {
            List<File> listZAy = qQ.ZAy(file);
            listZAy.toString();
            ZAy(listZAy);
        }
    }

    public abstract void ZAy(List<File> list);

    public abstract boolean ZAy(long j, int i7);

    public abstract boolean ZAy(File file, long j, int i7);

    public void ZAy(File file) throws IOException {
        this.ed.submit(new CallableC0141ZAy(file));
    }

    public long ed(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
