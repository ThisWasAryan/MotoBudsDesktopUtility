package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.RoomDatabase;
import androidx.room.util.KClassUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1 implements Function0<BudsDatabase> {
    public static final AndroidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1 f = new AndroidBudsDatabase$getBudsDatabaseBuilder$$inlined$databaseBuilder$default$1();

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return (RoomDatabase) KClassUtil.a(BudsDatabase.class);
    }
}
