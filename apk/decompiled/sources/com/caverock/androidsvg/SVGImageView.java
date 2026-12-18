package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import defpackage.j;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SVGImageView extends ImageView {
    public static final Method g;
    public SVG f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class LoadResourceTask extends AsyncTask<Integer, Integer, SVG> {
        public final Context a;
        public final int b;

        public LoadResourceTask(Context context, int i) {
            this.a = context;
            this.b = i;
        }

        @Override // android.os.AsyncTask
        public final SVG doInBackground(Integer[] numArr) {
            int i = this.b;
            try {
                Resources resources = this.a.getResources();
                SVGParser sVGParser = new SVGParser();
                InputStream inputStreamOpenRawResource = resources.openRawResource(i);
                try {
                    SVG svgF = sVGParser.f(inputStreamOpenRawResource);
                    try {
                        return svgF;
                    } catch (IOException unused) {
                        return svgF;
                    }
                } finally {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (SVGParseException e) {
                Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", Integer.valueOf(i), e.getMessage()));
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(SVG svg) {
            SVGImageView sVGImageView = SVGImageView.this;
            sVGImageView.f = svg;
            sVGImageView.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class LoadURITask extends AsyncTask<InputStream, Integer, SVG> {
        public LoadURITask() {
        }

        @Override // android.os.AsyncTask
        public final SVG doInBackground(InputStream[] inputStreamArr) {
            SVG svgF;
            InputStream[] inputStreamArr2 = inputStreamArr;
            try {
                try {
                    svgF = SVG.f(inputStreamArr2[0]);
                    try {
                        inputStreamArr2[0].close();
                        return svgF;
                    } catch (IOException unused) {
                        return svgF;
                    }
                } catch (Throwable th) {
                    try {
                        inputStreamArr2[0].close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (SVGParseException e) {
                Log.e("SVGImageView", "Parse error loading URI: " + e.getMessage());
                try {
                    inputStreamArr2[0].close();
                } catch (IOException unused3) {
                }
                svgF = null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(SVG svg) {
            SVGImageView sVGImageView = SVGImageView.this;
            sVGImageView.f = svg;
            sVGImageView.a();
        }
    }

    static {
        try {
            g = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    private void setFromString(String str) {
        try {
            this.f = new SVGParser().f(new ByteArrayInputStream(str.getBytes()));
            a();
        } catch (SVGParseException unused) {
            Log.e("SVGImageView", "Could not find SVG at: " + str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    public final void a() {
        SVG.Length length;
        Picture pictureH;
        SVG.Length length2;
        SVG svg = this.f;
        if (svg == null) {
            return;
        }
        SVG.Svg svg2 = svg.a;
        SVG.Box box = svg2.o;
        SVG.Length length3 = svg2.r;
        if (length3 != null) {
            SVG.Unit unit = length3.g;
            SVG.Unit unit2 = SVG.Unit.j;
            if (unit != unit2 && (length2 = svg2.s) != null && length2.g != unit2) {
                pictureH = svg.h((int) Math.ceil(length3.c()), (int) Math.ceil(svg.a.s.c()));
            } else if (length3 != null || box == null) {
                length = svg2.s;
                if (length != null || box == null) {
                    pictureH = svg.h(512, 512);
                } else {
                    float fC = length.c();
                    pictureH = svg.h((int) Math.ceil((box.c * fC) / box.d), (int) Math.ceil(fC));
                }
            } else {
                float fC2 = length3.c();
                pictureH = svg.h((int) Math.ceil(fC2), (int) Math.ceil((box.d * fC2) / box.c));
            }
        } else if (length3 != null) {
            length = svg2.s;
            if (length != null) {
                pictureH = svg.h(512, 512);
            } else {
                pictureH = svg.h(512, 512);
            }
        } else {
            length = svg2.s;
            if (length != null) {
                pictureH = svg.h(512, 512);
            } else {
                pictureH = svg.h(512, 512);
            }
        }
        Method method = g;
        if (method != null) {
            try {
                method.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
            } catch (Exception e) {
                Log.w("SVGImageView", "Unexpected failure calling setLayerType", e);
            }
        }
        setImageDrawable(new PictureDrawable(pictureH));
    }

    public void setCSS(String str) {
        throw null;
    }

    public void setImageAsset(String str) {
        try {
            new LoadURITask().execute(getContext().getAssets().open(str));
        } catch (IOException unused) {
            Log.e("SVGImageView", "File not found: " + str);
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        new LoadResourceTask(getContext(), i).execute(new Integer[0]);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        try {
            new LoadURITask().execute(getContext().getContentResolver().openInputStream(uri));
        } catch (FileNotFoundException unused) {
            Log.e("SVGImageView", "File not found: " + uri);
        }
    }

    public void setSVG(SVG svg) {
        if (svg == null) {
            j.x("Null value passed to setSVG()");
        } else {
            this.f = svg;
            a();
        }
    }
}
