package com.motorola.motobuds.layouts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.motorola.motobuds.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/motorola/motobuds/layouts/CurveView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "color", "", "setCurveColor", "(I)V", "", "Lkotlin/Pair;", "", "points", "setProgressPoints", "(Ljava/util/List;)V", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CurveView extends View {
    public final Paint f;
    public final Paint g;
    public LinearGradient h;
    public Integer i;
    public final Path j;
    public final Path k;
    public List l;
    public final Drawable m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R.color.geq_curve_color));
        paint.setStrokeWidth(5.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        this.g = paint2;
        this.j = new Path();
        this.k = new Path();
        this.l = EmptyList.f;
        this.m = ContextCompat.e(context, R.drawable.slider_thumb);
    }

    public static float a(float f, float f2, float f3, float f4, float f5) {
        float f6 = f5 * f5;
        float f7 = -f;
        float f8 = (((4.0f * f3) + ((2.0f * f) - (5.0f * f2))) - f4) * f6;
        return ((((((f2 * 3.0f) + f7) - (3.0f * f3)) + f4) * f6 * f5) + f8 + ((f7 + f3) * f5) + (2.0f * f2)) * 0.5f;
    }

    public final void b() {
        float width = getWidth() * 0.66f;
        float width2 = getWidth() * 0.66f;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        Integer num = this.i;
        int iIntValue = num != null ? num.intValue() : getResources().getColor(R.color.geq_curve_color);
        LinearGradient linearGradient = new LinearGradient(width, 0.0f, width2, getHeight(), new int[]{ColorUtils.f(iIntValue, 77), ColorUtils.f(iIntValue, 0)}, new float[]{0.0f, 0.8f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.g.setShader(linearGradient);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.l.isEmpty() || this.l.size() < 2 || this.h == null) {
            return;
        }
        Path path = this.j;
        path.reset();
        Path path2 = this.k;
        path2.reset();
        float width = getWidth() / (this.l.size() - 1);
        int i = 0;
        float f = 0.0f;
        path.moveTo(0.0f, ((Number) this.l.get(0)).floatValue());
        path2.moveTo(0.0f, ((Number) this.l.get(0)).floatValue());
        int size = this.l.size() - 1;
        int i2 = 0;
        while (i2 < size) {
            float f2 = i2 == 0 ? f : (i2 - 1) * width;
            List list = this.l;
            float fFloatValue = ((Number) (i2 == 0 ? list.get(i) : list.get(i2 - 1))).floatValue();
            float f3 = i2 * width;
            float fFloatValue2 = ((Number) this.l.get(i2)).floatValue();
            int i3 = i2 + 1;
            float f4 = i3 * width;
            float fFloatValue3 = ((Number) this.l.get(i3)).floatValue();
            int i4 = i2 + 2;
            float f5 = i4 < this.l.size() ? i4 * width : f4;
            float fFloatValue4 = i4 < this.l.size() ? ((Number) this.l.get(i4)).floatValue() : fFloatValue3;
            float f6 = width;
            int i5 = 0;
            while (i5 < 101) {
                float f7 = i5 / 100.0f;
                int i6 = size;
                float fA = a(f2, f3, f4, f5, f7);
                float fA2 = a(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, f7);
                path.lineTo(fA, fA2);
                path2.lineTo(fA, fA2);
                i5++;
                size = i6;
            }
            i2 = i3;
            width = f6;
            i = 0;
            f = 0.0f;
        }
        float f8 = width;
        path2.lineTo(getWidth(), getHeight());
        path2.lineTo(0.0f, getHeight());
        path2.close();
        canvas.drawPath(path2, this.g);
        canvas.drawPath(path, this.f);
        int i7 = 0;
        for (Object obj : this.l) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt.e0();
                throw null;
            }
            float fFloatValue5 = ((Number) obj).floatValue();
            float f9 = i7 * f8;
            Drawable drawable = this.m;
            if (drawable != null) {
                drawable.setBounds((int) (f9 - 5.0f), (int) (fFloatValue5 - 5.0f), (int) (f9 + 5.0f), (int) (fFloatValue5 + 5.0f));
                drawable.draw(canvas);
            }
            i7 = i8;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    public final void setCurveColor(int color) {
        this.i = Integer.valueOf(color);
        this.f.setColor(color);
        b();
        invalidate();
    }

    public final void setProgressPoints(@NotNull List<Pair<Float, Float>> points) {
        points.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(points, 10));
        Iterator<T> it = points.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((Number) ((Pair) it.next()).g).floatValue()));
        }
        this.l = arrayList;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CurveView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CurveView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
