package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ConstructedBy;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.motorola.buds.core.database.dao.AudioShareDao;
import com.motorola.buds.core.database.dao.BudsDAO;
import com.motorola.buds.core.database.dao.GeminiMetricsDao;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Database
@ConstructedBy
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public abstract class BudsDatabase extends RoomDatabase {
    public abstract GeminiMetricsDao A();

    public abstract AudioShareDao y();

    public abstract BudsDAO z();
}
