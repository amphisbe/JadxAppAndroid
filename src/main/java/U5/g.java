package U5;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.transition.C0800d;
import androidx.transition.L;
import java.util.ArrayList;
import m.AbstractC3879d;
import u0.C4480a;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7794a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(String str, int i7, Class cls) {
        super(cls, str);
        this.f7794a = i7;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f7794a) {
            case 0:
                return Float.valueOf(((h) obj).f7804h);
            case 1:
                return Float.valueOf(((h) obj).f7805i);
            case 2:
                return Float.valueOf(((m) obj).b());
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return null;
            case 7:
                return null;
            case 8:
                return Float.valueOf(L.f10253a.t((View) obj));
            default:
                return ((View) obj).getClipBounds();
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f7794a) {
            case 0:
                h hVar = (h) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                hVar.f7804h = fFloatValue;
                int i7 = (int) (fFloatValue * 5400.0f);
                ArrayList arrayList = (ArrayList) hVar.f3897b;
                n nVar = (n) arrayList.get(0);
                float f5 = hVar.f7804h * 1520.0f;
                nVar.f7832a = (-20.0f) + f5;
                nVar.f7833b = f5;
                int i9 = 0;
                while (true) {
                    C4480a c4480a = hVar.f7801e;
                    if (i9 >= 4) {
                        float f10 = nVar.f7832a;
                        float f11 = nVar.f7833b;
                        nVar.f7832a = (((f11 - f10) * hVar.f7805i) + f10) / 360.0f;
                        nVar.f7833b = f11 / 360.0f;
                        int i10 = 0;
                        while (true) {
                            if (i10 < 4) {
                                float f12 = (i7 - h.f7796m[i10]) / 333;
                                if (f12 < 0.0f || f12 > 1.0f) {
                                    i10++;
                                } else {
                                    int i11 = i10 + hVar.f7803g;
                                    int[] iArr = hVar.f7802f.f7808c;
                                    int length = i11 % iArr.length;
                                    int length2 = (length + 1) % iArr.length;
                                    int i12 = iArr[length];
                                    int i13 = iArr[length2];
                                    float interpolation = c4480a.getInterpolation(f12);
                                    n nVar2 = (n) arrayList.get(0);
                                    Integer numValueOf = Integer.valueOf(i12);
                                    Integer numValueOf2 = Integer.valueOf(i13);
                                    int iIntValue = numValueOf.intValue();
                                    float f13 = ((iIntValue >> 24) & 255) / 255.0f;
                                    int iIntValue2 = numValueOf2.intValue();
                                    float f14 = ((iIntValue2 >> 24) & 255) / 255.0f;
                                    float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
                                    float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
                                    float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
                                    float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
                                    float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
                                    float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
                                    float fE = AbstractC3879d.e(f14, f13, interpolation, f13);
                                    float fE2 = AbstractC3879d.e(fPow4, fPow, interpolation, fPow);
                                    float fE3 = AbstractC3879d.e(fPow5, fPow2, interpolation, fPow2);
                                    float fE4 = AbstractC3879d.e(fPow6, fPow3, interpolation, fPow3);
                                    float fPow7 = ((float) Math.pow(fE2, 0.45454545454545453d)) * 255.0f;
                                    float fPow8 = ((float) Math.pow(fE3, 0.45454545454545453d)) * 255.0f;
                                    nVar2.f7834c = Integer.valueOf(Math.round(((float) Math.pow(fE4, 0.45454545454545453d)) * 255.0f) | (Math.round(fE * 255.0f) << 24) | (Math.round(fPow7) << 16) | (Math.round(fPow8) << 8)).intValue();
                                }
                            }
                        }
                        ((p) hVar.f3896a).invalidateSelf();
                    } else {
                        float f15 = 667;
                        nVar.f7833b = (c4480a.getInterpolation((i7 - h.k[i9]) / f15) * 250.0f) + nVar.f7833b;
                        nVar.f7832a = (c4480a.getInterpolation((i7 - h.f7795l[i9]) / f15) * 250.0f) + nVar.f7832a;
                        i9++;
                    }
                    break;
                }
                break;
            case 1:
                ((h) obj).f7805i = ((Float) obj2).floatValue();
                break;
            case 2:
                m mVar = (m) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                if (mVar.f7830h != fFloatValue2) {
                    mVar.f7830h = fFloatValue2;
                    mVar.invalidateSelf();
                }
                break;
            case 3:
                C0800d c0800d = (C0800d) obj;
                PointF pointF = (PointF) obj2;
                c0800d.getClass();
                c0800d.f10278a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c0800d.f10279b = iRound;
                int i14 = c0800d.f10283f + 1;
                c0800d.f10283f = i14;
                if (i14 == c0800d.f10284g) {
                    L.a(c0800d.f10282e, c0800d.f10278a, iRound, c0800d.f10280c, c0800d.f10281d);
                    c0800d.f10283f = 0;
                    c0800d.f10284g = 0;
                }
                break;
            case 4:
                C0800d c0800d2 = (C0800d) obj;
                PointF pointF2 = (PointF) obj2;
                c0800d2.getClass();
                c0800d2.f10280c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c0800d2.f10281d = iRound2;
                int i15 = c0800d2.f10284g + 1;
                c0800d2.f10284g = i15;
                if (c0800d2.f10283f == i15) {
                    L.a(c0800d2.f10282e, c0800d2.f10278a, c0800d2.f10279b, c0800d2.f10280c, iRound2);
                    c0800d2.f10283f = 0;
                    c0800d2.f10284g = 0;
                }
                break;
            case 5:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                L.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 6:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                L.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 7:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                L.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 8:
                L.f10253a.H((View) obj, ((Float) obj2).floatValue());
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
