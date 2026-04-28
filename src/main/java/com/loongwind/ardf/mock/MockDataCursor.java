package com.loongwind.ardf.mock;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.converter.StringMapConverter;

/* JADX INFO: loaded from: classes3.dex */
public final class MockDataCursor extends Cursor<MockData> {
    public MockDataCursor(Transaction transaction, long j, BoxStore boxStore) {
        super(transaction, j, boxStore);
        new StringMapConverter();
        new StringMapConverter();
        new StringMapConverter();
    }
}
