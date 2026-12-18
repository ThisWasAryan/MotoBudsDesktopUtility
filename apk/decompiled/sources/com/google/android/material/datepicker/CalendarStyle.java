package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.motorola.motobuds.R;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class CalendarStyle {
    public final CalendarItemStyle a;
    public final CalendarItemStyle b;
    public final CalendarItemStyle c;
    public final CalendarItemStyle d;
    public final CalendarItemStyle e;
    public final CalendarItemStyle f;
    public final CalendarItemStyle g;
    public final Paint h;

    public CalendarStyle(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(MaterialAttributes.c(R.attr.materialCalendarStyle, context, MaterialCalendar.class.getCanonicalName()).data, com.google.android.material.R.styleable.u);
        this.a = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        this.g = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.b = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.c = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListA = MaterialResources.a(context, typedArrayObtainStyledAttributes, 7);
        this.d = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.e = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f = CalendarItemStyle.a(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
