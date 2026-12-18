package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements SQLiteEventStore.Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ SQLiteEventStore b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(SQLiteEventStore sQLiteEventStore, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = sQLiteEventStore;
        this.d = obj;
        this.c = obj2;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
    public final Object apply(Object obj) {
        SQLiteEventStore sQLiteEventStore;
        String str;
        long jInsert;
        LogEventDropped.Reason reason;
        int i = this.a;
        String str2 = "bytes";
        Object obj2 = null;
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.CACHE_FULL;
        int i6 = 2;
        int i7 = 0;
        int i8 = 1;
        Object obj3 = this.c;
        Object obj4 = this.d;
        SQLiteEventStore sQLiteEventStore2 = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj4;
                TransportContext transportContext = (TransportContext) obj3;
                Cursor cursor = (Cursor) obj;
                Encoding encoding = SQLiteEventStore.k;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    int i9 = cursor.getInt(7) != 0 ? i8 : 0;
                    EventInternal.Builder builderA = EventInternal.a();
                    builderA.g(cursor.getString(i8));
                    builderA.f(cursor.getLong(i6));
                    builderA.h(cursor.getLong(3));
                    if (i9 != 0) {
                        String string = cursor.getString(4);
                        builderA.e(new EncodedPayload(string == null ? SQLiteEventStore.k : new Encoding(string), cursor.getBlob(5)));
                        sQLiteEventStore = sQLiteEventStore2;
                        str = str2;
                    } else {
                        String string2 = cursor.getString(4);
                        Encoding encoding2 = string2 == null ? SQLiteEventStore.k : new Encoding(string2);
                        Cursor cursorQuery = sQLiteEventStore2.f().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            Encoding encoding3 = SQLiteEventStore.k;
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr = new byte[length];
                            int i10 = 0;
                            int length2 = 0;
                            while (i10 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i10);
                                SQLiteEventStore sQLiteEventStore3 = sQLiteEventStore2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i10++;
                                sQLiteEventStore2 = sQLiteEventStore3;
                                str2 = str3;
                            }
                            sQLiteEventStore = sQLiteEventStore2;
                            str = str2;
                            cursorQuery.close();
                            builderA.e(new EncodedPayload(encoding2, bArr));
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        builderA.d(Integer.valueOf(cursor.getInt(6)));
                    }
                    arrayList.add(new AutoValue_PersistedEvent(j, transportContext, builderA.b()));
                    obj2 = obj2;
                    sQLiteEventStore2 = sQLiteEventStore;
                    str2 = str;
                    i6 = 2;
                    i8 = 1;
                }
                return obj2;
            case 1:
                EventInternal eventInternal = (EventInternal) obj4;
                TransportContext transportContext2 = (TransportContext) obj3;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                Encoding encoding4 = SQLiteEventStore.k;
                long jSimpleQueryForLong = sQLiteEventStore2.f().compileStatement("PRAGMA page_size").simpleQueryForLong() * sQLiteEventStore2.f().compileStatement("PRAGMA page_count").simpleQueryForLong();
                EventStoreConfig eventStoreConfig = sQLiteEventStore2.i;
                if (jSimpleQueryForLong >= eventStoreConfig.e()) {
                    sQLiteEventStore2.e(1L, reason2, eventInternal.h());
                    return -1L;
                }
                Long lG = SQLiteEventStore.g(sQLiteDatabase, transportContext2);
                if (lG != null) {
                    jInsert = lG.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", transportContext2.b());
                    contentValues.put("priority", Integer.valueOf(PriorityMapping.a(transportContext2.d())));
                    contentValues.put("next_request_ms", (Integer) 0);
                    if (transportContext2.c() != null) {
                        contentValues.put("extras", Base64.encodeToString(transportContext2.c(), 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int iD = eventStoreConfig.d();
                byte[] bArr3 = eventInternal.e().b;
                boolean z = bArr3.length <= iD;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", eventInternal.h());
                contentValues2.put("timestamp_ms", Long.valueOf(eventInternal.f()));
                contentValues2.put("uptime_ms", Long.valueOf(eventInternal.i()));
                contentValues2.put("payload_encoding", eventInternal.e().a.a);
                contentValues2.put("code", eventInternal.d());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr3 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr3.length) / ((double) iD));
                    while (i8 <= iCeil) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, (i8 - 1) * iD, Math.min(i8 * iD, bArr3.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i8));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                        i8++;
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(eventInternal.c()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                HashMap map = (HashMap) obj4;
                ClientMetrics.Builder builder = (ClientMetrics.Builder) obj3;
                ArrayList arrayList3 = builder.b;
                Cursor cursor2 = (Cursor) obj;
                Encoding encoding5 = SQLiteEventStore.k;
                while (cursor2.moveToNext()) {
                    String string3 = cursor2.getString(i7);
                    int i11 = i7;
                    int i12 = cursor2.getInt(1);
                    LogEventDropped.Reason reason3 = LogEventDropped.Reason.REASON_UNKNOWN;
                    if (i12 != 0) {
                        if (i12 == 1) {
                            reason3 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
                        } else if (i12 == 2) {
                            reason = reason2;
                        } else if (i12 == i5) {
                            reason3 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
                        } else if (i12 == i4) {
                            reason3 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
                        } else if (i12 == i3) {
                            reason3 = LogEventDropped.Reason.INVALID_PAYLOD;
                        } else if (i12 == i2) {
                            reason3 = LogEventDropped.Reason.SERVER_ERROR;
                        } else {
                            Logging.a(Integer.valueOf(i12), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                        }
                        reason = reason3;
                    } else {
                        reason = reason3;
                    }
                    long j2 = cursor2.getLong(2);
                    if (!map.containsKey(string3)) {
                        map.put(string3, new ArrayList());
                    }
                    ((List) map.get(string3)).add(new LogEventDropped(j2, reason));
                    i7 = i11;
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i13 = LogSourceMetrics.c;
                    LogSourceMetrics.Builder builder2 = new LogSourceMetrics.Builder();
                    builder2.a = (String) entry2.getKey();
                    builder2.b = (List) entry2.getValue();
                    arrayList3.add(new LogSourceMetrics(builder2.a, Collections.unmodifiableList(builder2.b)));
                }
                final long jA = sQLiteEventStore2.g.a();
                builder.a = (TimeWindow) sQLiteEventStore2.i(new SQLiteEventStore.Function() { // from class: com.google.android.datatransport.runtime.scheduling.persistence.g
                    @Override // com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore.Function
                    public final Object apply(Object obj5) {
                        long j3 = jA;
                        Encoding encoding6 = SQLiteEventStore.k;
                        Cursor cursorRawQuery = ((SQLiteDatabase) obj5).rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                        try {
                            Encoding encoding7 = SQLiteEventStore.k;
                            cursorRawQuery.moveToNext();
                            long j4 = cursorRawQuery.getLong(0);
                            TimeWindow.Builder builder3 = new TimeWindow.Builder();
                            builder3.a = 0L;
                            builder3.b = 0L;
                            builder3.a = j4;
                            builder3.b = j3;
                            return new TimeWindow(builder3.a, builder3.b);
                        } finally {
                            cursorRawQuery.close();
                        }
                    }
                });
                builder.c = new GlobalMetrics(new StorageMetrics(sQLiteEventStore2.f().compileStatement("PRAGMA page_size").simpleQueryForLong() * sQLiteEventStore2.f().compileStatement("PRAGMA page_count").simpleQueryForLong(), EventStoreConfig.a.b));
                builder.d = (String) sQLiteEventStore2.j.get();
                return new ClientMetrics(builder.a, Collections.unmodifiableList(arrayList3), builder.c, builder.d);
        }
    }
}
