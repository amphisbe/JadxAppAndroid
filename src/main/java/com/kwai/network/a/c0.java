package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.interfaces.Service;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface c0 extends Service {

    public static abstract class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Class<T> f21848a;

        public a() {
        }

        public a(Class<T> cls) {
            this.f21848a = cls;
        }
    }

    public interface b<T> {

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f21849a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f21850b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f21851c = -1;

            public a(int i7) {
                this.f21849a = i7;
            }
        }

        void a(c cVar, Exception exc, @NonNull a aVar);

        void a(c cVar, T t10, @NonNull a aVar);
    }

    public interface c {
        @Nullable
        List<String> a();

        String b();

        String c();

        boolean d();
    }

    <T> void a(c cVar, b<T> bVar);

    @Override // com.kuaishou.commercial.utility.ioc.interfaces.Service
    default boolean isAvailable() {
        return true;
    }
}
