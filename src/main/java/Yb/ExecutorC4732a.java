package yb;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: yb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC4732a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorC4732a f39827a = new ExecutorC4732a();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
