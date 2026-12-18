package com.google.android.material.color;

import androidx.annotation.RestrictTo;
import com.google.android.material.color.utilities.ContrastCurve;
import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.motorola.motobuds.R;
import defpackage.j9;
import defpackage.k9;
import defpackage.l9;
import defpackage.p7;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class MaterialColorUtilitiesHelper {
    public static final Map a;

    static {
        MaterialDynamicColors materialDynamicColors = new MaterialDynamicColors();
        HashMap map = new HashMap();
        map.put(Integer.valueOf(R.color.material_personalized_color_primary), materialDynamicColors.d());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_primary), new DynamicColor("on_primary", new k9(3), new k9(4), false, new j9(materialDynamicColors, 4), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_primary_inverse), new DynamicColor("inverse_primary", new k9(6), new k9(7), false, new k9(materialDynamicColors, 8), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_primary_container), materialDynamicColors.e());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_primary_container), new DynamicColor("on_primary_container", new k9(13), new k9(materialDynamicColors, 15), false, new j9(materialDynamicColors, 6), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_secondary), materialDynamicColors.f());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_secondary), new DynamicColor("on_secondary", new k9(25), new k9(26), false, new j9(materialDynamicColors, 8), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_secondary_container), materialDynamicColors.g());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_secondary_container), new DynamicColor("on_secondary_container", new l9(8), new l9(materialDynamicColors, 9), false, new j9(materialDynamicColors, 12), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_tertiary), materialDynamicColors.h());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_tertiary), new DynamicColor("on_tertiary", new k9(14), new k9(24), false, new j9(materialDynamicColors, 10), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_tertiary_container), materialDynamicColors.i());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_tertiary_container), new DynamicColor("on_tertiary_container", new l9(6), new l9(materialDynamicColors, 7), false, new j9(materialDynamicColors, 11), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_background), new DynamicColor("background", new p7(21), new p7(22), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_on_background), new DynamicColor("on_background", new p7(26), new p7(27), false, new p7(materialDynamicColors), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface), new DynamicColor("surface", new p7(1), new p7(15), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_on_surface), new DynamicColor("on_surface", new l9(10), new l9(20), false, new l9(materialDynamicColors, 29), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_variant), new DynamicColor("surface_variant", new k9(16), new k9(17), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_on_surface_variant), new DynamicColor("on_surface_variant", new l9(17), new l9(18), false, new l9(materialDynamicColors, 29), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_inverse), MaterialDynamicColors.c());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_surface_inverse), new DynamicColor("inverse_on_surface", new l9(3), new l9(4), false, new l9(materialDynamicColors, 5), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_bright), new DynamicColor("surface_bright", new k9(1), new k9(2), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_dim), new DynamicColor("surface_dim", new p7(5), new p7(6), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container), new DynamicColor("surface_container", new l9(15), new l9(16), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_low), new DynamicColor("surface_container_low", new p7(11), new p7(12), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_high), new DynamicColor("surface_container_high", new p7(23), new p7(25), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_lowest), new DynamicColor("surface_container_lowest", new k9(29), new l9(0), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_surface_container_highest), new DynamicColor("surface_container_highest", new k9(20), new k9(21), true, null, null, null));
        map.put(Integer.valueOf(R.color.material_personalized_color_outline), new DynamicColor("outline", new l9(1), new l9(2), false, new l9(materialDynamicColors, 29), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_outline_variant), new DynamicColor("outline_variant", new p7(29), new k9(0), false, new l9(materialDynamicColors, 29), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_error), materialDynamicColors.a());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_error), new DynamicColor("on_error", new k9(9), new k9(10), false, new j9(materialDynamicColors, 5), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_error_container), materialDynamicColors.b());
        map.put(Integer.valueOf(R.color.material_personalized_color_on_error_container), new DynamicColor("on_error_container", new l9(22), new l9(23), false, new j9(materialDynamicColors, 14), new ContrastCurve(), null));
        map.put(Integer.valueOf(R.color.material_personalized_color_control_activated), DynamicColor.a("control_activated", new p7(9), new p7(10)));
        map.put(Integer.valueOf(R.color.material_personalized_color_control_normal), DynamicColor.a("control_normal", new p7(7), new p7(8)));
        Integer numValueOf = Integer.valueOf(R.color.material_personalized_color_control_highlight);
        new p7(16);
        new p7(17);
        new p7(18);
        DynamicColor dynamicColor = new DynamicColor();
        new HashMap();
        map.put(numValueOf, dynamicColor);
        map.put(Integer.valueOf(R.color.material_personalized_color_text_primary_inverse), DynamicColor.a("text_primary_inverse", new l9(13), new l9(14)));
        map.put(Integer.valueOf(R.color.material_personalized_color_text_secondary_and_tertiary_inverse), DynamicColor.a("text_secondary_and_tertiary_inverse", new l9(24), new l9(25)));
        map.put(Integer.valueOf(R.color.material_personalized_color_text_secondary_and_tertiary_inverse_disabled), DynamicColor.a("text_secondary_and_tertiary_inverse_disabled", new p7(24), new k9(5)));
        map.put(Integer.valueOf(R.color.material_personalized_color_text_primary_inverse_disable_only), DynamicColor.a("text_primary_inverse_disable_only", new k9(11), new k9(12)));
        map.put(Integer.valueOf(R.color.material_personalized_color_text_hint_foreground_inverse), DynamicColor.a("text_hint_inverse", new k9(18), new k9(19)));
        a = Collections.unmodifiableMap(map);
    }
}
