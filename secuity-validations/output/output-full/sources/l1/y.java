package l1;

import android.os.LocaleList;
import b1.d1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final d1 f2041a;

    /* renamed from: b, reason: collision with root package name */
    public static final d1 f2042b;

    /* renamed from: c, reason: collision with root package name */
    public static final d1 f2043c;

    static {
        int i4 = 5;
        f2041a = new d1(i4, new a4.r(26), new b.w(26));
        f2042b = new d1(i4, new a4.r(27), new b.w(27));
        f2043c = new d1(i4, new a4.r(28), new b.w(28));
    }

    public static a a(String str, g0 g0Var, long j4, w1.c cVar, o1.e eVar, int i4) {
        e3.u uVar = e3.u.f1130d;
        return new a(new s1.d(str, g0Var, uVar, uVar, eVar, cVar), i4, 1, j4);
    }

    public static final long b(int i4, int i5) {
        if (i4 < 0 || i5 < 0) {
            q1.a.a("start and end cannot be negative. [start: " + i4 + ", end: " + i5 + ']');
        }
        long j4 = (i5 & 4294967295L) | (i4 << 32);
        int i6 = f0.f1966c;
        return j4;
    }

    public static final int c(int i4, List list) {
        int i5;
        int i6 = ((n) e3.m.d0(list)).f1995c;
        if (i4 > ((n) e3.m.d0(list)).f1995c) {
            q1.a.a("Index " + i4 + " should be less or equal than last line's end " + i6);
        }
        int size = list.size() - 1;
        int i7 = 0;
        while (true) {
            if (i7 > size) {
                i5 = -(i7 + 1);
                break;
            }
            i5 = (i7 + size) >>> 1;
            n nVar = (n) list.get(i5);
            char c4 = nVar.f1994b > i4 ? (char) 1 : nVar.f1995c <= i4 ? (char) 65535 : (char) 0;
            if (c4 >= 0) {
                if (c4 <= 0) {
                    break;
                }
                size = i5 - 1;
            } else {
                i7 = i5 + 1;
            }
        }
        if (i5 >= 0 && i5 < list.size()) {
            return i5;
        }
        q1.a.a("Found paragraph index " + i5 + " should be in range [0, " + list.size() + ").\nDebug info: index=" + i4 + ", paragraphs=[" + y1.a.a(list, null, new b.w(3), 31) + ']');
        return i5;
    }

    public static final int d(int i4, List list) {
        int size = list.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            n nVar = (n) list.get(i6);
            char c4 = nVar.f1996d > i4 ? (char) 1 : nVar.f1997e <= i4 ? (char) 65535 : (char) 0;
            if (c4 < 0) {
                i5 = i6 + 1;
            } else {
                if (c4 <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final g0 e(g0 g0Var, w1.i iVar) {
        v1.o oVar;
        long j4;
        o1.l lVar;
        o1.j jVar;
        r1.b bVar;
        z zVar = g0Var.f1977a;
        v1.o oVar2 = a0.f1933d;
        v1.o oVar3 = zVar.f2044a;
        if (oVar3.equals(v1.n.f3546a)) {
            oVar3 = a0.f1933d;
        }
        v1.o oVar4 = oVar3;
        long j5 = zVar.f2045b;
        w1.l[] lVarArr = w1.k.f3643b;
        if ((j5 & 1095216660480L) == 0) {
            j5 = a0.f1930a;
        }
        long j6 = j5;
        o1.l lVar2 = zVar.f2046c;
        if (lVar2 == null) {
            lVar2 = o1.l.f2432f;
        }
        o1.l lVar3 = lVar2;
        o1.j jVar2 = zVar.f2047d;
        o1.j jVar3 = new o1.j(jVar2 != null ? jVar2.f2429a : 0);
        o1.k kVar = zVar.f2048e;
        o1.k kVar2 = new o1.k(kVar != null ? kVar.f2430a : 65535);
        o1.q qVar = zVar.f2049f;
        if (qVar == null) {
            qVar = o1.q.f2437a;
        }
        o1.q qVar2 = qVar;
        String str = zVar.f2050g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j7 = zVar.f2051h;
        if ((j7 & 1095216660480L) == 0) {
            j7 = a0.f1931b;
        }
        v1.a aVar = zVar.f2052i;
        v1.a aVar2 = new v1.a(aVar != null ? aVar.f3524a : 0.0f);
        v1.p pVar = zVar.f2053j;
        if (pVar == null) {
            pVar = v1.p.f3547c;
        }
        v1.p pVar2 = pVar;
        r1.b bVar2 = zVar.f2054k;
        if (bVar2 == null) {
            r1.b bVar3 = r1.b.f2649f;
            b1.m mVar = r1.c.f2652a;
            mVar.getClass();
            LocaleList localeList = LocaleList.getDefault();
            oVar = oVar4;
            synchronized (((a2.b) mVar.f451c)) {
                j4 = j6;
                try {
                    bVar = (r1.b) mVar.f450b;
                    if (bVar == null || localeList != ((LocaleList) mVar.f449a)) {
                        int size = localeList.size();
                        ArrayList arrayList = new ArrayList(size);
                        lVar = lVar3;
                        int i4 = 0;
                        while (i4 < size) {
                            arrayList.add(new r1.a(localeList.get(i4)));
                            i4++;
                            size = size;
                            jVar3 = jVar3;
                        }
                        jVar = jVar3;
                        bVar = new r1.b(arrayList);
                        mVar.f449a = localeList;
                        mVar.f450b = bVar;
                    } else {
                        lVar = lVar3;
                        jVar = jVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            bVar2 = bVar;
        } else {
            oVar = oVar4;
            j4 = j6;
            lVar = lVar3;
            jVar = jVar3;
        }
        r1.b bVar4 = bVar2;
        long j8 = zVar.f2055l;
        if (j8 == 16) {
            j8 = a0.f1932c;
        }
        v1.l lVar4 = zVar.f2056m;
        if (lVar4 == null) {
            lVar4 = v1.l.f3542b;
        }
        n0.x xVar = zVar.f2057n;
        if (xVar == null) {
            xVar = n0.x.f2299d;
        }
        p0.c cVar = zVar.f2058o;
        if (cVar == null) {
            cVar = p0.f.f2502b;
        }
        z zVar2 = new z(oVar, j4, lVar, jVar, kVar2, qVar2, str2, j7, aVar2, pVar2, bVar4, j8, lVar4, xVar, cVar);
        q qVar3 = g0Var.f1978b;
        int i5 = r.f2013b;
        int i6 = qVar3.f2003a;
        int i7 = 5;
        if (i6 == Integer.MIN_VALUE) {
            i6 = 5;
        }
        int i8 = qVar3.f2004b;
        if (i8 == 3) {
            int iOrdinal = iVar.ordinal();
            if (iOrdinal == 0) {
                i7 = 4;
            } else if (iOrdinal != 1) {
                throw new d3.d();
            }
        } else if (i8 == Integer.MIN_VALUE) {
            int iOrdinal2 = iVar.ordinal();
            if (iOrdinal2 == 0) {
                i7 = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw new d3.d();
                }
                i7 = 2;
            }
        } else {
            i7 = i8;
        }
        long j9 = qVar3.f2005c;
        if ((j9 & 1095216660480L) == 0) {
            j9 = r.f2012a;
        }
        v1.q qVar4 = qVar3.f2006d;
        if (qVar4 == null) {
            qVar4 = v1.q.f3550c;
        }
        s sVar = qVar3.f2007e;
        v1.q qVar5 = qVar4;
        v1.i iVar2 = qVar3.f2008f;
        int i9 = qVar3.f2009g;
        if (i9 == 0) {
            i9 = v1.e.f3528b;
        }
        int i10 = qVar3.f2010h;
        if (i10 == Integer.MIN_VALUE) {
            i10 = 1;
        }
        v1.s sVar2 = qVar3.f2011i;
        if (sVar2 == null) {
            sVar2 = v1.s.f3554c;
        }
        return new g0(zVar2, new q(i6, i7, j9, qVar5, sVar, iVar2, i9, i10, sVar2), g0Var.f1979c);
    }
}
