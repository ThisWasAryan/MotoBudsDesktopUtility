package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.RestrictTo;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class ExifInterface {
    public static final String[] C;
    public static final int[] D;
    public static final byte[] E;
    public static final ExifTag F;
    public static final ExifTag[][] G;
    public static final ExifTag[] H;
    public static final HashMap[] I;
    public static final HashMap[] J;
    public static final HashSet K;
    public static final HashMap L;
    public static final Charset M;
    public static final byte[] N;
    public static final byte[] O;
    public final FileDescriptor a;
    public int b;
    public final HashMap[] c;
    public final HashSet d;
    public ByteOrder e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public static final boolean k = Log.isLoggable("ExifInterface", 3);
    public static final List l = Arrays.asList(1, 6, 3, 8);
    public static final List m = Arrays.asList(2, 7, 4, 5);
    public static final int[] n = {8, 8, 8};
    public static final int[] o = {8};
    public static final byte[] p = {-1, -40, -1};
    public static final byte[] q = {102, 116, 121, 112};
    public static final byte[] r = {109, 105, 102, 49};
    public static final byte[] s = {104, 101, 105, 99};
    public static final byte[] t = {79, 76, 89, 77, 80, 0};
    public static final byte[] u = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] v = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] w = {101, 88, 73, 102};
    public static final byte[] x = {73, 72, 68, 82};
    public static final byte[] y = {73, 69, 78, 68};
    public static final byte[] z = {82, 73, 70, 70};
    public static final byte[] A = {87, 69, 66, 80};
    public static final byte[] B = {69, 88, 73, 70};

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ExifStreamType {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IfdType {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Rational {
        public final long a;
        public final long b;

        public Rational(long j, long j2) {
            if (j2 == 0) {
                this.a = 0L;
                this.b = 1L;
            } else {
                this.a = j;
                this.b = j2;
            }
        }

        public final String toString() {
            return this.a + "/" + this.b;
        }
    }

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        C = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        D = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        E = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        ExifTag[] exifTagArr = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ImageWidth", 256, 3, 4), new ExifTag("ImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("Orientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("SensorTopBorder", 4, 4), new ExifTag("SensorLeftBorder", 5, 4), new ExifTag("SensorBottomBorder", 6, 4), new ExifTag("SensorRightBorder", 7, 4), new ExifTag("ISO", 23, 3), new ExifTag("JpgFromRaw", 46, 7), new ExifTag("Xmp", 700, 1)};
        ExifTag[] exifTagArr2 = {new ExifTag("ExposureTime", 33434, 5), new ExifTag("FNumber", 33437, 5), new ExifTag("ExposureProgram", 34850, 3), new ExifTag("SpectralSensitivity", 34852, 2), new ExifTag("PhotographicSensitivity", 34855, 3), new ExifTag("OECF", 34856, 7), new ExifTag("SensitivityType", 34864, 3), new ExifTag("StandardOutputSensitivity", 34865, 4), new ExifTag("RecommendedExposureIndex", 34866, 4), new ExifTag("ISOSpeed", 34867, 4), new ExifTag("ISOSpeedLatitudeyyy", 34868, 4), new ExifTag("ISOSpeedLatitudezzz", 34869, 4), new ExifTag("ExifVersion", 36864, 2), new ExifTag("DateTimeOriginal", 36867, 2), new ExifTag("DateTimeDigitized", 36868, 2), new ExifTag("OffsetTime", 36880, 2), new ExifTag("OffsetTimeOriginal", 36881, 2), new ExifTag("OffsetTimeDigitized", 36882, 2), new ExifTag("ComponentsConfiguration", 37121, 7), new ExifTag("CompressedBitsPerPixel", 37122, 5), new ExifTag("ShutterSpeedValue", 37377, 10), new ExifTag("ApertureValue", 37378, 5), new ExifTag("BrightnessValue", 37379, 10), new ExifTag("ExposureBiasValue", 37380, 10), new ExifTag("MaxApertureValue", 37381, 5), new ExifTag("SubjectDistance", 37382, 5), new ExifTag("MeteringMode", 37383, 3), new ExifTag("LightSource", 37384, 3), new ExifTag("Flash", 37385, 3), new ExifTag("FocalLength", 37386, 5), new ExifTag("SubjectArea", 37396, 3), new ExifTag("MakerNote", 37500, 7), new ExifTag("UserComment", 37510, 7), new ExifTag("SubSecTime", 37520, 2), new ExifTag("SubSecTimeOriginal", 37521, 2), new ExifTag("SubSecTimeDigitized", 37522, 2), new ExifTag("FlashpixVersion", 40960, 7), new ExifTag("ColorSpace", 40961, 3), new ExifTag("PixelXDimension", 40962, 3, 4), new ExifTag("PixelYDimension", 40963, 3, 4), new ExifTag("RelatedSoundFile", 40964, 2), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("FlashEnergy", 41483, 5), new ExifTag("SpatialFrequencyResponse", 41484, 7), new ExifTag("FocalPlaneXResolution", 41486, 5), new ExifTag("FocalPlaneYResolution", 41487, 5), new ExifTag("FocalPlaneResolutionUnit", 41488, 3), new ExifTag("SubjectLocation", 41492, 3), new ExifTag("ExposureIndex", 41493, 5), new ExifTag("SensingMethod", 41495, 3), new ExifTag("FileSource", 41728, 7), new ExifTag("SceneType", 41729, 7), new ExifTag("CFAPattern", 41730, 7), new ExifTag("CustomRendered", 41985, 3), new ExifTag("ExposureMode", 41986, 3), new ExifTag("WhiteBalance", 41987, 3), new ExifTag("DigitalZoomRatio", 41988, 5), new ExifTag("FocalLengthIn35mmFilm", 41989, 3), new ExifTag("SceneCaptureType", 41990, 3), new ExifTag("GainControl", 41991, 3), new ExifTag("Contrast", 41992, 3), new ExifTag("Saturation", 41993, 3), new ExifTag("Sharpness", 41994, 3), new ExifTag("DeviceSettingDescription", 41995, 7), new ExifTag("SubjectDistanceRange", 41996, 3), new ExifTag("ImageUniqueID", 42016, 2), new ExifTag("CameraOwnerName", 42032, 2), new ExifTag("BodySerialNumber", 42033, 2), new ExifTag("LensSpecification", 42034, 5), new ExifTag("LensMake", 42035, 2), new ExifTag("LensModel", 42036, 2), new ExifTag("Gamma", 42240, 5), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        ExifTag[] exifTagArr3 = {new ExifTag("GPSVersionID", 0, 1), new ExifTag("GPSLatitudeRef", 1, 2), new ExifTag("GPSLatitude", 2, 5, 10), new ExifTag("GPSLongitudeRef", 3, 2), new ExifTag("GPSLongitude", 4, 5, 10), new ExifTag("GPSAltitudeRef", 5, 1), new ExifTag("GPSAltitude", 6, 5), new ExifTag("GPSTimeStamp", 7, 5), new ExifTag("GPSSatellites", 8, 2), new ExifTag("GPSStatus", 9, 2), new ExifTag("GPSMeasureMode", 10, 2), new ExifTag("GPSDOP", 11, 5), new ExifTag("GPSSpeedRef", 12, 2), new ExifTag("GPSSpeed", 13, 5), new ExifTag("GPSTrackRef", 14, 2), new ExifTag("GPSTrack", 15, 5), new ExifTag("GPSImgDirectionRef", 16, 2), new ExifTag("GPSImgDirection", 17, 5), new ExifTag("GPSMapDatum", 18, 2), new ExifTag("GPSDestLatitudeRef", 19, 2), new ExifTag("GPSDestLatitude", 20, 5), new ExifTag("GPSDestLongitudeRef", 21, 2), new ExifTag("GPSDestLongitude", 22, 5), new ExifTag("GPSDestBearingRef", 23, 2), new ExifTag("GPSDestBearing", 24, 5), new ExifTag("GPSDestDistanceRef", 25, 2), new ExifTag("GPSDestDistance", 26, 5), new ExifTag("GPSProcessingMethod", 27, 7), new ExifTag("GPSAreaInformation", 28, 7), new ExifTag("GPSDateStamp", 29, 2), new ExifTag("GPSDifferential", 30, 3), new ExifTag("GPSHPositioningError", 31, 5)};
        ExifTag[] exifTagArr4 = {new ExifTag("InteroperabilityIndex", 1, 2)};
        ExifTag[] exifTagArr5 = {new ExifTag("NewSubfileType", 254, 4), new ExifTag("SubfileType", 255, 4), new ExifTag("ThumbnailImageWidth", 256, 3, 4), new ExifTag("ThumbnailImageLength", 257, 3, 4), new ExifTag("BitsPerSample", 258, 3), new ExifTag("Compression", 259, 3), new ExifTag("PhotometricInterpretation", 262, 3), new ExifTag("ImageDescription", 270, 2), new ExifTag("Make", 271, 2), new ExifTag("Model", 272, 2), new ExifTag("StripOffsets", 273, 3, 4), new ExifTag("ThumbnailOrientation", 274, 3), new ExifTag("SamplesPerPixel", 277, 3), new ExifTag("RowsPerStrip", 278, 3, 4), new ExifTag("StripByteCounts", 279, 3, 4), new ExifTag("XResolution", 282, 5), new ExifTag("YResolution", 283, 5), new ExifTag("PlanarConfiguration", 284, 3), new ExifTag("ResolutionUnit", 296, 3), new ExifTag("TransferFunction", 301, 3), new ExifTag("Software", 305, 2), new ExifTag("DateTime", 306, 2), new ExifTag("Artist", 315, 2), new ExifTag("WhitePoint", 318, 5), new ExifTag("PrimaryChromaticities", 319, 5), new ExifTag("SubIFDPointer", 330, 4), new ExifTag("JPEGInterchangeFormat", 513, 4), new ExifTag("JPEGInterchangeFormatLength", 514, 4), new ExifTag("YCbCrCoefficients", 529, 5), new ExifTag("YCbCrSubSampling", 530, 3), new ExifTag("YCbCrPositioning", 531, 3), new ExifTag("ReferenceBlackWhite", 532, 5), new ExifTag("Copyright", 33432, 2), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("DNGVersion", 50706, 1), new ExifTag("DefaultCropSize", 50720, 3, 4)};
        F = new ExifTag("StripOffsets", 273, 3);
        G = new ExifTag[][]{exifTagArr, exifTagArr2, exifTagArr3, exifTagArr4, exifTagArr5, exifTagArr, new ExifTag[]{new ExifTag("ThumbnailImage", 256, 7), new ExifTag("CameraSettingsIFDPointer", 8224, 4), new ExifTag("ImageProcessingIFDPointer", 8256, 4)}, new ExifTag[]{new ExifTag("PreviewImageStart", 257, 4), new ExifTag("PreviewImageLength", 258, 4)}, new ExifTag[]{new ExifTag("AspectFrame", 4371, 3)}, new ExifTag[]{new ExifTag("ColorSpace", 55, 3)}};
        H = new ExifTag[]{new ExifTag("SubIFDPointer", 330, 4), new ExifTag("ExifIFDPointer", 34665, 4), new ExifTag("GPSInfoIFDPointer", 34853, 4), new ExifTag("InteroperabilityIFDPointer", 40965, 4), new ExifTag("CameraSettingsIFDPointer", 8224, 1), new ExifTag("ImageProcessingIFDPointer", 8256, 1)};
        I = new HashMap[10];
        J = new HashMap[10];
        K = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        L = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        M = charsetForName;
        N = "Exif\u0000\u0000".getBytes(charsetForName);
        O = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            ExifTag[][] exifTagArr6 = G;
            if (i >= exifTagArr6.length) {
                HashMap map = L;
                ExifTag[] exifTagArr7 = H;
                map.put(Integer.valueOf(exifTagArr7[0].a), 5);
                map.put(Integer.valueOf(exifTagArr7[1].a), 1);
                map.put(Integer.valueOf(exifTagArr7[2].a), 2);
                map.put(Integer.valueOf(exifTagArr7[3].a), 3);
                map.put(Integer.valueOf(exifTagArr7[4].a), 7);
                map.put(Integer.valueOf(exifTagArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            I[i] = new HashMap();
            J[i] = new HashMap();
            for (ExifTag exifTag : exifTagArr6[i]) {
                I[i].put(Integer.valueOf(exifTag.a), exifTag);
                J[i].put(exifTag.b, exifTag);
            }
            i++;
        }
    }

    public ExifInterface(InputStream inputStream) throws IOException {
        ExifTag[][] exifTagArr = G;
        this.c = new HashMap[exifTagArr.length];
        this.d = new HashSet(exifTagArr.length);
        this.e = ByteOrder.BIG_ENDIAN;
        boolean z2 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z3 = k;
        if (!z2 && (inputStream instanceof FileInputStream)) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                ExifInterfaceUtils.Api21Impl.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.a = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z3) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.a = null;
            }
        } else {
            this.a = null;
        }
        for (int i = 0; i < exifTagArr.length; i++) {
            try {
                try {
                    this.c[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException e) {
                    if (z3) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                    }
                    a();
                    if (!z3) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (z3) {
                    q();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iG = g(bufferedInputStream);
        this.b = iG;
        if (iG == 4 || iG == 9 || iG == 13 || iG == 14) {
            ByteOrderedDataInputStream byteOrderedDataInputStream = new ByteOrderedDataInputStream(bufferedInputStream);
            int i2 = this.b;
            if (i2 == 4) {
                f(byteOrderedDataInputStream, 0, 0);
            } else if (i2 == 13) {
                i(byteOrderedDataInputStream);
            } else if (i2 == 9) {
                j(byteOrderedDataInputStream);
            } else if (i2 == 14) {
                m(byteOrderedDataInputStream);
            }
        } else {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(bufferedInputStream);
            int i3 = this.b;
            if (i3 == 12) {
                e(seekableByteOrderedDataInputStream);
            } else if (i3 == 7) {
                h(seekableByteOrderedDataInputStream);
            } else if (i3 == 10) {
                l(seekableByteOrderedDataInputStream);
            } else {
                k(seekableByteOrderedDataInputStream);
            }
            seekableByteOrderedDataInputStream.c(this.g);
            v(seekableByteOrderedDataInputStream);
        }
        a();
        if (!z3) {
            return;
        }
        q();
    }

    public static ByteOrder r(ByteOrderedDataInputStream byteOrderedDataInputStream) throws IOException {
        short s2 = byteOrderedDataInputStream.readShort();
        boolean z2 = k;
        if (s2 == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 != 19789) {
            y5.t(Integer.toHexString(s2), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.c;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(M);
            map.put("DateTime", new ExifAttribute(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", ExifAttribute.a(0L, this.e));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", ExifAttribute.a(0L, this.e));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", ExifAttribute.a(0L, this.e));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", ExifAttribute.a(0L, this.e));
        }
    }

    public final String b(String str) {
        ExifAttribute exifAttributeD = d(str);
        if (exifAttributeD != null) {
            int i = exifAttributeD.a;
            if (!K.contains(str)) {
                return exifAttributeD.f(this.e);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                Rational[] rationalArr = (Rational[]) exifAttributeD.g(this.e);
                if (rationalArr == null || rationalArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(rationalArr));
                    return null;
                }
                Rational rational = rationalArr[0];
                Integer numValueOf = Integer.valueOf((int) (rational.a / rational.b));
                Rational rational2 = rationalArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (rational2.a / rational2.b));
                Rational rational3 = rationalArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (rational3.a / rational3.b)));
            }
            try {
                return Double.toString(exifAttributeD.d(this.e));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c() {
        ExifAttribute exifAttributeD = d("Orientation");
        if (exifAttributeD == null) {
            return 1;
        }
        try {
            return exifAttributeD.e(this.e);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final ExifAttribute d(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (k) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < G.length; i++) {
            ExifAttribute exifAttribute = (ExifAttribute) this.c[i].get(str);
            if (exifAttribute != null) {
                return exifAttribute;
            }
        }
        return null;
    }

    public final void e(final SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ExifInterfaceUtils.Api23Impl.a(mediaMetadataRetriever, new MediaDataSource() { // from class: androidx.exifinterface.media.ExifInterface.1
                    public long f;

                    @Override // android.media.MediaDataSource
                    public final long getSize() {
                        return -1L;
                    }

                    @Override // android.media.MediaDataSource
                    public final int readAt(long j, byte[] bArr, int i2, int i3) {
                        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = seekableByteOrderedDataInputStream;
                        DataInputStream dataInputStream = seekableByteOrderedDataInputStream2.f;
                        if (i3 == 0) {
                            return 0;
                        }
                        if (j >= 0) {
                            try {
                                long j2 = this.f;
                                if (j2 != j) {
                                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                                        seekableByteOrderedDataInputStream2.c(j);
                                        this.f = j;
                                    }
                                }
                                if (i3 > dataInputStream.available()) {
                                    i3 = dataInputStream.available();
                                }
                                int i4 = seekableByteOrderedDataInputStream2.read(bArr, i2, i3);
                                if (i4 >= 0) {
                                    this.f += (long) i4;
                                    return i4;
                                }
                            } catch (IOException unused) {
                            }
                            this.f = -1L;
                            return -1;
                        }
                        return -1;
                    }

                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                });
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.c;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", ExifAttribute.c(Integer.parseInt(strExtractMetadata), this.e));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", ExifAttribute.c(Integer.parseInt(strExtractMetadata2), this.e));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", ExifAttribute.c(i, this.e));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    seekableByteOrderedDataInputStream.c(i3);
                    byte[] bArr = new byte[6];
                    seekableByteOrderedDataInputStream.readFully(bArr);
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, N)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    seekableByteOrderedDataInputStream.readFully(bArr2);
                    this.g = i5;
                    s(0, bArr2);
                }
                if (k) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b A[LOOP:2: B:65:0x0131->B:70:0x013b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x017f A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(androidx.exifinterface.media.ExifInterface.ByteOrderedDataInputStream r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.ExifInterface.f(androidx.exifinterface.media.ExifInterface$ByteOrderedDataInputStream, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:113:0x0148  */
    /* JADX WARN: Code duplicated, block: B:116:0x0151 A[LOOP:2: B:111:0x0143->B:116:0x0151, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x015a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0161  */
    /* JADX WARN: Code duplicated, block: B:127:0x016a A[LOOP:3: B:122:0x015c->B:127:0x016a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0174  */
    /* JADX WARN: Code duplicated, block: B:134:0x017e A[LOOP:4: B:129:0x016f->B:134:0x017e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x0183 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x0189  */
    /* JADX WARN: Code duplicated, block: B:159:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0167 A[EDGE_INSN: B:173:0x0167->B:126:0x0167 BREAK  A[LOOP:3: B:122:0x015c->B:127:0x016a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0181 A[EDGE_INSN: B:174:0x0181->B:135:0x0181 BREAK  A[LOOP:4: B:129:0x016f->B:134:0x017e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0167 A[EDGE_INSN: B:175:0x0167->B:126:0x0167 BREAK  A[LOOP:3: B:122:0x015c->B:127:0x016a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0121  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        ByteOrderedDataInputStream byteOrderedDataInputStream;
        ByteOrderedDataInputStream byteOrderedDataInputStream2;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        int i6;
        byte[] bArr2;
        int i7;
        byte[] bArr3;
        ByteOrderedDataInputStream byteOrderedDataInputStream3;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i8 = 0;
        while (true) {
            byte[] bArr5 = p;
            if (i8 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i8] != bArr5[i8]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i9 = 0; i9 < bytes.length; i9++) {
                    byte b = bArr4[i9];
                    ?? r7 = bytes[i9];
                    if (b != r7) {
                        ?? r4 = 0;
                        ByteOrderedDataInputStream byteOrderedDataInputStream4 = null;
                        ByteOrderedDataInputStream byteOrderedDataInputStream5 = null;
                        ByteOrderedDataInputStream byteOrderedDataInputStream6 = null;
                        int i10 = 1;
                        try {
                            try {
                                byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr4);
                                try {
                                    long j2 = byteOrderedDataInputStream.readInt();
                                    byte[] bArr6 = new byte[4];
                                    byteOrderedDataInputStream.readFully(bArr6);
                                    try {
                                        try {
                                            if (Arrays.equals(bArr6, q)) {
                                                if (j2 == 1) {
                                                    j2 = byteOrderedDataInputStream.readLong();
                                                    j = 16;
                                                    if (j2 < 16) {
                                                    }
                                                } else {
                                                    j = 8;
                                                }
                                                if (j2 > 5000) {
                                                    j2 = 5000;
                                                }
                                                long j3 = j2 - j;
                                                if (j3 >= 8) {
                                                    byte[] bArr7 = new byte[4];
                                                    boolean z2 = false;
                                                    boolean z3 = false;
                                                    for (long j4 = 0; j4 < j3 / 4; j4++) {
                                                        try {
                                                            byteOrderedDataInputStream.readFully(bArr7);
                                                            if (j4 != 1) {
                                                                i = 0;
                                                                try {
                                                                    if (Arrays.equals(bArr7, r)) {
                                                                        z2 = true;
                                                                    } else if (Arrays.equals(bArr7, s)) {
                                                                        z3 = true;
                                                                    }
                                                                    if (z2 && z3) {
                                                                        byteOrderedDataInputStream.close();
                                                                        return 12;
                                                                    }
                                                                } catch (Exception e) {
                                                                    e = e;
                                                                }
                                                            }
                                                        } catch (EOFException unused) {
                                                        }
                                                    }
                                                    i = 0;
                                                    byteOrderedDataInputStream.close();
                                                    byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr4);
                                                    ByteOrder byteOrderR = r(byteOrderedDataInputStream2);
                                                    this.e = byteOrderR;
                                                    byteOrderedDataInputStream2.h = byteOrderR;
                                                    s2 = byteOrderedDataInputStream2.readShort();
                                                    if (s2 != 20306 || s2 == 21330) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = i;
                                                    }
                                                    byteOrderedDataInputStream2.close();
                                                    if (i2 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        byteOrderedDataInputStream3 = new ByteOrderedDataInputStream(bArr4);
                                                        try {
                                                            ByteOrder byteOrderR2 = r(byteOrderedDataInputStream3);
                                                            this.e = byteOrderR2;
                                                            byteOrderedDataInputStream3.h = byteOrderR2;
                                                            if (byteOrderedDataInputStream3.readShort() == 85) {
                                                                i3 = 1;
                                                            } else {
                                                                i3 = i;
                                                            }
                                                            byteOrderedDataInputStream3.close();
                                                        } catch (Exception unused2) {
                                                            byteOrderedDataInputStream4 = byteOrderedDataInputStream3;
                                                            if (byteOrderedDataInputStream4 != null) {
                                                                byteOrderedDataInputStream4.close();
                                                            }
                                                            i3 = i;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            byteOrderedDataInputStream5 = byteOrderedDataInputStream3;
                                                            if (byteOrderedDataInputStream5 != null) {
                                                                byteOrderedDataInputStream5.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused3) {
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                    }
                                                    if (i3 != 0) {
                                                        return 10;
                                                    }
                                                    i4 = i;
                                                    while (true) {
                                                        bArr = v;
                                                        if (i4 >= bArr.length) {
                                                            i5 = 1;
                                                            break;
                                                        }
                                                        if (bArr4[i4] != bArr[i4]) {
                                                            i5 = i;
                                                            break;
                                                        }
                                                        i4++;
                                                    }
                                                    if (i5 != 0) {
                                                        return 13;
                                                    }
                                                    i6 = i;
                                                    while (true) {
                                                        bArr2 = z;
                                                        if (i6 >= bArr2.length) {
                                                            i7 = i;
                                                            while (true) {
                                                                bArr3 = A;
                                                                if (i7 >= bArr3.length) {
                                                                    break;
                                                                }
                                                                if (bArr4[bArr2.length + i7 + 4] != bArr3[i7]) {
                                                                    break;
                                                                }
                                                                i7++;
                                                            }
                                                            if (i10 != 0) {
                                                                return 14;
                                                            }
                                                            return i;
                                                        }
                                                        if (bArr4[i6] != bArr2[i6]) {
                                                            break;
                                                        }
                                                        i6++;
                                                    }
                                                    i10 = i;
                                                    if (i10 != 0) {
                                                        return 14;
                                                    }
                                                    return i;
                                                }
                                                if (k) {
                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                }
                                                if (byteOrderedDataInputStream != null) {
                                                    byteOrderedDataInputStream.close();
                                                }
                                                byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr4);
                                                ByteOrder byteOrderR3 = r(byteOrderedDataInputStream2);
                                                this.e = byteOrderR3;
                                                byteOrderedDataInputStream2.h = byteOrderR3;
                                                s2 = byteOrderedDataInputStream2.readShort();
                                                if (s2 != 20306) {
                                                    i2 = 1;
                                                } else {
                                                    i2 = 1;
                                                }
                                                byteOrderedDataInputStream2.close();
                                                if (i2 != 0) {
                                                    return 7;
                                                }
                                                byteOrderedDataInputStream3 = new ByteOrderedDataInputStream(bArr4);
                                                ByteOrder byteOrderR4 = r(byteOrderedDataInputStream3);
                                                this.e = byteOrderR4;
                                                byteOrderedDataInputStream3.h = byteOrderR4;
                                                if (byteOrderedDataInputStream3.readShort() == 85) {
                                                    i3 = 1;
                                                } else {
                                                    i3 = i;
                                                }
                                                byteOrderedDataInputStream3.close();
                                                if (i3 != 0) {
                                                    return 10;
                                                }
                                                i4 = i;
                                                while (true) {
                                                    bArr = v;
                                                    if (i4 >= bArr.length) {
                                                        i5 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i4] != bArr[i4]) {
                                                        i5 = i;
                                                        break;
                                                    }
                                                    i4++;
                                                }
                                                if (i5 != 0) {
                                                    return 13;
                                                }
                                                i6 = i;
                                                while (true) {
                                                    bArr2 = z;
                                                    if (i6 >= bArr2.length) {
                                                        i7 = i;
                                                        while (true) {
                                                            bArr3 = A;
                                                            if (i7 >= bArr3.length) {
                                                                break;
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i7 + 4] != bArr3[i7]) {
                                                                break;
                                                                break;
                                                            }
                                                            i7++;
                                                        }
                                                        if (i10 != 0) {
                                                            return 14;
                                                        }
                                                        return i;
                                                    }
                                                    if (bArr4[i6] != bArr2[i6]) {
                                                        break;
                                                        break;
                                                    }
                                                    i6++;
                                                }
                                                i10 = i;
                                                if (i10 != 0) {
                                                    return 14;
                                                }
                                                return i;
                                            }
                                            ByteOrder byteOrderR5 = r(byteOrderedDataInputStream2);
                                            this.e = byteOrderR5;
                                            byteOrderedDataInputStream2.h = byteOrderR5;
                                            s2 = byteOrderedDataInputStream2.readShort();
                                            if (s2 != 20306) {
                                                i2 = 1;
                                            } else {
                                                i2 = 1;
                                            }
                                            byteOrderedDataInputStream2.close();
                                        } catch (Exception unused4) {
                                            if (byteOrderedDataInputStream2 != null) {
                                                byteOrderedDataInputStream2.close();
                                            }
                                            i2 = i;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            byteOrderedDataInputStream6 = byteOrderedDataInputStream2;
                                            if (byteOrderedDataInputStream6 != null) {
                                                byteOrderedDataInputStream6.close();
                                            }
                                            throw th;
                                        }
                                        byteOrderedDataInputStream2 = new ByteOrderedDataInputStream(bArr4);
                                    } catch (Exception unused5) {
                                        byteOrderedDataInputStream2 = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                    byteOrderedDataInputStream.close();
                                    i = 0;
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r4 = r7;
                                if (r4 != 0) {
                                    r4.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            byteOrderedDataInputStream = null;
                        } catch (Throwable th6) {
                            th = th6;
                            if (r4 != 0) {
                                r4.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return 7;
                        }
                        byteOrderedDataInputStream3 = new ByteOrderedDataInputStream(bArr4);
                        ByteOrder byteOrderR6 = r(byteOrderedDataInputStream3);
                        this.e = byteOrderR6;
                        byteOrderedDataInputStream3.h = byteOrderR6;
                        if (byteOrderedDataInputStream3.readShort() == 85) {
                            i3 = 1;
                        } else {
                            i3 = i;
                        }
                        byteOrderedDataInputStream3.close();
                        if (i3 != 0) {
                            return 10;
                        }
                        i4 = i;
                        while (true) {
                            bArr = v;
                            if (i4 >= bArr.length) {
                                i5 = 1;
                                break;
                            }
                            if (bArr4[i4] != bArr[i4]) {
                                i5 = i;
                                break;
                            }
                            i4++;
                        }
                        if (i5 != 0) {
                            return 13;
                        }
                        i6 = i;
                        while (true) {
                            bArr2 = z;
                            if (i6 >= bArr2.length) {
                                i7 = i;
                                while (true) {
                                    bArr3 = A;
                                    if (i7 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i7 + 4] != bArr3[i7]) {
                                        break;
                                        break;
                                    }
                                    i7++;
                                }
                                if (i10 != 0) {
                                    return 14;
                                }
                                return i;
                            }
                            if (bArr4[i6] != bArr2[i6]) {
                                break;
                                break;
                            }
                            i6++;
                        }
                        i10 = i;
                        if (i10 != 0) {
                            return 14;
                        }
                        return i;
                    }
                }
                return 9;
            }
            i8++;
        }
    }

    public final void h(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        int i;
        int i2;
        k(seekableByteOrderedDataInputStream);
        HashMap[] mapArr = this.c;
        ExifAttribute exifAttribute = (ExifAttribute) mapArr[1].get("MakerNote");
        if (exifAttribute != null) {
            SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.d);
            seekableByteOrderedDataInputStream2.h = this.e;
            byte[] bArr = t;
            byte[] bArr2 = new byte[bArr.length];
            seekableByteOrderedDataInputStream2.readFully(bArr2);
            seekableByteOrderedDataInputStream2.c(0L);
            byte[] bArr3 = u;
            byte[] bArr4 = new byte[bArr3.length];
            seekableByteOrderedDataInputStream2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                seekableByteOrderedDataInputStream2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                seekableByteOrderedDataInputStream2.c(12L);
            }
            t(seekableByteOrderedDataInputStream2, 6);
            ExifAttribute exifAttribute2 = (ExifAttribute) mapArr[7].get("PreviewImageStart");
            ExifAttribute exifAttribute3 = (ExifAttribute) mapArr[7].get("PreviewImageLength");
            if (exifAttribute2 != null && exifAttribute3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", exifAttribute2);
                mapArr[5].put("JPEGInterchangeFormatLength", exifAttribute3);
            }
            ExifAttribute exifAttribute4 = (ExifAttribute) mapArr[8].get("AspectFrame");
            if (exifAttribute4 != null) {
                int[] iArr = (int[]) exifAttribute4.g(this.e);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                ExifAttribute exifAttributeC = ExifAttribute.c(i5, this.e);
                ExifAttribute exifAttributeC2 = ExifAttribute.c(i6, this.e);
                mapArr[0].put("ImageWidth", exifAttributeC);
                mapArr[0].put("ImageLength", exifAttributeC2);
            }
        }
    }

    public final void i(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        if (k) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.h = ByteOrder.BIG_ENDIAN;
        byte[] bArr = v;
        byteOrderedDataInputStream.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = byteOrderedDataInputStream.readInt();
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream.readFully(bArr2);
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, x)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, y)) {
                    return;
                }
                if (Arrays.equals(bArr2, w)) {
                    byte[] bArr3 = new byte[i];
                    byteOrderedDataInputStream.readFully(bArr3);
                    int i3 = byteOrderedDataInputStream.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.g = i2;
                        s(0, bArr3);
                        y();
                        v(new ByteOrderedDataInputStream(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                byteOrderedDataInputStream.a(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                y5.j("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    public final void j(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        boolean z2 = k;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byteOrderedDataInputStream.readFully(bArr);
        byteOrderedDataInputStream.readFully(bArr2);
        byteOrderedDataInputStream.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        byteOrderedDataInputStream.a(i - byteOrderedDataInputStream.g);
        byteOrderedDataInputStream.readFully(bArr4);
        f(new ByteOrderedDataInputStream(bArr4), i, 5);
        byteOrderedDataInputStream.a(i3 - byteOrderedDataInputStream.g);
        byteOrderedDataInputStream.h = ByteOrder.BIG_ENDIAN;
        int i4 = byteOrderedDataInputStream.readInt();
        if (z2) {
            e3.y("numberOfDirectoryEntry: ", i4, "ExifInterface");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = byteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort2 = byteOrderedDataInputStream.readUnsignedShort();
            if (unsignedShort == F.a) {
                short s2 = byteOrderedDataInputStream.readShort();
                short s3 = byteOrderedDataInputStream.readShort();
                ExifAttribute exifAttributeC = ExifAttribute.c(s2, this.e);
                ExifAttribute exifAttributeC2 = ExifAttribute.c(s3, this.e);
                HashMap[] mapArr = this.c;
                mapArr[0].put("ImageLength", exifAttributeC);
                mapArr[0].put("ImageWidth", exifAttributeC2);
                if (z2) {
                    e3.s(s2, s3, "Updated to length: ", ", width: ", "ExifInterface");
                    return;
                }
                return;
            }
            byteOrderedDataInputStream.a(unsignedShort2);
        }
    }

    public final void k(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        p(seekableByteOrderedDataInputStream);
        t(seekableByteOrderedDataInputStream, 0);
        x(seekableByteOrderedDataInputStream, 0);
        x(seekableByteOrderedDataInputStream, 5);
        x(seekableByteOrderedDataInputStream, 4);
        y();
        if (this.b == 8) {
            HashMap[] mapArr = this.c;
            ExifAttribute exifAttribute = (ExifAttribute) mapArr[1].get("MakerNote");
            if (exifAttribute != null) {
                SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream2 = new SeekableByteOrderedDataInputStream(exifAttribute.d);
                seekableByteOrderedDataInputStream2.h = this.e;
                seekableByteOrderedDataInputStream2.a(6);
                t(seekableByteOrderedDataInputStream2, 9);
                ExifAttribute exifAttribute2 = (ExifAttribute) mapArr[9].get("ColorSpace");
                if (exifAttribute2 != null) {
                    mapArr[1].put("ColorSpace", exifAttribute2);
                }
            }
        }
    }

    public final void l(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws Throwable {
        if (k) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + seekableByteOrderedDataInputStream);
        }
        k(seekableByteOrderedDataInputStream);
        HashMap[] mapArr = this.c;
        ExifAttribute exifAttribute = (ExifAttribute) mapArr[0].get("JpgFromRaw");
        if (exifAttribute != null) {
            f(new ByteOrderedDataInputStream(exifAttribute.d), (int) exifAttribute.c, 5);
        }
        ExifAttribute exifAttribute2 = (ExifAttribute) mapArr[0].get("ISO");
        ExifAttribute exifAttribute3 = (ExifAttribute) mapArr[1].get("PhotographicSensitivity");
        if (exifAttribute2 == null || exifAttribute3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", exifAttribute2);
    }

    public final void m(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        if (k) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + byteOrderedDataInputStream);
        }
        byteOrderedDataInputStream.h = ByteOrder.LITTLE_ENDIAN;
        byteOrderedDataInputStream.a(z.length);
        int i = byteOrderedDataInputStream.readInt() + 8;
        byte[] bArr = A;
        byteOrderedDataInputStream.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                byteOrderedDataInputStream.readFully(bArr2);
                int i2 = byteOrderedDataInputStream.readInt();
                int i3 = length + 8;
                if (Arrays.equals(B, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    byteOrderedDataInputStream.readFully(bArr3);
                    this.g = i3;
                    s(0, bArr3);
                    v(new ByteOrderedDataInputStream(bArr3));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                byteOrderedDataInputStream.a(i2);
            } catch (EOFException unused) {
                y5.j("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    public final void n(ByteOrderedDataInputStream byteOrderedDataInputStream, HashMap map) throws Throwable {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("JPEGInterchangeFormat");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("JPEGInterchangeFormatLength");
        if (exifAttribute == null || exifAttribute2 == null) {
            return;
        }
        int iE = exifAttribute.e(this.e);
        int iE2 = exifAttribute2.e(this.e);
        if (this.b == 7) {
            iE += this.h;
        }
        if (iE > 0 && iE2 > 0 && this.a == null) {
            byteOrderedDataInputStream.a(iE);
            byteOrderedDataInputStream.readFully(new byte[iE2]);
        }
        if (k) {
            e3.s(iE, iE2, "Setting thumbnail attributes with offset: ", ", length: ", "ExifInterface");
        }
    }

    public final boolean o(HashMap map) {
        ExifAttribute exifAttribute = (ExifAttribute) map.get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            return false;
        }
        return exifAttribute.e(this.e) <= 512 && exifAttribute2.e(this.e) <= 512;
    }

    public final void p(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream) throws IOException {
        ByteOrder byteOrderR = r(seekableByteOrderedDataInputStream);
        this.e = byteOrderR;
        seekableByteOrderedDataInputStream.h = byteOrderR;
        int unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
        int i = this.b;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            y5.t(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = seekableByteOrderedDataInputStream.readInt();
        if (i2 < 8) {
            y5.j(wa.e(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            seekableByteOrderedDataInputStream.a(i3);
        }
    }

    public final void q() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.c;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbP = e3.p("The size of tag group[", i, "]: ");
            sbP.append(mapArr[i].size());
            Log.d("ExifInterface", sbP.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                ExifAttribute exifAttribute = (ExifAttribute) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + exifAttribute.toString() + ", tagValue: '" + exifAttribute.f(this.e) + "'");
            }
            i++;
        }
    }

    public final void s(int i, byte[] bArr) throws IOException {
        SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = new SeekableByteOrderedDataInputStream(bArr);
        p(seekableByteOrderedDataInputStream);
        t(seekableByteOrderedDataInputStream, i);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:114:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x021d  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0263  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02be  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:0x019a  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce  */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x0263, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01ad, please report this as an issue */
    public final void t(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        String str2;
        int unsignedShort;
        long j5;
        String strF;
        int i3;
        int i4 = seekableByteOrderedDataInputStream.g;
        int i5 = seekableByteOrderedDataInputStream.j;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.d;
        hashSet2.add(numValueOf);
        short s2 = seekableByteOrderedDataInputStream.readShort();
        String str3 = "ExifInterface";
        boolean z3 = k;
        if (z3) {
            e3.y("numberOfDirectoryEntry: ", s2, "ExifInterface");
        }
        if (s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            mapArr = this.c;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = seekableByteOrderedDataInputStream.readUnsignedShort();
            int unsignedShort3 = seekableByteOrderedDataInputStream.readUnsignedShort();
            int i6 = seekableByteOrderedDataInputStream.readInt();
            long j6 = ((long) seekableByteOrderedDataInputStream.g) + 4;
            short s4 = s2;
            ExifTag exifTag = (ExifTag) I[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d(str3, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), exifTag != null ? exifTag.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (exifTag != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = D;
                    if (unsignedShort3 < iArr.length) {
                        int i7 = exifTag.c;
                        if (i7 == 7 || unsignedShort3 == 7 || i7 == unsignedShort3 || (i2 = exifTag.d) == unsignedShort3 || (((i7 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i7 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i7 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i7;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3 != 0) {
                                    e3.y("Skip the tag entry since the number of components is invalid: ", i6, str3);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d(str3, "Skip the tag entry since data format (" + C[unsignedShort3] + ") is unexpected for tag: " + exifTag.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = seekableByteOrderedDataInputStream.readInt();
                            if (z3 != 0) {
                                e3.y("seek to data offset: ", i3, str3);
                            }
                            if (this.b == 7) {
                                if ("MakerNote".equals(exifTag.b)) {
                                    this.h = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(exifTag.b)) {
                                    this.i = i3;
                                    this.j = i6;
                                    ExifAttribute exifAttributeC = ExifAttribute.c(6, this.e);
                                    ExifAttribute exifAttributeA = ExifAttribute.a(this.i, this.e);
                                    ExifAttribute exifAttributeA2 = ExifAttribute.a(this.j, this.e);
                                    mapArr[4].put("Compression", exifAttributeC);
                                    mapArr[4].put("JPEGInterchangeFormat", exifAttributeA);
                                    mapArr[4].put("JPEGInterchangeFormatLength", exifAttributeA2);
                                }
                            }
                            seekableByteOrderedDataInputStream.c(i3);
                        } else {
                            j3 = j3;
                            exifTag = exifTag;
                        }
                        num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) seekableByteOrderedDataInputStream.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = seekableByteOrderedDataInputStream.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = seekableByteOrderedDataInputStream.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), exifTag.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strF = strF + " (total length: " + i5 + ")";
                                        }
                                        Log.d(str3, strF);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        seekableByteOrderedDataInputStream.c(j5);
                                        t(seekableByteOrderedDataInputStream, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d(str3, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                seekableByteOrderedDataInputStream.c(j3);
                                str = str3;
                            } else {
                                unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), exifTag.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strF = strF + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strF);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strF = strF + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strF);
                                }
                            }
                            seekableByteOrderedDataInputStream.c(j3);
                            str = str3;
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i8 = seekableByteOrderedDataInputStream.g + this.g;
                            byte[] bArr = new byte[(int) j2];
                            seekableByteOrderedDataInputStream.readFully(bArr);
                            str = str3;
                            ExifAttribute exifAttribute = new ExifAttribute(i8, bArr, unsignedShort3, i6);
                            HashMap map = mapArr[i];
                            str2 = exifTag.b;
                            map.put(str2, exifAttribute);
                            if ("DNGVersion".equals(str2)) {
                                this.b = 3;
                            }
                            if (((!"Make".equals(str2) || "Model".equals(str2)) && exifAttribute.f(this.e).contains("PENTAX")) || ("Compression".equals(str2) && exifAttribute.e(this.e) == 65535)) {
                                this.b = 8;
                            }
                            if (seekableByteOrderedDataInputStream.g != j4) {
                                seekableByteOrderedDataInputStream.c(j4);
                            }
                        }
                    } else {
                        seekableByteOrderedDataInputStream.c(j);
                        str = str3;
                        hashSet = hashSet2;
                    }
                    s3 = (short) (s3 + 1);
                    str3 = str;
                    hashSet2 = hashSet;
                    s2 = s4;
                    z3 = z3;
                }
                j = j6;
                if (z3 != 0) {
                    e3.y("Skip the tag entry since data format is invalid: ", unsignedShort3, str3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    seekableByteOrderedDataInputStream.c(j);
                    str = str3;
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = seekableByteOrderedDataInputStream.readInt();
                        if (z3 != 0) {
                            e3.y("seek to data offset: ", i3, str3);
                        }
                        if (this.b == 7) {
                            if ("MakerNote".equals(exifTag.b)) {
                                this.h = i3;
                            } else if (i != 6) {
                            }
                        }
                        seekableByteOrderedDataInputStream.c(i3);
                    } else {
                        j3 = j3;
                        exifTag = exifTag;
                    }
                    num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) seekableByteOrderedDataInputStream.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = seekableByteOrderedDataInputStream.readInt();
                            } else {
                                unsignedShort = seekableByteOrderedDataInputStream.readShort();
                            }
                            if (z3 != 0) {
                                Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), exifTag.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strF = strF + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strF);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strF = strF + " (total length: " + i5 + ")";
                                    }
                                    Log.d(str3, strF);
                                }
                            }
                            seekableByteOrderedDataInputStream.c(j3);
                            str = str3;
                        } else {
                            unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), exifTag.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strF = strF + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strF);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strF = strF + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strF);
                            }
                        }
                        seekableByteOrderedDataInputStream.c(j3);
                        str = str3;
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i9 = seekableByteOrderedDataInputStream.g + this.g;
                        byte[] bArr2 = new byte[(int) j2];
                        seekableByteOrderedDataInputStream.readFully(bArr2);
                        str = str3;
                        ExifAttribute exifAttribute2 = new ExifAttribute(i9, bArr2, unsignedShort3, i6);
                        HashMap map2 = mapArr[i];
                        str2 = exifTag.b;
                        map2.put(str2, exifAttribute2);
                        if ("DNGVersion".equals(str2)) {
                            this.b = 3;
                        }
                        if (!"Make".equals(str2)) {
                        }
                        this.b = 8;
                        if (seekableByteOrderedDataInputStream.g != j4) {
                            seekableByteOrderedDataInputStream.c(j4);
                        }
                    }
                }
                s3 = (short) (s3 + 1);
                str3 = str;
                hashSet2 = hashSet;
                s2 = s4;
                z3 = z3;
            } else if (z3) {
                e3.y("Skip the tag entry since tag number is not defined: ", unsignedShort2, str3);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                seekableByteOrderedDataInputStream.c(j);
                str = str3;
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = seekableByteOrderedDataInputStream.readInt();
                    if (z3 != 0) {
                        e3.y("seek to data offset: ", i3, str3);
                    }
                    if (this.b == 7) {
                        if ("MakerNote".equals(exifTag.b)) {
                            this.h = i3;
                        } else if (i != 6) {
                        }
                    }
                    seekableByteOrderedDataInputStream.c(i3);
                } else {
                    j3 = j3;
                    exifTag = exifTag;
                }
                num = (Integer) L.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) seekableByteOrderedDataInputStream.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = seekableByteOrderedDataInputStream.readInt();
                        } else {
                            unsignedShort = seekableByteOrderedDataInputStream.readShort();
                        }
                        if (z3 != 0) {
                            Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), exifTag.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strF = strF + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strF);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strF = strF + " (total length: " + i5 + ")";
                                }
                                Log.d(str3, strF);
                            }
                        }
                        seekableByteOrderedDataInputStream.c(j3);
                        str = str3;
                    } else {
                        unsignedShort = seekableByteOrderedDataInputStream.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3 != 0) {
                        Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j5), exifTag.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strF = strF + " (total length: " + i5 + ")";
                            }
                            Log.d(str3, strF);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strF = e3.f(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strF = strF + " (total length: " + i5 + ")";
                            }
                            Log.d(str3, strF);
                        }
                    }
                    seekableByteOrderedDataInputStream.c(j3);
                    str = str3;
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i10 = seekableByteOrderedDataInputStream.g + this.g;
                    byte[] bArr3 = new byte[(int) j2];
                    seekableByteOrderedDataInputStream.readFully(bArr3);
                    str = str3;
                    ExifAttribute exifAttribute3 = new ExifAttribute(i10, bArr3, unsignedShort3, i6);
                    HashMap map3 = mapArr[i];
                    str2 = exifTag.b;
                    map3.put(str2, exifAttribute3);
                    if ("DNGVersion".equals(str2)) {
                        this.b = 3;
                    }
                    if (!"Make".equals(str2)) {
                    }
                    this.b = 8;
                    if (seekableByteOrderedDataInputStream.g != j4) {
                        seekableByteOrderedDataInputStream.c(j4);
                    }
                }
            }
            s3 = (short) (s3 + 1);
            str3 = str;
            hashSet2 = hashSet;
            s2 = s4;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        String str4 = str3;
        boolean z4 = z3;
        int i11 = seekableByteOrderedDataInputStream.readInt();
        if (z4) {
            Log.d(str4, String.format("nextIfdOffset: %d", Integer.valueOf(i11)));
        }
        long j7 = i11;
        if (j7 <= 0) {
            if (z4) {
                e3.y("Stop reading file since a wrong offset may cause an infinite loop: ", i11, str4);
            }
        } else {
            if (hashSet3.contains(Integer.valueOf(i11))) {
                if (z4) {
                    e3.y("Stop reading file since re-reading an IFD may cause an infinite loop: ", i11, str4);
                    return;
                }
                return;
            }
            seekableByteOrderedDataInputStream.c(j7);
            if (mapArr[4].isEmpty()) {
                t(seekableByteOrderedDataInputStream, 4);
            } else if (mapArr[5].isEmpty()) {
                t(seekableByteOrderedDataInputStream, 5);
            }
        }
    }

    public final void u(String str, int i, String str2) {
        HashMap[] mapArr = this.c;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }

    public final void v(ByteOrderedDataInputStream byteOrderedDataInputStream) throws Throwable {
        ExifAttribute exifAttribute;
        int iE;
        HashMap map = this.c[4];
        ExifAttribute exifAttribute2 = (ExifAttribute) map.get("Compression");
        if (exifAttribute2 == null) {
            n(byteOrderedDataInputStream, map);
            return;
        }
        int iE2 = exifAttribute2.e(this.e);
        if (iE2 != 1) {
            if (iE2 == 6) {
                n(byteOrderedDataInputStream, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        ExifAttribute exifAttribute3 = (ExifAttribute) map.get("BitsPerSample");
        if (exifAttribute3 != null) {
            int[] iArr = (int[]) exifAttribute3.g(this.e);
            int[] iArr2 = n;
            if (Arrays.equals(iArr2, iArr) || (this.b == 3 && (exifAttribute = (ExifAttribute) map.get("PhotometricInterpretation")) != null && (((iE = exifAttribute.e(this.e)) == 1 && Arrays.equals(iArr, o)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                ExifAttribute exifAttribute4 = (ExifAttribute) map.get("StripOffsets");
                ExifAttribute exifAttribute5 = (ExifAttribute) map.get("StripByteCounts");
                if (exifAttribute4 == null || exifAttribute5 == null) {
                    return;
                }
                long[] jArrA = ExifInterfaceUtils.a(exifAttribute4.g(this.e));
                long[] jArrA2 = ExifInterfaceUtils.a(exifAttribute5.g(this.e));
                if (jArrA == null || jArrA.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrA2 == null || jArrA2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrA.length != jArrA2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrA2) {
                    j += j2;
                }
                byte[] bArr = new byte[(int) j];
                this.f = true;
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < jArrA.length; i3++) {
                    int i4 = (int) jArrA[i3];
                    int i5 = (int) jArrA2[i3];
                    if (i3 < jArrA.length - 1 && i4 + i5 != jArrA[i3 + 1]) {
                        this.f = false;
                    }
                    int i6 = i4 - i;
                    if (i6 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    try {
                        byteOrderedDataInputStream.a(i6);
                        int i7 = i + i6;
                        byte[] bArr2 = new byte[i5];
                        try {
                            byteOrderedDataInputStream.readFully(bArr2);
                            i = i7 + i5;
                            System.arraycopy(bArr2, 0, bArr, i2, i5);
                            i2 += i5;
                        } catch (EOFException unused) {
                            Log.d("ExifInterface", "Failed to read " + i5 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d("ExifInterface", "Failed to skip " + i6 + " bytes.");
                        return;
                    }
                }
                if (this.f) {
                    long j3 = jArrA[0];
                    return;
                }
                return;
            }
        }
        if (k) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void w(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.c;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = k;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        ExifAttribute exifAttribute = (ExifAttribute) mapArr[i].get("ImageLength");
        ExifAttribute exifAttribute2 = (ExifAttribute) mapArr[i].get("ImageWidth");
        ExifAttribute exifAttribute3 = (ExifAttribute) mapArr[i2].get("ImageLength");
        ExifAttribute exifAttribute4 = (ExifAttribute) mapArr[i2].get("ImageWidth");
        if (exifAttribute == null || exifAttribute2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (exifAttribute3 == null || exifAttribute4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = exifAttribute.e(this.e);
        int iE2 = exifAttribute2.e(this.e);
        int iE3 = exifAttribute3.e(this.e);
        int iE4 = exifAttribute4.e(this.e);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void x(SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream, int i) throws Throwable {
        ExifAttribute exifAttributeC;
        ExifAttribute exifAttributeC2;
        HashMap[] mapArr = this.c;
        ExifAttribute exifAttribute = (ExifAttribute) mapArr[i].get("DefaultCropSize");
        ExifAttribute exifAttribute2 = (ExifAttribute) mapArr[i].get("SensorTopBorder");
        ExifAttribute exifAttribute3 = (ExifAttribute) mapArr[i].get("SensorLeftBorder");
        ExifAttribute exifAttribute4 = (ExifAttribute) mapArr[i].get("SensorBottomBorder");
        ExifAttribute exifAttribute5 = (ExifAttribute) mapArr[i].get("SensorRightBorder");
        if (exifAttribute != null) {
            int i2 = exifAttribute.a;
            ByteOrder byteOrder = this.e;
            if (i2 == 5) {
                Rational[] rationalArr = (Rational[]) exifAttribute.g(byteOrder);
                if (rationalArr == null || rationalArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(rationalArr));
                    return;
                }
                exifAttributeC = ExifAttribute.b(rationalArr[0], this.e);
                exifAttributeC2 = ExifAttribute.b(rationalArr[1], this.e);
            } else {
                int[] iArr = (int[]) exifAttribute.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                exifAttributeC = ExifAttribute.c(iArr[0], this.e);
                exifAttributeC2 = ExifAttribute.c(iArr[1], this.e);
            }
            mapArr[i].put("ImageWidth", exifAttributeC);
            mapArr[i].put("ImageLength", exifAttributeC2);
            return;
        }
        if (exifAttribute2 != null && exifAttribute3 != null && exifAttribute4 != null && exifAttribute5 != null) {
            int iE = exifAttribute2.e(this.e);
            int iE2 = exifAttribute4.e(this.e);
            int iE3 = exifAttribute5.e(this.e);
            int iE4 = exifAttribute3.e(this.e);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            ExifAttribute exifAttributeC3 = ExifAttribute.c(iE2 - iE, this.e);
            ExifAttribute exifAttributeC4 = ExifAttribute.c(iE3 - iE4, this.e);
            mapArr[i].put("ImageLength", exifAttributeC3);
            mapArr[i].put("ImageWidth", exifAttributeC4);
            return;
        }
        ExifAttribute exifAttribute6 = (ExifAttribute) mapArr[i].get("ImageLength");
        ExifAttribute exifAttribute7 = (ExifAttribute) mapArr[i].get("ImageWidth");
        if (exifAttribute6 == null || exifAttribute7 == null) {
            ExifAttribute exifAttribute8 = (ExifAttribute) mapArr[i].get("JPEGInterchangeFormat");
            ExifAttribute exifAttribute9 = (ExifAttribute) mapArr[i].get("JPEGInterchangeFormatLength");
            if (exifAttribute8 == null || exifAttribute9 == null) {
                return;
            }
            int iE5 = exifAttribute8.e(this.e);
            int iE6 = exifAttribute8.e(this.e);
            seekableByteOrderedDataInputStream.c(iE5);
            byte[] bArr = new byte[iE6];
            seekableByteOrderedDataInputStream.readFully(bArr);
            f(new ByteOrderedDataInputStream(bArr), iE5, i);
        }
    }

    public final void y() throws Throwable {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] mapArr = this.c;
        ExifAttribute exifAttribute = (ExifAttribute) mapArr[1].get("PixelXDimension");
        ExifAttribute exifAttribute2 = (ExifAttribute) mapArr[1].get("PixelYDimension");
        if (exifAttribute != null && exifAttribute2 != null) {
            mapArr[0].put("ImageWidth", exifAttribute);
            mapArr[0].put("ImageLength", exifAttribute2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!o(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        u("ThumbnailOrientation", 0, "Orientation");
        u("ThumbnailImageLength", 0, "ImageLength");
        u("ThumbnailImageWidth", 0, "ImageWidth");
        u("ThumbnailOrientation", 5, "Orientation");
        u("ThumbnailImageLength", 5, "ImageLength");
        u("ThumbnailImageWidth", 5, "ImageWidth");
        u("Orientation", 4, "ThumbnailOrientation");
        u("ImageLength", 4, "ThumbnailImageLength");
        u("ImageWidth", 4, "ThumbnailImageWidth");
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ByteOrderedDataOutputStream extends FilterOutputStream {
        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(byte[] bArr) {
            throw null;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ByteOrderedDataInputStream extends InputStream implements DataInput {
        public final DataInputStream f;
        public int g;
        public ByteOrder h;
        public byte[] i;
        public final int j;

        public ByteOrderedDataInputStream(InputStream inputStream, int i) {
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f = dataInputStream;
            dataInputStream.mark(0);
            this.g = 0;
            this.h = byteOrder;
            this.j = inputStream instanceof ByteOrderedDataInputStream ? ((ByteOrderedDataInputStream) inputStream).j : -1;
        }

        public final void a(int i) throws IOException {
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                DataInputStream dataInputStream = this.f;
                int iSkip = (int) dataInputStream.skip(i3);
                if (iSkip <= 0) {
                    if (this.i == null) {
                        this.i = new byte[8192];
                    }
                    iSkip = dataInputStream.read(this.i, 0, Math.min(8192, i3));
                    if (iSkip == -1) {
                        throw new EOFException(e3.j("Reached EOF while skipping ", i, " bytes."));
                    }
                }
                i2 += iSkip;
            }
            this.g += i2;
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.f.available();
        }

        @Override // java.io.InputStream
        public final void mark(int i) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public final int read() {
            this.g++;
            return this.f.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() {
            this.g++;
            return this.f.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() throws IOException {
            this.g++;
            int i = this.f.read();
            if (i >= 0) {
                return (byte) i;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() {
            this.g += 2;
            return this.f.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) throws IOException {
            this.g += bArr.length;
            this.f.readFully(bArr);
        }

        @Override // java.io.DataInput
        public final int readInt() throws IOException {
            this.g += 4;
            DataInputStream dataInputStream = this.f;
            int i = dataInputStream.read();
            int i2 = dataInputStream.read();
            int i3 = dataInputStream.read();
            int i4 = dataInputStream.read();
            if ((i | i2 | i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.h;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            y5.t(this.h, "Invalid byte order: ");
            return 0;
        }

        @Override // java.io.DataInput
        public final String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() throws IOException {
            this.g += 8;
            DataInputStream dataInputStream = this.f;
            int i = dataInputStream.read();
            int i2 = dataInputStream.read();
            int i3 = dataInputStream.read();
            int i4 = dataInputStream.read();
            int i5 = dataInputStream.read();
            int i6 = dataInputStream.read();
            int i7 = dataInputStream.read();
            int i8 = dataInputStream.read();
            if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.h;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
            }
            y5.t(this.h, "Invalid byte order: ");
            return 0L;
        }

        @Override // java.io.DataInput
        public final short readShort() throws IOException {
            this.g += 2;
            DataInputStream dataInputStream = this.f;
            int i = dataInputStream.read();
            int i2 = dataInputStream.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.h;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i2 << 8) + i);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i << 8) + i2);
            }
            y5.t(this.h, "Invalid byte order: ");
            return (short) 0;
        }

        @Override // java.io.DataInput
        public final String readUTF() {
            this.g += 2;
            return this.f.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() {
            this.g++;
            return this.f.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() throws IOException {
            this.g += 2;
            DataInputStream dataInputStream = this.f;
            int i = dataInputStream.read();
            int i2 = dataInputStream.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.h;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i2 << 8) + i;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i << 8) + i2;
            }
            y5.t(this.h, "Invalid byte order: ");
            return 0;
        }

        @Override // java.io.InputStream
        public final void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.g += i2;
            this.f.readFully(bArr, i, i2);
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f.read(bArr, i, i2);
            this.g += i3;
            return i3;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ByteOrderedDataInputStream(InputStream inputStream) {
            this(inputStream, 0);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        }

        public ByteOrderedDataInputStream(byte[] bArr) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            this(byteArrayInputStream, 0);
            this.j = bArr.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ExifAttribute {
        public final int a;
        public final int b;
        public final long c;
        public final byte[] d;

        public ExifAttribute(long j, byte[] bArr, int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = bArr;
        }

        public static ExifAttribute a(long j, ByteOrder byteOrder) {
            long[] jArr = {j};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.D[4]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putInt((int) jArr[0]);
            return new ExifAttribute(byteBufferWrap.array(), 4, 1);
        }

        public static ExifAttribute b(Rational rational, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.D[5]]);
            byteBufferWrap.order(byteOrder);
            Rational rational2 = new Rational[]{rational}[0];
            byteBufferWrap.putInt((int) rational2.a);
            byteBufferWrap.putInt((int) rational2.b);
            return new ExifAttribute(byteBufferWrap.array(), 5, 1);
        }

        public static ExifAttribute c(int i, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[ExifInterface.D[3]]);
            byteBufferWrap.order(byteOrder);
            byteBufferWrap.putShort((short) new int[]{i}[0]);
            return new ExifAttribute(byteBufferWrap.array(), 3, 1);
        }

        public final double d(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objG instanceof String) {
                return Double.parseDouble((String) objG);
            }
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objG instanceof Rational[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            Rational[] rationalArr = (Rational[]) objG;
            if (rationalArr.length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            Rational rational = rationalArr[0];
            return rational.a / rational.b;
        }

        public final int e(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objG instanceof String) {
                return Integer.parseInt((String) objG);
            }
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objG instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public final String f(ByteOrder byteOrder) throws Throwable {
            Object objG = g(byteOrder);
            if (objG == null) {
                return null;
            }
            if (objG instanceof String) {
                return (String) objG;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objG instanceof Rational[])) {
                return null;
            }
            Rational[] rationalArr = (Rational[]) objG;
            while (i < rationalArr.length) {
                sb.append(rationalArr[i].a);
                sb.append('/');
                sb.append(rationalArr[i].b);
                i++;
                if (i != rationalArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0032 */
        /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
        /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
        /* JADX WARN: Type inference failed for: r13v16, types: [androidx.exifinterface.media.ExifInterface$Rational[]] */
        /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
        /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
        /* JADX WARN: Type inference failed for: r13v19, types: [androidx.exifinterface.media.ExifInterface$Rational[]] */
        /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
        /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
        /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
        public final Serializable g(ByteOrder byteOrder) throws Throwable {
            ByteOrderedDataInputStream byteOrderedDataInputStream;
            InputStream inputStream;
            String str;
            byte b;
            ?? r13;
            byte[] bArr = this.d;
            InputStream inputStream2 = null;
            try {
                try {
                    byteOrderedDataInputStream = new ByteOrderedDataInputStream(bArr);
                    try {
                        byteOrderedDataInputStream.h = byteOrder;
                        int i = this.a;
                        int length = 0;
                        int i2 = this.b;
                        switch (i) {
                            case 1:
                            case 6:
                                if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                    str = new String(bArr, ExifInterface.M);
                                    try {
                                        byteOrderedDataInputStream.close();
                                        return str;
                                    } catch (IOException e) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                        return str;
                                    }
                                }
                                String str2 = new String(new char[]{(char) (b + 48)});
                                try {
                                    byteOrderedDataInputStream.close();
                                    return str2;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    return str2;
                                }
                            case 2:
                            case 7:
                                if (i2 >= ExifInterface.E.length) {
                                    int i3 = 0;
                                    while (true) {
                                        byte[] bArr2 = ExifInterface.E;
                                        if (i3 >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (bArr[i3] == bArr2[i3]) {
                                            i3++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < i2) {
                                    byte b2 = bArr[length];
                                    if (b2 == 0) {
                                        str = sb.toString();
                                        byteOrderedDataInputStream.close();
                                        return str;
                                    }
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                str = sb.toString();
                                byteOrderedDataInputStream.close();
                                return str;
                            case 3:
                                r13 = new int[i2];
                                while (length < i2) {
                                    r13[length] = byteOrderedDataInputStream.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    byteOrderedDataInputStream.close();
                                    return r13;
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                    return r13;
                                }
                            case 4:
                                r13 = new long[i2];
                                while (length < i2) {
                                    r13[length] = ((long) byteOrderedDataInputStream.readInt()) & 4294967295L;
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            case 5:
                                r13 = new Rational[i2];
                                while (length < i2) {
                                    r13[length] = new Rational(((long) byteOrderedDataInputStream.readInt()) & 4294967295L, ((long) byteOrderedDataInputStream.readInt()) & 4294967295L);
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            case 8:
                                r13 = new int[i2];
                                while (length < i2) {
                                    r13[length] = byteOrderedDataInputStream.readShort();
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            case 9:
                                r13 = new int[i2];
                                while (length < i2) {
                                    r13[length] = byteOrderedDataInputStream.readInt();
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            case 10:
                                r13 = new Rational[i2];
                                while (length < i2) {
                                    r13[length] = new Rational(byteOrderedDataInputStream.readInt(), byteOrderedDataInputStream.readInt());
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            case 11:
                                r13 = new double[i2];
                                while (length < i2) {
                                    r13[length] = byteOrderedDataInputStream.readFloat();
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            case 12:
                                r13 = new double[i2];
                                while (length < i2) {
                                    r13[length] = byteOrderedDataInputStream.readDouble();
                                    length++;
                                }
                                byteOrderedDataInputStream.close();
                                return r13;
                            default:
                                try {
                                    byteOrderedDataInputStream.close();
                                    return null;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                    return null;
                                }
                        }
                    } catch (IOException e5) {
                        e = e5;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (byteOrderedDataInputStream != null) {
                            try {
                                byteOrderedDataInputStream.close();
                            } catch (IOException e6) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e7) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                        }
                    }
                    throw th;
                }
            } catch (IOException e8) {
                e = e8;
                byteOrderedDataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(");
            sb.append(ExifInterface.C[this.a]);
            sb.append(", data length:");
            return wa.g(sb, this.d.length, ")");
        }

        public ExifAttribute(byte[] bArr, int i, int i2) {
            this(-1L, bArr, i, i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ExifTag {
        public final int a;
        public final String b;
        public final int c;
        public final int d;

        public ExifTag(String str, int i, int i2) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = -1;
        }

        public ExifTag(String str, int i, int i2, int i3) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SeekableByteOrderedDataInputStream extends ByteOrderedDataInputStream {
        public SeekableByteOrderedDataInputStream(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f.mark(Integer.MAX_VALUE);
            } else {
                j.x("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
                throw null;
            }
        }

        public final void c(long j) throws IOException {
            int i = this.g;
            if (i > j) {
                this.g = 0;
                this.f.reset();
            } else {
                j -= (long) i;
            }
            a((int) j);
        }

        public SeekableByteOrderedDataInputStream(byte[] bArr) {
            super(bArr);
            this.f.mark(Integer.MAX_VALUE);
        }
    }
}
