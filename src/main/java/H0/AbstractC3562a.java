package h0;

/* JADX INFO: renamed from: h0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3562a {
    private transient C3569h mCallbacks;

    public void addOnPropertyChangedCallback(AbstractC3567f abstractC3567f) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new C3569h();
                }
            } finally {
            }
        }
        C3569h c3569h = this.mCallbacks;
        synchronized (c3569h) {
            try {
                if (abstractC3567f == null) {
                    throw new IllegalArgumentException("callback cannot be null");
                }
                int iLastIndexOf = c3569h.f32503a.lastIndexOf(abstractC3567f);
                if (iLastIndexOf < 0 || c3569h.a(iLastIndexOf)) {
                    c3569h.f32503a.add(abstractC3567f);
                }
            } finally {
            }
        }
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                C3569h c3569h = this.mCallbacks;
                if (c3569h == null) {
                    return;
                }
                c3569h.b(0, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyPropertyChanged(int i7) {
        synchronized (this) {
            try {
                C3569h c3569h = this.mCallbacks;
                if (c3569h == null) {
                    return;
                }
                c3569h.b(i7, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeOnPropertyChangedCallback(AbstractC3567f abstractC3567f) {
        synchronized (this) {
            try {
                C3569h c3569h = this.mCallbacks;
                if (c3569h == null) {
                    return;
                }
                synchronized (c3569h) {
                    try {
                        if (c3569h.f32506d == 0) {
                            c3569h.f32503a.remove(abstractC3567f);
                        } else {
                            int iLastIndexOf = c3569h.f32503a.lastIndexOf(abstractC3567f);
                            if (iLastIndexOf >= 0) {
                                c3569h.f(iLastIndexOf);
                            }
                        }
                    } finally {
                    }
                }
            } finally {
            }
        }
    }
}
