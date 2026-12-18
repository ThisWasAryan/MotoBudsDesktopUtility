package com.motorola.motobuds.widget;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.icu.text.NumberFormat;
import android.icu.util.ULocale;
import android.os.PowerManager;
import android.util.Log;
import android.util.SizeF;
import android.widget.RemoteViews;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.common.BudsAccentColorManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/widget/HomeWidgetViewProvider;", "Lcom/motorola/motobuds/widget/WidgetViewProvider;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class HomeWidgetViewProvider extends WidgetViewProvider {
    public final Context e;

    public HomeWidgetViewProvider(Context context) {
        super(context);
        this.e = context;
        float fG = WidgetUtil.g(context, context.getResources().getDimension(R.dimen.widget_width_2));
        float fG2 = WidgetUtil.g(context, context.getResources().getDimension(R.dimen.widget_height_1));
        float fG3 = WidgetUtil.g(context, context.getResources().getDimension(R.dimen.widget_height_2));
        float fG4 = WidgetUtil.g(context, context.getResources().getDimension(R.dimen.widget_width_4));
        WidgetUtil.g(context, context.getResources().getDimension(R.dimen.resize_factor));
        new SizeF(fG, fG2);
        new SizeF(fG, fG3);
        new SizeF(fG4, fG3);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0295  */
    public final void g(RemoteViews remoteViews, WidgetUtil.BudData budData, String str) {
        String string;
        Resources resources;
        int i;
        InputStream inputStream;
        InputStream inputStreamOpen;
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        int iArgb;
        int i2;
        int i3;
        Bitmap bitmap2;
        String string2;
        Resources resources2;
        int i4;
        int i5;
        int i6;
        int i7;
        budData.getClass();
        Context context = this.e;
        boolean z = (context.getResources().getConfiguration().uiMode & 48) == 32;
        String modelId = budData.getModelId();
        String str2 = "";
        if (modelId == null) {
            modelId = a().f().getString("last_used_bud_model_id", "");
        }
        String colorId = budData.getColorId();
        if (colorId == null) {
            colorId = "0";
        }
        int iA = BudsAccentColorManager.a(modelId, colorId, z);
        boolean z2 = remoteViews.getLayoutId() == R.layout.bud_small_widget_low_power || remoteViews.getLayoutId() == R.layout.bud_small_widget_oboe_low_power || remoteViews.getLayoutId() == R.layout.bud_medium_widget_low_power || remoteViews.getLayoutId() == R.layout.bud_medium_widget_oboe_low_power || remoteViews.getLayoutId() == R.layout.bud_large_widget_low_power || remoteViews.getLayoutId() == R.layout.bud_large_widget_oboe_low_power;
        int layoutId = remoteViews.getLayoutId();
        if (layoutId == R.layout.bud_large_widget || layoutId == R.layout.bud_large_widget_low_power || layoutId == R.layout.bud_large_widget_oboe || layoutId == R.layout.bud_large_widget_oboe_low_power) {
            WidgetViewProvider.c(remoteViews, R.id.name, str);
            Integer numD = WidgetUtil.d(budData.getBatteryLevel());
            Integer connectionStatus = budData.getConnectionStatus();
            if (connectionStatus == null || connectionStatus.intValue() != 2 || numD == null) {
                f(remoteViews, null);
                remoteViews.setViewVisibility(R.id.layout_connected, 8);
                remoteViews.setViewVisibility(R.id.widget_wl_anc_select, 8);
                remoteViews.setViewVisibility(R.id.widget_disconnect_large, 0);
                remoteViews.setTextViewText(R.id.text_widget_anc_status_top, "");
            } else {
                remoteViews.setTextViewText(R.id.widget_large_text_battery, NumberFormat.getPercentInstance(ULocale.getDefault()).format(((double) numD.intValue()) / 100.0d));
                remoteViews.setProgressBar(R.id.widget_large_linear_battery, 100, numD.intValue(), false);
                Integer ancMode = budData.getAncMode();
                if (ancMode != null && ancMode.intValue() == 0) {
                    string = context.getResources().getString(R.string.off);
                } else if (ancMode != null && ancMode.intValue() == 1) {
                    Integer ancType = budData.getAncType();
                    if (ancType != null && ancType.intValue() == 1) {
                        resources = context.getResources();
                        i = R.string.adaptive;
                    } else {
                        resources = context.getResources();
                        i = R.string.noise_cancellation_title;
                    }
                    String string3 = resources.getString(i);
                    string3.getClass();
                    string = StringsKt.f0(StringsKt.M(string3, "\n", " ")).toString();
                } else {
                    string = (ancMode != null && ancMode.intValue() == 2) ? context.getResources().getString(R.string.transparency) : "";
                }
                string.getClass();
                remoteViews.setTextViewText(R.id.text_widget_anc_status_top, string);
                remoteViews.setViewVisibility(R.id.text_widget_anc_status_top, 0);
                f(remoteViews, budData.getAddress());
                remoteViews.setViewVisibility(R.id.widget_disconnect_large, 8);
                remoteViews.setViewVisibility(R.id.layout_connected, 0);
                remoteViews.setViewVisibility(R.id.widget_wl_anc_select, 0);
                d(remoteViews, R.id.layout_anc_off_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK");
                d(remoteViews, R.id.layout_anc_transparency_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK");
                d(remoteViews, R.id.layout_adaptive_hearing_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK");
                d(remoteViews, R.id.layout_noise_cancellation_unselected, "motorola.appwidget.action.APPWIDGET_ANC_CLICK");
                if (budData.getAncMode() != null && budData.getAncType() != null) {
                    Integer ancMode2 = budData.getAncMode();
                    ancMode2.getClass();
                    int iIntValue = ancMode2.intValue();
                    Integer ancType2 = budData.getAncType();
                    ancType2.getClass();
                    b(context, remoteViews, iIntValue, ancType2.intValue());
                }
            }
        } else if (layoutId == R.layout.bud_medium_widget || layoutId == R.layout.bud_medium_widget_low_power || layoutId == R.layout.bud_medium_widget_oboe || layoutId == R.layout.bud_medium_widget_oboe_low_power) {
            WidgetViewProvider.c(remoteViews, R.id.name, str);
            Integer numD2 = WidgetUtil.d(budData.getBatteryLevel());
            Integer connectionStatus2 = budData.getConnectionStatus();
            if (connectionStatus2 == null || connectionStatus2.intValue() != 2 || numD2 == null) {
                f(remoteViews, null);
                remoteViews.setViewVisibility(R.id.layout_connected, 8);
                remoteViews.setViewVisibility(R.id.widget_medium_anc_select, 8);
                remoteViews.setViewVisibility(R.id.widget_disconnect_medium, 0);
                remoteViews.setTextViewText(R.id.text_widget_anc_status, "");
            } else {
                remoteViews.setTextViewText(R.id.widget_medium_text_battery, NumberFormat.getPercentInstance(ULocale.getDefault()).format(((double) numD2.intValue()) / 100.0d));
                remoteViews.setProgressBar(R.id.widget_medium_linear_battery, 100, numD2.intValue(), false);
                Integer ancMode3 = budData.getAncMode();
                if (ancMode3 != null && ancMode3.intValue() == 0) {
                    string2 = context.getResources().getString(R.string.off);
                } else if (ancMode3 != null && ancMode3.intValue() == 1) {
                    Integer ancType3 = budData.getAncType();
                    if (ancType3 != null && ancType3.intValue() == 1) {
                        resources2 = context.getResources();
                        i4 = R.string.adaptive;
                    } else {
                        resources2 = context.getResources();
                        i4 = R.string.noise_cancellation_title;
                    }
                    String string4 = resources2.getString(i4);
                    string4.getClass();
                    string2 = StringsKt.f0(StringsKt.M(string4, "\n", " ")).toString();
                } else {
                    string2 = (ancMode3 != null && ancMode3.intValue() == 2) ? context.getResources().getString(R.string.transparency) : "";
                }
                string2.getClass();
                remoteViews.setTextViewText(R.id.text_widget_anc_status, string2);
                Integer ancMode4 = budData.getAncMode();
                if (ancMode4 != null && ancMode4.intValue() == 0) {
                    i5 = R.drawable.background_off_selected;
                } else if ((ancMode4 != null && ancMode4.intValue() == 2) || ancMode4 == null || ancMode4.intValue() != 1) {
                    i5 = R.drawable.background_transparency_selected;
                } else {
                    Integer ancType4 = budData.getAncType();
                    i5 = (ancType4 != null && ancType4.intValue() == 1) ? R.drawable.background_adaptive_selected : R.drawable.background_anc_selected;
                }
                remoteViews.setImageViewResource(R.id.anc_icon, i5);
                f(remoteViews, budData.getAddress());
                remoteViews.setViewVisibility(R.id.widget_disconnect_medium, 8);
                remoteViews.setViewVisibility(R.id.layout_connected, 0);
                remoteViews.setViewVisibility(R.id.widget_medium_anc_select, 0);
                Integer ancMode5 = budData.getAncMode();
                if (ancMode5 != null && ancMode5.intValue() == 0) {
                    i6 = R.id.layout_anc_off_selected;
                } else if (ancMode5 != null && ancMode5.intValue() == 2) {
                    i6 = R.id.layout_anc_transparency_selected;
                } else if (ancMode5 != null && ancMode5.intValue() == 1) {
                    Integer ancType5 = budData.getAncType();
                    i6 = (ancType5 != null && ancType5.intValue() == 1) ? R.id.layout_adaptive_hearing_selected : R.id.layout_noise_cancellation_selected;
                } else {
                    i6 = R.id.layout_anc_off_selected;
                }
                remoteViews.setOnClickPendingIntent(R.id.widget_medium_anc_select, WidgetUtil.e(i6, context, "motorola.appwidget.action.APPWIDGET_ANC_CLICK"));
            }
        } else if (layoutId == R.layout.bud_small_widget || layoutId == R.layout.bud_small_widget_low_power || layoutId == R.layout.bud_small_widget_oboe || layoutId == R.layout.bud_small_widget_oboe_low_power) {
            WidgetViewProvider.c(remoteViews, R.id.name, str);
            Integer connectionStatus3 = budData.getConnectionStatus();
            if (connectionStatus3 != null && connectionStatus3.intValue() == 2) {
                f(remoteViews, budData.getAddress());
                remoteViews.setViewVisibility(R.id.widget_small_battery, 0);
                remoteViews.setTextViewText(R.id.status_or_batteryLevel, context.getResources().getString(R.string.connection_text_connected));
                Integer numD3 = WidgetUtil.d(budData.getBatteryLevel());
                if (numD3 != null) {
                    remoteViews.setTextViewText(R.id.widget_small_text_battery, NumberFormat.getPercentInstance(ULocale.getDefault()).format(((double) numD3.intValue()) / 100.0d));
                    if (z2) {
                        i7 = 0;
                        remoteViews.setProgressBar(R.id.widget_small_circular_battery_low_power_green, 100, numD3.intValue(), false);
                    } else {
                        i7 = 0;
                        remoteViews.setProgressBar(R.id.widget_small_circular_battery, 100, numD3.intValue(), false);
                    }
                } else {
                    i7 = 0;
                }
                remoteViews.setViewVisibility(R.id.widget_disconnect_small, 8);
                remoteViews.setViewVisibility(R.id.layout_connected, i7);
            } else {
                f(remoteViews, null);
                remoteViews.setViewVisibility(R.id.layout_connected, 8);
                remoteViews.setViewVisibility(R.id.widget_small_battery, 8);
                remoteViews.setViewVisibility(R.id.widget_disconnect_small, 0);
                remoteViews.setTextViewText(R.id.status_or_batteryLevel, context.getResources().getString(R.string.connection_text_disconnected));
            }
        }
        if (remoteViews.getLayoutId() == R.layout.bud_large_widget || remoteViews.getLayoutId() == R.layout.bud_large_widget_low_power || remoteViews.getLayoutId() == R.layout.bud_large_widget_oboe || remoteViews.getLayoutId() == R.layout.bud_large_widget_oboe_low_power) {
            try {
                AssetManagerUtil.MODEL model = AssetManagerUtil.MODEL.e;
                if (modelId != null) {
                    str2 = modelId;
                }
                AssetManagerUtil.MODEL modelB = AssetManagerUtil.MODEL.Companion.b(str2, 6, null);
                Integer numD0 = StringsKt.d0(colorId);
                int iIntValue2 = numD0 != null ? numD0.intValue() : 0;
                AssetManagerUtil.IMAGE image = AssetManagerUtil.IMAGE.CASE_OPEN_TOP;
                AssetManagerUtil assetManagerUtil = AssetManagerUtil.a;
                String strH = AssetManagerUtil.h(modelB, iIntValue2, image);
                AssetManager assets = context.getAssets();
                try {
                    inputStreamOpen = assets.open(strH);
                } catch (Exception unused) {
                    AssetManagerUtil assetManagerUtil2 = AssetManagerUtil.a;
                    String strF = AssetManagerUtil.f(context, modelB, iIntValue2);
                    if (strF == null || !new File(strF).exists()) {
                        AssetManagerUtil.MODEL model2 = AssetManagerUtil.MODEL.e;
                        AssetManagerUtil.MODEL modelA = AssetManagerUtil.MODEL.Companion.a(modelB);
                        AssetManagerUtil assetManagerUtil3 = AssetManagerUtil.a;
                        try {
                            inputStreamOpen = assets.open(AssetManagerUtil.h(modelA, iIntValue2, image));
                        } catch (Exception unused2) {
                            inputStream = null;
                        }
                    } else {
                        inputStreamOpen = new FileInputStream(strF);
                    }
                }
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
                        ByteStreamsKt.a(inputStream, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArray.getClass();
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                        int i8 = 1;
                        while (true) {
                            if (options.outHeight / i8 <= 500 && options.outWidth / i8 <= 500) {
                                break;
                            }
                            i8 *= 2;
                        }
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i8;
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options2);
                        if (bitmapDecodeByteArray != null) {
                            remoteViews.setImageViewBitmap(R.id.buds_widget_case_icon, bitmapDecodeByteArray);
                        }
                        inputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.a(inputStream, th);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e) {
                Log.e("HomeWidgetViewProvider", "Failed to load custom case asset", e);
            }
        }
        if (WidgetUtil.k(a())) {
            remoteViews.setViewVisibility(R.id.widget_medium_anc_select, 0);
            remoteViews.setViewVisibility(R.id.widget_wl_anc_select, 0);
        } else {
            remoteViews.setViewVisibility(R.id.widget_medium_anc_select, 8);
            remoteViews.setViewVisibility(R.id.widget_wl_anc_select, 8);
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iA);
        colorStateListValueOf.getClass();
        if (z2) {
            remoteViews.setColorStateList(R.id.widget_small_circular_battery_low_power_green, "setProgressTintList", colorStateListValueOf);
            remoteViews.setColorStateList(R.id.widget_large_linear_battery, "setProgressTintList", colorStateListValueOf);
            remoteViews.setColorStateList(R.id.widget_medium_linear_battery, "setProgressTintList", colorStateListValueOf);
            remoteViews.setInt(R.id.layout_mode, "setBackgroundResource", R.drawable.bg_anc_pill_container_low_power);
            remoteViews.setInt(R.id.layout_anc_off_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected_tab_low_power);
            remoteViews.setInt(R.id.layout_anc_transparency_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected_tab_low_power);
            remoteViews.setInt(R.id.layout_adaptive_hearing_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected_tab_low_power);
            remoteViews.setInt(R.id.layout_noise_cancellation_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected_tab_low_power);
        } else {
            remoteViews.setInt(R.id.layout_mode, "setBackgroundResource", R.drawable.bg_anc_pill_container);
            remoteViews.setInt(R.id.layout_anc_off_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected);
            remoteViews.setInt(R.id.layout_anc_transparency_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected);
            remoteViews.setInt(R.id.layout_adaptive_hearing_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected);
            remoteViews.setInt(R.id.layout_noise_cancellation_selected, "setBackgroundResource", R.drawable.bg_anc_state_selected);
            remoteViews.setColorStateList(R.id.widget_small_circular_battery, "setProgressTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.widget_large_linear_battery, "setProgressTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.widget_medium_linear_battery, "setProgressTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.icon_anc_off_selected, "setImageTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.icon_anc_transparency_selected, "setImageTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.icon_anc_adaptive_selected, "setImageTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.icon_anc_nc_selected, "setImageTintList", (ColorStateList) null);
            remoteViews.setColorStateList(R.id.anc_icon, "setImageTintList", (ColorStateList) null);
        }
        if (remoteViews.getLayoutId() == R.layout.bud_small_widget || remoteViews.getLayoutId() == R.layout.bud_small_widget_oboe) {
            if (budData.getBothInEar()) {
                try {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(136, 136, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap2.getClass();
                    Canvas canvas = new Canvas(bitmapCreateBitmap2);
                    int iArgb2 = Color.argb(115, Color.red(iA), Color.green(iA), Color.blue(iA));
                    int iArgb3 = Color.argb(85, Color.red(iA), Color.green(iA), Color.blue(iA));
                    int iArgb4 = Color.argb(55, Color.red(iA), Color.green(iA), Color.blue(iA));
                    int iArgb5 = Color.argb(22, Color.red(iA), Color.green(iA), Color.blue(iA));
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setDither(true);
                    paint.setShader(new RadialGradient(68.0f, 68.0f, 60.0f, new int[]{iArgb2, iArgb3, iArgb4, iArgb5, 0}, new float[]{0.0f, 0.5f, 0.67f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
                    canvas.drawCircle(68.0f, 68.0f, 60.0f, paint);
                    bitmap = bitmapCreateBitmap2;
                } catch (Exception e2) {
                    Log.e("RadialGlowGenerator", "Failed to generate small glow bitmap", e2);
                    bitmap = null;
                }
                if (bitmap != null) {
                    remoteViews.setImageViewBitmap(R.id.glow_bg_small, bitmap);
                    remoteViews.setViewVisibility(R.id.glow_bg_small, 0);
                }
            } else {
                remoteViews.setViewVisibility(R.id.glow_bg_small, 8);
            }
        } else if (remoteViews.getLayoutId() == R.layout.bud_small_widget_low_power || remoteViews.getLayoutId() == R.layout.bud_small_widget_oboe_low_power) {
            remoteViews.setViewVisibility(R.id.glow_bg_small, 8);
        }
        if (remoteViews.getLayoutId() == R.layout.bud_medium_widget || remoteViews.getLayoutId() == R.layout.bud_medium_widget_low_power || remoteViews.getLayoutId() == R.layout.bud_medium_widget_oboe || remoteViews.getLayoutId() == R.layout.bud_medium_widget_oboe_low_power) {
            if (z2 ? true : budData.getBothInEar()) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(340, 180, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f = z2 ? 24.0f : 44.0f;
                    if (z2) {
                        iArgb = z ? Color.argb(128, 0, 0, 0) : Color.argb(22, 0, 0, 0);
                    } else {
                        iArgb = Color.argb(195, Color.red(iA), Color.green(iA), Color.blue(iA));
                    }
                    Paint paint2 = new Paint();
                    paint2.setAntiAlias(true);
                    paint2.setDither(true);
                    paint2.setColor(iArgb);
                    paint2.setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL));
                    canvas2.drawRoundRect(new RectF(32.0f, 46.0f, 308.0f, 134.0f), 44.0f, 44.0f, paint2);
                } catch (Exception e3) {
                    Log.e("RadialGlowGenerator", "Failed to generate medium glow bitmap", e3);
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap != null) {
                    remoteViews.setImageViewBitmap(R.id.glow_bg_medium_anc, bitmapCreateBitmap);
                    remoteViews.setViewVisibility(R.id.glow_bg_medium_anc, 0);
                }
            } else {
                remoteViews.setViewVisibility(R.id.glow_bg_medium_anc, 8);
            }
        }
        if (remoteViews.getLayoutId() == R.layout.bud_large_widget || remoteViews.getLayoutId() == R.layout.bud_large_widget_low_power) {
            boolean bothInEar = z2 ? true : budData.getBothInEar();
            remoteViews.setViewVisibility(R.id.glow_anc_off, 8);
            remoteViews.setViewVisibility(R.id.glow_anc_transparency, 8);
            remoteViews.setViewVisibility(R.id.glow_anc_adaptive, 8);
            remoteViews.setViewVisibility(R.id.glow_anc_noise_cancellation, 8);
            if (bothInEar) {
                Integer ancMode6 = budData.getAncMode();
                if (ancMode6 != null && ancMode6.intValue() == 0) {
                    i2 = R.id.glow_anc_off;
                } else {
                    if (ancMode6 != null && ancMode6.intValue() == 2) {
                        i3 = R.id.glow_anc_transparency;
                    } else if (ancMode6 != null && ancMode6.intValue() == 1) {
                        Integer ancType6 = budData.getAncType();
                        i3 = (ancType6 != null && ancType6.intValue() == 1) ? R.id.glow_anc_adaptive : R.id.glow_anc_noise_cancellation;
                    } else {
                        i2 = 0;
                    }
                    i2 = i3;
                }
                if (i2 != 0) {
                    try {
                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(240, 140, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap3.getClass();
                        Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
                        if (z2) {
                            int iArgb6 = Color.argb(115, 190, 190, 190);
                            Paint paint3 = new Paint();
                            paint3.setAntiAlias(true);
                            paint3.setDither(true);
                            paint3.setColor(iArgb6);
                            paint3.setMaskFilter(new BlurMaskFilter(26.0f, BlurMaskFilter.Blur.NORMAL));
                            canvas3.drawRoundRect(new RectF(40.0f, 29.0f, 200.0f, 111.0f), 41.0f, 41.0f, paint3);
                        } else {
                            int iArgb7 = Color.argb(190, Color.red(iA), Color.green(iA), Color.blue(iA));
                            int iArgb8 = Color.argb(85, Color.red(iA), Color.green(iA), Color.blue(iA));
                            Paint paint4 = new Paint();
                            paint4.setAntiAlias(true);
                            paint4.setDither(true);
                            paint4.setShader(new RadialGradient(120.0f, 70.0f, 105.0f, new int[]{iArgb7, iArgb8, 0}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
                            canvas3.save();
                            canvas3.scale(1.2f, 0.7f, 120.0f, 70.0f);
                            canvas3.drawCircle(120.0f, 70.0f, 105.0f, paint4);
                            canvas3.restore();
                        }
                        bitmap2 = bitmapCreateBitmap3;
                    } catch (Exception e4) {
                        Log.e("RadialGlowGenerator", "Failed to generate tab glow bitmap", e4);
                        bitmap2 = null;
                    }
                    if (bitmap2 != null) {
                        remoteViews.setImageViewBitmap(i2, bitmap2);
                        remoteViews.setViewVisibility(i2, 0);
                    }
                }
            }
        }
    }

    public final RemoteViews h(WidgetUtil.BudData budData) throws Throwable {
        Triple triple;
        budData.getClass();
        SizeF sizeF = new SizeF(140.0f, 60.0f);
        SizeF sizeF2 = new SizeF(140.0f, 130.0f);
        SizeF sizeF3 = new SizeF(260.0f, 130.0f);
        Context context = this.e;
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        boolean zIsPowerSaveMode = ((PowerManager) systemService).isPowerSaveMode();
        if (WidgetUtil.k(a())) {
            triple = zIsPowerSaveMode ? new Triple(Integer.valueOf(R.layout.bud_small_widget_low_power), Integer.valueOf(R.layout.bud_medium_widget_low_power), Integer.valueOf(R.layout.bud_large_widget_low_power)) : new Triple(Integer.valueOf(R.layout.bud_small_widget), Integer.valueOf(R.layout.bud_medium_widget), Integer.valueOf(R.layout.bud_large_widget));
        } else {
            triple = zIsPowerSaveMode ? new Triple(Integer.valueOf(R.layout.bud_small_widget_oboe_low_power), Integer.valueOf(R.layout.bud_medium_widget_oboe_low_power), Integer.valueOf(R.layout.bud_large_widget_oboe_low_power)) : new Triple(Integer.valueOf(R.layout.bud_small_widget_oboe), Integer.valueOf(R.layout.bud_medium_widget_oboe), Integer.valueOf(R.layout.bud_large_widget_oboe));
        }
        int iIntValue = ((Number) triple.f).intValue();
        int iIntValue2 = ((Number) triple.g).intValue();
        int iIntValue3 = ((Number) triple.h).intValue();
        BudsDatabaseManager budsDatabaseManager = this.c;
        if (budsDatabaseManager == null) {
            Intrinsics.f("mBudsDatabaseManager");
            throw null;
        }
        String strC = WidgetUtil.c(budsDatabaseManager, a(), budData);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), iIntValue);
        g(remoteViews, budData, strC);
        Pair pair = new Pair(sizeF, remoteViews);
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), iIntValue2);
        g(remoteViews2, budData, strC);
        Pair pair2 = new Pair(sizeF2, remoteViews2);
        RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), iIntValue3);
        g(remoteViews3, budData, strC);
        return new RemoteViews((Map<SizeF, RemoteViews>) MapsKt.g(pair, pair2, new Pair(sizeF3, remoteViews3)));
    }
}
