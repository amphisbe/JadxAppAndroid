package H4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f3833d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3836c;

    public d(String str, String str2, List list) {
        this.f3834a = str;
        this.f3835b = str2;
        this.f3836c = list;
    }

    public static final /* synthetic */ CopyOnWriteArraySet a() {
        if (Y4.a.b(d.class)) {
            return null;
        }
        try {
            return f3833d;
        } catch (Throwable th) {
            Y4.a.a(d.class, th);
            return null;
        }
    }

    public final ArrayList b() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            return new ArrayList(this.f3836c);
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final String c() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            return this.f3834a;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
