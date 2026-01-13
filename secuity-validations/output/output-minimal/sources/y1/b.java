package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final a f6116b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final long f6117a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final long a(int i5, int i6, int i7, int i8) {
            int i9 = 262142;
            int iMin = Math.min(i7, 262142);
            int iMin2 = i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i8, 262142);
            int i10 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
            if (i10 >= 8191) {
                if (i10 < 32767) {
                    i9 = 65534;
                } else if (i10 < 65535) {
                    i9 = 32766;
                } else {
                    if (i10 >= 262143) {
                        c.j(i10);
                        throw new i3.f();
                    }
                    i9 = 8190;
                }
            }
            return c.a(Math.min(i9, i5), i6 != Integer.MAX_VALUE ? Math.min(i9, i6) : Integer.MAX_VALUE, iMin, iMin2);
        }

        public final long b(int i5, int i6, int i7, int i8) {
            int i9 = 262142;
            int iMin = Math.min(i5, 262142);
            int iMin2 = i6 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i6, 262142);
            int i10 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
            if (i10 >= 8191) {
                if (i10 < 32767) {
                    i9 = 65534;
                } else if (i10 < 65535) {
                    i9 = 32766;
                } else {
                    if (i10 >= 262143) {
                        c.j(i10);
                        throw new i3.f();
                    }
                    i9 = 8190;
                }
            }
            return c.a(iMin, iMin2, Math.min(i9, i7), i8 != Integer.MAX_VALUE ? Math.min(i9, i8) : Integer.MAX_VALUE);
        }

        public final long c(int i5, int i6) {
            if (!((i6 >= 0) & (i5 >= 0))) {
                l.a("width and height must be >= 0");
            }
            return c.g(i5, i5, i6, i6);
        }

        private a() {
        }
    }

    private /* synthetic */ b(long j5) {
        this.f6117a = j5;
    }

    public static final /* synthetic */ b a(long j5) {
        return new b(j5);
    }

    public static final long c(long j5, int i5, int i6, int i7, int i8) {
        if (!(i6 >= i5 && i8 >= i7 && i5 >= 0 && i7 >= 0)) {
            l.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return c.g(i5, i6, i7, i8);
    }

    public static /* synthetic */ long d(long j5, int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i5 = n(j5);
        }
        int i10 = i5;
        if ((i9 & 2) != 0) {
            i6 = l(j5);
        }
        int i11 = i6;
        if ((i9 & 4) != 0) {
            i7 = m(j5);
        }
        int i12 = i7;
        if ((i9 & 8) != 0) {
            i8 = k(j5);
        }
        return c(j5, i10, i11, i12, i8);
    }

    public static boolean e(long j5, Object obj) {
        return (obj instanceof b) && j5 == ((b) obj).q();
    }

    public static final boolean f(long j5, long j6) {
        return j5 == j6;
    }

    public static final boolean g(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = ((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3);
        return (((int) (j5 >> (i6 + 46))) & ((1 << (18 - i6)) - 1)) != 0;
    }

    public static final boolean h(long j5) {
        int i5 = (int) (3 & j5);
        return (((int) (j5 >> 33)) & ((1 << ((((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3)) + 13)) - 1)) != 0;
    }

    public static final boolean i(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = ((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3);
        int i7 = (1 << (18 - i6)) - 1;
        int i8 = ((int) (j5 >> (i6 + 15))) & i7;
        int i9 = ((int) (j5 >> (i6 + 46))) & i7;
        return i8 == (i9 == 0 ? Integer.MAX_VALUE : i9 - 1);
    }

    public static final boolean j(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (1 << ((((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3)) + 13)) - 1;
        int i7 = ((int) (j5 >> 2)) & i6;
        int i8 = ((int) (j5 >> 33)) & i6;
        return i7 == (i8 == 0 ? Integer.MAX_VALUE : i8 - 1);
    }

    public static final int k(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = ((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3);
        int i7 = ((int) (j5 >> (i6 + 46))) & ((1 << (18 - i6)) - 1);
        if (i7 == 0) {
            return Integer.MAX_VALUE;
        }
        return i7 - 1;
    }

    public static final int l(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = ((int) (j5 >> 33)) & ((1 << ((((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3)) + 13)) - 1);
        if (i6 == 0) {
            return Integer.MAX_VALUE;
        }
        return i6 - 1;
    }

    public static final int m(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = ((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3);
        return ((int) (j5 >> (i6 + 15))) & ((1 << (18 - i6)) - 1);
    }

    public static final int n(long j5) {
        int i5 = (int) (3 & j5);
        return ((int) (j5 >> 2)) & ((1 << ((((i5 & 1) << 1) + (((i5 & 2) >> 1) * 3)) + 13)) - 1);
    }

    public static int o(long j5) {
        return Long.hashCode(j5);
    }

    public static String p(long j5) {
        int iL = l(j5);
        String strValueOf = iL == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iL);
        int iK = k(j5);
        return "Constraints(minWidth = " + n(j5) + ", maxWidth = " + strValueOf + ", minHeight = " + m(j5) + ", maxHeight = " + (iK != Integer.MAX_VALUE ? String.valueOf(iK) : "Infinity") + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f6117a, obj);
    }

    public int hashCode() {
        return o(this.f6117a);
    }

    public final /* synthetic */ long q() {
        return this.f6117a;
    }

    public String toString() {
        return p(this.f6117a);
    }

    public static long b(long j5) {
        return j5;
    }
}
