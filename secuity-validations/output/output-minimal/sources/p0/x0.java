package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: b, reason: collision with root package name */
    public static final a f4075b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final long f4076c = z0.d(4278190080L);

    /* renamed from: d, reason: collision with root package name */
    private static final long f4077d = z0.d(4282664004L);

    /* renamed from: e, reason: collision with root package name */
    private static final long f4078e = z0.d(4287137928L);

    /* renamed from: f, reason: collision with root package name */
    private static final long f4079f = z0.d(4291611852L);

    /* renamed from: g, reason: collision with root package name */
    private static final long f4080g = z0.d(4294967295L);

    /* renamed from: h, reason: collision with root package name */
    private static final long f4081h = z0.d(4294901760L);

    /* renamed from: i, reason: collision with root package name */
    private static final long f4082i = z0.d(4278255360L);

    /* renamed from: j, reason: collision with root package name */
    private static final long f4083j = z0.d(4278190335L);

    /* renamed from: k, reason: collision with root package name */
    private static final long f4084k = z0.d(4294967040L);

    /* renamed from: l, reason: collision with root package name */
    private static final long f4085l = z0.d(4278255615L);

    /* renamed from: m, reason: collision with root package name */
    private static final long f4086m = z0.d(4294902015L);

    /* renamed from: n, reason: collision with root package name */
    private static final long f4087n = z0.b(0);

    /* renamed from: o, reason: collision with root package name */
    private static final long f4088o = z0.a(0.0f, 0.0f, 0.0f, 0.0f, q0.k.f4196a.s());

    /* renamed from: a, reason: collision with root package name */
    private final long f4089a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a() {
            return x0.f4076c;
        }

        public final long b() {
            return x0.f4083j;
        }

        public final long c() {
            return x0.f4081h;
        }

        public final long d() {
            return x0.f4087n;
        }

        public final long e() {
            return x0.f4088o;
        }

        private a() {
        }
    }

    private /* synthetic */ x0(long j5) {
        this.f4089a = j5;
    }

    public static final /* synthetic */ x0 f(long j5) {
        return new x0(j5);
    }

    public static final long h(long j5, q0.c cVar) {
        return q0.d.i(o(j5), cVar, 0, 2, null).a(j5);
    }

    public static final long i(long j5, float f5, float f6, float f7, float f8) {
        return z0.a(f6, f7, f8, f5, o(j5));
    }

    public static /* synthetic */ long j(long j5, float f5, float f6, float f7, float f8, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            f5 = m(j5);
        }
        float f9 = f5;
        if ((i5 & 2) != 0) {
            f6 = q(j5);
        }
        float f10 = f6;
        if ((i5 & 4) != 0) {
            f7 = p(j5);
        }
        float f11 = f7;
        if ((i5 & 8) != 0) {
            f8 = n(j5);
        }
        return i(j5, f9, f10, f11, f8);
    }

    public static boolean k(long j5, Object obj) {
        return (obj instanceof x0) && j5 == ((x0) obj).t();
    }

    public static final boolean l(long j5, long j6) {
        return i3.u.b(j5, j6);
    }

    public static final float m(long j5) {
        float fA;
        float f5;
        if (i3.u.a(63 & j5) == 0) {
            fA = (float) i3.z.a(i3.u.a(i3.u.a(j5 >>> 56) & 255));
            f5 = 255.0f;
        } else {
            fA = (float) i3.z.a(i3.u.a(i3.u.a(j5 >>> 6) & 1023));
            f5 = 1023.0f;
        }
        return fA / f5;
    }

    public static final float n(long j5) {
        int i5;
        int i6;
        int i7;
        if (i3.u.a(63 & j5) == 0) {
            return ((float) i3.z.a(i3.u.a(i3.u.a(j5 >>> 32) & 255))) / 255.0f;
        }
        short sA = (short) i3.u.a(i3.u.a(j5 >>> 16) & 65535);
        int i8 = Short.MIN_VALUE & sA;
        int i9 = ((65535 & sA) >>> 10) & 31;
        int i10 = sA & 1023;
        if (i9 != 0) {
            int i11 = i10 << 13;
            if (i9 == 31) {
                i5 = 255;
                if (i11 != 0) {
                    i11 |= 4194304;
                }
            } else {
                i5 = i9 + 112;
            }
            int i12 = i5;
            i6 = i11;
            i7 = i12;
        } else {
            if (i10 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i10 + 1056964608) - c1.f4007a;
                return i8 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i7 = 0;
            i6 = 0;
        }
        return Float.intBitsToFloat((i7 << 23) | (i8 << 16) | i6);
    }

    public static final q0.c o(long j5) {
        q0.k kVar = q0.k.f4196a;
        return kVar.n()[(int) i3.u.a(j5 & 63)];
    }

    public static final float p(long j5) {
        int i5;
        int i6;
        int i7;
        if (i3.u.a(63 & j5) == 0) {
            return ((float) i3.z.a(i3.u.a(i3.u.a(j5 >>> 40) & 255))) / 255.0f;
        }
        short sA = (short) i3.u.a(i3.u.a(j5 >>> 32) & 65535);
        int i8 = Short.MIN_VALUE & sA;
        int i9 = ((65535 & sA) >>> 10) & 31;
        int i10 = sA & 1023;
        if (i9 != 0) {
            int i11 = i10 << 13;
            if (i9 == 31) {
                i5 = 255;
                if (i11 != 0) {
                    i11 |= 4194304;
                }
            } else {
                i5 = i9 + 112;
            }
            int i12 = i5;
            i6 = i11;
            i7 = i12;
        } else {
            if (i10 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i10 + 1056964608) - c1.f4007a;
                return i8 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i7 = 0;
            i6 = 0;
        }
        return Float.intBitsToFloat((i7 << 23) | (i8 << 16) | i6);
    }

    public static final float q(long j5) {
        int i5;
        int i6;
        int i7;
        if (i3.u.a(63 & j5) == 0) {
            return ((float) i3.z.a(i3.u.a(i3.u.a(j5 >>> 48) & 255))) / 255.0f;
        }
        short sA = (short) i3.u.a(i3.u.a(j5 >>> 48) & 65535);
        int i8 = Short.MIN_VALUE & sA;
        int i9 = ((65535 & sA) >>> 10) & 31;
        int i10 = sA & 1023;
        if (i9 != 0) {
            int i11 = i10 << 13;
            if (i9 == 31) {
                i5 = 255;
                if (i11 != 0) {
                    i11 |= 4194304;
                }
            } else {
                i5 = i9 + 112;
            }
            int i12 = i5;
            i6 = i11;
            i7 = i12;
        } else {
            if (i10 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i10 + 1056964608) - c1.f4007a;
                return i8 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i7 = 0;
            i6 = 0;
        }
        return Float.intBitsToFloat((i7 << 23) | (i8 << 16) | i6);
    }

    public static int r(long j5) {
        return i3.u.c(j5);
    }

    public static String s(long j5) {
        return "Color(" + q(j5) + ", " + p(j5) + ", " + n(j5) + ", " + m(j5) + ", " + o(j5).f() + ')';
    }

    public boolean equals(Object obj) {
        return k(this.f4089a, obj);
    }

    public int hashCode() {
        return r(this.f4089a);
    }

    public final /* synthetic */ long t() {
        return this.f4089a;
    }

    public String toString() {
        return s(this.f4089a);
    }

    public static long g(long j5) {
        return j5;
    }
}
