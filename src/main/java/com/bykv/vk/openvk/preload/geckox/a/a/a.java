package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f16937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f16938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f16939c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    public static final class C0049a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f16940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f16941b = b.f16943a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f16942c;

        public final C0049a a() {
            this.f16940a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0049a a(b bVar) {
            if (bVar == null) {
                bVar = b.f16943a;
            }
            this.f16941b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0049a c0049a, byte b8) {
        this(c0049a);
    }

    public final b a() {
        return this.f16939c;
    }

    private a(C0049a c0049a) {
        this.f16937a = c0049a.f16940a;
        this.f16939c = c0049a.f16941b;
        this.f16938b = c0049a.f16942c;
    }
}
