package o;

import android.R;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import n0.v;
import o1.f;
import o1.m;
import p3.g;
import s.c0;
import v.f2;
import v0.j;
import w1.k;
import w1.l;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d {
    public static s3.d A(int i4, int i5) {
        if (i5 > Integer.MIN_VALUE) {
            return new s3.d(i4, i5 - 1, 1);
        }
        s3.d dVar = s3.d.f2878g;
        return s3.d.f2878g;
    }

    public static final long a(int i4) {
        long j4 = (i4 << 32) | (0 & 4294967295L);
        int i5 = u0.a.f3070o;
        return j4;
    }

    public static final int e(float f4) {
        return Math.round((float) Math.ceil(f4));
    }

    public static final boolean f(j jVar) {
        return !jVar.f3490h && jVar.f3486d;
    }

    public static final boolean g(j jVar) {
        return jVar.f3490h && !jVar.f3486d;
    }

    public static void h(int i4) {
        if (2 > i4 || i4 >= 37) {
            throw new IllegalArgumentException("radix " + i4 + " was not in valid range " + new s3.d(2, 36, 1));
        }
    }

    public static double i(double d5, double d6, double d7) {
        if (d6 <= d7) {
            return d5 < d6 ? d6 : d5 > d7 ? d7 : d5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d7 + " is less than minimum " + d6 + '.');
    }

    public static int j(int i4, int i5, int i6) {
        if (i5 <= i6) {
            return i4 < i5 ? i5 : i4 > i6 ? i6 : i4;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i6 + " is less than minimum " + i5 + '.');
    }

    public static final f k(Context context) {
        a2.b bVar = new a2.b(19);
        context.getApplicationContext();
        return new f(bVar, new o1.a(Build.VERSION.SDK_INT >= 31 ? m.f2435a.a(context) : 0));
    }

    public static final c0 l(Context context) {
        s.a aVar = s.a.f2657a;
        aVar.a(context, R.color.system_neutral1_0);
        aVar.a(context, R.color.system_neutral1_10);
        y(aVar.a(context, R.color.system_neutral1_600), 98.0f);
        y(aVar.a(context, R.color.system_neutral1_600), 96.0f);
        aVar.a(context, R.color.system_neutral1_50);
        y(aVar.a(context, R.color.system_neutral1_600), 94.0f);
        y(aVar.a(context, R.color.system_neutral1_600), 92.0f);
        aVar.a(context, R.color.system_neutral1_100);
        y(aVar.a(context, R.color.system_neutral1_600), 87.0f);
        aVar.a(context, R.color.system_neutral1_200);
        aVar.a(context, R.color.system_neutral1_300);
        aVar.a(context, R.color.system_neutral1_400);
        aVar.a(context, R.color.system_neutral1_500);
        aVar.a(context, R.color.system_neutral1_600);
        aVar.a(context, R.color.system_neutral1_700);
        y(aVar.a(context, R.color.system_neutral1_600), 24.0f);
        y(aVar.a(context, R.color.system_neutral1_600), 22.0f);
        aVar.a(context, R.color.system_neutral1_800);
        y(aVar.a(context, R.color.system_neutral1_600), 17.0f);
        y(aVar.a(context, R.color.system_neutral1_600), 12.0f);
        aVar.a(context, R.color.system_neutral1_900);
        y(aVar.a(context, R.color.system_neutral1_600), 6.0f);
        y(aVar.a(context, R.color.system_neutral1_600), 4.0f);
        aVar.a(context, R.color.system_neutral1_1000);
        long jA = aVar.a(context, R.color.system_neutral2_0);
        aVar.a(context, R.color.system_neutral2_10);
        long jY = y(aVar.a(context, R.color.system_neutral2_600), 98.0f);
        long jY2 = y(aVar.a(context, R.color.system_neutral2_600), 96.0f);
        long jA2 = aVar.a(context, R.color.system_neutral2_50);
        long jY3 = y(aVar.a(context, R.color.system_neutral2_600), 94.0f);
        long jY4 = y(aVar.a(context, R.color.system_neutral2_600), 92.0f);
        long jA3 = aVar.a(context, R.color.system_neutral2_100);
        long jY5 = y(aVar.a(context, R.color.system_neutral2_600), 87.0f);
        long jA4 = aVar.a(context, R.color.system_neutral2_200);
        aVar.a(context, R.color.system_neutral2_300);
        long jA5 = aVar.a(context, R.color.system_neutral2_400);
        long jA6 = aVar.a(context, R.color.system_neutral2_500);
        aVar.a(context, R.color.system_neutral2_600);
        long jA7 = aVar.a(context, R.color.system_neutral2_700);
        long jY6 = y(aVar.a(context, R.color.system_neutral2_600), 24.0f);
        long jY7 = y(aVar.a(context, R.color.system_neutral2_600), 22.0f);
        long jA8 = aVar.a(context, R.color.system_neutral2_800);
        long jY8 = y(aVar.a(context, R.color.system_neutral2_600), 17.0f);
        long jY9 = y(aVar.a(context, R.color.system_neutral2_600), 12.0f);
        long jA9 = aVar.a(context, R.color.system_neutral2_900);
        long jY10 = y(aVar.a(context, R.color.system_neutral2_600), 6.0f);
        long jY11 = y(aVar.a(context, R.color.system_neutral2_600), 4.0f);
        long jA10 = aVar.a(context, R.color.system_neutral2_1000);
        long jA11 = aVar.a(context, R.color.system_accent1_0);
        aVar.a(context, R.color.system_accent1_10);
        aVar.a(context, R.color.system_accent1_50);
        long jA12 = aVar.a(context, R.color.system_accent1_100);
        long jA13 = aVar.a(context, R.color.system_accent1_200);
        aVar.a(context, R.color.system_accent1_300);
        aVar.a(context, R.color.system_accent1_400);
        aVar.a(context, R.color.system_accent1_500);
        long jA14 = aVar.a(context, R.color.system_accent1_600);
        long jA15 = aVar.a(context, R.color.system_accent1_700);
        long jA16 = aVar.a(context, R.color.system_accent1_800);
        long jA17 = aVar.a(context, R.color.system_accent1_900);
        aVar.a(context, R.color.system_accent1_1000);
        long jA18 = aVar.a(context, R.color.system_accent2_0);
        aVar.a(context, R.color.system_accent2_10);
        aVar.a(context, R.color.system_accent2_50);
        long jA19 = aVar.a(context, R.color.system_accent2_100);
        long jA20 = aVar.a(context, R.color.system_accent2_200);
        aVar.a(context, R.color.system_accent2_300);
        aVar.a(context, R.color.system_accent2_400);
        aVar.a(context, R.color.system_accent2_500);
        long jA21 = aVar.a(context, R.color.system_accent2_600);
        long jA22 = aVar.a(context, R.color.system_accent2_700);
        long jA23 = aVar.a(context, R.color.system_accent2_800);
        long jA24 = aVar.a(context, R.color.system_accent2_900);
        aVar.a(context, R.color.system_accent2_1000);
        long jA25 = aVar.a(context, R.color.system_accent3_0);
        aVar.a(context, R.color.system_accent3_10);
        aVar.a(context, R.color.system_accent3_50);
        long jA26 = aVar.a(context, R.color.system_accent3_100);
        long jA27 = aVar.a(context, R.color.system_accent3_200);
        aVar.a(context, R.color.system_accent3_300);
        aVar.a(context, R.color.system_accent3_400);
        aVar.a(context, R.color.system_accent3_500);
        long jA28 = aVar.a(context, R.color.system_accent3_600);
        long jA29 = aVar.a(context, R.color.system_accent3_700);
        long jA30 = aVar.a(context, R.color.system_accent3_800);
        long jA31 = aVar.a(context, R.color.system_accent3_900);
        aVar.a(context, R.color.system_accent3_1000);
        return new c0(jA, jY, jY2, jA2, jY3, jY4, jA3, jY5, jA4, jA5, jA6, jA7, jY6, jY7, jA8, jY8, jY9, jA9, jY10, jY11, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, jA20, jA21, jA22, jA23, jA24, jA25, jA26, jA27, jA28, jA29, jA30, jA31);
    }

    public static final boolean m(long j4, long j5) {
        return j4 == j5;
    }

    public static final float n(float f4) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f4) & 8589934591L) / 3)) + 709952852);
        float f5 = fIntBitsToFloat - ((fIntBitsToFloat - (f4 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f5 - ((f5 - (f4 / (f5 * f5))) * 0.33333334f);
    }

    public static long o(int i4, int i5, int i6, int i7) {
        int i8 = 262142;
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int i9 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i9 >= 8191) {
            if (i9 < 32767) {
                i8 = 65534;
            } else if (i9 < 65535) {
                i8 = 32766;
            } else {
                if (i9 >= 262143) {
                    w1.b.h(i9);
                    throw new d3.d();
                }
                i8 = 8190;
            }
        }
        return w1.b.a(iMin, iMin2, Math.min(i8, i6), i7 != Integer.MAX_VALUE ? Math.min(i8, i7) : Integer.MAX_VALUE);
    }

    public static final Bundle p(Bundle bundle, String str) {
        g.e(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        throw new IllegalArgumentException("No valid saved state was found for the key '" + str + "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly.");
    }

    public static final long q(double d5) {
        return t(4294967296L, (float) d5);
    }

    public static final long r(int i4) {
        return t(4294967296L, i4);
    }

    public static boolean s(char c4) {
        return Character.isWhitespace(c4) || Character.isSpaceChar(c4);
    }

    public static final long t(long j4, float f4) {
        long jFloatToRawIntBits = j4 | (Float.floatToRawIntBits(f4) & 4294967295L);
        l[] lVarArr = k.f3643b;
        return jFloatToRawIntBits;
    }

    public static final void u(f2 f2Var, v.c cVar, int i4) {
        while (true) {
            int i5 = f2Var.f3218v;
            if (i4 > i5 && i4 < f2Var.f3217u) {
                return;
            }
            if (i5 == 0 && i4 == 0) {
                return;
            }
            f2Var.L();
            if (f2Var.x(f2Var.f3218v)) {
                cVar.e();
            }
            f2Var.j();
        }
    }

    public static final long x(long j4) {
        return (Math.round(Float.intBitsToFloat((int) (j4 & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j4 >> 32))) << 32);
    }

    public static final long y(long j4, float f4) {
        double d5 = f4;
        int i4 = 0;
        if (!(d5 < 1.0E-4d) && !(d5 > 99.9999d)) {
            o0.k kVar = o0.d.f2367f;
            long jA = n0.l.a(j4, kVar);
            return n0.l.a(v.a(f4, n0.l.g(jA), n0.l.e(jA), 1.0f, kVar), o0.d.f2366e);
        }
        float f5 = 100;
        float f6 = 16;
        float f7 = 116;
        float f8 = (f4 + f6) / f7;
        float f9 = f8 * f8 * f8;
        if (f9 <= 0.008856452f) {
            f9 = ((f7 * f8) - f6) / 903.2963f;
        }
        double d6 = (f9 * f5) / f5;
        double dPow = (d6 <= 0.0031308d ? d6 * 12.92d : (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
        if (Double.isNaN(dPow)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        int iRound = dPow > 2.147483647E9d ? Integer.MAX_VALUE : dPow < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(dPow);
        if (iRound >= 0) {
            i4 = 255;
            if (iRound <= 255) {
                i4 = iRound;
            }
        }
        return v.d(i4, i4, i4);
    }

    public static s3.b z(s3.d dVar) {
        g.e(dVar, "<this>");
        return new s3.b(dVar.f2871d, dVar.f2872e, dVar.f2873f > 0 ? 2 : -2);
    }

    public abstract boolean b(z1.g gVar, z1.c cVar);

    public abstract boolean c(z1.g gVar, Object obj, Object obj2);

    public abstract boolean d(z1.g gVar, z1.f fVar, z1.f fVar2);

    public abstract void v(z1.f fVar, z1.f fVar2);

    public abstract void w(z1.f fVar, Thread thread);
}
