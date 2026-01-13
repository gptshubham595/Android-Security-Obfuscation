package s;

import android.R;
import android.content.Context;
import android.os.Build;
import p0.x0;
import p0.z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class g {
    private static final int a(float f5) {
        double d5 = f5 / 100;
        return f2.a.a(x3.a.a((d5 <= 0.0031308d ? d5 * 12.92d : (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d), 0, 255);
    }

    public static final b b(Context context) {
        return Build.VERSION.SDK_INT >= 34 ? d(context) : c(h(context));
    }

    public static final b c(w wVar) {
        long jA = wVar.A();
        long jX = wVar.x();
        long jY = wVar.y();
        long jB = wVar.B();
        long jZ = wVar.z();
        long jH = wVar.H();
        long jE = wVar.E();
        long jF = wVar.F();
        long jI = wVar.I();
        long jO = wVar.O();
        long jL = wVar.L();
        long jM = wVar.M();
        long jP = wVar.P();
        long jL2 = wVar.l();
        long jP2 = wVar.p();
        long jL3 = wVar.l();
        long jP3 = wVar.p();
        long jI2 = wVar.i();
        long jN = wVar.n();
        long jP4 = wVar.p();
        long jF2 = wVar.f();
        long jM2 = wVar.m();
        long jI3 = wVar.i();
        long jA2 = wVar.a();
        long jH2 = wVar.h();
        long jL4 = wVar.l();
        return c.e(jA, jX, jY, jB, jZ, jH, jE, jF, jI, jO, jL, jM, jP, jL2, jP2, jL3, jP3, jI2, jN, wVar.A(), jP4, jF2, 0L, 0L, 0L, 0L, jM2, jI3, jA2, jH2, wVar.d(), wVar.e(), wVar.g(), wVar.b(), wVar.j(), jL4, 62914560, 0, null);
    }

    public static final b d(Context context) {
        a aVar = a.f4493a;
        long jA = aVar.a(context, R.color.system_primary_dark);
        long jA2 = aVar.a(context, R.color.system_on_primary_dark);
        long jA3 = aVar.a(context, R.color.system_primary_container_dark);
        long jA4 = aVar.a(context, R.color.system_on_primary_container_dark);
        long jA5 = aVar.a(context, R.color.system_primary_light);
        long jA6 = aVar.a(context, R.color.system_secondary_dark);
        long jA7 = aVar.a(context, R.color.system_on_secondary_dark);
        long jA8 = aVar.a(context, R.color.system_secondary_container_dark);
        long jA9 = aVar.a(context, R.color.system_on_secondary_container_dark);
        long jA10 = aVar.a(context, R.color.system_tertiary_dark);
        long jA11 = aVar.a(context, R.color.system_on_tertiary_dark);
        long jA12 = aVar.a(context, R.color.system_tertiary_container_dark);
        long jA13 = aVar.a(context, R.color.system_on_tertiary_container_dark);
        long jA14 = aVar.a(context, R.color.system_background_dark);
        long jA15 = aVar.a(context, R.color.system_on_background_dark);
        long jA16 = aVar.a(context, R.color.system_surface_dark);
        long jA17 = aVar.a(context, R.color.system_on_surface_dark);
        long jA18 = aVar.a(context, R.color.system_surface_variant_dark);
        long jA19 = aVar.a(context, R.color.system_on_surface_variant_dark);
        long jA20 = aVar.a(context, R.color.system_surface_light);
        long jA21 = aVar.a(context, R.color.system_on_surface_light);
        long jA22 = aVar.a(context, R.color.system_outline_dark);
        long jA23 = aVar.a(context, R.color.system_outline_variant_dark);
        long jA24 = aVar.a(context, R.color.system_surface_bright_dark);
        long jA25 = aVar.a(context, R.color.system_surface_dim_dark);
        return c.e(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, aVar.a(context, R.color.system_primary_dark), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, aVar.a(context, R.color.system_surface_container_dark), aVar.a(context, R.color.system_surface_container_high_dark), aVar.a(context, R.color.system_surface_container_highest_dark), aVar.a(context, R.color.system_surface_container_low_dark), aVar.a(context, R.color.system_surface_container_lowest_dark), jA25, 331350016, 0, null);
    }

    public static final b e(Context context) {
        return Build.VERSION.SDK_INT >= 34 ? g(context) : f(h(context));
    }

    public static final b f(w wVar) {
        long jZ = wVar.z();
        long jW = wVar.w();
        long jB = wVar.B();
        long jV = wVar.v();
        long jA = wVar.A();
        long jG = wVar.G();
        long jD = wVar.D();
        long jI = wVar.I();
        long jC = wVar.C();
        long jN = wVar.N();
        long jK = wVar.K();
        long jP = wVar.P();
        long J = wVar.J();
        long jU = wVar.u();
        long jB2 = wVar.b();
        long jU2 = wVar.u();
        long jB3 = wVar.b();
        long jP2 = wVar.p();
        long jI2 = wVar.i();
        long jF = wVar.f();
        long jS = wVar.s();
        long jK2 = wVar.k();
        long jN2 = wVar.n();
        long jA2 = wVar.a();
        long jU3 = wVar.u();
        long jO = wVar.o();
        return c.h(jZ, jW, jB, jV, jA, jG, jD, jI, jC, jN, jK, jP, J, jU, jB2, jU2, jB3, jP2, jI2, wVar.z(), jF, jS, 0L, 0L, 0L, 0L, jK2, jN2, jA2, jU3, wVar.r(), wVar.q(), wVar.p(), wVar.t(), wVar.c(), jO, 62914560, 0, null);
    }

    public static final b g(Context context) {
        a aVar = a.f4493a;
        long jA = aVar.a(context, R.color.system_primary_light);
        long jA2 = aVar.a(context, R.color.system_on_primary_light);
        long jA3 = aVar.a(context, R.color.system_primary_container_light);
        long jA4 = aVar.a(context, R.color.system_on_primary_container_light);
        long jA5 = aVar.a(context, R.color.system_primary_dark);
        long jA6 = aVar.a(context, R.color.system_secondary_light);
        long jA7 = aVar.a(context, R.color.system_on_secondary_light);
        long jA8 = aVar.a(context, R.color.system_secondary_container_light);
        long jA9 = aVar.a(context, R.color.system_on_secondary_container_light);
        long jA10 = aVar.a(context, R.color.system_tertiary_light);
        long jA11 = aVar.a(context, R.color.system_on_tertiary_light);
        long jA12 = aVar.a(context, R.color.system_tertiary_container_light);
        long jA13 = aVar.a(context, R.color.system_on_tertiary_container_light);
        long jA14 = aVar.a(context, R.color.system_background_light);
        long jA15 = aVar.a(context, R.color.system_on_background_light);
        long jA16 = aVar.a(context, R.color.system_surface_light);
        long jA17 = aVar.a(context, R.color.system_on_surface_light);
        long jA18 = aVar.a(context, R.color.system_surface_variant_light);
        long jA19 = aVar.a(context, R.color.system_on_surface_variant_light);
        long jA20 = aVar.a(context, R.color.system_surface_dark);
        long jA21 = aVar.a(context, R.color.system_on_surface_dark);
        long jA22 = aVar.a(context, R.color.system_outline_light);
        long jA23 = aVar.a(context, R.color.system_outline_variant_light);
        long jA24 = aVar.a(context, R.color.system_surface_bright_light);
        long jA25 = aVar.a(context, R.color.system_surface_dim_light);
        return c.h(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, aVar.a(context, R.color.system_primary_light), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, aVar.a(context, R.color.system_surface_container_light), aVar.a(context, R.color.system_surface_container_high_light), aVar.a(context, R.color.system_surface_container_highest_light), aVar.a(context, R.color.system_surface_container_low_light), aVar.a(context, R.color.system_surface_container_lowest_light), jA25, 331350016, 0, null);
    }

    public static final w h(Context context) {
        a aVar = a.f4493a;
        return new w(aVar.a(context, R.color.system_neutral1_0), aVar.a(context, R.color.system_neutral1_10), j(aVar.a(context, R.color.system_neutral1_600), 98.0f), j(aVar.a(context, R.color.system_neutral1_600), 96.0f), aVar.a(context, R.color.system_neutral1_50), j(aVar.a(context, R.color.system_neutral1_600), 94.0f), j(aVar.a(context, R.color.system_neutral1_600), 92.0f), aVar.a(context, R.color.system_neutral1_100), j(aVar.a(context, R.color.system_neutral1_600), 87.0f), aVar.a(context, R.color.system_neutral1_200), aVar.a(context, R.color.system_neutral1_300), aVar.a(context, R.color.system_neutral1_400), aVar.a(context, R.color.system_neutral1_500), aVar.a(context, R.color.system_neutral1_600), aVar.a(context, R.color.system_neutral1_700), j(aVar.a(context, R.color.system_neutral1_600), 24.0f), j(aVar.a(context, R.color.system_neutral1_600), 22.0f), aVar.a(context, R.color.system_neutral1_800), j(aVar.a(context, R.color.system_neutral1_600), 17.0f), j(aVar.a(context, R.color.system_neutral1_600), 12.0f), aVar.a(context, R.color.system_neutral1_900), j(aVar.a(context, R.color.system_neutral1_600), 6.0f), j(aVar.a(context, R.color.system_neutral1_600), 4.0f), aVar.a(context, R.color.system_neutral1_1000), aVar.a(context, R.color.system_neutral2_0), aVar.a(context, R.color.system_neutral2_10), j(aVar.a(context, R.color.system_neutral2_600), 98.0f), j(aVar.a(context, R.color.system_neutral2_600), 96.0f), aVar.a(context, R.color.system_neutral2_50), j(aVar.a(context, R.color.system_neutral2_600), 94.0f), j(aVar.a(context, R.color.system_neutral2_600), 92.0f), aVar.a(context, R.color.system_neutral2_100), j(aVar.a(context, R.color.system_neutral2_600), 87.0f), aVar.a(context, R.color.system_neutral2_200), aVar.a(context, R.color.system_neutral2_300), aVar.a(context, R.color.system_neutral2_400), aVar.a(context, R.color.system_neutral2_500), aVar.a(context, R.color.system_neutral2_600), aVar.a(context, R.color.system_neutral2_700), j(aVar.a(context, R.color.system_neutral2_600), 24.0f), j(aVar.a(context, R.color.system_neutral2_600), 22.0f), aVar.a(context, R.color.system_neutral2_800), j(aVar.a(context, R.color.system_neutral2_600), 17.0f), j(aVar.a(context, R.color.system_neutral2_600), 12.0f), aVar.a(context, R.color.system_neutral2_900), j(aVar.a(context, R.color.system_neutral2_600), 6.0f), j(aVar.a(context, R.color.system_neutral2_600), 4.0f), aVar.a(context, R.color.system_neutral2_1000), aVar.a(context, R.color.system_accent1_0), aVar.a(context, R.color.system_accent1_10), aVar.a(context, R.color.system_accent1_50), aVar.a(context, R.color.system_accent1_100), aVar.a(context, R.color.system_accent1_200), aVar.a(context, R.color.system_accent1_300), aVar.a(context, R.color.system_accent1_400), aVar.a(context, R.color.system_accent1_500), aVar.a(context, R.color.system_accent1_600), aVar.a(context, R.color.system_accent1_700), aVar.a(context, R.color.system_accent1_800), aVar.a(context, R.color.system_accent1_900), aVar.a(context, R.color.system_accent1_1000), aVar.a(context, R.color.system_accent2_0), aVar.a(context, R.color.system_accent2_10), aVar.a(context, R.color.system_accent2_50), aVar.a(context, R.color.system_accent2_100), aVar.a(context, R.color.system_accent2_200), aVar.a(context, R.color.system_accent2_300), aVar.a(context, R.color.system_accent2_400), aVar.a(context, R.color.system_accent2_500), aVar.a(context, R.color.system_accent2_600), aVar.a(context, R.color.system_accent2_700), aVar.a(context, R.color.system_accent2_800), aVar.a(context, R.color.system_accent2_900), aVar.a(context, R.color.system_accent2_1000), aVar.a(context, R.color.system_accent3_0), aVar.a(context, R.color.system_accent3_10), aVar.a(context, R.color.system_accent3_50), aVar.a(context, R.color.system_accent3_100), aVar.a(context, R.color.system_accent3_200), aVar.a(context, R.color.system_accent3_300), aVar.a(context, R.color.system_accent3_400), aVar.a(context, R.color.system_accent3_500), aVar.a(context, R.color.system_accent3_600), aVar.a(context, R.color.system_accent3_700), aVar.a(context, R.color.system_accent3_800), aVar.a(context, R.color.system_accent3_900), aVar.a(context, R.color.system_accent3_1000), null);
    }

    private static final float i(float f5) {
        float f6 = f5 * f5 * f5;
        return f6 > 0.008856452f ? f6 : ((116 * f5) - 16) / 903.2963f;
    }

    public static final long j(long j5, float f5) {
        double d5 = f5;
        if ((d5 < 1.0E-4d) || (d5 > 99.9999d)) {
            int iA = a(100 * i((f5 + 16) / 116));
            return z0.f(iA, iA, iA, 0, 8, null);
        }
        q0.k kVar = q0.k.f4196a;
        long jH = x0.h(j5, kVar.m());
        return x0.h(z0.e(f5, x0.p(jH), x0.n(jH), 0.0f, kVar.m(), 8, null), kVar.q());
    }
}
