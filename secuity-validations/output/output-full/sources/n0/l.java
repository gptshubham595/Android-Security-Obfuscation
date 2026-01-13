package n0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final long f2266b = v.c(4278190080L);

    /* renamed from: c, reason: collision with root package name */
    public static final long f2267c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f2268d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f2269e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f2270f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f2271g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f2272a;

    static {
        v.c(4282664004L);
        v.c(4287137928L);
        v.c(4291611852L);
        v.c(4294967295L);
        f2267c = v.c(4294901760L);
        v.c(4278255360L);
        f2268d = v.c(4278190335L);
        v.c(4294967040L);
        v.c(4278255615L);
        v.c(4294902015L);
        f2269e = v.b(0);
        f2270f = v.a(0.0f, 0.0f, 0.0f, 0.0f, o0.d.f2368g);
    }

    public static final long a(long j4, o0.c cVar) {
        o0.g gVarE;
        o0.c cVarF = f(j4);
        int i4 = cVarF.f2361c;
        int i5 = cVar.f2361c;
        if ((i4 | i5) < 0) {
            gVarE = o0.j.e(cVarF, cVar);
        } else {
            i.v vVar = o0.h.f2378a;
            int i6 = i4 | (i5 << 6);
            Object objB = vVar.b(i6);
            if (objB == null) {
                objB = o0.j.e(cVarF, cVar);
                vVar.g(i6, objB);
            }
            gVarE = (o0.g) objB;
        }
        return gVarE.a(j4);
    }

    public static long b(long j4, float f4) {
        return v.a(h(j4), g(j4), e(j4), f4, f(j4));
    }

    public static final boolean c(long j4, long j5) {
        return j4 == j5;
    }

    public static final float d(long j4) {
        float fL;
        float f4;
        if ((63 & j4) == 0) {
            fL = (float) a.a.L((j4 >>> 56) & 255);
            f4 = 255.0f;
        } else {
            fL = (float) a.a.L((j4 >>> 6) & 1023);
            f4 = 1023.0f;
        }
        return fL / f4;
    }

    public static final float e(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) a.a.L((j4 >>> 32) & 255)) / 255.0f;
        }
        short s4 = (short) ((j4 >>> 16) & 65535);
        int i7 = Short.MIN_VALUE & s4;
        int i8 = ((65535 & s4) >>> 10) & 31;
        int i9 = s4 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - m.f2273a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    public static final o0.c f(long j4) {
        float[] fArr = o0.d.f2362a;
        return o0.d.f2370i[(int) (j4 & 63)];
    }

    public static final float g(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) a.a.L((j4 >>> 40) & 255)) / 255.0f;
        }
        short s4 = (short) ((j4 >>> 32) & 65535);
        int i7 = Short.MIN_VALUE & s4;
        int i8 = ((65535 & s4) >>> 10) & 31;
        int i9 = s4 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - m.f2273a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    public static final float h(long j4) {
        int i4;
        int i5;
        int i6;
        if ((63 & j4) == 0) {
            return ((float) a.a.L((j4 >>> 48) & 255)) / 255.0f;
        }
        short s4 = (short) ((j4 >>> 48) & 65535);
        int i7 = Short.MIN_VALUE & s4;
        int i8 = ((65535 & s4) >>> 10) & 31;
        int i9 = s4 & 1023;
        if (i8 != 0) {
            int i10 = i9 << 13;
            if (i8 == 31) {
                i4 = 255;
                if (i10 != 0) {
                    i10 |= 4194304;
                }
            } else {
                i4 = i8 + 112;
            }
            int i11 = i4;
            i5 = i10;
            i6 = i11;
        } else {
            if (i9 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i9 + 1056964608) - m.f2273a;
                return i7 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i6 = 0;
            i5 = 0;
        }
        return Float.intBitsToFloat((i6 << 23) | (i7 << 16) | i5);
    }

    public static String i(long j4) {
        return "Color(" + h(j4) + ", " + g(j4) + ", " + e(j4) + ", " + d(j4) + ", " + f(j4).f2359a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f2272a == ((l) obj).f2272a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2272a);
    }

    public final String toString() {
        return i(this.f2272a);
    }
}
