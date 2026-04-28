package D2;

import M.AbstractC0561e0;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import b6.AbstractC0979e;
import b6.C0975a;
import b6.C0976b;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1252a;

    public /* synthetic */ E(int i7) {
        this.f1252a = i7;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        int i7 = 1;
        switch (this.f1252a) {
            case 0:
                if (message.what != 1) {
                    return false;
                }
                ((B) message.obj).recycle();
                return true;
            default:
                int i9 = message.what;
                if (i9 == 0) {
                    b6.f fVar = (b6.f) message.obj;
                    AbstractC0979e abstractC0979e = fVar.f11775i;
                    if (abstractC0979e.getParent() == null) {
                        ViewGroup.LayoutParams layoutParams = abstractC0979e.getLayoutParams();
                        if (layoutParams instanceof z.f) {
                            z.f fVar2 = (z.f) layoutParams;
                            BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                            R0.G g10 = baseTransientBottomBar$Behavior.f20317i;
                            g10.getClass();
                            g10.f6803b = fVar.f11784t;
                            baseTransientBottomBar$Behavior.f20088b = new Z6.a(fVar, i7);
                            fVar2.b(baseTransientBottomBar$Behavior);
                            fVar2.f39836g = 80;
                        }
                        abstractC0979e.k = true;
                        fVar.f11773g.addView(abstractC0979e);
                        abstractC0979e.k = false;
                        fVar.e();
                        abstractC0979e.setVisibility(4);
                    }
                    WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                    if (abstractC0979e.isLaidOut()) {
                        fVar.d();
                        return true;
                    }
                    fVar.f11782r = true;
                    return true;
                }
                if (i9 != 1) {
                    return false;
                }
                b6.f fVar3 = (b6.f) message.obj;
                int i10 = message.arg1;
                AccessibilityManager accessibilityManager = fVar3.f11783s;
                if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
                    AbstractC0979e abstractC0979e2 = fVar3.f11775i;
                    if (abstractC0979e2.getVisibility() == 0) {
                        if (abstractC0979e2.getAnimationMode() == 1) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat.setInterpolator(fVar3.f11770d);
                            valueAnimatorOfFloat.addUpdateListener(new C0976b(fVar3, 0, (byte) 0));
                            valueAnimatorOfFloat.setDuration(fVar3.f11768b);
                            valueAnimatorOfFloat.addListener(new C0975a(fVar3, i10, 0));
                            valueAnimatorOfFloat.start();
                            return true;
                        }
                        ValueAnimator valueAnimator = new ValueAnimator();
                        int height = abstractC0979e2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = abstractC0979e2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        valueAnimator.setIntValues(0, height);
                        valueAnimator.setInterpolator(fVar3.f11771e);
                        valueAnimator.setDuration(fVar3.f11769c);
                        valueAnimator.addListener(new C0975a(fVar3, i10, 2));
                        valueAnimator.addUpdateListener(new C0976b(fVar3, 3, (byte) 0));
                        valueAnimator.start();
                        return true;
                    }
                }
                fVar3.b();
                return true;
        }
    }
}
