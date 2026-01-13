package n0;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final u f2279a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static Method f2280b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f2281c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f2282d;

    /* JADX WARN: Removed duplicated region for block: B:106:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long a(float r21, float r22, float r23, float r24, o0.c r25) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.v.a(float, float, float, float, o0.c):long");
    }

    public static final long b(int i4) {
        long j4 = i4 << 32;
        int i5 = l.f2271g;
        return j4;
    }

    public static final long c(long j4) {
        long j5 = j4 << 32;
        int i4 = l.f2271g;
        return j5;
    }

    public static long d(int i4, int i5, int i6) {
        return b(((i4 & 255) << 16) | (-16777216) | ((i5 & 255) << 8) | (i6 & 255));
    }

    public static final f0.a0 e() {
        return new f0.a0(new Paint(7));
    }

    public static float[] f() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static void g(Canvas canvas, boolean z4) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            if (z4) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!f2282d) {
            try {
                if (i4 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f2280b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f2281c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f2280b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f2281c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f2280b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f2281c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f2282d = true;
        }
        if (z4) {
            try {
                Method method4 = f2280b;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z4 || (method = f2281c) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final boolean h(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    public static final long i(float[] fArr, long j4) {
        if (fArr.length < 16) {
            return j4;
        }
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[7];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        float f13 = 1 / (((f9 * fIntBitsToFloat2) + (f6 * fIntBitsToFloat)) + f12);
        if ((Float.floatToRawIntBits(f13) & Integer.MAX_VALUE) >= 2139095040) {
            f13 = 0.0f;
        }
        float f14 = ((f8 * fIntBitsToFloat2) + (f5 * fIntBitsToFloat) + f11) * f13;
        return (Float.floatToRawIntBits((((f7 * fIntBitsToFloat2) + (f4 * fIntBitsToFloat)) + f10) * f13) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L);
    }

    public static final void j(float[] fArr, m0.a aVar) {
        if (fArr.length < 16) {
            return;
        }
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[3];
        float f7 = fArr[4];
        float f8 = fArr[5];
        float f9 = fArr[7];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        float f13 = aVar.f2131a;
        float f14 = aVar.f2132b;
        float f15 = aVar.f2133c;
        float f16 = aVar.f2134d;
        float f17 = f6 * f13;
        float f18 = f9 * f14;
        float f19 = 1.0f / ((f17 + f18) + f12);
        if ((Float.floatToRawIntBits(f19) & Integer.MAX_VALUE) >= 2139095040) {
            f19 = 0.0f;
        }
        float f20 = f4 * f13;
        float f21 = f7 * f14;
        float f22 = (f20 + f21 + f10) * f19;
        float f23 = f13 * f5;
        float f24 = f14 * f8;
        float f25 = (f23 + f24 + f11) * f19;
        float f26 = f9 * f16;
        float f27 = 1.0f / ((f17 + f26) + f12);
        if ((Float.floatToRawIntBits(f27) & Integer.MAX_VALUE) >= 2139095040) {
            f27 = 0.0f;
        }
        float f28 = f7 * f16;
        float f29 = (f20 + f28 + f10) * f27;
        float f30 = f8 * f16;
        float f31 = (f23 + f30 + f11) * f27;
        float f32 = f6 * f15;
        float f33 = 1.0f / ((f18 + f32) + f12);
        if ((Float.floatToRawIntBits(f33) & Integer.MAX_VALUE) >= 2139095040) {
            f33 = 0.0f;
        }
        float f34 = f4 * f15;
        float f35 = (f34 + f21 + f10) * f33;
        float f36 = f15 * f5;
        float f37 = (f24 + f36 + f11) * f33;
        float f38 = 1.0f / ((f32 + f26) + f12);
        float f39 = (Float.floatToRawIntBits(f38) & Integer.MAX_VALUE) < 2139095040 ? f38 : 0.0f;
        float f40 = (f34 + f28 + f10) * f39;
        float f41 = (f36 + f30 + f11) * f39;
        aVar.f2131a = Math.min(f22, Math.min(f29, Math.min(f35, f40)));
        aVar.f2132b = Math.min(f25, Math.min(f31, Math.min(f37, f41)));
        aVar.f2133c = Math.max(f22, Math.max(f29, Math.max(f35, f40)));
        aVar.f2134d = Math.max(f25, Math.max(f31, Math.max(f37, f41)));
    }

    public static final void k(float[] fArr) {
        if (fArr.length < 16) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 1.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
    }

    public static final void l(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        float f11 = fArr[7];
        float f12 = fArr[8];
        fArr[0] = f4;
        fArr[1] = f7;
        fArr[2] = 0.0f;
        fArr[3] = f10;
        fArr[4] = f5;
        fArr[5] = f8;
        fArr[6] = 0.0f;
        fArr[7] = f11;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f6;
        fArr[13] = f9;
        fArr[14] = 0.0f;
        fArr[15] = f12;
    }

    public static final BlendMode m(int i4) {
        return i4 == 0 ? BlendMode.CLEAR : i4 == 1 ? BlendMode.SRC : i4 == 2 ? BlendMode.DST : i4 == 3 ? BlendMode.SRC_OVER : i4 == 4 ? BlendMode.DST_OVER : i4 == 5 ? BlendMode.SRC_IN : i4 == 6 ? BlendMode.DST_IN : i4 == 7 ? BlendMode.SRC_OUT : i4 == 8 ? BlendMode.DST_OUT : i4 == 9 ? BlendMode.SRC_ATOP : i4 == 10 ? BlendMode.DST_ATOP : i4 == 11 ? BlendMode.XOR : i4 == 12 ? BlendMode.PLUS : i4 == 13 ? BlendMode.MODULATE : i4 == 14 ? BlendMode.SCREEN : i4 == 15 ? BlendMode.OVERLAY : i4 == 16 ? BlendMode.DARKEN : i4 == 17 ? BlendMode.LIGHTEN : i4 == 18 ? BlendMode.COLOR_DODGE : i4 == 19 ? BlendMode.COLOR_BURN : i4 == 20 ? BlendMode.HARD_LIGHT : i4 == 21 ? BlendMode.SOFT_LIGHT : i4 == 22 ? BlendMode.DIFFERENCE : i4 == 23 ? BlendMode.EXCLUSION : i4 == 24 ? BlendMode.MULTIPLY : i4 == 25 ? BlendMode.HUE : i4 == 26 ? BlendMode.SATURATION : i4 == 27 ? BlendMode.COLOR : i4 == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final int n(long j4) {
        float[] fArr = o0.d.f2362a;
        return (int) (l.a(j4, o0.d.f2366e) >>> 32);
    }

    public static final m0.c o(Rect rect) {
        return new m0.c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final PorterDuff.Mode p(int i4) {
        return i4 == 0 ? PorterDuff.Mode.CLEAR : i4 == 1 ? PorterDuff.Mode.SRC : i4 == 2 ? PorterDuff.Mode.DST : i4 == 3 ? PorterDuff.Mode.SRC_OVER : i4 == 4 ? PorterDuff.Mode.DST_OVER : i4 == 5 ? PorterDuff.Mode.SRC_IN : i4 == 6 ? PorterDuff.Mode.DST_IN : i4 == 7 ? PorterDuff.Mode.SRC_OUT : i4 == 8 ? PorterDuff.Mode.DST_OUT : i4 == 9 ? PorterDuff.Mode.SRC_ATOP : i4 == 10 ? PorterDuff.Mode.DST_ATOP : i4 == 11 ? PorterDuff.Mode.XOR : i4 == 12 ? PorterDuff.Mode.ADD : i4 == 14 ? PorterDuff.Mode.SCREEN : i4 == 15 ? PorterDuff.Mode.OVERLAY : i4 == 16 ? PorterDuff.Mode.DARKEN : i4 == 17 ? PorterDuff.Mode.LIGHTEN : i4 == 13 ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static String q(int i4) {
        return i4 == 0 ? "Clear" : i4 == 1 ? "Src" : i4 == 2 ? "Dst" : i4 == 3 ? "SrcOver" : i4 == 4 ? "DstOver" : i4 == 5 ? "SrcIn" : i4 == 6 ? "DstIn" : i4 == 7 ? "SrcOut" : i4 == 8 ? "DstOut" : i4 == 9 ? "SrcAtop" : i4 == 10 ? "DstAtop" : i4 == 11 ? "Xor" : i4 == 12 ? "Plus" : i4 == 13 ? "Modulate" : i4 == 14 ? "Screen" : i4 == 15 ? "Overlay" : i4 == 16 ? "Darken" : i4 == 17 ? "Lighten" : i4 == 18 ? "ColorDodge" : i4 == 19 ? "ColorBurn" : i4 == 20 ? "HardLight" : i4 == 21 ? "Softlight" : i4 == 22 ? "Difference" : i4 == 23 ? "Exclusion" : i4 == 24 ? "Multiply" : i4 == 25 ? "Hue" : i4 == 26 ? "Saturation" : i4 == 27 ? "Color" : i4 == 28 ? "Luminosity" : "Unknown";
    }

    public static final int r(float f4, float[] fArr, int i4) {
        float f5 = f4 >= 0.0f ? f4 : 0.0f;
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (Math.abs(f5 - f4) > 1.05E-6f) {
            f5 = Float.NaN;
        }
        fArr[i4] = f5;
        return !Float.isNaN(f5) ? 1 : 0;
    }
}
