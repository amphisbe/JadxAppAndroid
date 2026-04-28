package K5;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f4710b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(CarouselLayoutManager carouselLayoutManager) {
        super(0);
        this.f4710b = carouselLayoutManager;
    }

    @Override // K5.f
    public final int a() {
        CarouselLayoutManager carouselLayoutManager = this.f4710b;
        return carouselLayoutManager.getHeight() - carouselLayoutManager.getPaddingBottom();
    }

    @Override // K5.f
    public final int b() {
        return 0;
    }

    @Override // K5.f
    public final int c() {
        return this.f4710b.getWidth();
    }

    @Override // K5.f
    public final int d() {
        CarouselLayoutManager carouselLayoutManager = this.f4710b;
        if (carouselLayoutManager.l()) {
            return carouselLayoutManager.getWidth();
        }
        return 0;
    }

    @Override // K5.f
    public final int e() {
        return this.f4710b.getPaddingTop();
    }
}
