package com.bykv.vk.openvk.preload.b;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Class<? extends d> f16905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.b.b.a f16906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f16907c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Class<? extends d> f16908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.b.b.a f16909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object[] f16910c;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public final h b() {
            return new h(this, (byte) 0);
        }

        public final a a(Class<? extends d> cls) {
            if (cls != null) {
                this.f16908a = cls;
                return this;
            }
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final a a(com.bykv.vk.openvk.preload.b.b.a aVar) {
            this.f16909b = aVar;
            return this;
        }

        public final a a(Object... objArr) {
            this.f16910c = objArr;
            return this;
        }
    }

    public /* synthetic */ h(a aVar, byte b8) {
        this(aVar);
    }

    public final com.bykv.vk.openvk.preload.b.b.a a() {
        return this.f16906b;
    }

    public final Object[] b() {
        return this.f16907c;
    }

    private h(a aVar) {
        this.f16905a = aVar.f16908a;
        this.f16906b = aVar.f16909b;
        this.f16907c = aVar.f16910c;
        if (this.f16905a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }
}
