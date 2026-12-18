package com.motorola.metrics.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ConstructedBy;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.motorola.metrics.dao.InstantMetricDao;
import com.motorola.metrics.dao.MetricsDao;
import com.motorola.metrics.dao.RequestInfoDao;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@TypeConverters
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/metrics/database/MetricsDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "motometricssdk-v01.00.00.41_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Database
@ConstructedBy
public abstract class MetricsDatabase extends RoomDatabase {
    public abstract RequestInfoDao A();

    public abstract InstantMetricDao y();

    public abstract MetricsDao z();
}
