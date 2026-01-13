package f0;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p implements Iterable, w3.a {

    /* renamed from: q, reason: collision with root package name */
    public static final a f2092q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    private static final p f2093r = new p(0, 0, 0, null);

    /* renamed from: m, reason: collision with root package name */
    private final long f2094m;

    /* renamed from: n, reason: collision with root package name */
    private final long f2095n;

    /* renamed from: o, reason: collision with root package name */
    private final long f2096o;

    /* renamed from: p, reason: collision with root package name */
    private final long[] f2097p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final p a() {
            return p.f2093r;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o3.k implements u3.p {

        /* renamed from: o, reason: collision with root package name */
        Object f2098o;

        /* renamed from: p, reason: collision with root package name */
        int f2099p;

        /* renamed from: q, reason: collision with root package name */
        int f2100q;

        /* renamed from: r, reason: collision with root package name */
        int f2101r;

        /* renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f2102s;

        b(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            b bVar = p.this.new b(dVar);
            bVar.f2102s = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
        
            if (r15.b(r4, r20) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00b5, code lost:
        
            if (r13.b(r4, r20) == r1) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0079 -> B:19:0x007d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009b -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b5 -> B:30:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d3 -> B:43:0x00f4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:42:0x00f3). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.p.b.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object f(a4.f fVar, m3.d dVar) {
            return ((b) o(fVar, dVar)).r(i3.x.f2830a);
        }
    }

    private p(long j5, long j6, long j7, long[] jArr) {
        this.f2094m = j5;
        this.f2095n = j6;
        this.f2096o = j7;
        this.f2097p = jArr;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return a4.g.b(new b(null)).iterator();
    }

    public final p j(p pVar) {
        p pVarK;
        p pVar2 = f2093r;
        if (pVar == pVar2) {
            return this;
        }
        if (this == pVar2) {
            return pVar2;
        }
        long j5 = pVar.f2096o;
        long j6 = this.f2096o;
        if (j5 == j6) {
            long[] jArr = pVar.f2097p;
            long[] jArr2 = this.f2097p;
            if (jArr == jArr2) {
                return new p((~pVar.f2094m) & this.f2094m, (~pVar.f2095n) & this.f2095n, j6, jArr2);
            }
        }
        long[] jArr3 = pVar.f2097p;
        if (jArr3 != null) {
            pVarK = this;
            for (long j7 : jArr3) {
                pVarK = pVarK.k(j7);
            }
        } else {
            pVarK = this;
        }
        if (pVar.f2095n != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if ((pVar.f2095n & (1 << i5)) != 0) {
                    pVarK = pVarK.k(pVar.f2096o + i5);
                }
            }
        }
        if (pVar.f2094m != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if ((pVar.f2094m & (1 << i6)) != 0) {
                    pVarK = pVarK.k(pVar.f2096o + i6 + 64);
                }
            }
        }
        return pVarK;
    }

    public final p k(long j5) {
        long[] jArr;
        int iA;
        long j6 = j5 - this.f2096o;
        long j7 = 0;
        if (v3.n.g(j6, j7) >= 0 && v3.n.g(j6, 64) < 0) {
            long j8 = 1 << ((int) j6);
            long j9 = this.f2095n;
            if ((j9 & j8) != 0) {
                return new p(this.f2094m, j9 & (~j8), this.f2096o, this.f2097p);
            }
        } else if (v3.n.g(j6, 64) >= 0 && v3.n.g(j6, 128) < 0) {
            long j10 = 1 << (((int) j6) - 64);
            long j11 = this.f2094m;
            if ((j11 & j10) != 0) {
                return new p(j11 & (~j10), this.f2095n, this.f2096o, this.f2097p);
            }
        } else if (v3.n.g(j6, j7) < 0 && (jArr = this.f2097p) != null && (iA = q.a(jArr, j5)) >= 0) {
            return new p(this.f2094m, this.f2095n, this.f2096o, q.e(jArr, iA));
        }
        return this;
    }

    public final boolean l(long j5) {
        long[] jArr;
        long j6 = j5 - this.f2096o;
        long j7 = 0;
        return (v3.n.g(j6, j7) < 0 || v3.n.g(j6, (long) 64) >= 0) ? (v3.n.g(j6, (long) 64) < 0 || v3.n.g(j6, (long) 128) >= 0) ? v3.n.g(j6, j7) <= 0 && (jArr = this.f2097p) != null && q.a(jArr, j5) >= 0 : ((1 << (((int) j6) - 64)) & this.f2094m) != 0 : ((1 << ((int) j6)) & this.f2095n) != 0;
    }

    public final long m(long j5) {
        long[] jArr = this.f2097p;
        if (jArr != null) {
            return jArr[0];
        }
        if (this.f2095n != 0) {
            return this.f2096o + Long.numberOfTrailingZeros(r0);
        }
        return this.f2094m != 0 ? this.f2096o + 64 + Long.numberOfTrailingZeros(r0) : j5;
    }

    public final p n(p pVar) {
        p pVarO;
        p pVar2 = f2093r;
        if (pVar == pVar2) {
            return this;
        }
        if (this == pVar2) {
            return pVar;
        }
        long j5 = pVar.f2096o;
        long j6 = this.f2096o;
        if (j5 == j6) {
            long[] jArr = pVar.f2097p;
            long[] jArr2 = this.f2097p;
            if (jArr == jArr2) {
                return new p(pVar.f2094m | this.f2094m, pVar.f2095n | this.f2095n, j6, jArr2);
            }
        }
        int i5 = 0;
        if (this.f2097p == null) {
            long[] jArr3 = this.f2097p;
            if (jArr3 != null) {
                for (long j7 : jArr3) {
                    pVar = pVar.o(j7);
                }
            }
            if (this.f2095n != 0) {
                for (int i6 = 0; i6 < 64; i6++) {
                    if ((this.f2095n & (1 << i6)) != 0) {
                        pVar = pVar.o(this.f2096o + i6);
                    }
                }
            }
            if (this.f2094m != 0) {
                while (i5 < 64) {
                    if ((this.f2094m & (1 << i5)) != 0) {
                        pVar = pVar.o(this.f2096o + i5 + 64);
                    }
                    i5++;
                }
            }
            return pVar;
        }
        long[] jArr4 = pVar.f2097p;
        if (jArr4 != null) {
            pVarO = this;
            for (long j8 : jArr4) {
                pVarO = pVarO.o(j8);
            }
        } else {
            pVarO = this;
        }
        if (pVar.f2095n != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if ((pVar.f2095n & (1 << i7)) != 0) {
                    pVarO = pVarO.o(pVar.f2096o + i7);
                }
            }
        }
        if (pVar.f2094m != 0) {
            while (i5 < 64) {
                if ((pVar.f2094m & (1 << i5)) != 0) {
                    pVarO = pVarO.o(pVar.f2096o + i5 + 64);
                }
                i5++;
            }
        }
        return pVarO;
    }

    public final p o(long j5) {
        long j6;
        long j7;
        long[] jArrB;
        long j8 = j5 - this.f2096o;
        long j9 = 0;
        if (v3.n.g(j8, j9) < 0 || v3.n.g(j8, 64) >= 0) {
            long j10 = 64;
            if (v3.n.g(j8, j10) < 0 || v3.n.g(j8, 128) >= 0) {
                long j11 = 128;
                if (v3.n.g(j8, j11) < 0) {
                    long[] jArr = this.f2097p;
                    if (jArr == null) {
                        return new p(this.f2094m, this.f2095n, this.f2096o, new long[]{j5});
                    }
                    int iA = q.a(jArr, j5);
                    if (iA < 0) {
                        return new p(this.f2094m, this.f2095n, this.f2096o, q.d(jArr, -(iA + 1), j5));
                    }
                } else if (!l(j5)) {
                    long j12 = this.f2094m;
                    long j13 = this.f2095n;
                    long j14 = this.f2096o;
                    long j15 = 1;
                    long j16 = ((j5 + j15) / j10) * j10;
                    if (v3.n.g(j16, j9) < 0) {
                        j16 = (Long.MAX_VALUE - j11) + j15;
                    }
                    o oVar = null;
                    long j17 = j12;
                    while (true) {
                        if (v3.n.g(j14, j16) >= 0) {
                            j6 = j13;
                            j7 = j14;
                            break;
                        }
                        if (j13 != 0) {
                            if (oVar == null) {
                                oVar = new o(this.f2097p);
                            }
                            int i5 = 0;
                            while (i5 < 64) {
                                long j18 = j13;
                                if ((j13 & (1 << i5)) != 0) {
                                    oVar.a(i5 + j14);
                                }
                                i5++;
                                j13 = j18;
                            }
                        }
                        if (j17 == 0) {
                            j7 = j16;
                            j6 = 0;
                            break;
                        }
                        j14 += j10;
                        j13 = j17;
                        j17 = 0;
                    }
                    if (oVar == null || (jArrB = oVar.b()) == null) {
                        jArrB = this.f2097p;
                    }
                    return new p(j17, j6, j7, jArrB).o(j5);
                }
            } else {
                long j19 = 1 << (((int) j8) - 64);
                long j20 = this.f2094m;
                if ((j20 & j19) == 0) {
                    return new p(j20 | j19, this.f2095n, this.f2096o, this.f2097p);
                }
            }
        } else {
            long j21 = 1 << ((int) j8);
            long j22 = this.f2095n;
            if ((j22 & j21) == 0) {
                return new p(this.f2094m, j22 | j21, this.f2096o, this.f2097p);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(j3.q.s(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        sb.append(c.d(arrayList, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        return sb.toString();
    }
}
