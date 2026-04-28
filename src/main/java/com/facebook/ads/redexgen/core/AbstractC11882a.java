package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2a, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC11882a {
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final Object A04;

    public AbstractC11882a(AbstractC11882a abstractC11882a) {
        this.A04 = abstractC11882a.A04;
        this.A00 = abstractC11882a.A00;
        this.A01 = abstractC11882a.A01;
        this.A03 = abstractC11882a.A03;
        this.A02 = abstractC11882a.A02;
    }

    public AbstractC11882a(Object obj) {
        this(obj, -1L);
    }

    public AbstractC11882a(Object obj, int i7, int i9, long j) {
        this(obj, i7, i9, j, -1);
    }

    public AbstractC11882a(Object obj, int i7, int i9, long j, int i10) {
        this.A04 = obj;
        this.A00 = i7;
        this.A01 = i9;
        this.A03 = j;
        this.A02 = i10;
    }

    public AbstractC11882a(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public final boolean A00() {
        return this.A00 != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC11882a)) {
            return false;
        }
        AbstractC11882a abstractC11882a = (AbstractC11882a) obj;
        return this.A04.equals(abstractC11882a.A04) && this.A00 == abstractC11882a.A00 && this.A01 == abstractC11882a.A01 && this.A03 == abstractC11882a.A03 && this.A02 == abstractC11882a.A02;
    }

    public final int hashCode() {
        int result = this.A04.hashCode();
        int result2 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result3 = this.A01;
        int result4 = (((result2 + result3) * 31) + ((int) this.A03)) * 31;
        int result5 = this.A02;
        return result4 + result5;
    }
}
