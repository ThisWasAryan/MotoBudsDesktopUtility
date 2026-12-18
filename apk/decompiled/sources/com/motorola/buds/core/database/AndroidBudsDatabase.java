package com.motorola.buds.core.database;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import defpackage.j;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"buds-core_release"}, k = 2, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@JvmName
@SourceDebugExtension
public final class AndroidBudsDatabase {
    public static final RoomDatabase.Builder a(Object obj) {
        if (!(obj instanceof Context)) {
            j.x("Android BudsDatabase requires a Context");
            return null;
        }
        Context context = (Context) obj;
        String absolutePath = context.getDatabasePath("buds_database").getAbsolutePath();
        absolutePath.getClass();
        if (StringsKt.B(absolutePath)) {
            j.x("Cannot build a database with empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
            return null;
        }
        if (absolutePath.equals(":memory:")) {
            j.x("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder().");
            return null;
        }
        RoomDatabase.Builder builder = new RoomDatabase.Builder(Reflection.a(BudsDatabase.class), absolutePath, context);
        builder.a((Migration[]) Arrays.copyOf(DatabaseMigrations.a, 18));
        return builder;
    }
}
