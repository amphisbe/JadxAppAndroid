package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public interface ListUpdateCallback {
    void onChanged(int i7, int i9, Object obj);

    void onInserted(int i7, int i9);

    void onMoved(int i7, int i9);

    void onRemoved(int i7, int i9);
}
