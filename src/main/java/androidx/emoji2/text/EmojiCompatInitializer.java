package androidx.emoji2.text;

import F2.d;
import J1.a;
import J1.b;
import android.content.Context;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import p0.C4179h;
import p0.C4180i;
import p0.C4185n;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements b {
    @Override // J1.b
    public final Object create(Context context) {
        Object objB;
        C4185n c4185n = new C4185n(new d(context, 1));
        c4185n.f35803b = 1;
        if (C4179h.j == null) {
            synchronized (C4179h.f35770i) {
                try {
                    if (C4179h.j == null) {
                        C4179h.j = new C4179h(c4185n);
                    }
                } finally {
                }
            }
        }
        a aVarC = a.c(context);
        aVarC.getClass();
        synchronized (a.f4320e) {
            try {
                objB = aVarC.f4321a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        Lifecycle lifecycle = ((LifecycleOwner) objB).getLifecycle();
        lifecycle.addObserver(new C4180i(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // J1.b
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
