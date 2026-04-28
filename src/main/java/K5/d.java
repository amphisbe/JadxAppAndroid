package K5;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f4709b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CarouselLayoutManager carouselLayoutManager) {
        super(1);
        this.f4709b = carouselLayoutManager;
    }

    @Override // K5.f
    public final int a() {
        return this.f4709b.getHeight();
    }

    @Override // K5.f
    public final int b() {
        return this.f4709b.getPaddingLeft();
    }

    @Override // K5.f
    public final int c() {
        CarouselLayoutManager carouselLayoutManager = this.f4709b;
        return carouselLayoutManager.getWidth() - carouselLayoutManager.getPaddingRight();
    }

    @Override // K5.f
    public final int d() {
        return 0;
    }

    @Override // K5.f
    public final int e() {
        return 0;
    }
}
