package y3;

import v3.n;
import y3.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i extends h {
    public static double c(double d5, double d6) {
        return d5 < d6 ? d6 : d5;
    }

    public static float d(float f5, float f6) {
        return f5 < f6 ? f6 : f5;
    }

    public static int e(int i5, int i6) {
        return i5 < i6 ? i6 : i5;
    }

    public static long f(long j5, long j6) {
        return j5 < j6 ? j6 : j5;
    }

    public static float g(float f5, float f6) {
        return f5 > f6 ? f6 : f5;
    }

    public static int h(int i5, int i6) {
        return i5 > i6 ? i6 : i5;
    }

    public static long i(long j5, long j6) {
        return j5 > j6 ? j6 : j5;
    }

    public static double j(double d5, double d6, double d7) {
        if (d6 <= d7) {
            return d5 < d6 ? d6 : d5 > d7 ? d7 : d5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d7 + " is less than minimum " + d6 + '.');
    }

    public static float k(float f5, float f6, float f7) {
        if (f6 <= f7) {
            return f5 < f6 ? f6 : f5 > f7 ? f7 : f5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f7 + " is less than minimum " + f6 + '.');
    }

    public static int l(int i5, int i6, int i7) {
        if (i6 <= i7) {
            return i5 < i6 ? i6 : i5 > i7 ? i7 : i5;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i7 + " is less than minimum " + i6 + '.');
    }

    public static d m(int i5, int i6) {
        return d.f6204p.a(i5, i6, -1);
    }

    public static d n(d dVar, int i5) {
        n.e(dVar, "<this>");
        h.a(i5 > 0, Integer.valueOf(i5));
        d.a aVar = d.f6204p;
        int iD = dVar.d();
        int iH = dVar.h();
        if (dVar.i() <= 0) {
            i5 = -i5;
        }
        return aVar.a(iD, iH, i5);
    }

    public static f o(int i5, int i6) {
        return i6 <= Integer.MIN_VALUE ? f.f6212q.a() : new f(i5, i6 - 1);
    }
}
