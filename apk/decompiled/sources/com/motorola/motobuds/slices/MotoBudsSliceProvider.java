package com.motorola.motobuds.slices;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceProvider;
import androidx.slice.builders.ListBuilder;
import androidx.slice.builders.SliceAction;
import androidx.slice.builders.impl.TemplateBuilderImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.receivers.SliceBroadcastReceiver;
import com.motorola.motobuds.ui.activity.AboutAppActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/slices/MotoBudsSliceProvider;", "Landroidx/slice/SliceProvider;", "<init>", "()V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class MotoBudsSliceProvider extends SliceProvider {
    public MotoBudsSliceProvider() {
        super("android.permission.BLUETOOTH_PRIVILEGED", "android.permission.BLUETOOTH_CONNECT");
    }

    @Override // androidx.slice.SliceProvider
    public final Slice c(Uri uri) {
        uri.getClass();
        boolean z = Logger.a;
        Log.i(Logger.Companion.a(), "Enter onBindSlice with uri= " + uri);
        Context context = getContext();
        if (context == null) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) SliceBroadcastReceiver.class);
        intent.setAction("ANC");
        new SliceAction(PendingIntent.getBroadcast(context, 0, intent, 301989888), context.getString(R.string.anc_toggle_slice));
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) AboutAppActivity.class), 67108864);
        PorterDuff.Mode mode = IconCompat.k;
        SliceAction sliceAction = new SliceAction(activity, IconCompat.c(context.getResources(), context.getPackageName(), R.mipmap.ic_launcher), context.getString(R.string.about));
        if (!"settings_slice".equals(uri.getPathSegments().get(0))) {
            Log.i(Logger.Companion.a(), "Returning null Slice from slice provider");
            return null;
        }
        ListBuilder listBuilder = new ListBuilder(context, uri);
        listBuilder.c.a();
        ListBuilder.RowBuilder rowBuilder = new ListBuilder.RowBuilder();
        rowBuilder.b = context.getString(R.string.about);
        rowBuilder.a = sliceAction;
        listBuilder.c.b(rowBuilder);
        Slice sliceD = ((TemplateBuilderImpl) listBuilder.c).d();
        Log.i(Logger.Companion.a(), "Slice provided created About Slice");
        return sliceD;
    }
}
