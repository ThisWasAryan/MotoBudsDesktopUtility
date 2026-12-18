package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.animation.content.ShapeModifierContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {
    public final ShapeData i;
    public final Path j;
    public ArrayList k;

    public ShapeKeyframeAnimation(List list) {
        super(list);
        this.i = new ShapeData();
        this.j = new Path();
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final Object g(Keyframe keyframe, float f) {
        ShapeData shapeData = (ShapeData) keyframe.b;
        ShapeData shapeData2 = (ShapeData) keyframe.c;
        ShapeData shapeDataD = this.i;
        ArrayList arrayList = shapeDataD.a;
        if (shapeDataD.b == null) {
            shapeDataD.b = new PointF();
        }
        boolean z = shapeData.c;
        ArrayList arrayList2 = shapeData.a;
        boolean z2 = true;
        shapeDataD.c = z || shapeData2.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = shapeData2.a;
        if (size != arrayList3.size()) {
            Logger.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new CubicCurveData());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = shapeData.b;
        PointF pointF2 = shapeData2.b;
        shapeDataD.a(MiscUtils.d(pointF.x, pointF2.x, f), MiscUtils.d(pointF.y, pointF2.y, f));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            CubicCurveData cubicCurveData = (CubicCurveData) arrayList2.get(size4);
            CubicCurveData cubicCurveData2 = (CubicCurveData) arrayList3.get(size4);
            PointF pointF3 = cubicCurveData.a;
            PointF pointF4 = cubicCurveData.b;
            PointF pointF5 = cubicCurveData.c;
            PointF pointF6 = cubicCurveData2.a;
            PointF pointF7 = cubicCurveData2.b;
            PointF pointF8 = cubicCurveData2.c;
            ((CubicCurveData) arrayList.get(size4)).a.set(MiscUtils.d(pointF3.x, pointF6.x, f), MiscUtils.d(pointF3.y, pointF6.y, f));
            ((CubicCurveData) arrayList.get(size4)).b.set(MiscUtils.d(pointF4.x, pointF7.x, f), MiscUtils.d(pointF4.y, pointF7.y, f));
            ((CubicCurveData) arrayList.get(size4)).c.set(MiscUtils.d(pointF5.x, pointF8.x, f), MiscUtils.d(pointF5.y, pointF8.y, f));
            size4--;
            z2 = z2;
        }
        ArrayList arrayList4 = this.k;
        if (arrayList4 != null) {
            for (int size5 = arrayList4.size() - 1; size5 >= 0; size5--) {
                shapeDataD = ((ShapeModifierContent) this.k.get(size5)).d(shapeDataD);
            }
        }
        Path path = this.j;
        path.reset();
        PointF pointF9 = shapeDataD.b;
        ArrayList arrayList5 = shapeDataD.a;
        path.moveTo(pointF9.x, pointF9.y);
        PointF pointF10 = MiscUtils.a;
        pointF10.set(pointF9.x, pointF9.y);
        for (int i = 0; i < arrayList5.size(); i++) {
            CubicCurveData cubicCurveData3 = (CubicCurveData) arrayList5.get(i);
            PointF pointF11 = cubicCurveData3.a;
            PointF pointF12 = cubicCurveData3.b;
            PointF pointF13 = cubicCurveData3.c;
            if (pointF11.equals(pointF10) && pointF12.equals(pointF13)) {
                path.lineTo(pointF13.x, pointF13.y);
            } else {
                path.cubicTo(pointF11.x, pointF11.y, pointF12.x, pointF12.y, pointF13.x, pointF13.y);
            }
            pointF10.set(pointF13.x, pointF13.y);
        }
        if (shapeDataD.c) {
            path.close();
        }
        return path;
    }
}
