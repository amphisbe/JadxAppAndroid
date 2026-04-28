package o0;

/* JADX INFO: renamed from: o0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4096g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f35295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f35296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f35298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f35299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f35300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f35301g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f35302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f35303i;
    public final C4093d j;

    public C4096g() {
        this.f35295a = Math.sqrt(1500.0d);
        this.f35296b = 0.5d;
        this.f35297c = false;
        this.f35303i = Double.MAX_VALUE;
        this.j = new C4093d();
    }

    public final void a(float f5) {
        if (f5 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f35295a = Math.sqrt(f5);
        this.f35297c = false;
    }

    public final C4093d b(double d9, double d10, long j) {
        double dCos;
        double dPow;
        if (!this.f35297c) {
            if (this.f35303i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d11 = this.f35296b;
            if (d11 > 1.0d) {
                double d12 = this.f35295a;
                this.f35300f = (Math.sqrt((d11 * d11) - 1.0d) * d12) + ((-d11) * d12);
                double d13 = this.f35296b;
                double d14 = this.f35295a;
                this.f35301g = ((-d13) * d14) - (Math.sqrt((d13 * d13) - 1.0d) * d14);
            } else if (d11 >= 0.0d && d11 < 1.0d) {
                this.f35302h = Math.sqrt(1.0d - (d11 * d11)) * this.f35295a;
            }
            this.f35297c = true;
        }
        double d15 = j / 1000.0d;
        double d16 = d9 - this.f35303i;
        double d17 = this.f35296b;
        if (d17 > 1.0d) {
            double d18 = this.f35301g;
            double d19 = ((d18 * d16) - d10) / (d18 - this.f35300f);
            double d20 = d16 - d19;
            dPow = (Math.pow(2.718281828459045d, this.f35300f * d15) * d19) + (Math.pow(2.718281828459045d, d18 * d15) * d20);
            double d21 = this.f35301g;
            double dPow2 = Math.pow(2.718281828459045d, d21 * d15) * d20 * d21;
            double d22 = this.f35300f;
            dCos = (Math.pow(2.718281828459045d, d22 * d15) * d19 * d22) + dPow2;
        } else if (d17 == 1.0d) {
            double d23 = this.f35295a;
            double d24 = (d23 * d16) + d10;
            double d25 = (d24 * d15) + d16;
            double dPow3 = Math.pow(2.718281828459045d, (-d23) * d15) * d25;
            double dPow4 = Math.pow(2.718281828459045d, (-this.f35295a) * d15) * d25;
            double d26 = -this.f35295a;
            dCos = (Math.pow(2.718281828459045d, d26 * d15) * d24) + (dPow4 * d26);
            dPow = dPow3;
        } else {
            double d27 = 1.0d / this.f35302h;
            double d28 = this.f35295a;
            double d29 = ((d17 * d28 * d16) + d10) * d27;
            double dSin = ((Math.sin(this.f35302h * d15) * d29) + (Math.cos(this.f35302h * d15) * d16)) * Math.pow(2.718281828459045d, (-d17) * d28 * d15);
            double d30 = this.f35295a;
            double d31 = this.f35296b;
            double d32 = (-d30) * dSin * d31;
            double dPow5 = Math.pow(2.718281828459045d, (-d31) * d30 * d15);
            double d33 = this.f35302h;
            double dSin2 = Math.sin(d33 * d15) * (-d33) * d16;
            double d34 = this.f35302h;
            dCos = (((Math.cos(d34 * d15) * d29 * d34) + dSin2) * dPow5) + d32;
            dPow = dSin;
        }
        float f5 = (float) (dPow + this.f35303i);
        C4093d c4093d = this.j;
        c4093d.f35273a = f5;
        c4093d.f35274b = (float) dCos;
        return c4093d;
    }

    public C4096g(float f5) {
        this.f35295a = Math.sqrt(1500.0d);
        this.f35296b = 0.5d;
        this.f35297c = false;
        this.j = new C4093d();
        this.f35303i = f5;
    }
}
