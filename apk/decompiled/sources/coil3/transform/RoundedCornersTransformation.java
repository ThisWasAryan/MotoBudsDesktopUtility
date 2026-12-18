package coil3.transform;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.compose.foundation.layout.WindowInsetsSides;
import coil3.decode.DecodeUtils;
import coil3.size.Dimension;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.util.IntPair;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcoil3/transform/RoundedCornersTransformation;", "Lcoil3/transform/Transformation;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class RoundedCornersTransformation extends Transformation {
    @Override // coil3.transform.Transformation
    public final Bitmap a(Bitmap bitmap, Size size) {
        long jA;
        Paint paint = new Paint(3);
        if (Intrinsics.a(size, Size.c)) {
            jA = IntPair.a(bitmap.getWidth(), bitmap.getHeight());
        } else {
            Dimension dimension = size.a;
            Dimension dimension2 = size.b;
            if ((dimension instanceof Dimension.Pixels) && (dimension2 instanceof Dimension.Pixels)) {
                jA = IntPair.a(((Dimension.Pixels) dimension).a, ((Dimension.Pixels) dimension2).a);
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                Dimension dimension3 = size.a;
                double dB = DecodeUtils.b(width, height, dimension3 instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension3).a : Integer.MIN_VALUE, dimension2 instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension2).a : Integer.MIN_VALUE, Scale.f);
                jA = IntPair.a(MathKt.a(((double) bitmap.getWidth()) * dB), MathKt.a(dB * ((double) bitmap.getHeight())));
            }
        }
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Matrix matrix = new Matrix();
        float fB = (float) DecodeUtils.b(bitmap.getWidth(), bitmap.getHeight(), i, i2, Scale.f);
        matrix.setTranslate((i - (bitmap.getWidth() * fB)) / 2.0f, (i2 - (bitmap.getHeight() * fB)) / 2.0f);
        matrix.preScale(fB, fB);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        Path path = new Path();
        path.addRoundRect(rectF, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }
}
