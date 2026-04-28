package com.kuaishou.commercial.utility.ioc.compoment;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ComponentManager {
    public static final ComponentManager mInstance = new ComponentManager();
    public final List<ComponentLifecycle> mComponentLifecycles = new ArrayList();

    public static ComponentManager getInstance() {
        return mInstance;
    }

    public void addComponentLifecycle(@NonNull ComponentLifecycle componentLifecycle) {
        this.mComponentLifecycles.add(componentLifecycle);
    }

    public void init() {
        Iterator<ComponentLifecycle> it = this.mComponentLifecycles.iterator();
        while (it.hasNext()) {
            it.next().onInit();
        }
    }
}
