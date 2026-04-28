package D2;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class w extends Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final StackTraceElement[] f1390f = new StackTraceElement[0];
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B2.e f1392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Class f1394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1395e;

    public w(String str) {
        this(str, Collections.emptyList());
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (!(th instanceof w)) {
            arrayList.add(th);
            return;
        }
        Iterator it = ((w) th).f1391a.iterator();
        while (it.hasNext()) {
            a((Throwable) it.next(), arrayList);
        }
    }

    public static void b(List list, v vVar) throws IOException {
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            vVar.append("Cause (");
            int i9 = i7 + 1;
            vVar.append(String.valueOf(i9));
            vVar.append(" of ");
            vVar.append(String.valueOf(size));
            vVar.append("): ");
            Throwable th = (Throwable) list.get(i7);
            if (th instanceof w) {
                ((w) th).e(vVar);
            } else {
                c(th, vVar);
            }
            i7 = i9;
        }
    }

    public static void c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void d() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            StringBuilder sb2 = new StringBuilder("Root cause (");
            int i9 = i7 + 1;
            sb2.append(i9);
            sb2.append(" of ");
            sb2.append(size);
            sb2.append(")");
            Log.i("Glide", sb2.toString(), (Throwable) arrayList.get(i7));
            i7 = i9;
        }
    }

    public final void e(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.f1391a, new v(appendable));
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.f1395e);
        sb2.append(this.f1394d != null ? ", " + this.f1394d : "");
        int i7 = this.f1393c;
        sb2.append(i7 != 0 ? ", ".concat(AbstractC4549a.t(i7)) : "");
        sb2.append(this.f1392b != null ? ", " + this.f1392b : "");
        ArrayList<Throwable> arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb2.toString();
        }
        if (arrayList.size() == 1) {
            sb2.append("\nThere was 1 root cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(arrayList.size());
            sb2.append(" root causes:");
        }
        for (Throwable th : arrayList) {
            sb2.append('\n');
            sb2.append(th.getClass().getName());
            sb2.append('(');
            sb2.append(th.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        e(System.err);
    }

    public w(String str, List list) {
        this.f1395e = str;
        setStackTrace(f1390f);
        this.f1391a = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        e(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        e(printWriter);
    }
}
