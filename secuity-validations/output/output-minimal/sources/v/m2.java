package v;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class m2 {

    /* renamed from: a, reason: collision with root package name */
    private final List f5385a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5386b;

    /* renamed from: c, reason: collision with root package name */
    private int f5387c;

    /* renamed from: d, reason: collision with root package name */
    private final List f5388d;

    /* renamed from: e, reason: collision with root package name */
    private final i.d0 f5389e;

    /* renamed from: f, reason: collision with root package name */
    private final i3.g f5390f;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a implements u3.a {
        a() {
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            return x.b.b(c());
        }

        public final i.m0 c() {
            i.m0 m0VarM = v.M(m2.this.b().size());
            m2 m2Var = m2.this;
            int size = m2Var.b().size();
            for (int i5 = 0; i5 < size; i5++) {
                i1 i1Var = (i1) m2Var.b().get(i5);
                x.b.a(m0VarM, v.E(i1Var), i1Var);
            }
            return m0VarM;
        }
    }

    public m2(List list, int i5) {
        this.f5385a = list;
        this.f5386b = i5;
        if (!(i5 >= 0)) {
            o2.a("Invalid start index");
        }
        this.f5388d = new ArrayList();
        i.d0 d0Var = new i.d0(0, 1, null);
        int size = list.size();
        int iC = 0;
        for (int i6 = 0; i6 < size; i6++) {
            i1 i1Var = (i1) this.f5385a.get(i6);
            d0Var.q(i1Var.b(), new a1(i6, iC, i1Var.c()));
            iC += i1Var.c();
        }
        this.f5389e = d0Var;
        this.f5390f = i3.h.b(new a());
    }

    public final int a() {
        return this.f5387c;
    }

    public final List b() {
        return this.f5385a;
    }

    public final i.m0 c() {
        return ((x.b) this.f5390f.getValue()).o();
    }

    public final i1 d(int i5, Object obj) {
        return (i1) x.b.k(c(), obj != null ? new h1(Integer.valueOf(i5), obj) : Integer.valueOf(i5));
    }

    public final int e() {
        return this.f5386b;
    }

    public final List f() {
        return this.f5388d;
    }

    public final int g(i1 i1Var) {
        a1 a1Var = (a1) this.f5389e.b(i1Var.b());
        if (a1Var != null) {
            return a1Var.b();
        }
        return -1;
    }

    public final boolean h(i1 i1Var) {
        return this.f5388d.add(i1Var);
    }

    public final void i(i1 i1Var, int i5) {
        this.f5389e.q(i1Var.b(), new a1(-1, i5, 0));
    }

    public final void j(int i5, int i6, int i7) {
        char c5;
        long j5;
        char c6;
        long j6;
        char c7 = 7;
        long j7 = -9187201950435737472L;
        if (i5 > i6) {
            i.d0 d0Var = this.f5389e;
            Object[] objArr = d0Var.f2596c;
            long[] jArr = d0Var.f2594a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << c7) & j8 & j7) != j7) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j8 & 255) < 128) {
                            c6 = c7;
                            a1 a1Var = (a1) objArr[(i8 << 3) + i10];
                            j6 = j7;
                            int iB = a1Var.b();
                            if (i5 <= iB && iB < i5 + i7) {
                                a1Var.e((iB - i5) + i6);
                            } else if (i6 <= iB && iB < i5) {
                                a1Var.e(iB + i7);
                            }
                        } else {
                            c6 = c7;
                            j6 = j7;
                        }
                        j8 >>= 8;
                        i10++;
                        c7 = c6;
                        j7 = j6;
                    }
                    c5 = c7;
                    j5 = j7;
                    if (i9 != 8) {
                        return;
                    }
                } else {
                    c5 = c7;
                    j5 = j7;
                }
                if (i8 == length) {
                    return;
                }
                i8++;
                c7 = c5;
                j7 = j5;
            }
        } else {
            if (i6 <= i5) {
                return;
            }
            i.d0 d0Var2 = this.f5389e;
            Object[] objArr2 = d0Var2.f2596c;
            long[] jArr2 = d0Var2.f2594a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j9 = jArr2[i11];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length2)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j9 & 255) < 128) {
                            a1 a1Var2 = (a1) objArr2[(i11 << 3) + i13];
                            int iB2 = a1Var2.b();
                            if (i5 <= iB2 && iB2 < i5 + i7) {
                                a1Var2.e((iB2 - i5) + i6);
                            } else if (i5 + 1 <= iB2 && iB2 < i6) {
                                a1Var2.e(iB2 - i7);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i12 != 8) {
                        return;
                    }
                }
                if (i11 == length2) {
                    return;
                } else {
                    i11++;
                }
            }
        }
    }

    public final void k(int i5, int i6) {
        char c5;
        long j5;
        char c6;
        long j6;
        char c7 = 7;
        long j7 = -9187201950435737472L;
        if (i5 > i6) {
            i.d0 d0Var = this.f5389e;
            Object[] objArr = d0Var.f2596c;
            long[] jArr = d0Var.f2594a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                long j8 = jArr[i7];
                if ((((~j8) << c7) & j8 & j7) != j7) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j8 & 255) < 128) {
                            c6 = c7;
                            a1 a1Var = (a1) objArr[(i7 << 3) + i9];
                            j6 = j7;
                            int iC = a1Var.c();
                            if (iC == i5) {
                                a1Var.f(i6);
                            } else if (i6 <= iC && iC < i5) {
                                a1Var.f(iC + 1);
                            }
                        } else {
                            c6 = c7;
                            j6 = j7;
                        }
                        j8 >>= 8;
                        i9++;
                        c7 = c6;
                        j7 = j6;
                    }
                    c5 = c7;
                    j5 = j7;
                    if (i8 != 8) {
                        return;
                    }
                } else {
                    c5 = c7;
                    j5 = j7;
                }
                if (i7 == length) {
                    return;
                }
                i7++;
                c7 = c5;
                j7 = j5;
            }
        } else {
            if (i6 <= i5) {
                return;
            }
            i.d0 d0Var2 = this.f5389e;
            Object[] objArr2 = d0Var2.f2596c;
            long[] jArr2 = d0Var2.f2594a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j9 = jArr2[i10];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j9 & 255) < 128) {
                            a1 a1Var2 = (a1) objArr2[(i10 << 3) + i12];
                            int iC2 = a1Var2.c();
                            if (iC2 == i5) {
                                a1Var2.f(i6);
                            } else if (i5 + 1 <= iC2 && iC2 < i6) {
                                a1Var2.f(iC2 - 1);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 == length2) {
                    return;
                } else {
                    i10++;
                }
            }
        }
    }

    public final void l(int i5) {
        this.f5387c = i5;
    }

    public final int m(i1 i1Var) {
        a1 a1Var = (a1) this.f5389e.b(i1Var.b());
        if (a1Var != null) {
            return a1Var.c();
        }
        return -1;
    }

    public final boolean n(int i5, int i6) {
        int iB;
        a1 a1Var = (a1) this.f5389e.b(i5);
        if (a1Var == null) {
            return false;
        }
        int iB2 = a1Var.b();
        int iA = i6 - a1Var.a();
        a1Var.d(i6);
        if (iA == 0) {
            return true;
        }
        i.d0 d0Var = this.f5389e;
        Object[] objArr = d0Var.f2596c;
        long[] jArr = d0Var.f2594a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i7 = 0;
        while (true) {
            long j5 = jArr[i7];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j5) < 128) {
                        a1 a1Var2 = (a1) objArr[(i7 << 3) + i9];
                        if (a1Var2.b() >= iB2 && !v3.n.a(a1Var2, a1Var) && (iB = a1Var2.b() + iA) >= 0) {
                            a1Var2.e(iB);
                        }
                    }
                    j5 >>= 8;
                }
                if (i8 != 8) {
                    return true;
                }
            }
            if (i7 == length) {
                return true;
            }
            i7++;
        }
    }

    public final int o(i1 i1Var) {
        a1 a1Var = (a1) this.f5389e.b(i1Var.b());
        return a1Var != null ? a1Var.a() : i1Var.c();
    }
}
