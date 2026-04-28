package C1;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f827b;

    public /* synthetic */ w() {
        this.f826a = 1;
    }

    public static void c(String str) {
        if (mb.u.J(str, ":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i7 = 0;
        boolean z3 = false;
        while (i7 <= length) {
            boolean z7 = Intrinsics.compare((int) str.charAt(!z3 ? i7 : length), 32) <= 0;
            if (z3) {
                if (!z7) {
                    break;
                } else {
                    length--;
                }
            } else if (z7) {
                i7++;
            } else {
                z3 = true;
            }
        }
        if (str.subSequence(i7, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            File file = new File(str);
            Intrinsics.checkNotNullParameter(file, "file");
            SQLiteDatabase.deleteDatabase(file);
        } catch (Exception e2) {
            Log.w("SupportSQLite", "delete failed: ", e2);
        }
    }

    public static String e(int i7) {
        StringBuilder sb2 = new StringBuilder(4);
        sb2.append((char) ((i7 >> 24) & 255));
        sb2.append((char) ((i7 >> 16) & 255));
        sb2.append((char) ((i7 >> 8) & 255));
        sb2.append((char) (i7 & 255));
        return sb2.toString();
    }

    public static int n(int i7) {
        return (i7 >> 24) & 255;
    }

    public void a(int i7) {
        this.f827b = i7 | this.f827b;
    }

    public abstract void b(H1.c cVar);

    public abstract void d(H1.c cVar);

    public boolean f(int i7) {
        return (this.f827b & i7) == i7;
    }

    public void g(H1.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
    }

    public abstract void h(H1.c cVar);

    public abstract void i(H1.c cVar, int i7, int i9);

    public abstract void j(H1.c cVar);

    public abstract void k(H1.c cVar);

    public abstract void l(H1.c cVar, int i7, int i9);

    public abstract x m(H1.c cVar);

    public String toString() {
        switch (this.f826a) {
            case 3:
                return e(this.f827b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ w(int i7, int i9) {
        this.f826a = i9;
        this.f827b = i7;
    }
}
